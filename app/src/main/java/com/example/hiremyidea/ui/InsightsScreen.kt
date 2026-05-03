package com.example.hiremyidea.ui

import com.example.hiremyidea.ui.theme.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex

// ─── Screen ───────────────────────────────────────────────────────────────────

@Composable
fun InsightsScreen() {
    Box(modifier = Modifier.fillMaxSize().background(BgPage)) {
        // Scrollable content — no bottom padding, flows behind nav
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(BgTopPink, BgPage)))
            ) {
                InsightsTopBar()
            }

            Column(
                modifier            = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Spacer(Modifier.height(4.dp))

                Text(
                    text       = "Stability Summary",
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextH,
                    modifier   = Modifier.padding(vertical = 10.dp)
                )
                StabilitySummaryCard()

                Spacer(Modifier.height(18.dp))

                Text(
                    text       = "Cycle Trends",
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextH,
                    modifier   = Modifier.padding(vertical = 10.dp)
                )
                CycleTrendsCard()

                Spacer(Modifier.height(18.dp))

                Text(
                    text       = "Body & Metabolic Trends",
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextH,
                    modifier   = Modifier.padding(vertical = 10.dp)
                )
                BodyMetabolicCard()

                Spacer(Modifier.height(18.dp))

                Text(
                    text       = "Body Signals",
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextH,
                    modifier   = Modifier.padding(vertical = 10.dp)
                )
                BodySignalsCard()

                Spacer(Modifier.height(18.dp))

                Text(
                    text       = "Lifestyle Impact",
                    fontSize   = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextH,
                    modifier   = Modifier.padding(vertical = 10.dp)
                )
                LifestyleImpactCard()

                // Extra bottom space so last card isn't hidden behind nav
                Spacer(Modifier.height(140.dp))
            }
        }

        // Floating nav pinned to bottom, drawn on top of content
        InsightsBottomNav(
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
// ─── Top Bar ──────────────────────────────────────────────────────────────────

@Composable
fun InsightsTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        DotGridLogo(modifier = Modifier.align(Alignment.CenterStart))
        Text(
            text       = "Insights",
            fontSize   = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color      = TextH,
            modifier   = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun DotGridLogo(modifier: Modifier = Modifier) {
    val dotSize = 9.dp
    val gap     = 4.dp
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(gap)) {
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            Box(Modifier.size(dotSize).background(Purple, CircleShape))
            Box(Modifier.size(dotSize).background(Purple.copy(alpha = 0.40f), CircleShape))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(gap)) {
            Box(Modifier.size(dotSize).background(Purple.copy(alpha = 0.40f), CircleShape))
            Box(Modifier.size(dotSize).background(Purple, CircleShape))
        }
    }
}

// ─── Stability Summary Card ───────────────────────────────────────────────────

