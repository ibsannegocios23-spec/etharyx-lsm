package mx.etharyx.lsm.ui.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import mx.etharyx.lsm.R
import mx.etharyx.lsm.ui.AccessMode
import mx.etharyx.lsm.ui.MainDestination
import mx.etharyx.lsm.ui.components.AccountModeBadge
import mx.etharyx.lsm.ui.components.EtharyxBottomNavigation
import mx.etharyx.lsm.ui.components.EtharyxPrimaryButton
import mx.etharyx.lsm.ui.theme.EtharyxColors

@Composable
fun HomeScreen(
    accessMode: AccessMode,
    lessonCompleted: Boolean,
    onOpenLesson: () -> Unit,
    onOpenProgress: () -> Unit,
) {
    Scaffold(
        containerColor = EtharyxColors.ivory,
        bottomBar = {
            EtharyxBottomNavigation(
                selectedDestination = MainDestination.HOME,
                onSelect = { destination ->
                    if (destination == MainDestination.PROGRESS) {
                        onOpenProgress()
                    }
                },
            )
        },
    ) { contentPadding ->
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(contentPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            HomeHeader(accessMode = accessMode)
            HomeIntroduction(accessMode = accessMode)
            SampleLessonCard(
                lessonCompleted = lessonCompleted,
                onOpenLesson = onOpenLesson,
            )
            ProgressPreview(
                lessonCompleted = lessonCompleted,
                onOpenProgress = onOpenProgress,
            )
        }
    }
}

@Composable
private fun HomeHeader(accessMode: AccessMode) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.titleLarge,
            color = EtharyxColors.petroleum,
            modifier = Modifier.padding(top = 8.dp),
        )
        AccountModeBadge(accessMode = accessMode)
    }
}

@Composable
private fun HomeIntroduction(accessMode: AccessMode) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text =
                stringResource(
                    if (accessMode == AccessMode.GOOGLE_DEMO) {
                        R.string.home_greeting_google_demo
                    } else {
                        R.string.home_greeting_guest
                    },
                ),
            style = MaterialTheme.typography.headlineSmall,
            color = EtharyxColors.petroleum,
            modifier = Modifier.semantics { heading() },
        )
        Text(
            text = stringResource(R.string.home_description),
            style = MaterialTheme.typography.bodyMedium,
            color = EtharyxColors.secondaryText,
        )
    }
}

@Composable
private fun SampleLessonCard(
    lessonCompleted: Boolean,
    onOpenLesson: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, EtharyxColors.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = EtharyxColors.white),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.home_next_step),
                style = MaterialTheme.typography.titleMedium,
                color = EtharyxColors.petroleum,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = stringResource(R.string.sample_lesson_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = EtharyxColors.petroleum,
                    )
                    Text(
                        text = stringResource(R.string.sample_lesson_description),
                        style = MaterialTheme.typography.bodyMedium,
                        color = EtharyxColors.secondaryText,
                    )
                }
                Spacer(Modifier.size(8.dp))
                LessonStatusBadge(lessonCompleted = lessonCompleted)
            }
            Text(
                text = stringResource(R.string.pending_lsm_content_notice),
                style = MaterialTheme.typography.bodySmall,
                color = EtharyxColors.secondaryText,
            )
            EtharyxPrimaryButton(
                text =
                    stringResource(
                        if (lessonCompleted) {
                            R.string.review_sample_lesson
                        } else {
                            R.string.start_sample_lesson
                        },
                    ),
                onClick = onOpenLesson,
            )
        }
    }
}

@Composable
private fun LessonStatusBadge(lessonCompleted: Boolean) {
    val label =
        stringResource(
            if (lessonCompleted) R.string.lesson_completed else R.string.lesson_pending,
        )
    val containerColor =
        if (lessonCompleted) EtharyxColors.amberContainer else EtharyxColors.mintContainer
    val contentColor =
        if (lessonCompleted) EtharyxColors.onAmberContainer else EtharyxColors.petroleum

    Surface(
        shape = RoundedCornerShape(50),
        color = containerColor,
        contentColor = contentColor,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
        )
    }
}

@Composable
private fun ProgressPreview(
    lessonCompleted: Boolean,
    onOpenProgress: () -> Unit,
) {
    Card(
        onClick = onOpenProgress,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, EtharyxColors.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = EtharyxColors.mintContainer),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = stringResource(R.string.navigation_progress),
                style = MaterialTheme.typography.titleMedium,
                color = EtharyxColors.petroleum,
            )
            Text(
                text =
                    stringResource(
                        if (lessonCompleted) {
                            R.string.progress_one_sample_lesson
                        } else {
                            R.string.progress_zero_lessons
                        },
                    ),
                style = MaterialTheme.typography.bodyMedium,
                color = EtharyxColors.secondaryText,
            )
            Text(
                text = stringResource(R.string.view_progress),
                style = MaterialTheme.typography.labelLarge,
                color = EtharyxColors.actionGreen,
            )
        }
    }
}
