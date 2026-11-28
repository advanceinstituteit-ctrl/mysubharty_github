package com.example.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.FacultyArtsLaw
import com.example.ui.theme.FacultyDesign
import com.example.ui.theme.FacultyEngineering
import com.example.ui.theme.FacultyManagement
import com.example.ui.theme.FacultyMedicine
import com.example.ui.theme.FacultyScience

enum class NavTab {
    DASHBOARD,
    COURSES,
    NOTICES
}

enum class DayOfWeekSlot(val shortLabel: String, val fullName: String) {
    MON("Mon", "Monday"),
    TUE("Tue", "Tuesday"),
    WED("Wed", "Wednesday"),
    THU("Thu", "Thursday"),
    FRI("Fri", "Friday"),
    SAT("Sat", "Saturday")
}

enum class SessionType(val label: String) {
    LECTURE("Lecture"),
    LAB("Lab"),
    TUTORIAL("Tutorial"),
    SEMINAR("Seminar")
}

data class StudentProfile(
    val name: String,
    val enrollmentNumber: String,
    val program: String,
    val semesterLabel: String,
    val collegeName: String,
    val cgpa: String,
    val creditsEarned: Int
)

data class TimetableSlot(
    val id: String,
    val day: DayOfWeekSlot,
    val startTime: String,
    val endTime: String,
    val subjectCode: String,
    val subjectName: String,
    val facultyName: String,
    val room: String,
    val sessionType: SessionType
)

data class SubjectAttendance(
    val subjectCode: String,
    val subjectName: String,
    val attendedClasses: Int,
    val totalClasses: Int
) {
    val percentage: Float
        get() = if (totalClasses == 0) 0f else (attendedClasses.toFloat() / totalClasses.toFloat()) * 100f

    val isAboveThreshold: Boolean
        get() = percentage >= 75f
}

enum class NoticeCategory(val label: String) {
    ACADEMIC("Academic"),
    EXAM("Exams"),
    EVENT("Campus Events"),
    PLACEMENT("Placements")
}

data class CampusNotice(
    val id: String,
    val title: String,
    val summary: String,
    val body: String,
    val dateLabel: String,
    val department: String,
    val category: NoticeCategory,
    val isUrgent: Boolean,
    val referenceNumber: String
)

enum class CourseFaculty(
    val displayName: String,
    val shortName: String,
    val constituentSchool: String,
    val accentColor: Color
) {
    MEDICINE_DENTAL_ALLIED(
        displayName = "Medicine, Dental & Allied Health",
        shortName = "Medicine & Health",
        constituentSchool = "Subharti Medical, Dental, Pharmacy & Nursing Colleges",
        accentColor = FacultyMedicine
    ),
    ENGINEERING_TECHNOLOGY(
        displayName = "Engineering & Technology",
        shortName = "Engineering",
        constituentSchool = "Subharti Institute of Technology & Engineering (SITE)",
        accentColor = FacultyEngineering
    ),
    MANAGEMENT_COMMERCE(
        displayName = "Management & Commerce",
        shortName = "Management",
        constituentSchool = "Acharya Vishnu Gupt Subharti College of Management & Commerce",
        accentColor = FacultyManagement
    ),
    SCIENCE_COMPUTER_APPS(
        displayName = "Science & Computer Applications",
        shortName = "Science & IT",
        constituentSchool = "Keral Verma Subharti College of Science",
        accentColor = FacultyScience
    ),
    ARTS_LAW_EDUCATION(
        displayName = "Arts, Law & Education",
        shortName = "Arts, Law & Ed",
        constituentSchool = "Sardar Patel Subharti Institute of Law, Arts & Education",
        accentColor = FacultyArtsLaw
    ),
    DESIGN_FINE_PERFORMING(
        displayName = "Design, Fine Arts & Performing Arts",
        shortName = "Design & Arts",
        constituentSchool = "Nandlal Bose Subharti College of Fine Arts & Fashion Design",
        accentColor = FacultyDesign
    )
}

enum class DegreeLevel(val badgeLabel: String) {
    UG("Undergraduate"),
    PG("Postgraduate"),
    UG_PG("UG & PG"),
    INTEGRATED("Integrated")
}

data class AcademicProgram(
    val id: String,
    val shortName: String,
    val fullTitle: String,
    val faculty: CourseFaculty,
    val level: DegreeLevel,
    val duration: String,
    val department: String,
    val description: String,
    val highlights: List<String>
)