@Composable
fun StabilitySummaryCard() {

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = BgCard),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(Modifier.padding(16.dp)) {

            Text(
                "Based on your recent logs and symptom patterns.",
                fontSize = 13.sp,
                color = TextBody
            )

            Spacer(Modifier.height(14.dp))

            Text("Stability Score", fontSize = 13.sp, color = TextBody)

            Text(
                "78%",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = TextH
            )

            Spacer(Modifier.height(8.dp))

            Row(Modifier.fillMaxWidth()) {

                // Y Axis
                Column(
                    modifier = Modifier.height(180.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("32d", fontSize = 10.sp, color = TextMuted)
                    Text("28d", fontSize = 10.sp, color = TextMuted)
                    Text("24d", fontSize = 10.sp, color = TextMuted)
                }

                Spacer(Modifier.width(6.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(180.dp)
                ) {

                    // Tooltip
                    StabilityTooltip(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(start = 140.dp)
                            .zIndex(2f)
                    )

                    StabilityAreaChart(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 52.dp)
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 34.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Jan", "Feb", "Mar", "Apr").forEach {
                    Text(
                        it,
                        fontSize = 11.sp,
                        color = if (it == "Mar") TextH else TextMuted,
                        fontWeight = if (it == "Mar") FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }
        }
    }
}
@Composable
fun StabilityTooltip(modifier: Modifier = Modifier) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Box(
            modifier = Modifier
                .background(Color.Black, RoundedCornerShape(10.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                "Stability\nImproving",
                color = Color.White,
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
        }

        Canvas(Modifier.size(10.dp)) {
            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width / 2, size.height)
                close()
            }
            drawPath(path, Color.Black)
        }
    }
}
@Composable
fun StabilityAreaChart(modifier: Modifier = Modifier) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        // 3 upward smooth layers
        val topPts = listOf(
            Offset(0f,        h * 0.90f),
            Offset(w * 0.33f, h * 0.70f),
            Offset(w * 0.62f, h * 0.45f),
            Offset(w,         h * 0.20f)
        )

        val upperPts = listOf(
            Offset(0f,        h * 0.95f),
            Offset(w * 0.33f, h * 0.80f),
            Offset(w * 0.62f, h * 0.60f),
            Offset(w,         h * 0.35f)
        )

        val midPts = listOf(
            Offset(0f,        h),
            Offset(w * 0.33f, h * 0.92f),
            Offset(w * 0.62f, h * 0.75f),
            Offset(w,         h * 0.55f)
        )

        // 🔥 Smooth monotonic curve (NO dips)
        fun straightPath(points: List<Offset>): Path {
            val path = Path()
            path.moveTo(points.first().x, points.first().y)

            for (i in 1 until points.size) {
                path.lineTo(points[i].x, points[i].y)
            }

            return path
        }

        // Gradients
        val topBrush = Brush.verticalGradient(
            listOf(Color(0xFFDAD0F0).copy(0.5f), Color.Transparent)
        )

        val lightBrush = Brush.verticalGradient(
            listOf(Color(0xFFCEC0E8).copy(0.5f), Color.Transparent)
        )

        val darkBrush = Brush.verticalGradient(
            listOf(Color(0xFF9B8EC8).copy(0.8f), Color.Transparent)
        )

        fun drawFill(path: Path, brush: Brush) {
            val fill = Path().apply {
                addPath(path)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }
            drawPath(fill, brush = brush)
        }

        val topPath = straightPath(topPts)
        val upperPath = straightPath(upperPts)
        val midPath = straightPath(midPts)

        drawFill(topPath, topBrush)
        drawFill(upperPath, lightBrush)
        drawFill(midPath, darkBrush)

        // 📍 Mar indicator
        val marX = w * 0.62f
        val dotY = topPts[3].y

        // dashed line
        val dash = 6.dp.toPx()
        val gap = 4.dp.toPx()

        var y = dotY + 10.dp.toPx()
        while (y < h) {
            drawLine(
                color = Color(0xFF9B8EC8).copy(0.5f),
                start = Offset(marX, y),
                end = Offset(marX, y + dash),
                strokeWidth = 1.5.dp.toPx()
            )
            y += dash + gap
        }

        // dot
        drawCircle(Color.White, 8.dp.toPx(), Offset(marX, dotY))
        drawCircle(Color(0xFF6E9C8B), 6.dp.toPx(), Offset(marX, dotY))
    }
}

 //cycle trends

// ─── Data Model ───────────────────────────────────────────────────────────────

data class CapsulePosition(
    val green: Float,  // 0f = top of bar
    val red: Float     // 0f = top of bar
)

// ─── Height Logic ─────────────────────────────────────────────────────────────

fun getBarHeight(day: Int): Dp {
    return when (day) {
        32   -> 200.dp
        30   -> 185.dp
        else -> 165.dp
    }
}

// ─── Cycle Trends Card ────────────────────────────────────────────────────────

