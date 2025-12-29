package com.example.regalo

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.regalo.ui.theme.*

class MainActivity : ComponentActivity() {
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        try {
            val resId = resources.getIdentifier("navidad", "raw", packageName)
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(this, resId)
                mediaPlayer?.isLooping = true
                mediaPlayer?.start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        enableEdgeToEdge()
        setContent {
            RegaloTheme {
                MainAppContent()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}

@Composable
fun MainAppContent() {
    var isLoggedIn by remember { mutableStateOf(false) }

    if (!isLoggedIn) {
        LoginScreen(onLoginSuccess = { isLoggedIn = true })
    } else {
        ChristmasBook()
    }
}

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(ChristmasDarkGreen, ChristmasGreen)))
    ) {
        Snowflakes()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = ChristmasGold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                "Acceso al Regalo",
                fontSize = 28.sp,
                color = ChristmasGold,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(32.dp))
            
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Usuario", color = ChristmasWhite) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ChristmasGold,
                    unfocusedBorderColor = ChristmasWhite,
                    focusedLabelColor = ChristmasGold,
                    unfocusedLabelColor = ChristmasWhite,
                    focusedTextColor = ChristmasWhite,
                    unfocusedTextColor = ChristmasWhite
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña", color = ChristmasWhite) },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ChristmasGold,
                    unfocusedBorderColor = ChristmasWhite,
                    focusedLabelColor = ChristmasGold,
                    unfocusedLabelColor = ChristmasWhite,
                    focusedTextColor = ChristmasWhite,
                    unfocusedTextColor = ChristmasWhite
                )
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = { onLoginSuccess() },
                colors = ButtonDefaults.buttonColors(containerColor = ChristmasRed),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Entrar", fontSize = 18.sp, color = ChristmasWhite)
            }
        }
    }
}

@Composable
fun ChristmasBook() {
    var currentPage by remember { mutableIntStateOf(0) }
    val totalPages = 4

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(ChristmasRed, ChristmasDarkGreen)))
    ) {
        Snowflakes()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(vertical = 20.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(ChristmasWhite.copy(alpha = 0.95f))
                    .padding(24.dp)
            ) {
                AnimatedContent(
                    targetState = currentPage,
                    transitionSpec = {
                        if (targetState > initialState) {
                            (slideInHorizontally { it } + fadeIn()).togetherWith(slideOutHorizontally { -it } + fadeOut())
                        } else {
                            (slideInHorizontally { -it } + fadeIn()).togetherWith(slideOutHorizontally { it } + fadeOut())
                        }.using(SizeTransform(clip = false))
                    }, label = "PageTransition"
                ) { targetPage ->
                    PageContent(targetPage)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { if (currentPage > 0) currentPage-- },
                    enabled = currentPage > 0,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChristmasGold,
                        contentColor = ChristmasDarkGreen,
                        disabledContainerColor = ChristmasGold.copy(alpha = 0.3f)
                    )
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    Spacer(Modifier.width(4.dp))
                    Text("Anterior")
                }

                Text(
                    text = "${currentPage + 1} / $totalPages",
                    color = ChristmasWhite,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = { if (currentPage < totalPages - 1) currentPage++ },
                    enabled = currentPage < totalPages - 1,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ChristmasGold,
                        contentColor = ChristmasDarkGreen,
                        disabledContainerColor = ChristmasGold.copy(alpha = 0.3f)
                    )
                ) {
                    Text("Siguiente")
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Siguiente")
                }
            }
        }
    }
}

@Composable
fun PageContent(pageIndex: Int) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (pageIndex) {
            0 -> {
                Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(60.dp), tint = ChristmasGold)
                Spacer(Modifier.height(20.dp))
                Text("¡Hola corazón!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ChristmasRed, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                Text("Esto es un pequeño detalle que lo hice con mucho cariño y espero y te guste corazon.", textAlign = TextAlign.Center, fontSize = 18.sp, color = Color.Black)
            }
            1 -> {
                Icon(Icons.Default.Favorite, contentDescription = null, modifier = Modifier.size(60.dp), tint = ChristmasRed)
                Spacer(Modifier.height(20.dp))
                Text("Mis Deseos", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ChristmasGreen, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                Text("Deseo que este nuevo año llegue a ti con paz en el corazón, razones para sonreír y muchas cosas bonitas por descubrir.", textAlign = TextAlign.Center, fontSize = 18.sp, color = Color.Black)
            }
            2 -> {
                Icon(Icons.Default.Notifications, contentDescription = null, modifier = Modifier.size(60.dp), tint = ChristmasGold)
                Spacer(Modifier.height(20.dp))
                Text("La Magia", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ChristmasRed, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                Text("Que este nuevo año nos regale momentos simples pero inolvidables, risas que nazcan sin aviso y la calma de saber que caminar juntos siempre vale la pena.", textAlign = TextAlign.Center, fontSize = 18.sp, color = Color.Black)
            }
            3 -> {
                Icon(Icons.Default.Face, contentDescription = null, modifier = Modifier.size(60.dp), tint = ChristmasGreen)
                Spacer(Modifier.height(20.dp))
                Text("¡Feliz Navidad!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ChristmasRed, textAlign = TextAlign.Center)
                Spacer(Modifier.height(16.dp))
                Text("Gracias por ser tan linda conmigo. Te haz convertido en una persona muy especial para mi, te quiero mucho\n\nCon mucho cariño,\nIsaac", textAlign = TextAlign.Center, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color.Black)
            }
        }
    }
}

@Composable
fun Snowflakes() {
    Box(modifier = Modifier.fillMaxSize()) {
        repeat(20) {
            val infiniteTransition = rememberInfiniteTransition(label = "SnowTransition")
            val xOffset by infiniteTransition.animateFloat(
                initialValue = (0..400).random().toFloat(),
                targetValue = (0..400).random().toFloat(),
                animationSpec = infiniteRepeatable(
                    animation = tween(6000 + (0..4000).random(), easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ), label = "XOffset"
            )
            val yOffset by infiniteTransition.animateFloat(
                initialValue = -50f,
                targetValue = 1200f,
                animationSpec = infiniteRepeatable(
                    animation = tween(8000 + (0..6000).random(), easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ), label = "YOffset"
            )

            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                modifier = Modifier
                    .offset(x = xOffset.dp, y = yOffset.dp)
                    .size((8..16).random().dp),
                tint = Color.White.copy(alpha = 0.4f)
            )
        }
    }
}
