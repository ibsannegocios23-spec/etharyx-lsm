package mx.etharyx.lsm.ui.progress

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import mx.etharyx.lsm.ui.components.EtharyxOutlinedButton
import mx.etharyx.lsm.ui.components.EtharyxPrimaryButton
import mx.etharyx.lsm.ui.theme.EtharyxColors

@Composable
fun ProgressScreen(
    accessMode: AccessMode,
    lessonCompleted: Boolean,
    onOpenLesson: () -> Unit,
    onOpenHome: () -> Unit,
    onSimulateGoogleAccess: () -> Unit,
) {
    Scaffold(
        containerColor = EtharyxColors.ivory,
        bottomBar = {
            EtharyxBottomNavigation(
                selectedDestination = MainDestination.PROGRESS,
                onSelect = { destination ->
                    if (destination == MainDestination.HOME) {
                        onOpenHome()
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
            ProgressHeader(accessMode = accessMode)
            LearningSummary(
                lessonCompleted = lessonCompleted,
                onOpenLesson = onOpenLesson,
            )
            AccountSyncCard(
                accessMode = accessMode,
                onSimulateGoogleAccess = onSimulateGoogleAccess,
            )
        }
    }
}

@Composable
private fun ProgressHeader(accessMode: AccessMode) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = stringResource(R.string.progress_title),
            style = MaterialTheme.typography.headlineSmall,
            color = EtharyxColors.petroleum,
            modifier =
                Modifier
                    .weight(1f)
                    .semantics { heading() },
        )
        AccountModeBadge(accessMode = accessMode)
    }
}

@Composable
private fun LearningSummary(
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
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.progress_summary_heading),
                style = MaterialTheme.typography.titleLarge,
                color = EtharyxColors.petroleum,
            )
            if (lessonCompleted) {
                CompletedSummary()
            } else {
                EmptySummary()
                EtharyxPrimaryButton(
                    text = stringResource(R.string.go_to_sample_lesson),
                    onClick = onOpenLesson,
                )
            }
        }
    }
}

@Composable
private fun EmptySummary() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = stringResource(R.string.progress_empty_title),
            style = MaterialTheme.typography.headlineSmall,
            color = EtharyxColors.petroleum,
        )
        Text(
            text = stringResource(R.string.progress_empty_description),
            style = MaterialTheme.typography.bodyMedium,
            color = EtharyxColors.secondaryText,
        )
    }
}

@Composable
private fun CompletedSummary() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(50),
            color = EtharyxColors.amberContainer,
            contentColor = EtharyxColors.onAmberContainer,
        ) {
            Text(
                text = stringResource(R.string.progress_completed_badge),
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            )
        }
        Text(
            text = stringResource(R.string.progress_completed_title),
            style = MaterialTheme.typography.headlineSmall,
            color = EtharyxColors.petroleum,
        )
        Text(
            text = stringResource(R.string.progress_completed_description),
            style = MaterialTheme.typography.bodyMedium,
            color = EtharyxColors.secondaryText,
        )
    }
}

@Composable
private fun AccountSyncCard(
    accessMode: AccessMode,
    onSimulateGoogleAccess: () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, EtharyxColors.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = EtharyxColors.mintContainer),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.sync_card_title),
                style = MaterialTheme.typography.titleMedium,
                color = EtharyxColors.petroleum,
            )
            Text(
                text =
                    stringResource(
                        if (accessMode == AccessMode.GUEST) {
                            R.string.sync_guest_description
                        } else {
                            R.string.sync_demo_description
                        },
                    ),
                style = MaterialTheme.typography.bodyMedium,
                color = EtharyxColors.secondaryText,
            )
            if (accessMode == AccessMode.GUEST) {
                EtharyxOutlinedButton(
                    text = stringResource(R.string.simulate_google_access),
                    onClick = onSimulateGoogleAccess,
                )
            }
        }
    }
}