@Composable
fun CycleTrendsCard() {
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun")
    val days   = listOf(28, 30, 28, 32, 28, 28)


    val capsulePositions = listOf(
        CapsulePosition(green = 0.10f, red = 0.68f), // Jan  — green on line 2, red on line 3
        CapsulePosition(green = 0.25f, red = 0.60f), // Feb  — green on line 1, red on line 2
        CapsulePosition(green = 0.20f, red = 0.60f), // Mar
        CapsulePosition(green = 0.15f, red = 0.60f), // Apr
        CapsulePosition(green = 0.22f, red = 0.60f), // May
        CapsulePosition(green = 0.28f, red = 0.68f), // Jun  — green on line 2, red on line 3
    )

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = BgCard),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp)
        ) {

            Canvas(
                modifier = Modifier
                    .matchParentSize()
                    .padding(horizontal = 20.dp)
            ) {
                val linePositions = listOf(0.22f, 0.56f, 0.90f) // matches image exactly

                linePositions.forEach { yFraction ->
                    val y       = size.height * yFraction
                    val dashLen = 8.dp.toPx()
                    val dashGap = 6.dp.toPx()
                    var dx      = 0f
                    while (dx < size.width) {
                        drawLine(
                            color       = Color(0xFFE0DCF0),
                            start       = Offset(dx, y),
                            end         = Offset(minOf(dx + dashLen, size.width), y),
                            strokeWidth = 1.dp.toPx()
                        )
                        dx += dashLen + dashGap
                    }
                }
            }

            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChevronButton("‹", Modifier.padding(start = 8.dp))

                Row(
                    modifier              = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment     = Alignment.Bottom
                ) {
                    months.forEachIndexed { i, month ->
                        CycleBarColumn(
                            month       = month,
                            day         = days[i],
                            height      = getBarHeight(days[i]),
                            highlighted = (i == 1),
                            position    = capsulePositions[i]
                        )
                    }
                }

                ChevronButton("›", Modifier.padding(end = 8.dp))
            }
        }
    }
}

// ─── Chevron Button ───────────────────────────────────────────────────────────

@Composable
fun ChevronButton(label: String, modifier: Modifier = Modifier) {
    Box(
        modifier         = modifier
            .size(30.dp)
            .border(1.dp, Color(0xFFD8D2E8), CircleShape)
            .clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text     = label,
            fontSize = 16.sp,
            color    = Color(0xFF9C94B8)
        )
    }
}

// ─── Bar Column ───────────────────────────────────────────────────────────────

