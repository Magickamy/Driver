package com.magickamy.driver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF080B0E)
private val Panel = Color(0xD9141A1F)
private val Muted = Color(0xFF89969D)
private val Route = Color(0xFF55E6D0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 11, 14)
        window.navigationBarColor = android.graphics.Color.rgb(8, 11, 14)
        setContent {
            MaterialTheme {
                Surface(color = Night) { DriverNavigationPreview() }
            }
        }
    }
}

@Composable
private fun DriverNavigationPreview() {
    BoxWithConstraints(Modifier.fillMaxSize().background(Night)) {
        val landscape = maxWidth > maxHeight
        val panelWidth = if (landscape) maxWidth * 0.245f else maxWidth * 0.37f
        MapPreview(Modifier.fillMaxSize())

        Column(
            Modifier.align(Alignment.TopStart).padding(start = 14.dp, top = 18.dp)
                .width(panelWidth.coerceIn(112.dp, 230.dp))
                .background(Panel, RoundedCornerShape(18.dp)).padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("↗", color = Route, fontSize = 31.sp, fontWeight = FontWeight.Light)
                Spacer(Modifier.width(9.dp))
                Column {
                    Text("250 m", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.SemiBold)
                    Text("TURN RIGHT", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp)
                }
            }
            Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0x333C484F)))
            Metric("12 min", "REMAINING")
            Metric("8.4 km", "DISTANCE")
            Metric("14:32", "ARRIVAL")
        }

        VehiclePointer(
            Modifier.align(Alignment.TopStart)
                .offset(x = maxWidth * 0.72f - 13.dp, y = maxHeight * 0.58f - 16.dp)
        )

        Column(Modifier.align(Alignment.BottomEnd).padding(end = 18.dp, bottom = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally) {
            Speedometer("82", Modifier.size(if (landscape) 108.dp else 94.dp))
            Spacer(Modifier.height(6.dp))
            Text("GPS PREVIEW", color = Muted, fontSize = 9.sp, letterSpacing = 1.4.sp)
        }

        Text("DRIVER  /  NAVIGATION CONCEPT",
            Modifier.align(Alignment.TopEnd).padding(18.dp),
            color = Color(0xFF66737A), fontSize = 9.sp, letterSpacing = 1.5.sp)
        Text("DEMO ROUTE  •  LIVE GOOGLE MAP NOT CONNECTED",
            Modifier.align(Alignment.BottomStart).padding(14.dp),
            color = Color(0xFF68767D), fontSize = 8.sp, letterSpacing = 1.sp)
    }
}

@Composable
private fun Metric(value: String, label: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(value, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Medium)
        Text(label, color = Muted, fontSize = 9.sp, letterSpacing = 1.1.sp)
    }
}

@Composable
private fun MapPreview(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width
        val h = size.height
        val roads = listOf(
            listOf(Offset(-w*.1f,h*.18f),Offset(w*.28f,h*.34f),Offset(w*.58f,h*.24f),Offset(w*1.1f,h*.4f)),
            listOf(Offset(w*.04f,h*1.1f),Offset(w*.31f,h*.67f),Offset(w*.43f,h*.25f),Offset(w*.48f,-h*.1f)),
            listOf(Offset(w*.63f,h*1.1f),Offset(w*.59f,h*.66f),Offset(w*.84f,h*.45f),Offset(w*1.1f,h*.3f)),
            listOf(Offset(-w*.1f,h*.72f),Offset(w*.28f,h*.57f),Offset(w*.72f,h*.73f),Offset(w*1.1f,h*.9f))
        )
        roads.forEach { pts ->
            val p = Path().apply { moveTo(pts.first().x,pts.first().y); pts.drop(1).forEach { lineTo(it.x,it.y) } }
            drawPath(p,Color(0xFF303A40),style=Stroke(13.dp.toPx(),cap=StrokeCap.Round))
            drawPath(p,Color(0xFF1B2429),style=Stroke(8.dp.toPx(),cap=StrokeCap.Round))
        }
        val route = Path().apply {
            moveTo(w*.04f,h*.82f)
            cubicTo(w*.24f,h*.76f,w*.27f,h*.58f,w*.43f,h*.56f)
            lineTo(w*.57f,h*.56f)
            cubicTo(w*.69f,h*.56f,w*.71f,h*.38f,w*.91f,h*.19f)
        }
        drawPath(route,Route.copy(alpha=.13f),style=Stroke(30.dp.toPx(),cap=StrokeCap.Round))
        drawPath(route,Route.copy(alpha=.28f),style=Stroke(17.dp.toPx(),cap=StrokeCap.Round))
        drawPath(route,Route,style=Stroke(5.dp.toPx(),cap=StrokeCap.Round))
        drawRect(brush=Brush.radialGradient(
            colors=listOf(Color.Transparent,Color(0x55000000),Color(0xE6000000)),
            center=Offset(w*.51f,h*.49f),radius=maxOf(w,h)*.73f))
    }
}

@Composable
private fun VehiclePointer(modifier: Modifier = Modifier) {
    Box(modifier.size(28.dp).background(Route.copy(alpha=.12f),CircleShape),contentAlignment=Alignment.Center) {
        Canvas(Modifier.size(20.dp)) {
            val p=Path().apply {
                moveTo(size.width/2f,1.dp.toPx())
                lineTo(size.width*.88f,size.height*.88f)
                lineTo(size.width/2f,size.height*.69f)
                lineTo(size.width*.12f,size.height*.88f)
                close()
            }
            drawPath(p,Color.White)
            drawPath(p,Route,style=Stroke(1.5.dp.toPx()))
        }
    }
}

@Composable
private fun Speedometer(speed:String,modifier:Modifier=Modifier) {
    Box(modifier,contentAlignment=Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val sw=5.dp.toPx()
            val arcSize=Size(size.width-sw*2,size.height-sw*2)
            val top=Offset(sw,sw)
            drawArc(Color(0xFF263238),135f,270f,false,top,arcSize,style=Stroke(sw,cap=StrokeCap.Round))
            drawArc(Brush.sweepGradient(listOf(Route.copy(alpha=.3f),Route,Route.copy(alpha=.7f))),
                135f,205f,false,top,arcSize,style=Stroke(sw,cap=StrokeCap.Round))
        }
        Column(horizontalAlignment=Alignment.CenterHorizontally) {
            Text(speed,color=Color.White,fontSize=29.sp,fontWeight=FontWeight.Light)
            Text("km/h",color=Route,fontSize=10.sp,letterSpacing=1.sp)
        }
    }
}
