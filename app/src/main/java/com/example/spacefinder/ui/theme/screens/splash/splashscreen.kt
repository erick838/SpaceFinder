package com.example.spacefinder.ui.theme.screens.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.spacefinder.R
import com.example.spacefinder.navigation.ROUTE_LOGIN
import com.example.spacefinder.navigation.ROUTE_SPLASH
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }
    var fadeOut by remember { mutableStateOf(false) }

    // 🎬 Animation + Navigation
    LaunchedEffect(Unit) {
        visible = true
        delay(2800)
        fadeOut = true
        delay(700) // allow fade-out animation before navigating
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(ROUTE_SPLASH) { inclusive = true }
        }
    }

    // 🌈 Animated gradient background
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val animatedColor1 by infiniteTransition.animateColor(
        initialValue = Color(0xFF0F2027),
        targetValue = Color(0xFF2C5364),
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )
    val animatedColor2 by infiniteTransition.animateColor(
        initialValue = Color(0xFF203A43),
        targetValue = Color(0xFF1E3C72),
        animationSpec = infiniteRepeatable(
            animation = tween(5000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // 🌀 Logo pulse + spin
    val pulseAnim = infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    val rotationAnim = infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // ✨ Shimmer for slogan
    val shimmerTransition = rememberInfiniteTransition(label = "")
    val shimmerTranslate by shimmerTransition.animateFloat(
        initialValue = -200f,
        targetValue = 800f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing)
        ),
        label = ""
    )
    val shimmerBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.3f),
            Color.White,
            Color.White.copy(alpha = 0.3f)
        ),
        start = Offset(shimmerTranslate, 0f),
        end = Offset(shimmerTranslate + 200f, 0f)
    )

    // 🎭 Fade-out transition
    AnimatedVisibility(
        visible = !fadeOut,
        exit = fadeOut(animationSpec = tween(700)) + scaleOut(targetScale = 0.9f, animationSpec = tween(700))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(animatedColor1, animatedColor2, Color.Black)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                AnimatedVisibility(
                    visible = visible,
                    enter = scaleIn(initialScale = 0.6f, animationSpec = tween(1000))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.sloganlogo),
                        contentDescription = "App Logo",
                        modifier = Modifier
                            .size(160.dp)
                            .graphicsLayer(
                                scaleX = pulseAnim.value,
                                scaleY = pulseAnim.value,
                                rotationZ = rotationAnim.value
                            )
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(1200))
                ) {
                    Text(
                        text = "SpaceFinder",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                AnimatedVisibility(
                    visible = visible,
                    enter = slideInVertically(
                        initialOffsetY = { it / 2 },
                        animationSpec = tween(1400, easing = EaseOutExpo)
                    ) + fadeIn(animationSpec = tween(1400))
                ) {
                    Column {
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(1600))
                ) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 3.dp,
                        modifier = Modifier.size(42.dp)
                    )
                }
            }
        }
    }
}