@Composable
fun CycleBarColumn(
    month: String,
    day: Int,
    height: Dp,
    highlighted: Boolean,
    position: CapsulePosition
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text       = "$day",
            fontSize   = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color      = TextH
        )

        BoxWithConstraints(
            modifier = Modifier
                .width(28.dp)
                .height(height)
                .background(Color(0xFFBDB0E0), RoundedCornerShape(50))  // purple pill bg
        ) {
            val totalPx = with(LocalDensity.current) { maxHeight.toPx() }

            // Green capsule with gear icon
            GreenCapsule(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .absoluteOffset(y = with(LocalDensity.current) {
                        (totalPx * position.green).toDp()
                    })
            )

            // Pink/salmon capsule with drop icon
            PinkCapsule(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .absoluteOffset(y = with(LocalDensity.current) {
                        (totalPx * position.red).toDp()
                    })
            )
        }

        Text(
            text       = month,
            fontSize   = 11.sp,
            color      = if (highlighted) TextH else TextMuted,
            fontWeight = if (highlighted) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

// ─── Green Capsule (Gear) ─────────────────────────────────────────────────────

@Composable
fun GreenCapsule(modifier: Modifier = Modifier) {
    Box(
        modifier         = modifier
            .width(28.dp)
            .height(52.dp)
            .background(Color(0xFF5A8F80), RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(16.dp)) {
            val cx     = size.width / 2f
            val cy     = size.height / 2f
            val outer  = size.minDimension * 0.40f
            val inner  = size.minDimension * 0.22f
            val tooth  = size.minDimension * 0.14f
            val teeth  = 8
            val path   = Path()

            for (t in 0 until teeth) {
                val a1 = (360f / teeth * t - 10f)       * (Math.PI / 180f).toFloat()
                val a2 = (360f / teeth * t + 10f)       * (Math.PI / 180f).toFloat()
                val a3 = (360f / teeth * (t + 0.5f) - 10f) * (Math.PI / 180f).toFloat()
                val a4 = (360f / teeth * (t + 0.5f) + 10f) * (Math.PI / 180f).toFloat()

                path.moveTo(cx + outer * kotlin.math.cos(a1).toFloat(), cy + outer * kotlin.math.sin(a1).toFloat())
                path.lineTo(cx + (outer + tooth) * kotlin.math.cos(a2).toFloat(), cy + (outer + tooth) * kotlin.math.sin(a2).toFloat())
                path.lineTo(cx + (outer + tooth) * kotlin.math.cos(a3).toFloat(), cy + (outer + tooth) * kotlin.math.sin(a3).toFloat())
                path.lineTo(cx + outer * kotlin.math.cos(a4).toFloat(), cy + outer * kotlin.math.sin(a4).toFloat())
                path.close()
            }
            drawPath(path, Color.White.copy(alpha = 0.90f))
            drawCircle(Color.White.copy(alpha = 0.90f), outer, Offset(cx, cy), style = Stroke(1.8.dp.toPx()))
            drawCircle(Color(0xFF5A8F80), inner, Offset(cx, cy))
        }
    }
}

// ─── Pink Capsule (Drop) ──────────────────────────────────────────────────────

@Composable
fun PinkCapsule(modifier: Modifier = Modifier) {
    Box(
        modifier         = modifier
            .width(28.dp)
            .height(52.dp)
            .background(Color(0xFFE89090), RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(14.dp)) {
            val cx = size.width / 2f
            val drop = Path().apply {
                moveTo(cx, 0f)
                cubicTo(
                    size.width * 0.95f, size.height * 0.45f,
                    size.width,         size.height * 0.72f,
                    cx,                 size.height * 0.98f
                )
                cubicTo(
                    0f,                 size.height * 0.72f,
                    size.width * 0.05f, size.height * 0.45f,
                    cx,                 0f
                )
                close()
            }
            drawPath(drop, Color.White.copy(alpha = 0.90f))
        }
    }
}
// ─── Body & Metabolic Trends Card ─────────────────────────────────────────────

@Composable
fun BodyMetabolicCard() {
    var selectedTab by remember { mutableStateOf(0) }

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = BgCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp)) {

            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Your weight", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextH)
                    Text(text = "in kg",        fontSize = 12.sp, color = TextMuted)
                }
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF0EEF5), RoundedCornerShape(10.dp))
                        .padding(3.dp)
                ) {
                    listOf("Monthly", "Weekly").forEachIndexed { i, label ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (selectedTab == i) TextH else Color.Transparent)
                                .clickable { selectedTab = i }
                                .padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text       = label,
                                fontSize   = 12.sp,
                                color      = if (selectedTab == i) TextWhite else TextMuted,
                                fontWeight = if (selectedTab == i) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier            = Modifier.align(Alignment.CenterStart).height(160.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("75", fontSize = 10.sp, color = TextMuted)
                    Text("50", fontSize = 10.sp, color = TextMuted)
                    Text("25", fontSize = 10.sp, color = TextMuted)
                }
                WeightLineChart(
                    modifier = Modifier.fillMaxWidth().height(160.dp).padding(start = 26.dp)
                )
            }

            Spacer(Modifier.height(2.dp))

            Row(
                modifier              = Modifier.fillMaxWidth().padding(start = 26.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("Jan", "Feb", "Mar", "Apr", "May").forEach {
                    Text(it, fontSize = 10.sp, color = TextMuted)
                }
            }
        }
    }
}

