package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.NavTab
import com.example.ui.SvsuUiState
import com.example.ui.SvsuViewModel
import com.example.ui.components.AttendanceBreakdownSheet
import com.example.ui.components.NoticeDetailSheet
import com.example.ui.components.ProgramDetailSheet
import com.example.ui.screens.CourseCatalogScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.NoticesScreen
import com.example.ui.theme.SvsuCampusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SvsuCampusTheme {
                SvsuCampusApp()
            }
        }
    }
}

private data class NavDestinationItem(
    val tab: NavTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val navDestinations = listOf(
    NavDestinationItem(
        tab = NavTab.DASHBOARD,
        labelRes = R.string.nav_dashboard,
        selectedIcon = Icons.Filled.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard,
        testTag = "nav_tab_dashboard"
    ),
    NavDestinationItem(
        tab = NavTab.COURSES,
        labelRes = R.string.nav_courses,
        selectedIcon = Icons.Filled.School,
        unselectedIcon = Icons.Outlined.School,
        testTag = "nav_tab_courses"
    ),
    NavDestinationItem(
        tab = NavTab.NOTICES,
        labelRes = R.string.nav_notices,
        selectedIcon = Icons.Filled.Campaign,
        unselectedIcon = Icons.Outlined.Campaign,
        testTag = "nav_tab_notices"
    )
)

@Composable
fun SvsuCampusApp(
    viewModel: SvsuViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Return to Dashboard from secondary tabs on system back press
    BackHandler(enabled = uiState.activeTab != NavTab.DASHBOARD) {
        viewModel.selectTab(NavTab.DASHBOARD)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        if (useNavigationRail) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.activeTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    NavTabIcon(
                                        destination = dest,
                                        selected = selected,
                                        unreadNoticesCount = uiState.unreadNoticesCount
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        ActiveTabContent(
                            uiState = uiState,
                            viewModel = viewModel,
                            modifier = Modifier.widthIn(max = 720.dp)
                        )
                    }
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.activeTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    NavTabIcon(
                                        destination = dest,
                                        selected = selected,
                                        unreadNoticesCount = uiState.unreadNoticesCount
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            ) { innerPadding ->
                ActiveTabContent(
                    uiState = uiState,
                    viewModel = viewModel,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }

    // Modal Bottom Sheets
    if (uiState.showAttendanceSheet) {
        AttendanceBreakdownSheet(
            subjects = uiState.attendanceList,
            overallPercent = uiState.overallAttendancePercent,
            onRecordAttendance = viewModel::recordSubjectAttendance,
            onDismiss = viewModel::dismissAttendanceSheet
        )
    }

    uiState.selectedProgramForSheet?.let { program ->
        ProgramDetailSheet(
            program = program,
            isBookmarked = program.id in uiState.bookmarkedProgramIds,
            onToggleBookmark = { viewModel.toggleBookmarkProgram(program.id) },
            onDismiss = viewModel::dismissProgramDetails
        )
    }

    uiState.selectedNoticeForSheet?.let { notice ->
        NoticeDetailSheet(
            notice = notice,
            onDismiss = viewModel::dismissNoticeDetails
        )
    }
}

@Composable
private fun NavTabIcon(
    destination: NavDestinationItem,
    selected: Boolean,
    unreadNoticesCount: Int
) {
    val icon = if (selected) destination.selectedIcon else destination.unselectedIcon
    if (destination.tab == NavTab.NOTICES && unreadNoticesCount > 0) {
        BadgedBox(
            badge = {
                Badge(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.onSecondary
                ) {
                    Text(text = unreadNoticesCount.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = stringResource(destination.labelRes))
        }
    } else {
        Icon(imageVector = icon, contentDescription = stringResource(destination.labelRes))
    }
}

@Composable
private fun ActiveTabContent(
    uiState: SvsuUiState,
    viewModel: SvsuViewModel,
    modifier: Modifier = Modifier
) {
    when (uiState.activeTab) {
        NavTab.DASHBOARD -> DashboardScreen(
            uiState = uiState,
            onSelectDay = viewModel::selectDay,
            onToggleSlotCheckIn = viewModel::toggleSlotCheckIn,
            onOpenAttendanceSheet = viewModel::openAttendanceSheet,
            onOpenNotice = viewModel::openNoticeDetails,
            onViewAllNotices = { viewModel.selectTab(NavTab.NOTICES) },
            onExploreCourses = { viewModel.selectTab(NavTab.COURSES) },
            modifier = modifier
        )

        NavTab.COURSES -> CourseCatalogScreen(
            uiState = uiState,
            onSearchQueryChange = viewModel::updateSearchQuery,
            onSelectFaculty = viewModel::selectFaculty,
            onToggleShowSavedOnly = viewModel::toggleShowSavedOnly,
            onClearFilters = viewModel::clearCatalogFilters,
            onToggleBookmark = viewModel::toggleBookmarkProgram,
            onSelectProgram = viewModel::openProgramDetails,
            modifier = modifier
        )

        NavTab.NOTICES -> NoticesScreen(
            uiState = uiState,
            onSelectCategory = viewModel::selectNoticeCategory,
            onOpenNotice = viewModel::openNoticeDetails,
            onMarkAllRead = viewModel::markAllNoticesRead,
            modifier = modifier
        )
    }
}
