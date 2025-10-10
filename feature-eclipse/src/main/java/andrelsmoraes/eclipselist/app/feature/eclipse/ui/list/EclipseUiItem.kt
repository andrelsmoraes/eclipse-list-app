package andrelsmoraes.eclipselist.app.feature.eclipse.ui.list

import androidx.compose.runtime.Composable
import java.util.UUID

data class EclipseUiItem(
    val id: UUID,
    val date: String,
    val typeText: String,
    val typeIcon: @Composable () -> Unit
)