@Composable
fun WeightLineChart(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width; val h = size.height

        data class Pt(val x: Float, val y: Float)
        val raw = listOf(
            Pt(0.00f, 28f), Pt(0.12f, 30f), Pt(0.22f, 27f), Pt(0.35f, 33f),
            Pt(0.45f, 31f), Pt(0.55f, 29f), Pt(0.65f, 68f), Pt(0.72f, 72f),
            Pt(0.78f, 68f), Pt(0.85f, 52f), Pt(0.92f, 50f), Pt(1.00f, 46f)
        )
        val yMin = 20f; val yMax = 78f
        fun norm(v: Float) = 1f - (v - yMin) / (yMax - yMin)
        val pts = raw.map { Offset(it.x * w, norm(it.y) * h) }

        listOf(norm(75f), norm(50f), norm(25f)).forEach { yf ->
            val yPx = yf * h; val dLen = 6.dp.toPx(); val dGap = 4.dp.toPx(); var dx = 0f
            while (dx < w) {
                drawLine(GridLine, Offset(dx, yPx), Offset(minOf(dx + dLen, w), yPx), 1.dp.toPx())
                dx += dLen + dGap
            }
        }

        fun smoothPath(points: List<Offset>): Path {
            val path = Path(); path.moveTo(points[0].x, points[0].y)
            for (i in 0 until points.size - 1) {
                val p0 = if (i > 0) points[i - 1] else points[i]
                val p1 = points[i]; val p2 = points[i + 1]
                val p3 = if (i < points.size - 2) points[i + 2] else points[i + 1]
                val cp1x = p1.x + (p2.x - p0.x) / 6f; val cp1y = p1.y + (p2.y - p0.y) / 6f
                val cp2x = p2.x - (p3.x - p1.x) / 6f; val cp2y = p2.y - (p3.y - p1.y) / 6f
                path.cubicTo(cp1x, cp1y, cp2x, cp2y, p2.x, p2.y)
            }
            return path
        }

        val linePath = smoothPath(pts)
        val areaPath = Path()
        areaPath.addPath(linePath)
        areaPath.lineTo(pts.last().x, h); areaPath.lineTo(pts.first().x, h); areaPath.close()
        drawPath(areaPath, Brush.verticalGradient(listOf(PinkArea.copy(alpha = 0.55f), PinkArea.copy(alpha = 0.05f))))
        drawPath(linePath, color = PinkLine, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))

        listOf(0, 3, 7, 11).forEach { i ->
            val pt = pts[i]
            drawCircle(Color.White, radius = 4.5.dp.toPx(), center = pt)
            drawCircle(PinkLine, radius = 3.dp.toPx(), center = pt, style = Stroke(1.5.dp.toPx()))
        }
    }
}

@Composable
fun BodySignalsCard() {

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = BgCard),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Symptom Trends",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextH
            )

            Text(
                text = "Compared to last cycle",
                fontSize = 13.sp,
                color = TextMuted
            )

            Spacer(Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {

                SymptomDonutChart(Modifier.fillMaxSize())
                DonutLabels()
            }

            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun DonutLabels() {

    Box(Modifier.fillMaxSize()) {

        DonutBubble(
            pct = "30%",
            label = "Mood",
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(20.dp, 20.dp)
        )

        DonutBubble(
            pct = "31%",
            label = "Bloating",
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset((-20).dp, 20.dp)
        )

        DonutBubble(
            pct = "17%",
            label = "Acne",
            modifier = Modifier
                .align(Alignment.BottomStart)
                .offset(20.dp, (-10).dp)
        )

        DonutBubble(
            pct = "21%",
            label = "Fatigue",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset((-20).dp, (-10).dp)
        )
    }
}

@Composable
fun DonutBubble(
    pct: String,
    label: String,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .shadow(8.dp, RoundedCornerShape(50))
            .background(Color.White, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = pct,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = TextH
        )

        Text(
            text = label,
            fontSize = 11.sp,
            color = TextBody
        )
    }
}

