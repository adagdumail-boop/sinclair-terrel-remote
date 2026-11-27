package pl.sinclair.terrelremote.ui

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import pl.sinclair.terrelremote.model.FanSpeed
import pl.sinclair.terrelremote.model.HorizontalSwing
import pl.sinclair.terrelremote.model.VerticalSwing
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Authentic Sinclair/Gree YAC1FB9 vertical louver visualization (side-view AC + blade angle / sweep arc).
 */
@Composable
fun VerticalLouverVisual(
    swing: VerticalSwing,
    activeColor: Color,
    mutedColor: Color,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = (minOf(w, h) * 0.08f).coerceIn(1.5f, 3.2f)
        val unitColor = if (enabled && swing != VerticalSwing.OFF) activeColor else mutedColor

        // AC indoor unit side silhouette (top-left)
        val unitW = w * 0.34f
        val unitH = h * 0.38f
        val unitPath = Path().apply {
            moveTo(w * 0.04f, h * 0.08f)
            lineTo(w * 0.04f + unitW, h * 0.08f)
            lineTo(w * 0.04f + unitW * 0.84f, h * 0.08f + unitH)
            lineTo(w * 0.04f, h * 0.08f + unitH)
            close()
        }
        drawPath(
            path = unitPath,
            color = unitColor,
            style = Stroke(width = stroke, join = StrokeJoin.Round)
        )

        // Pivot point at bottom-right of AC outlet
        val pivot = Offset(w * 0.04f + unitW * 0.80f, h * 0.08f + unitH * 0.85f)
        val rayLen = minOf(w * 0.56f, h * 0.58f)

        // 5 canonical angles in degrees (0 = right horizontal, 90 = straight down)
        val angles = listOf(8f, 26f, 45f, 64f, 82f)

        val activeIndices: Set<Int> = when (swing) {
            VerticalSwing.OFF -> emptySet()
            VerticalSwing.POS_1 -> setOf(0)
            VerticalSwing.POS_2 -> setOf(1)
            VerticalSwing.POS_3 -> setOf(2)
            VerticalSwing.POS_4 -> setOf(3)
            VerticalSwing.POS_5 -> setOf(4)
            VerticalSwing.SWING_TOP -> setOf(0, 1, 2)
            VerticalSwing.SWING_MID -> setOf(1, 2, 3)
            VerticalSwing.SWING_BOTTOM -> setOf(2, 3, 4)
            VerticalSwing.FULL -> setOf(0, 1, 2, 3, 4)
        }

        if (swing == VerticalSwing.OFF) {
            // Closed flap dash
            drawLine(
                color = mutedColor,
                start = Offset(pivot.x - w * 0.04f, pivot.y + h * 0.05f),
                end = Offset(pivot.x + w * 0.24f, pivot.y + h * 0.05f),
                strokeWidth = stroke * 1.1f,
                cap = StrokeCap.Round
            )
            return@Canvas
        }

        // Draw faint guide dots/rays for inactive positions on fixed/range modes
        angles.forEachIndexed { idx, deg ->
            val rad = deg * PI / 180.0
            val isOn = idx in activeIndices
            val startR = rayLen * 0.16f
            val endR = if (isOn) rayLen else rayLen * 0.72f
            val p1 = Offset(
                pivot.x + (cos(rad) * startR).toFloat(),
                pivot.y + (sin(rad) * startR).toFloat()
            )
            val p2 = Offset(
                pivot.x + (cos(rad) * endR).toFloat(),
                pivot.y + (sin(rad) * endR).toFloat()
            )
            if (isOn) {
                val drawColor = if (enabled) activeColor else mutedColor
                drawLine(
                    color = drawColor,
                    start = p1,
                    end = p2,
                    strokeWidth = if (swing.isSweep) stroke * 0.95f else stroke * 1.45f,
                    cap = StrokeCap.Round
                )
            } else {
                drawCircle(
                    color = mutedColor.copy(alpha = 0.35f),
                    radius = stroke * 0.55f,
                    center = Offset(
                        pivot.x + (cos(rad) * (rayLen * 0.85f)).toFloat(),
                        pivot.y + (sin(rad) * (rayLen * 0.85f)).toFloat()
                    )
                )
            }
        }

        // Sweep arc connecting range endpoints for FULL / TOP / MID / BOTTOM
        if (swing.isSweep) {
            val startDeg = when (swing) {
                VerticalSwing.FULL -> 6f
                VerticalSwing.SWING_TOP -> 6f
                VerticalSwing.SWING_MID -> 24f
                VerticalSwing.SWING_BOTTOM -> 43f
                else -> 6f
            }
            val sweepDeg = when (swing) {
                VerticalSwing.FULL -> 78f
                else -> 40f
            }
            val arcRadius = rayLen * 1.08f
            val arcColor = if (enabled) activeColor else mutedColor
            drawArc(
                color = arcColor,
                startAngle = startDeg,
                sweepAngle = sweepDeg,
                useCenter = false,
                topLeft = Offset(pivot.x - arcRadius, pivot.y - arcRadius),
                size = Size(arcRadius * 2f, arcRadius * 2f),
                style = Stroke(width = stroke * 0.95f, cap = StrokeCap.Round)
            )
            // Small arrowheads at both ends of the arc
            drawArcTip(pivot, arcRadius, startDeg, arcColor, stroke)
            drawArcTip(pivot, arcRadius, startDeg + sweepDeg, arcColor, stroke)
        }
    }
}

