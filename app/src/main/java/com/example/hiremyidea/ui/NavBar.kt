//package com.example.hiremyidea.ui
//
//import androidx.compose.foundation.Canvas
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.interaction.MutableInteractionSource
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.runtime.*
//import androidx.compose.runtime.saveable.rememberSaveable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.geometry.Offset
//import androidx.compose.ui.geometry.Size
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.Path
//import androidx.compose.ui.graphics.StrokeCap
//import androidx.compose.ui.graphics.drawscope.Stroke
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//
//@Composable
//fun NavBar(
//    onTabSelected: (Int) -> Unit = {},
//    onAddClick: () -> Unit = {}
//) {
//    var selected by rememberSaveable { mutableStateOf(2) }
//
//    val bgColor = MaterialTheme.colorScheme.surfaceVariant
//    val activeColor = MaterialTheme.colorScheme.onSurface
//    val inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant
//
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .navigationBarsPadding()
//            .padding(16.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.spacedBy(10.dp)
//    ) {
//
//        // Main Tabs Container
//        Surface(
//            modifier = Modifier.weight(1f),
//            shape = RoundedCornerShape(28.dp),
//            color = bgColor,
//            shadowElevation = 6.dp
//        ) {
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 10.dp),
//                horizontalArrangement = Arrangement.SpaceEvenly,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//
//                listOf("Home", "Track", "Insights").forEachIndexed { index, label ->
//                    NavTab(
//                        label = label,
//                        active = selected == index,
//                        activeColor = activeColor,
//                        inactiveColor = inactiveColor,
//                        onClick = {
//                            selected = index
//                            onTabSelected(index)
//                        }
//                    ) { active ->
//                        when (index) {
//                            0 -> HomeIcon(active, activeColor, inactiveColor)
//                            1 -> ClockIcon(active, activeColor, inactiveColor)
//                            2 -> ChartIcon(active, activeColor, inactiveColor)
//                        }
//                    }
//                }
//            }
//        }
//
//        // "+" Button
//        Surface(
//            modifier = Modifier.size(56.dp),
//            shape = CircleShape,
//            color = bgColor,
//            shadowElevation = 6.dp
//        ) {
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .clip(CircleShape)
//                    .clickable(
//                        onClick = onAddClick,
//
//                        interactionSource = remember { MutableInteractionSource() }
//                    ),
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    text = "+",
//                    fontSize = 26.sp,
//                    color = inactiveColor,
//                    fontWeight = FontWeight.Light
//                )
//            }
//        }
//    }
//}
//
//@Composable
//fun NavTab(
//    label: String,
//    active: Boolean,
//    activeColor: Color,
//    inactiveColor: Color,
//    onClick: () -> Unit,
//    iconContent: @Composable (Boolean) -> Unit
//) {
//    val bg = if (active) activeColor.copy(alpha = 0.1f) else Color.Transparent
//
//    Column(
//        modifier = Modifier
//            .clip(RoundedCornerShape(14.dp))
//            .background(bg)
//            .clickable(
//                onClick = onClick,
//
//                interactionSource = remember { MutableInteractionSource() }
//            )
//            .padding(horizontal = 14.dp, vertical = 6.dp),
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        iconContent(active)
//        Text(
//            text = label,
//            fontSize = 11.sp,
//            color = if (active) activeColor else inactiveColor,
//            fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
//        )
//    }
//}
//
//@Composable
//fun HomeIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
//    val c = if (active) activeColor else inactiveColor
//    Canvas(modifier = Modifier.size(22.dp)) {
//        val w = size.width; val h = size.height
//
//        val roof = Path().apply {
//            moveTo(w * 0.5f, h * 0.08f)
//            lineTo(w * 0.95f, h * 0.48f)
//            lineTo(w * 0.05f, h * 0.48f)
//            close()
//        }
//        drawPath(roof, c)
//
//        drawRect(
//            color = c,
//            topLeft = Offset(w * 0.18f, h * 0.44f),
//            size = Size(w * 0.64f, h * 0.50f)
//        )
//    }
//}
//
//@Composable
//fun ClockIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
//    val c = if (active) activeColor else inactiveColor
//    Canvas(modifier = Modifier.size(22.dp)) {
//        val cx = size.width / 2
//        val cy = size.height / 2
//        val r = size.minDimension * 0.44f
//
//        drawCircle(c, r, Offset(cx, cy), style = Stroke(width = 2.dp.toPx()))
//        drawLine(c, Offset(cx, cy), Offset(cx, cy - r * 0.5f), 2.dp.toPx(), cap = StrokeCap.Round)
//        drawLine(c, Offset(cx, cy), Offset(cx + r * 0.3f, cy), 2.dp.toPx(), cap = StrokeCap.Round)
//    }
//}
//
//@Composable
//fun ChartIcon(active: Boolean, activeColor: Color, inactiveColor: Color) {
//    val c = if (active) activeColor else inactiveColor
//    Canvas(modifier = Modifier.size(22.dp)) {
//        val w = size.width
//        val h = size.height
//
//        val barWidth = w * 0.2f
//        val gap = w * 0.08f
//
//        listOf(0.5f, 0.8f, 0.4f).forEachIndexed { i, ratio ->
//            drawRect(
//                color = c,
//                topLeft = Offset(i * (barWidth + gap), h - (h * ratio)),
//                size = Size(barWidth, h * ratio)
//            )
//        }
//    }
//}
//@Preview(showBackground = true)
//@Composable
//fun NavBarPreview() {
//    MaterialTheme {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color(0xFF2196F3)),
//            verticalArrangement = Arrangement.Bottom
//        ) {
//            NavBar(
//                onTabSelected = {},
//                onAddClick = {}
//            )
//        }
//    }
//}