@Composable
fun SymptomDonutChart(modifier: Modifier = Modifier) {

    data class Seg(val sweep: Float, val brush: Brush)

    val gap = 4f

    val segs = listOf(
        Seg(30f * 4f - gap, Brush.linearGradient(listOf(Color(0xFFE9B4B4), Color(0xFFD9A3A3)))), // Mood (top-left)
        Seg(31f * 4f - gap, Brush.linearGradient(listOf(Color(0xFFC8C2E5), Color(0xFFAFA8D6)))), // Bloating (top-right)
        Seg(21f * 4f - gap, Brush.linearGradient(listOf(Color(0xFFE9A2A2), Color(0xFFD98C8C)))), // Fatigue (bottom-right)
        Seg(17f * 4f - gap, Brush.linearGradient(listOf(Color(0xFFA9C6BE), Color(0xFF7FA59A))))  // Acne (bottom-left)
    )

    Canvas(modifier = modifier) {

        val strokeWidth = size.minDimension * 0.22f
        val inset = strokeWidth / 2f
        val arcSize = Size(size.width - inset * 2, size.height - inset * 2)
        val topLeft = Offset(inset, inset)

        var startAngle = 150f

        segs.forEach { seg ->

            drawArc(
                brush = seg.brush,
                startAngle = startAngle,
                sweepAngle = seg.sweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
            )

            startAngle += seg.sweep
        }
    }
}

// ─── Lifestyle Impact Card ────────────────────────────────────────────────────

@Composable
fun LifestyleImpactCard() {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        colors    = CardDefaults.cardColors(containerColor = BgCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text       = "Correlation Strength",
                    fontSize   = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color      = TextH,
                    modifier   = Modifier.weight(1f)
                )
                Row(
                    modifier              = Modifier
                        .border(1.dp, Color(0xFFE0D8EE), RoundedCornerShape(8.dp))
                        .padding(horizontal = 16.dp, vertical = 5.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("4 months", fontSize = 12.sp, color = TextMuted)
                    Text("∨",        fontSize = 12.sp, color = TextMuted)
                }
            }

            Spacer(Modifier.height(16.dp))

            val rows = listOf(
                Pair("Sleep",    listOf(HeatPurple1, HeatPurple2, HeatPurple3, HeatPurple4, HeatPurple5, HeatEmpty, HeatEmpty, HeatEmpty, HeatEmpty)),
                Pair("Hydrate",  listOf(HeatRed1,    HeatRed2,    HeatRed3,    HeatRed4,    HeatRed5,    HeatEmpty, HeatEmpty, HeatEmpty, HeatEmpty)),
                Pair("Caffeine", listOf(HeatTeal1,   HeatTeal2,   HeatTeal3,   HeatTeal4,   HeatTeal5,   HeatEmpty, HeatEmpty, HeatEmpty, HeatEmpty)),
                Pair("Exercise", listOf(HeatPink1,   HeatPink2,   HeatPink3,   HeatPink4,   HeatPink5,   HeatEmpty, HeatEmpty, HeatEmpty, HeatEmpty))
            )

            rows.forEach { (label, cells) ->
                Row(
                    modifier          = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = label, fontSize = 12.sp, color = TextBody, modifier = Modifier.width(56.dp))
                    Row(
                        modifier              = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        cells.forEach { cellColor ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(cellColor)

                            )
                        }
                    }
                }
            }
        }
    }
}


// ─── Bottom Navigation Bar ────────────────────────────────────────────────────

