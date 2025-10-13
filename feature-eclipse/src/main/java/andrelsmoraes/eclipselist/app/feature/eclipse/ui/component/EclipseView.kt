package andrelsmoraes.eclipselist.app.feature.eclipse.ui.component

import andrelsmoraes.eclipselist.app.feature.eclipse.domain.model.Type
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.min

/**
 * Displays an eclipse view based on the given eclipse type.
 *
 * @param type The type of eclipse to display.
 */
@Composable
fun EclipseView(type: Type) {
    when (type) {
        Type.SOLAR_TOTAL -> EclipseViewSolarTotal()
        Type.SOLAR_ANNULAR -> EclipseViewSolarAnnular()
        Type.SOLAR_PARTIAL -> EclipseViewSolarPartial()
        Type.LUNAR_TOTAL -> EclipseViewLunarTotal()
        Type.LUNAR_PARTIAL -> EclipseViewLunarPartial()
        Type.LUNAR_PENUMBRAL -> EclipseViewLunarPenumbral()
    }
}

/**
 * Displays a customizable eclipse view with specified colors, size, and offset.
 *
 * @param modifier Modifier to apply to the eclipse view.
 * @param backgroundColor The color of the background circle.
 * @param foregroundColor The color of the foreground circle.
 * @param foregroundRadiusRatio The ratio of the foreground circle's radius to the background
 * circle's radius.
 * @param offsetPercentage The percentage of offset for the foreground circle relative to the
 * background circle.
 */
@Composable
private fun EclipseView(
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    foregroundColor: Color,
    foregroundRadiusRatio: Float = 1f,
    offsetPercentage: Float = 0f,
) {
    Canvas(modifier = modifier.size(50.dp)) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val backgroundRadius = min(size.width, size.height) / 3f

        drawCircle(
            color = backgroundColor,
            radius = backgroundRadius,
            center = center
        )

        val foregroundRadius = backgroundRadius * foregroundRadiusRatio
        val maxPossibleOffset = backgroundRadius + foregroundRadius
        val offsetDistance = (offsetPercentage / 100f) * maxPossibleOffset
        val foregroundCenter = Offset(
            center.x + offsetDistance,
            center.y
        )

        // Create clipping path to constrain foreground circle to background circle bounds
        val clipPath = Path().apply {
            addOval(
                Rect(
                    center = center,
                    radius = backgroundRadius
                )
            )
        }

        // Draw the foreground circle only within the background circle
        clipPath(clipPath) {
            drawCircle(
                color = foregroundColor,
                radius = foregroundRadius,
                center = foregroundCenter
            )
        }
    }
}

@Composable
fun EclipseViewSolarTotal(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.White,
        foregroundColor = Color.Black,
        foregroundRadiusRatio = 1f,
        offsetPercentage = 0f
    )
}

@Preview
@Composable
fun EclipseViewSolarAnnular(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.Yellow,
        foregroundColor = Color.Black,
        foregroundRadiusRatio = 0.95f,
        offsetPercentage = 0f
    )
}

@Preview
@Composable
fun EclipseViewSolarPartial(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.Yellow,
        foregroundColor = Color.Black,
        foregroundRadiusRatio = 1f,
        offsetPercentage = 30f
    )
}

@Preview
@Composable
fun EclipseViewLunarTotal(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.Gray,
        foregroundColor = Color.Red.copy(alpha = 0.4f),
        foregroundRadiusRatio = 1f,
        offsetPercentage = 0f
    )
}

@Preview
@Composable
fun EclipseViewLunarPartial(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.Gray,
        foregroundColor = Color.Black,
        foregroundRadiusRatio = 3f,
        offsetPercentage = 70f
    )
}

@Preview
@Composable
fun EclipseViewLunarPenumbral(
    modifier: Modifier = Modifier,
) {
    EclipseView(
        modifier = modifier,
        backgroundColor = Color.Gray,
        foregroundColor = Color.Black.copy(alpha = 0.3f),
        foregroundRadiusRatio = 3f,
        offsetPercentage = 80f
    )
}