/**
 * Authentic Sinclair/Gree YAC1FB9 horizontal louver visualization (top-down AC outlet + left/right blades).
 */
@Composable
fun HorizontalLouverVisual(
    swing: HorizontalSwing,
    activeColor: Color,
    mutedColor: Color,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = (minOf(w, h) * 0.08f).coerceIn(1.5f, 3.2f)
        val drawColor = if (enabled && swing != HorizontalSwing.OFF) activeColor else mutedColor

        // Top AC unit bar
        drawRoundRect(
            color = drawColor,
            topLeft = Offset(w * 0.08f, h * 0.08f),
            size = Size(w * 0.84f, h * 0.22f),
            cornerRadius = CornerRadius(stroke * 1.4f, stroke * 1.4f),
            style = Stroke(width = stroke)
        )

        val originY = h * 0.38f
        val rayLen = h * 0.44f

        if (swing == HorizontalSwing.OFF) {
            drawLine(
                color = mutedColor,
                start = Offset(w * 0.24f, originY + h * 0.14f),
                end = Offset(w * 0.76f, originY + h * 0.14f),
                strokeWidth = stroke,
                cap = StrokeCap.Round
            )
            return@Canvas
        }

        val bladeXs = listOf(w * 0.28f, w * 0.50f, w * 0.72f)

        when (swing) {
            HorizontalSwing.LEFT,
            HorizontalSwing.MID_LEFT,
            HorizontalSwing.CENTER,
            HorizontalSwing.MID_RIGHT,
            HorizontalSwing.RIGHT -> {
                // Angle from straight down (90 deg): negative = left (+deg), positive = right (-deg)
                val deg = when (swing) {
                    HorizontalSwing.LEFT -> 132f
                    HorizontalSwing.MID_LEFT -> 112f
                    HorizontalSwing.CENTER -> 90f
                    HorizontalSwing.MID_RIGHT -> 68f
                    HorizontalSwing.RIGHT -> 48f
                    else -> 90f
                }
                val rad = deg * PI / 180.0
                val dx = (cos(rad) * rayLen).toFloat()
                val dy = (sin(rad) * rayLen).toFloat()

                bladeXs.forEach { bx ->
                    drawLine(
                        color = drawColor,
                        start = Offset(bx, originY),
                        end = Offset(bx + dx, originY + dy),
                        strokeWidth = stroke * 1.3f,
                        cap = StrokeCap.Round
                    )
                }
            }

            HorizontalSwing.WIDE -> {
                // Diverging outward left & right
                val wideAngles = listOf(128f, 108f, 72f, 52f)
                val wideXs = listOf(w * 0.24f, w * 0.42f, w * 0.58f, w * 0.76f)
                wideXs.forEachIndexed { idx, bx ->
                    val rad = wideAngles[idx] * PI / 180.0
                    drawLine(
                        color = drawColor,
                        start = Offset(bx, originY),
                        end = Offset(
                            bx + (cos(rad) * rayLen).toFloat(),
                            originY + (sin(rad) * rayLen).toFloat()
                        ),
                        strokeWidth = stroke * 1.1f,
                        cap = StrokeCap.Round
                    )
                }
            }

            HorizontalSwing.FULL -> {
                // Fan-out rays from center + curved sweep arc underneath
                val centerTop = Offset(w * 0.50f, originY)
                val sweepAngles = listOf(130f, 110f, 90f, 70f, 50f)
                sweepAngles.forEach { deg ->
                    val rad = deg * PI / 180.0
                    drawLine(
                        color = drawColor,
                        start = Offset(
                            centerTop.x + (cos(rad) * (rayLen * 0.12f)).toFloat(),
                            centerTop.y + (sin(rad) * (rayLen * 0.12f)).toFloat()
                        ),
                        end = Offset(
                            centerTop.x + (cos(rad) * rayLen).toFloat(),
                            centerTop.y + (sin(rad) * rayLen).toFloat()
                        ),
                        strokeWidth = stroke * 0.9f,
                        cap = StrokeCap.Round
                    )
                }
                val arcR = rayLen * 1.12f
                drawArc(
                    color = drawColor,
                    startAngle = 46f,
                    sweepAngle = 88f,
                    useCenter = false,
                    topLeft = Offset(centerTop.x - arcR, centerTop.y - arcR),
                    size = Size(arcR * 2f, arcR * 2f),
                    style = Stroke(width = stroke * 0.95f, cap = StrokeCap.Round)
                )
                drawArcTip(centerTop, arcR, 46f, drawColor, stroke)
                drawArcTip(centerTop, arcR, 134f, drawColor, stroke)
            }

            HorizontalSwing.OFF -> Unit
        }
    }
}

