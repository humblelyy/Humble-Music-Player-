package com.music.humblemusic.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.music.humblemusic.BuildConfig
import com.music.humblemusic.R
import com.music.humblemusic.data.api.UpdateChecker
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private val Olive = Color(0xFFA3A83B)

@Composable
fun DeveloperScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var updateMessage by remember { mutableStateOf<String?>(null) }
    var availableUpdate by remember { mutableStateOf<UpdateChecker.Update?>(null) }
    var checkingUpdates by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    fun open(url: String) {
        runCatching {
            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    fun support() {
        val uri = Uri.parse(
            "upi://pay?pa=maheshmadhav620@okhdfcbank&pn=HUMBLE%20Studio&tn=Support%20HUMBLE%20Studio&cu=INR"
        )
        runCatching {
            context.startActivity(
                Intent.createChooser(
                    Intent(Intent.ACTION_VIEW, uri),
                    "Support HUMBLE Studio"
                )
            )
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF090909))
            .statusBarsPadding()
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
            Column(Modifier.padding(start = 4.dp)) {
                Text(
                    "HUMBLE Studio",
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "About the developer",
                    color = Color.Gray,
                    fontSize = 11.sp
                )
            }
        }

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(64.dp)
                        .background(Color(0xFF202116), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.humble_studio_mark),
                        contentDescription = "HUMBLE Studio logo",
                        modifier = Modifier.size(46.dp)
                    )
                }
                Column(Modifier.padding(start = 15.dp)) {
                    Text(
                        "Mahesh Madhav",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Developer · HUMBLE Studio",
                        color = Olive,
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.height(28.dp))
            Text(
                "Humble Music",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Built with care by HUMBLE Studio",
                color = Color.LightGray,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Text(
                "Version ${BuildConfig.VERSION_NAME}  ·  Build ${BuildConfig.VERSION_CODE}",
                color = Color.Gray,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(Modifier.height(26.dp))
            Text(
                "CONNECT",
                color = Olive,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            Spacer(Modifier.height(10.dp))
            BrandLink(
                R.drawable.ic_portfolio,
                "Portfolio",
                "maheshmadhav.vercel.app",
                Color(0xFF8C9B48)
            ) { open("https://maheshmadhav.vercel.app/") }

            BrandLink(
                R.drawable.ic_github_brand,
                "GitHub",
                "Humble Music source code",
                Color(0xFFBBBBBB)
            ) { open("https://github.com/humblelyy/Humble-Music-Player-") }

            BrandLink(
                R.drawable.ic_discord_brand,
                "Discord",
                "Join the HUMBLE Studio community",
                Color(0xFF5865F2)
            ) { open("https://discord.gg/djWWSHTyBy") }

            Spacer(Modifier.height(24.dp))
            Text(
                "SUPPORT THE PROJECT",
                color = Olive,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp)
                    .background(Color(0xFF191A13), RoundedCornerShape(16.dp))
                    .clickable { support() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Olive,
                    modifier = Modifier.size(24.dp)
                )
                Column(
                    Modifier
                        .padding(start = 14.dp)
                        .weight(1f)
                ) {
                    Text(
                        "Support HUMBLE Studio",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Choose your preferred UPI app",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            OutlinedButton(
                onClick = {
                    if (!checkingUpdates) {
                        checkingUpdates = true
                        updateMessage = null
                        availableUpdate = null
                        scope.launch {
                            val update = withContext(Dispatchers.IO) {
                                UpdateChecker.check(
                                    context,
                                    BuildConfig.VERSION_NAME,
                                    force = true
                                )
                            }
                            availableUpdate = update
                            updateMessage = if (update != null) {
                                "Humble Music ${update.version} is available. Open the download page to install it."
                            } else {
                                "You're up to date, or no complete official release with an APK is published yet. Check your internet connection and try again."
                            }
                            checkingUpdates = false
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !checkingUpdates,
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Olive)
            ) {
                if (checkingUpdates) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(16.dp),
                        color = Olive,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                }
                Spacer(Modifier.width(8.dp))
                Text(if (checkingUpdates) "Checking..." else "Check for Updates")
            }

            Spacer(Modifier.height(20.dp))
            Text(
                "Made with care by HUMBLE Studio",
                color = Color.Gray,
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(Modifier.height(26.dp))
        }
    }

    updateMessage?.let { message ->
        AlertDialog(
            onDismissRequest = {
                updateMessage = null
                availableUpdate = null
            },
            title = {
                Text(if (availableUpdate != null) "Update available" else "Humble Music updates")
            },
            text = { Text(message) },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (availableUpdate != null) {
                            open(UpdateChecker.DOWNLOAD_PAGE)
                        }
                        updateMessage = null
                        availableUpdate = null
                    }
                ) {
                    Text(if (availableUpdate != null) "Update" else "OK")
                }
            },
            dismissButton = {
                if (availableUpdate != null) {
                    TextButton(
                        onClick = {
                            updateMessage = null
                            availableUpdate = null
                        }
                    ) {
                        Text("Later")
                    }
                }
            }
        )
    }
}

@Composable
private fun BrandLink(
    iconRes: Int,
    title: String,
    subtitle: String,
    color: Color,
    onClick: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(42.dp)
                .background(color.copy(alpha = 0.18f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = title,
                tint = color,
                modifier = Modifier.size(23.dp)
            )
        }
        Column(
            Modifier
                .weight(1f)
                .padding(start = 13.dp)
        ) {
            Text(
                title,
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(subtitle, color = Color.Gray, fontSize = 11.sp)
        }
        Text("↗", color = Olive, fontSize = 20.sp)
    }
    HorizontalDivider(color = Color(0xFF242424))
}
