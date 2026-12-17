package com.rabbitvpn.app.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.sin

/**
 * «رقص نور» — RabbitVPN's light dance.
 *
 * One hue wheel walks around these colours a step a second, so every edge painted with them
 * changes colour on the same beat: canary yellow before connecting, the whole spectrum once the
 * tunnel is up. Nothing here keeps state; every part reads the same clock, so they all move
 * together.
 */
object Light {
    /** The wheel, in the logo's order: red, amber, canary, green, cyan, blue, indigo, violet. */
    val WHEEL: List<Color> = listOf(
        Color(0xFFFF3B30),
        Color(0xFFFF9500),
        Color(0xFFFFD60A),
        Color(0xFF34C759),
        Color(0xFF32D4DE),
        Color(0xFF2E7BFF),
        Color(0xFF5E5CE6),
        Color(0xFFBF5AF2),
    )

    /** Before connecting: canary yellow, the ticket that says «press me». */
    val CANARY: Color = Color(0xFFFFD60A)

    /** The hue at `t` on the wheel, wrapping every 1. */
    fun at(t: Float): Color {
        val n = WHEEL.size
        val x = ((t % 1f) + 1f) % 1f * n
        val i = x.toInt() % n
        val f = x - x.toInt()
        return mix(WHEEL[i], WHEEL[(i + 1) % n], f)
    }

    private fun mix(a: Color, b: Color, f: Float): Color = Color(
        red = a.red + (b.red - a.red) * f,
        green = a.green + (b.green - a.green) * f,
        blue = a.blue + (b.blue - a.blue) * f,
        alpha = a.alpha + (b.alpha - a.alpha) * f,
    )

    /** The wheel turned so it starts at `offset`; used to give neighbours different colours. */
    fun turned(offset: Float): List<Color> {
        val n = WHEEL.size
        val start = (((offset % 1f) + 1f) % 1f * n).toInt()
        return List(n) { WHEEL[(start + it) % n] }
    }
}

/** The shared beat: one full turn of the wheel every 8 s, a new colour every second. */
@Composable
fun lightPhase(): Float {
    val t = rememberInfiniteTransition(label = "lightDance")
    val p by t.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(8_000, easing = LinearEasing)),
        label = "phase",
    )
    return p
}

/**
 * A ring of light around a circle: the spectrum turning once every 8 s. While the tunnel is off
 * it breathes gently; while it is on, it turns with a faint halo around it.
 */
@Composable
fun LightRing(
    modifier: Modifier = Modifier,
    diameter: Dp,
    width: Float = 3.2f,
    dancing: Boolean = true,
    breathing: Boolean = false,
    halo: Boolean = true,
) {
    val phase = if (dancing) lightPhase() else 0f
    val pulse = rememberInfiniteTransition(label = "ringBreath")
    val breath by pulse.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(2_600, easing = LinearEasing)),
        label = "breath",
    )
    Box(modifier.size(diameter), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val r = size.minDimension / 2f
            val ringR = r - width * 2f
            val breathe = if (breathing && dancing) (breath - 0.5f) * 4f else 0f
            val colors = if (dancing) Light.WHEEL else listOf(Light.CANARY, Light.CANARY)
            val sweep = Brush.sweepGradient(colors)
            if (halo) {
                rotate(phase * 360f) {
                    drawCircle(
                        brush = sweep,
                        radius = ringR + breathe,
                        style = Stroke(width = width * 3.4f, cap = StrokeCap.Round),
                        alpha = 0.18f,
                    )
                }
            }
            rotate(phase * 360f) {
                drawCircle(
                    brush = sweep,
                    radius = ringR + breathe,
                    style = Stroke(width = width, cap = StrokeCap.Round),
                )
            }
        }
    }
}

/**
 * A rounded frame of light around a block (the speeds, the protocol box). Painted edge-on so the
 * middle stays empty.
 */
@Composable
fun LightBorder(
    modifier: Modifier = Modifier,
    dancing: Boolean = true,
    radius: Float = 20f,
    width: Float = 1.8f,
) {
    val phase = if (dancing) lightPhase() else 0f
    Canvas(modifier) {
        val colors = if (dancing) Light.WHEEL else listOf(Light.CANARY, Light.CANARY)
        rotate(phase * 360f) {
            drawRoundRect(
                brush = Brush.sweepGradient(colors, center = center),
                cornerRadius = CornerRadius(radius, radius),
                style = Stroke(width = width),
            )
        }
    }
}

/**
 * The live wave: two slow sine lines over the hue wheel, moving like the sea and recolouring
 * every second. Sits at the foot of the connection card.
 */
@Composable
fun LiveWave(
    modifier: Modifier = Modifier,
    dancing: Boolean = true,
    amplitude: Float = 0.30f,
    lines: Int = 2,
) {
    val phase = if (dancing) lightPhase() else 0f
    val t = rememberInfiniteTransition(label = "waveDrift")
    val drift by t.animateFloat(
        0f, 1f,
        infiniteRepeatable(tween(6_000, easing = LinearEasing)),
        label = "drift",
    )
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas
        val mid = h / 2f
        val amp = h * amplitude

        for (line in 0 until lines) {
            val shift = drift + line * 0.35f
            val points = 56
            val step = w / (points - 1)
            val path = Path()
            var i = 0
            while (i < points) {
                val x = i * step
                val u = x / w
                val y = mid +
                    sin((u * 2f * PI + shift * 2f * PI).toDouble()).toFloat() * amp +
                    sin((u * 5f * PI + shift * 3f * PI).toDouble()).toFloat() * amp * 0.28f +
                    (line - 0.5f) * h * 0.16f
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                i++
            }
            val colors = if (dancing) {
                Light.turned(phase + line * 0.12f).map {
                    it.copy(alpha = if (line == 0) 0.95f else 0.45f)
                }
            } else {
                listOf(Light.CANARY.copy(alpha = 0.75f), Light.CANARY.copy(alpha = 0.75f))
            }
            drawPath(
                path = path,
                brush = Brush.linearGradient(
                    colors = colors,
                    start = Offset(0f, 0f),
                    end = Offset(w, 0f),
                ),
                style = Stroke(width = if (line == 0) 2.6f else 1.6f, cap = StrokeCap.Round),
            )
        }
    }
}

/**
 * The dance's other shape: a flower of overlapping arcs, for whoever wants more than one ring.
 * Used by the Settings preview, and by the ring around the button when that setting is on.
 */
@Composable
fun DanceShapes(
    modifier: Modifier = Modifier,
    dancing: Boolean = true,
    multishape: Boolean = true,
    petals: Int = 6,
) {
    val phase = if (dancing) lightPhase() else 0f
    Canvas(modifier) {
        val r = size.minDimension * 0.32f
        val colors = if (dancing) Light.WHEEL else listOf(Light.CANARY, Light.CANARY)
        if (!multishape) {
            rotate(phase * 360f) {
                drawCircle(Brush.sweepGradient(colors), r, style = Stroke(2.6f))
            }
            return@Canvas
        }
        var i = 0
        while (i < petals) {
            rotate(360f / petals * i + phase * 360f) {
                drawArc(
                    brush = Brush.sweepGradient(colors),
                    startAngle = 200f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(center.x - r, center.y - r),
                    size = Size(r * 2f, r * 2f),
                    style = Stroke(2.2f, cap = StrokeCap.Round),
                )
            }
            i++
        }
        rotate(-phase * 360f) {
            drawCircle(Brush.sweepGradient(colors), r * 0.45f, style = Stroke(1.8f))
        }
    }
}