/**
 * 5-bar ascending fan speed visual (matching Sinclair/Gree LCD & menu items).
 */
@Composable
fun FanBarsVisual(
    bars: Int,
    isAuto: Boolean,
    isTurbo: Boolean,
    isQuiet: Boolean,
    activeColor: Color,
    mutedColor: Color,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val count = 5
        val gap = w * 0.07f
        val barW = (w - gap * (count - 1)) / count
        val activeBars = when {
            !enabled -> 0
            isTurbo -> 5
            isQuiet -> 1
            isAuto -> 3
            else -> bars.coerceIn(0, 5)
        }

        for (i in 0 until count) {
            val barNum = i + 1
            val fraction = 0.28f + (i * 0.18f)
            val barH = h * fraction
            val x = i * (barW + gap)
            val y = h - barH
            val isOn = barNum <= activeBars

            if (isAuto && enabled) {
                // Auto mode: outlined stepped bars with bottom-to-mid fill
                drawRoundRect(
                    color = if (barNum <= 3) activeColor else activeColor.copy(alpha = 0.55f),
                    topLeft = Offset(x, y),
                    size = Size(barW, barH),
                    cornerRadius = CornerRadius(barW * 0.25f, barW * 0.25f),
                    style = if (barNum % 2 == 1) Stroke(width = (barW * 0.24f).coerceAtLeast(1.8f)) else androidx.compose.ui.graphics.drawscope.Fill
                )
            } else {
                drawRoundRect(
                    color = if (isOn) activeColor else mutedColor.copy(alpha = 0.35f),
                    topLeft = Offset(x, y),
                    size = Size(barW, barH),
                    cornerRadius = CornerRadius(barW * 0.25f, barW * 0.25f)
                )
            }
        }
    }
}

private fun DrawScope.drawArcTip(
    center: Offset,
    radius: Float,
    angleDeg: Float,
    color: Color,
    stroke: Float
) {
    val rad = angleDeg * PI / 180.0
    val tip = Offset(
        center.x + (cos(rad) * radius).toFloat(),
        center.y + (sin(rad) * radius).toFloat()
    )
    drawCircle(color = color, radius = stroke * 0.9f, center = tip)
}
