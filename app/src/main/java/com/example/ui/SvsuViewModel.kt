package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.SvsuRepository
import com.example.model.AcademicProgram
import com.example.model.CampusNotice
import com.example.model.CourseFaculty
import com.example.model.DayOfWeekSlot
import com.example.model.NavTab
import com.example.model.NoticeCategory
import com.example.model.StudentProfile
import com.example.model.SubjectAttendance
import com.example.model.TimetableSlot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SvsuUiState(
    val activeTab: NavTab = NavTab.DASHBOARD,
    val student: StudentProfile = SvsuRepository.currentStudent,
    val selectedDay: DayOfWeekSlot = DayOfWeekSlot.MON,
    val timetable: List<TimetableSlot> = SvsuRepository.weeklyTimetable,
    val checkedInSlotIds: Set<String> = setOf("mon_1"),
    val attendanceList: List<SubjectAttendance> = SvsuRepository.initialAttendance,
    val notices: List<CampusNotice> = SvsuRepository.campusNotices,
    val readNoticeIds: Set<String> = setOf("notice_4", "notice_5", "notice_6"),
    val selectedNoticeCategory: NoticeCategory? = null,
    val allPrograms: List<AcademicProgram> = SvsuRepository.academicPrograms,
    val selectedFaculty: CourseFaculty? = null,
    val searchQuery: String = "",
    val showSavedOnly: Boolean = false,
    val bookmarkedProgramIds: Set<String> = setOf("eng_cse", "eng_aiml", "med_mbbs"),
    val selectedProgramForSheet: AcademicProgram? = null,
    val selectedNoticeForSheet: CampusNotice? = null,
    val showAttendanceSheet: Boolean = false
) {
    val overallAttended: Int
        get() = attendanceList.sumOf { it.attendedClasses }

    val overallTotal: Int
        get() = attendanceList.sumOf { it.totalClasses }

    val overallAttendancePercent: Float
        get() = if (overallTotal == 0) 0f else (overallAttended.toFloat() / overallTotal.toFloat()) * 100f

    val isAttendanceHealthy: Boolean
        get() = overallAttendancePercent >= 75f

    val subjectsAtRiskCount: Int
        get() = attendanceList.count { !it.isAboveThreshold }

    val unreadNoticesCount: Int
        get() = notices.count { it.id !in readNoticeIds }

    val todayTimetable: List<TimetableSlot>
        get() = timetable.filter { it.day == selectedDay }

    val filteredNotices: List<CampusNotice>
        get() = if (selectedNoticeCategory == null) {
            notices
        } else {
            notices.filter { it.category == selectedNoticeCategory }
        }

    val filteredPrograms: List<AcademicProgram>
        get() {
            val query = searchQuery.trim().lowercase()
            return allPrograms.filter { program ->
                val matchesFaculty = selectedFaculty == null || program.faculty == selectedFaculty
                val matchesSaved = !showSavedOnly || program.id in bookmarkedProgramIds
                val matchesQuery = query.isEmpty() ||
                    program.shortName.lowercase().contains(query) ||
                    program.fullTitle.lowercase().contains(query) ||
                    program.faculty.displayName.lowercase().contains(query) ||
                    program.department.lowercase().contains(query) ||
                    program.highlights.any { it.lowercase().contains(query) }
                matchesFaculty && matchesSaved && matchesQuery
            }
        }

    val groupedFilteredPrograms: Map<CourseFaculty, List<AcademicProgram>>
        get() = CourseFaculty.entries
            .mapNotNull { faculty ->
                val matching = filteredPrograms.filter { it.faculty == faculty }
                if (matching.isEmpty()) null else faculty to matching
            }
            .toMap()
}

class SvsuViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SvsuUiState())
    val uiState: StateFlow<SvsuUiState> = _uiState.asStateFlow()

    fun selectTab(tab: NavTab) {
        _uiState.update { it.copy(activeTab = tab) }
    }

    fun selectDay(day: DayOfWeekSlot) {
        _uiState.update { it.copy(selectedDay = day) }
    }

    fun toggleSlotCheckIn(slot: TimetableSlot) {
        _uiState.update { state ->
            val alreadyChecked = slot.id in state.checkedInSlotIds
            val updatedChecked = if (alreadyChecked) {
                state.checkedInSlotIds - slot.id
            } else {
                state.checkedInSlotIds + slot.id
            }
            val updatedAttendance = state.attendanceList.map { subject ->
                if (subject.subjectCode == slot.subjectCode) {
                    if (alreadyChecked) {
                        subject.copy(
                            attendedClasses = (subject.attendedClasses - 1).coerceAtLeast(0),
                            totalClasses = (subject.totalClasses - 1).coerceAtLeast(1)
                        )
                    } else {
                        subject.copy(
                            attendedClasses = subject.attendedClasses + 1,
                            totalClasses = subject.totalClasses + 1
                        )
                    }
                } else {
                    subject
                }
            }
            state.copy(
                checkedInSlotIds = updatedChecked,
                attendanceList = updatedAttendance
            )
        }
    }

    fun recordSubjectAttendance(subjectCode: String, attended: Boolean) {
        _uiState.update { state ->
            val updated = state.attendanceList.map { subject ->
                if (subject.subjectCode == subjectCode) {
                    subject.copy(
                        attendedClasses = subject.attendedClasses + if (attended) 1 else 0,
                        totalClasses = subject.totalClasses + 1
                    )
                } else {
                    subject
                }
            }
            state.copy(attendanceList = updated)
        }
    }

    fun openAttendanceSheet() {
        _uiState.update { it.copy(showAttendanceSheet = true) }
    }

    fun dismissAttendanceSheet() {
        _uiState.update { it.copy(showAttendanceSheet = false) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectFaculty(faculty: CourseFaculty?) {
        _uiState.update { it.copy(selectedFaculty = faculty) }
    }

    fun toggleShowSavedOnly() {
        _uiState.update { it.copy(showSavedOnly = !it.showSavedOnly) }
    }

    fun clearCatalogFilters() {
        _uiState.update {
            it.copy(
                selectedFaculty = null,
                searchQuery = "",
                showSavedOnly = false
            )
        }
    }

    fun toggleBookmarkProgram(programId: String) {
        _uiState.update { state ->
            val updated = if (programId in state.bookmarkedProgramIds) {
                state.bookmarkedProgramIds - programId
            } else {
                state.bookmarkedProgramIds + programId
            }
            state.copy(bookmarkedProgramIds = updated)
        }
    }

    fun openProgramDetails(program: AcademicProgram) {
        _uiState.update { it.copy(selectedProgramForSheet = program) }
    }

    fun dismissProgramDetails() {
        _uiState.update { it.copy(selectedProgramForSheet = null) }
    }

    fun selectNoticeCategory(category: NoticeCategory?) {
        _uiState.update { it.copy(selectedNoticeCategory = category) }
    }

    fun openNoticeDetails(notice: CampusNotice) {
        _uiState.update { state ->
            state.copy(
                selectedNoticeForSheet = notice,
                readNoticeIds = state.readNoticeIds + notice.id
            )
        }
    }

    fun dismissNoticeDetails() {
        _uiState.update { it.copy(selectedNoticeForSheet = null) }
    }

    fun markAllNoticesRead() {
        _uiState.update { state ->
            state.copy(readNoticeIds = state.notices.map { it.id }.toSet())
        }
    }
}
