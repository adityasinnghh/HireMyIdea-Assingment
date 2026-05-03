//package com.example.hiremyidea.ui
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Add
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.geometry.Offset
//import androidx.compose.ui.geometry.Size
//import androidx.compose.ui.graphics.*
//import androidx.compose.ui.graphics.drawscope.DrawScope
//import androidx.compose.ui.graphics.drawscope.Stroke
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.compose.foundation.Canvas
//import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
//import kotlin.math.*
//
//// ─── Color Palette ───────────────────────────────────────────────────────────
//private val BackgroundColor    = Color(0xFFF7F4F9)
//private val CardBackground     = Color(0xFFFFFFFF)
//private val SectionBackground  = Color(0xFFF0EBF5)
//private val PrimaryPurple      = Color(0xFF9B7EC8)
//private val LightPurple        = Color(0xFFCFB8E8)
//private val PinkAccent         = Color(0xFFE8A0B4)
//private val SoftPink           = Color(0xFFF5C5D0)
//private val TealAccent         = Color(0xFF7DC4C0)
//private val LavenderAccent     = Color(0xFFB8A0D8)
//private val TextPrimary        = Color(0xFF2D2040)
//private val TextSecondary      = Color(0xFF8B7FA8)
//private val TextLight          = Color(0xFFB0A0C8)
//private val DividerColor       = Color(0xFFEAE0F5)
//private val TooltipBg          = Color(0xFF6B4E9B)
//
//@Composable
//fun InsightsScreen() {
//    val scrollState = rememberScrollState()
//
//    Scaffold(
//        topBar = { InsightsTopBar() },
//        bottomBar = { InsightsBottomNav() },
//        containerColor = BackgroundColor
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .verticalScroll(scrollState)
//                .padding(horizontal = 16.dp, vertical = 8.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            StabilitySummaryCard()
//            CycleTrendsCard()
//            BodyMetabolicTrendsCard()
//            BodySignalsCard()
//            LifestyleImpactCard()
//            Spacer(modifier = Modifier.height(8.dp))
//        }
//    }
//}
//
//// ─── Top Bar ─────────────────────────────────────────────────────────────────
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun InsightsTopBar() {
//    TopAppBar(
//        title = {
//            Text(
//                text = "Insights",
//                fontSize = 18.sp,
//                fontWeight = FontWeight.SemiBold,
//                color = TextPrimary
//            )
//        },
//        navigationIcon = {
//            Box(
//                modifier = Modifier
//                    .padding(start = 12.dp)
//                    .size(36.dp)
//                    .clip(CircleShape)
//                    .background(LightPurple.copy(alpha = 0.4f)),
//                contentAlignment = Alignment.Center
//            ) {
//                Text("🌸", fontSize = 16.sp)
//            }
//        },
//        colors = TopAppBarDefaults.topAppBarColors(
//            containerColor = BackgroundColor
//        )
//    )
//}
//
//// ─── Bottom Navigation ────────────────────────────────────────────────────────
//@Composable
//fun InsightsBottomNav() {
//    var selected by remember { mutableStateOf(2) }
//    Surface(
//        shadowElevation = 8.dp,
//        color = CardBackground
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 8.dp),
//            horizontalArrangement = Arrangement.SpaceEvenly,
//            verticalAlignment = Alignment.CenterVertically
//        ) {
//            BottomNavItem(icon = "🏠", label = "Home",    selected = selected == 0) { selected = 0 }
//            BottomNavItem(icon = "📊", label = "Track",   selected = selected == 1) { selected = 1 }
//            BottomNavItem(icon = "✨", label = "Insights", selected = selected == 2) { selected = 2 }
//            // "+" FAB-like button
//            Box(
//                modifier = Modifier
//                    .size(44.dp)
//                    .clip(CircleShape)
//                    .background(
//                        Brush.linearGradient(listOf(PrimaryPurple, PinkAccent))
//                    )
//                    .clickable { },
//                contentAlignment = Alignment.Center
//            ) {
//                Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White, modifier = Modifier.size(20.dp))
//            }
//        }
//    }
//}
//
//@Composable
//fun BottomNavItem(icon: String, label: String, selected: Boolean, onClick: () -> Unit) {
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier
//            .clickable(onClick = onClick)
//            .padding(horizontal = 8.dp, vertical = 4.dp)
//    ) {
//        Text(icon, fontSize = 20.sp)
//        Text(
//            label,
//            fontSize = 10.sp,
//            color = if (selected) PrimaryPurple else TextLight,
//            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
//        )
//        if (selected) {
//            Box(
//                modifier = Modifier
//                    .width(16.dp)
//                    .height(2.dp)
//                    .background(PrimaryPurple, RoundedCornerShape(1.dp))
//            )
//        }
//    }
//}
//
//// ─── Stability Summary Card ───────────────────────────────────────────────────
//@Composable
//fun StabilitySummaryCard() {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        colors = CardDefaults.cardColors(containerColor = CardBackground),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            // Header
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                Box(
//                    modifier = Modifier
//                        .background(LightPurple.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
//                        .padding(horizontal = 8.dp, vertical = 2.dp)
//                ) {
//                    Text(
//                        "Stability Summary",
//                        fontSize = 11.sp,
//                        color = PrimaryPurple,
//                        fontWeight = FontWeight.Medium
//                    )
//                }
//            }
//            Spacer(modifier = Modifier.height(6.dp))
//            Text(
//                "Based on your recent logs and symptom patterns.",
//                fontSize = 12.sp,
//                color = TextSecondary,
//                lineHeight = 16.sp
//            )
//            Spacer(modifier = Modifier.height(12.dp))
//            Text("Stability Score", fontSize = 12.sp, color = TextSecondary)
//            Text(
//                "78%",
//                fontSize = 32.sp,
//                fontWeight = FontWeight.Bold,
//                color = TextPrimary
//            )
//            Spacer(modifier = Modifier.height(8.dp))
//            // Area chart
//            Box(modifier = Modifier.fillMaxWidth().height(100.dp)) {
//                StabilityLineChart()
//                // Tooltip
//                Box(
//                    modifier = Modifier
//                        .align(Alignment.TopEnd)
//                        .offset(x = (-16).dp, y = 10.dp)
//                        .background(TooltipBg, RoundedCornerShape(8.dp))
//                        .padding(horizontal = 8.dp, vertical = 4.dp)
//                ) {
//                    Text("Stability\nImproving", fontSize = 9.sp, color = Color.White, textAlign = TextAlign.Center)
//                }
//            }
//            // X-axis labels
//            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
//                listOf("Jan", "Feb", "Mar", "Apr").forEach {
//                    Text(it, fontSize = 10.sp, color = TextLight)
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun StabilityLineChart() {
//    Canvas(modifier = Modifier.fillMaxSize()) {
//        val w = size.width
//        val h = size.height
//        val points = listOf(0.45f, 0.38f, 0.55f, 0.50f, 0.65f, 0.60f, 0.78f, 0.72f, 0.80f)
//        val xs = points.indices.map { it.toFloat() / (points.size - 1) * w }
//        val ys = points.map { (1f - it) * h * 0.85f + h * 0.05f }
//
//        // Area fill
//        val areaPath = Path().apply {
//            moveTo(xs[0], h)
//            xs.forEachIndexed { i, x -> lineTo(x, ys[i]) }
//            lineTo(xs.last(), h)
//            close()
//        }
//        drawPath(
//            areaPath,
//            brush = Brush.verticalGradient(
//                listOf(LightPurple.copy(alpha = 0.5f), LightPurple.copy(alpha = 0.05f))
//            )
//        )
//
//        // Line
//        val linePath = Path().apply {
//            moveTo(xs[0], ys[0])
//            xs.forEachIndexed { i, x -> lineTo(x, ys[i]) }
//        }
//        drawPath(linePath, color = PrimaryPurple, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
//
//        // Dot at current point (Mar)
//        val dotIdx = 6
//        drawCircle(Color.White, radius = 5.dp.toPx(), center = Offset(xs[dotIdx], ys[dotIdx]))
//        drawCircle(PrimaryPurple, radius = 4.dp.toPx(), center = Offset(xs[dotIdx], ys[dotIdx]), style = Stroke(width = 2.dp.toPx()))
//    }
//}
//
//// ─── Cycle Trends Card ────────────────────────────────────────────────────────
//@Composable
//fun CycleTrendsCard() {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        colors = CardDefaults.cardColors(containerColor = SectionBackground),
//        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text("Cycle Trends", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
//            Spacer(modifier = Modifier.height(12.dp))
//
//            val months = listOf("Jan", "Feb", "Mar", "Apr", "May")
//            val cycleData = listOf(
//                listOf(0.6f, 0.3f, 0.1f),
//                listOf(0.5f, 0.35f, 0.15f),
//                listOf(0.55f, 0.3f, 0.15f),
//                listOf(0.5f, 0.4f, 0.1f),
//                listOf(0.6f, 0.25f, 0.15f)
//            )
//            val barColors = listOf(PrimaryPurple, PinkAccent, TealAccent)
//            val dayLabels = listOf("29", "31", "32", "30", "28")
//
//            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
//                months.forEachIndexed { idx, month ->
//                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
//                        Text(dayLabels[idx], fontSize = 10.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
//                        Spacer(modifier = Modifier.height(4.dp))
//                        StackedBar(segments = cycleData[idx], colors = barColors, modifier = Modifier.width(28.dp).height(80.dp))
//                        Spacer(modifier = Modifier.height(4.dp))
//                        Text(month, fontSize = 10.sp, color = TextLight)
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//            // Legend
//            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
//                LegendItem(color = PrimaryPurple, label = "Follicular")
//                LegendItem(color = PinkAccent, label = "Luteal")
//                LegendItem(color = TealAccent, label = "Menstrual")
//            }
//        }
//    }
//}
//
//@Composable
//fun StackedBar(segments: List<Float>, colors: List<Color>, modifier: Modifier = Modifier) {
//    Canvas(modifier = modifier.clip(RoundedCornerShape(4.dp))) {
//        var yOffset = size.height
//        segments.forEachIndexed { i, fraction ->
//            val segH = fraction * size.height
//            yOffset -= segH
//            drawRect(
//                color = colors[i],
//                topLeft = Offset(0f, yOffset),
//                size = Size(size.width, segH)
//            )
//        }
//    }
//}
//
//@Composable
//fun LegendItem(color: Color, label: String) {
//    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//        Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
//        Text(label, fontSize = 10.sp, color = TextSecondary)
//    }
//}
//
//// ─── Body & Metabolic Trends Card ─────────────────────────────────────────────
//@Composable
//fun BodyMetabolicTrendsCard() {
//    var selectedTab by remember { mutableStateOf(0) }
//
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        colors = CardDefaults.cardColors(containerColor = CardBackground),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text("Body & Metabolic Trends", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
//            Spacer(modifier = Modifier.height(12.dp))
//
//            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
//                Column(modifier = Modifier.weight(1f)) {
//                    Text("Your weight", fontSize = 12.sp, color = TextSecondary)
//                    Text("75", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
//                }
//                // Toggle
//                Row(
//                    modifier = Modifier
//                        .background(SectionBackground, RoundedCornerShape(8.dp))
//                        .padding(2.dp)
//                ) {
//                    listOf("Monthly", "Weekly").forEachIndexed { i, label ->
//                        Box(
//                            modifier = Modifier
//                                .clip(RoundedCornerShape(6.dp))
//                                .background(if (selectedTab == i) PrimaryPurple else Color.Transparent)
//                                .clickable { selectedTab = i }
//                                .padding(horizontal = 10.dp, vertical = 4.dp)
//                        ) {
//                            Text(label, fontSize = 11.sp, color = if (selectedTab == i) Color.White else TextSecondary)
//                        }
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//            Canvas(modifier = Modifier.fillMaxWidth().height(90.dp)) {
//                val w = size.width; val h = size.height
//                val pts = listOf(0.55f, 0.50f, 0.65f, 0.45f, 0.70f, 0.55f, 0.60f, 0.48f, 0.58f, 0.62f)
//                val xs = pts.indices.map { it.toFloat() / (pts.size - 1) * w }
//                val ys = pts.map { (1f - it) * h * 0.8f + h * 0.1f }
//
//                val area = Path().apply {
//                    moveTo(xs[0], h)
//                    xs.forEachIndexed { i, x -> lineTo(x, ys[i]) }
//                    lineTo(xs.last(), h); close()
//                }
//                drawPath(area, Brush.verticalGradient(listOf(SoftPink.copy(alpha = 0.6f), SoftPink.copy(alpha = 0.05f))))
//                val line = Path().apply {
//                    moveTo(xs[0], ys[0])
//                    xs.forEachIndexed { i, x -> lineTo(x, ys[i]) }
//                }
//                drawPath(line, color = PinkAccent, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round))
//            }
//
//            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
//                listOf("Jan", "Feb", "Mar", "Apr", "May").forEach {
//                    Text(it, fontSize = 10.sp, color = TextLight)
//                }
//            }
//        }
//    }
//}
//
//// ─── Body Signals Card ────────────────────────────────────────────────────────
//@Composable
//fun BodySignalsCard() {
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        colors = CardDefaults.cardColors(containerColor = SectionBackground),
//        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Text("Body Signals", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary)
//            Spacer(modifier = Modifier.height(4.dp))
//            Text("Symptom Trends", fontSize = 12.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
//            Text("Compared to last cycle", fontSize = 11.sp, color = TextLight)
//            Spacer(modifier = Modifier.height(12.dp))
//
//            // Donut chart with labels
//            Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
//                DonutChart(
//                    modifier = Modifier.size(140.dp).align(Alignment.Center)
//                )
//                // Labels around the donut
//                Text("90%\nMood", fontSize = 11.sp, color = TextPrimary, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold,
//                    modifier = Modifier.align(Alignment.CenterStart).offset(x = 0.dp))
//                Text("35%\nBloating", fontSize = 11.sp, color = TextPrimary, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold,
//                    modifier = Modifier.align(Alignment.TopEnd).offset(x = (-8).dp, y = 20.dp))
//                Text("21%\nFatigue", fontSize = 11.sp, color = TextPrimary, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold,
//                    modifier = Modifier.align(Alignment.BottomEnd).offset(x = (-8).dp, y = (-8).dp))
//                Text("17%\nSore", fontSize = 11.sp, color = TextPrimary, textAlign = TextAlign.Center, fontWeight = FontWeight.SemiBold,
//                    modifier = Modifier.align(Alignment.BottomStart).offset(x = 4.dp, y = (-8).dp))
//            }
//        }
//    }
//}
//
//@Composable
//fun DonutChart(modifier: Modifier = Modifier) {
//    val segments = listOf(
//        Pair(90f, PrimaryPurple),
//        Pair(35f, PinkAccent),
//        Pair(21f, TealAccent),
//        Pair(17f, LavenderAccent)
//    )
//    val total = segments.sumOf { it.first.toDouble() }.toFloat()
//
//    Canvas(modifier = modifier) {
//        var startAngle = -90f
//        val stroke = size.minDimension * 0.22f
//        val inset = stroke / 2f
//        val arcSize = Size(size.width - stroke, size.height - stroke)
//
//        segments.forEach { (value, color) ->
//            val sweep = (value / total) * 360f
//            drawArc(
//                color = color,
//                startAngle = startAngle,
//                sweepAngle = sweep - 2f,
//                useCenter = false,
//                topLeft = Offset(inset / 2f, inset / 2f),
//                size = arcSize,
//                style = Stroke(width = stroke, cap = StrokeCap.Round)
//            )
//            startAngle += sweep
//        }
//    }
//}
//
//// ─── Lifestyle Impact Card ────────────────────────────────────────────────────
//@Composable
//fun LifestyleImpactCard() {
//    var selectedPeriod by remember { mutableStateOf(0) }
//
//    Card(
//        modifier = Modifier.fillMaxWidth(),
//        shape = RoundedCornerShape(16.dp),
//        colors = CardDefaults.cardColors(containerColor = CardBackground),
//        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
//    ) {
//        Column(modifier = Modifier.padding(16.dp)) {
//            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
//                Text("Lifestyle Impact", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextPrimary, modifier = Modifier.weight(1f))
//                // Period picker
//                Row(
//                    modifier = Modifier
//                        .background(SectionBackground, RoundedCornerShape(8.dp))
//                        .padding(2.dp)
//                ) {
//                    listOf("4 months", "8 months").forEachIndexed { i, label ->
//                        Box(
//                            modifier = Modifier
//                                .clip(RoundedCornerShape(6.dp))
//                                .background(if (selectedPeriod == i) PrimaryPurple else Color.Transparent)
//                                .clickable { selectedPeriod = i }
//                                .padding(horizontal = 8.dp, vertical = 3.dp)
//                        ) {
//                            Text(label, fontSize = 10.sp, color = if (selectedPeriod == i) Color.White else TextSecondary)
//                        }
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(4.dp))
//            Text("Correlation Strength", fontSize = 11.sp, color = TextSecondary)
//            Spacer(modifier = Modifier.height(12.dp))
//
//            val categories = listOf("Sleep", "Alcohol", "Coffee", "Exercise")
//            val heatmapColors = listOf(
//                listOf(PrimaryPurple, LightPurple, LavenderAccent, PinkAccent, SoftPink, LightPurple.copy(0.4f)),
//                listOf(PinkAccent.copy(0.4f), SoftPink, PrimaryPurple.copy(0.3f), LightPurple, PinkAccent, TealAccent.copy(0.4f)),
//                listOf(TealAccent.copy(0.5f), LightPurple.copy(0.3f), SoftPink, PrimaryPurple.copy(0.4f), LavenderAccent, PinkAccent.copy(0.3f)),
//                listOf(LavenderAccent, PinkAccent.copy(0.5f), TealAccent.copy(0.3f), SoftPink, PrimaryPurple.copy(0.5f), LightPurple)
//            )
//
//            categories.forEachIndexed { rowIdx, category ->
//                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
//                    Text(category, fontSize = 11.sp, color = TextSecondary, modifier = Modifier.width(60.dp))
//                    Spacer(modifier = Modifier.width(8.dp))
//                    Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
//                        heatmapColors[rowIdx].forEach { color ->
//                            Box(
//                                modifier = Modifier
//                                    .weight(1f)
//                                    .height(22.dp)
//                                    .background(color, RoundedCornerShape(4.dp))
//                            )
//                        }
//                    }
//                }
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//            // Gradient legend
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                Text("Low", fontSize = 9.sp, color = TextLight)
//                Spacer(modifier = Modifier.width(4.dp))
//                Box(
//                    modifier = Modifier
//                        .weight(1f)
//                        .height(6.dp)
//                        .clip(RoundedCornerShape(3.dp))
//                        .background(
//                            Brush.horizontalGradient(listOf(SoftPink, LightPurple, PrimaryPurple))
//                        )
//                )
//                Spacer(modifier = Modifier.width(4.dp))
//                Text("High", fontSize = 9.sp, color = TextLight)
//            }
//        }
//    }
//}
//
//// ─── Preview ──────────────────────────────────────────────────────────────────
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun InsightsScreenPreview() {
//    MaterialTheme {
//        InsightsScreen()
//    }
//}