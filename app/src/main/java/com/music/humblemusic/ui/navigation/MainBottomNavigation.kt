package com.music.humblemusic.ui.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.music.humblemusic.R
import com.music.humblemusic.ui.components.MiniPlayer
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

class NoRippleInteractionSource : MutableInteractionSource {
    override val interactions: Flow<Interaction> = emptyFlow()
    override suspend fun emit(interaction: Interaction) {}
    override fun tryEmit(interaction: Interaction) = true
}

@Composable
fun MainBottomNavigation(navController: NavHostController, bottomBarState: MutableState<Boolean>, bottomBarPlayerState: MutableState<Boolean>) {
    AnimatedVisibility(visible = bottomBarState.value, enter = slideInVertically { it }, exit = slideOutVertically { it }) {
        Box(Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black))), contentAlignment = Alignment.BottomCenter) {
            Column(Modifier.navigationBarsPadding()) {
                AnimatedVisibility(visible = bottomBarPlayerState.value, enter = slideInVertically { it }, exit = slideOutVertically { it }) { MiniPlayer(navController) }
                val navStack by navController.currentBackStackEntryAsState()
                val currentRoute = navStack?.destination?.route
                NavigationBar(
                    modifier = Modifier.offset(y = 10.dp).padding(horizontal = 22.dp).fillMaxWidth(),
                    containerColor = Color.Transparent,
                    windowInsets = WindowInsets(0, 0, 0, 0)
                ) {
                    @Composable fun navItem(route: String, label: String, icon: Int) {
                        val selected = currentRoute == route
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navController.navigate(route) { launchSingleTop = true; restoreState = true } },
                            icon = {
                                Icon(
                                    painter = painterResource(when (route) {
                                        Routes.Home.route -> R.drawable.nav_home_custom
                                        Routes.Search.route -> R.drawable.nav_search_custom
                                        Routes.Library.route -> R.drawable.nav_library_custom
                                        else -> icon
                                    }),
                                    contentDescription = label,
                                    modifier = Modifier.size(23.dp),
                                    tint = if (selected) Color(0xFFA3A83B) else Color.LightGray
                                )
                            },
                            label = { Text(label, color = if (selected) Color.White else Color.Gray, fontSize = 10.sp) },
                            alwaysShowLabel = true,
                            interactionSource = NoRippleInteractionSource(),
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFA3A83B), unselectedIconColor = Color.LightGray, indicatorColor = Color.Transparent)
                        )
                    }
                    navItem(Routes.Home.route, "Home", Routes.Home.icon)
                    navItem(Routes.Search.route, "Search", Routes.Search.icon)
                    NavigationBarItem(
                        selected = currentRoute == Routes.Developer.route,
                        onClick = { navController.navigate(Routes.Developer.route) { launchSingleTop = true } },
                        icon = { Icon(painterResource(R.drawable.humble_home_logo), contentDescription = "HUMBLE STUDIO", modifier = Modifier.size(30.dp), tint = Color.Unspecified) },
                        label = { Text("Studio", color = if (currentRoute == Routes.Developer.route) Color.White else Color.Gray, fontSize = 10.sp) },
                        alwaysShowLabel = true,
                        interactionSource = NoRippleInteractionSource(),
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFFA3A83B), unselectedIconColor = Color.LightGray, indicatorColor = Color.Transparent)
                    )
                    navItem(Routes.Library.route, "Library", Routes.Library.icon)
                }
            }
        }
    }
}