@Composable
fun InsightsBottomNav(
    modifier: Modifier = Modifier,          // ← add this
    onTabSelected: (Int) -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    var selected by rememberSaveable { mutableStateOf(2) }

    val bgColor       = MaterialTheme.colorScheme.surfaceVariant
    val activeColor   = MaterialTheme.colorScheme.onSurface
    val inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant

    Row(
        modifier = modifier                 // ← use it here
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .background(Color.Transparent),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Surface(
            modifier        = Modifier.weight(1f),
            shape           = RoundedCornerShape(28.dp),
            color           = bgColor,
            shadowElevation = 6.dp
        ) {
            Row(
                modifier              = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                listOf("Home", "Track", "Insights").forEachIndexed { index, label ->
                    NavTab(
                        label         = label,
                        active        = selected == index,
                        activeColor   = activeColor,
                        inactiveColor = inactiveColor,
                        onClick       = { selected = index; onTabSelected(index) }
                    ) { active ->
                        when (index) {
                            0 -> HomeIcon(active, activeColor, inactiveColor)
                            1 -> ClockIcon(active, activeColor, inactiveColor)
                            2 -> ChartIcon(active, activeColor, inactiveColor)
                        }
                    }
                }
            }
        }

        Surface(
            modifier        = Modifier.size(56.dp),
            shape           = CircleShape,
            color           = bgColor,
            shadowElevation = 6.dp
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .clickable(
                        onClick           = onAddClick,
                        interactionSource = remember { MutableInteractionSource() },
                        indication        = null
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "+", fontSize = 26.sp, color = inactiveColor, fontWeight = FontWeight.Light)
            }
        }
    }
}

@Composable
fun NavTab(
    label: String,
    active: Boolean,
    activeColor: Color,
    inactiveColor: Color,
    onClick: () -> Unit,
    iconContent: @Composable (Boolean) -> Unit
) {
    val bg = if (active) activeColor.copy(alpha = 0.1f) else Color.Transparent

    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .clickable(
                onClick           = onClick,
                interactionSource = remember { MutableInteractionSource() },
                indication        = null
            )
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        iconContent(active)
        Text(
            text       = label,
            fontSize   = 11.sp,
            color      = if (active) activeColor else inactiveColor,
            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun HomeIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
    val c = if (active) activeColor else inactiveColor
    Canvas(modifier = Modifier.size(22.dp)) {
        val w = size.width; val h = size.height
        val roof = Path().apply {
            moveTo(w * 0.5f, h * 0.08f)
            lineTo(w * 0.95f, h * 0.48f)
            lineTo(w * 0.05f, h * 0.48f)
            close()
        }
        drawPath(roof, c)
        drawRect(color = c, topLeft = Offset(w * 0.18f, h * 0.44f), size = Size(w * 0.64f, h * 0.50f))
    }
}

@Composable
fun ClockIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
    val c = if (active) activeColor else inactiveColor
    Canvas(modifier = Modifier.size(22.dp)) {
        val cx = size.width / 2; val cy = size.height / 2
        val r  = size.minDimension * 0.44f
        drawCircle(c, r, Offset(cx, cy), style = Stroke(width = 2.dp.toPx()))
        drawLine(c, Offset(cx, cy), Offset(cx, cy - r * 0.5f), 2.dp.toPx(), cap = StrokeCap.Round)
        drawLine(c, Offset(cx, cy), Offset(cx + r * 0.3f, cy), 2.dp.toPx(), cap = StrokeCap.Round)
    }
}

@Composable
fun ChartIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
    val c = if (active) activeColor else inactiveColor
    Canvas(modifier = Modifier.size(22.dp)) {
        val w = size.width; val h = size.height
        val barWidth = w * 0.2f; val gap = w * 0.08f
        listOf(0.5f, 0.8f, 0.4f).forEachIndexed { i, ratio ->
            drawRect(
                color    = c,
                topLeft  = Offset(i * (barWidth + gap), h - (h * ratio)),
                size     = Size(barWidth, h * ratio)
            )
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────

@Preview(showBackground = true, showSystemUi = true, device = "spec:width=390dp,height=844dp,dpi=430")
@Composable
fun InsightsScreenPreview() {
    MaterialTheme { InsightsScreen() }
}