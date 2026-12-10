package mx.etharyx.lsm.ui.lesson

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import mx.etharyx.lsm.R
import mx.etharyx.lsm.ui.components.EtharyxPrimaryButton
import mx.etharyx.lsm.ui.theme.EtharyxColors

@Composable
fun LessonScreen(
    onBackToHome: () -> Unit,
    onMarkCompleted: () -> Unit,
) {
    var isPlaying by remember { mutableStateOf(false) }
    var selectedSpeed by remember { mutableFloatStateOf(1f) }

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        LessonHeader(onBackToHome = onBackToHome)
        AvatarPlaceholder(modifier = Modifier.weight(1f))
        PlaybackControls(
            isPlaying = isPlaying,
            selectedSpeed = selectedSpeed,
            onTogglePlayback = { isPlaying = !isPlaying },
            onReplay = { isPlaying = false },
            onSelectSpeed = { selectedSpeed = it },
        )
        EtharyxPrimaryButton(
            text = stringResource(R.string.mark_lesson_completed),
            onClick = onMarkCompleted,
        )
    }
}

@Composable
private fun LessonHeader(onBackToHome: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TextButton(
            onClick = onBackToHome,
            modifier = Modifier.heightIn(min = 48.dp),
        ) {
            Text(text = stringResource(R.string.back_to_home))
        }
        Text(
            text = stringResource(R.string.sample_lesson_title),
            style = MaterialTheme.typography.titleLarge,
            color = EtharyxColors.petroleum,
            modifier =
                Modifier
                    .weight(1f)
                    .semantics { heading() },
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.size(48.dp))
    }
}

@Composable
private fun AvatarPlaceholder(modifier: Modifier = Modifier) {
    Card(
        modifier =
            modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription =
                        "Marcador temporal. El avatar y el contenido de LSM quedan pendientes."
                },
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, EtharyxColors.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = EtharyxColors.white),
    ) {
        Box(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Surface(
                    modifier = Modifier.size(112.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = EtharyxColors.mintContainer,
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = stringResource(R.string.avatar_placeholder_short),
                            style = MaterialTheme.typography.titleMedium,
                            color = EtharyxColors.petroleum,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
                Text(
                    text = stringResource(R.string.avatar_placeholder_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = EtharyxColors.petroleum,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = stringResource(R.string.pending_lsm_content_notice),
                    style = MaterialTheme.typography.bodyMedium,
                    color = EtharyxColors.secondaryText,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun PlaybackControls(
    isPlaying: Boolean,
    selectedSpeed: Float,
    onTogglePlayback: () -> Unit,
    onReplay: () -> Unit,
    onSelectSpeed: (Float) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Button(
                onClick = onTogglePlayback,
                modifier = Modifier.weight(2f).heightIn(min = 48.dp),
                shape = RoundedCornerShape(14.dp),
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = EtharyxColors.actionGreen,
                        contentColor = EtharyxColors.white,
                    ),
            ) {
                Text(
                    text =
                        stringResource(
                            if (isPlaying) R.string.pause_demo else R.string.play_demo,
                        ),
                )
            }
            OutlinedButton(
                onClick = onReplay,
                modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                shape = RoundedCornerShape(14.dp),
            ) {
                Text(stringResource(R.string.replay_demo))
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf(0.5f, 0.75f, 1f, 1.25f).forEach { speed ->
                SpeedButton(
                    speed = speed,
                    isSelected = selectedSpeed == speed,
                    onSelect = { onSelectSpeed(speed) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
        Text(
            text = stringResource(R.string.playback_demo_notice),
            style = MaterialTheme.typography.bodySmall,
            color = EtharyxColors.secondaryText,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun SpeedButton(
    speed: Float,
    isSelected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val label =
        when (speed) {
            0.5f -> "0.5x"
            0.75f -> "0.75x"
            1f -> "1.0x"
            else -> "1.25x"
        }

    if (isSelected) {
        Button(
            onClick = onSelect,
            modifier = modifier.heightIn(min = 48.dp),
            shape = RoundedCornerShape(8.dp),
            colors =
                ButtonDefaults.buttonColors(
                    containerColor = EtharyxColors.mintContainer,
                    contentColor = EtharyxColors.petroleum,
                ),
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
        }
    } else {
        OutlinedButton(
            onClick = onSelect,
            modifier = modifier.heightIn(min = 48.dp),
            shape = RoundedCornerShape(8.dp),
        ) {
            Text(label, style = MaterialTheme.typography.labelMedium)
        }
    }
}
