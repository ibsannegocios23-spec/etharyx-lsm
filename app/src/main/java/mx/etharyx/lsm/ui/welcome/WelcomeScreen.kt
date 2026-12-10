package mx.etharyx.lsm.ui.welcome

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.etharyx.lsm.R
import mx.etharyx.lsm.ui.components.EtharyxPrimaryButton
import mx.etharyx.lsm.ui.theme.EtharyxColors
import mx.etharyx.lsm.ui.theme.EtharyxLsmTheme

@Composable
fun WelcomeScreen(
    onContinueWithGoogle: () -> Unit,
    onExploreAsGuest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = EtharyxColors.petroleum,
        contentColor = EtharyxColors.ivory,
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            WelcomeBrand()
            WelcomeActions(
                onContinueWithGoogle = onContinueWithGoogle,
                onExploreAsGuest = onExploreAsGuest,
            )
        }
    }
}

@Composable
private fun WelcomeBrand() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier =
                Modifier
                    .size(108.dp)
                    .background(Color(0xFF193533), RoundedCornerShape(24.dp))
                    .border(
                        BorderStroke(1.dp, Color(0xFF799693)),
                        RoundedCornerShape(24.dp),
                    ).semantics {
                        contentDescription = "Marcador temporal para el emblema de ETHARYX"
                    },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = stringResource(R.string.welcome_emblem_placeholder),
                style = MaterialTheme.typography.labelMedium,
                color = EtharyxColors.mint,
                textAlign = TextAlign.Center,
            )
        }
        Spacer(Modifier.height(32.dp))
        Text(
            text = stringResource(R.string.welcome_title),
            style = MaterialTheme.typography.displaySmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { heading() },
        )
        Text(
            text = stringResource(R.string.welcome_open_source),
            style = MaterialTheme.typography.titleLarge,
            color = EtharyxColors.mint,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
        )
        Text(
            text = stringResource(R.string.welcome_slogan),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 24.dp),
        )
    }
}

@Composable
private fun WelcomeActions(
    onContinueWithGoogle: () -> Unit,
    onExploreAsGuest: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        EtharyxPrimaryButton(
            text = stringResource(R.string.welcome_google),
            onClick = onContinueWithGoogle,
        )
        Text(
            text = stringResource(R.string.welcome_google_simulation_notice),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFAECDC9),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp),
        )
        Spacer(Modifier.height(12.dp))
        OutlinedButton(
            onClick = onExploreAsGuest,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, Color(0xFF799693)),
        ) {
            Text(
                text = stringResource(R.string.welcome_guest),
                style = MaterialTheme.typography.labelLarge,
                color = EtharyxColors.ivory,
            )
        }
        Text(
            text = stringResource(R.string.welcome_open_project_note),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFAECDC9),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 20.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeScreenPreview() {
    EtharyxLsmTheme {
        WelcomeScreen(
            onContinueWithGoogle = {},
            onExploreAsGuest = {},
        )
    }
}
