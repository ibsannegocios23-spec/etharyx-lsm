package mx.etharyx.lsm.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import mx.etharyx.lsm.R
import mx.etharyx.lsm.ui.AccessMode
import mx.etharyx.lsm.ui.MainDestination
import mx.etharyx.lsm.ui.theme.EtharyxColors

@Composable
fun EtharyxPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = 48.dp),
        shape = RoundedCornerShape(14.dp),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = EtharyxColors.actionGreen,
                contentColor = EtharyxColors.white,
            ),
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun EtharyxOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().heightIn(min = 48.dp),
        shape = RoundedCornerShape(14.dp),
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun AccountModeBadge(accessMode: AccessMode) {
    val label =
        when (accessMode) {
            AccessMode.GUEST -> stringResource(R.string.account_guest)
            AccessMode.GOOGLE_DEMO -> stringResource(R.string.account_google_demo)
        }

    Surface(
        shape = RoundedCornerShape(50),
        color = EtharyxColors.mintContainer,
        contentColor = EtharyxColors.petroleum,
    ) {
        Row(
            modifier =
                Modifier
                    .heightIn(min = 40.dp)
                    .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.semantics { contentDescription = label },
            )
        }
    }
}

@Composable
fun EtharyxBottomNavigation(
    selectedDestination: MainDestination,
    onSelect: (MainDestination) -> Unit,
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        NavigationBarItem(
            selected = selectedDestination == MainDestination.HOME,
            onClick = { onSelect(MainDestination.HOME) },
            icon = {
                Text(
                    text = "⌂",
                    style = MaterialTheme.typography.titleLarge,
                    modifier =
                        Modifier.semantics {
                            contentDescription = "Inicio"
                        },
                )
            },
            label = { Text(stringResource(R.string.navigation_home)) },
        )
        NavigationBarItem(
            selected = selectedDestination == MainDestination.PROGRESS,
            onClick = { onSelect(MainDestination.PROGRESS) },
            icon = {
                Text(
                    text = "▤",
                    style = MaterialTheme.typography.titleLarge,
                    modifier =
                        Modifier.semantics {
                            contentDescription = "Mi progreso"
                        },
                )
            },
            label = { Text(stringResource(R.string.navigation_progress)) },
        )
    }
}
