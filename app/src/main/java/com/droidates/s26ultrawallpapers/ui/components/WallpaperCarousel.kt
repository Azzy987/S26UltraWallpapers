package com.droidates.s26ultrawallpapers.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import com.droidates.s26ultrawallpapers.utils.toSafeScale
import com.droidates.s26ultrawallpapers.utils.toSafeAlpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import com.droidates.s26ultrawallpapers.model.Banner
import com.droidates.s26ultrawallpapers.navigation.NavigationState
// Removed accompanist placeholder imports - using built-in alternatives
import com.droidates.s26ultrawallpapers.utils.ImageUtils
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import android.util.Log
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.draw.clip
import java.util.*
import kotlin.math.absoluteValue
import kotlinx.coroutines.launch
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun WallpaperCarousel(
    banners: List<Banner>,
    navigationState: NavigationState,
) {
    val context = LocalContext.current
    val adManager = com.droidates.s26ultrawallpapers.utils.LocalAdManager.current
    
    if (banners.isNotEmpty()) {
        val pagerState = rememberPagerState(initialPage = 2) { banners.size }
        val coroutineScope = rememberCoroutineScope()
        
        // Auto-scroll with smoother animation
        LaunchedEffect(pagerState) {
            try {
                while(true) {
                    delay(6000)
                    val nextPage = (pagerState.currentPage + 1) % banners.size
                    pagerState.animateScrollToPage(
                        page = nextPage,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            } catch (e: CancellationException) {
                // Normal cancellation, ignore
            } catch (e: Exception) {
                Log.e("WallpaperCarousel", "Error during auto-scroll", e)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .padding(top = 8.dp)
        ) {
            HorizontalPager(
                state = pagerState,
                pageSpacing = 8.dp,  // Positive spacing for clear separation
                contentPadding = PaddingValues(horizontal = 32.dp),
                modifier = Modifier.fillMaxSize()
            ) { page ->
                // Simple scaling for current page without 3D rotation
                // CRASH FIX: Add NaN safety check for Android 9 compatibility
                val pageOffset = try {
                    (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                } catch (e: Exception) {
                    0f
                }

                // Calculate scale and alpha with built-in safety
                val scale = lerp(
                    start = 0.9f,
                    stop = 1f,
                    fraction = 1f - pageOffset.absoluteValue.coerceIn(0f, 1f)
                ).toSafeScale(min = 0.8f, max = 1.1f)

                val alpha = lerp(
                    start = 0.7f,
                    stop = 1f,
                    fraction = 1f - pageOffset.absoluteValue.coerceIn(0f, 1f)
                ).toSafeAlpha()

                Card(
                    modifier = Modifier
                        .graphicsLayer {
                            // Simple scale effect without rotation
                            // CRASH FIX: Safe values that cannot be NaN
                            scaleX = scale
                            scaleY = scale
                            this.alpha = alpha
                        }
                        .fillMaxSize()
                        .clickable {
                            banners[page].wallpaperId.let { id ->
                                val activity = context.findActivity()
                                
                                if (activity != null) {
                                    coroutineScope.launch {
                                        adManager.navigateWithAdCheck(activity) {
                                            navigationState.navigateToDetail(id, "home")
                                        }
                                    }
                                } else {
                                    navigationState.navigateToDetail(id, "home")
                                }
                            }
                        },
                    shape = RoundedCornerShape(28.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box {
                        // Track image loading state for shimmer effect
                        var isImageLoaded by remember { mutableStateOf(false) }
                        
                        // Use AsyncImage with simple progress indicator
                        AsyncImage(
                            model = ImageUtils.createProgressiveImageRequest(
                                context = LocalContext.current,
                                url = banners[page].bannerUrl,
                                thumbnailUrl = banners[page].bannerUrl,
                                prioritize = true
                            ),
                            contentDescription = banners[page].bannerName,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            onLoading = { isImageLoaded = false },
                            onSuccess = { isImageLoaded = true },
                            onError = { isImageLoaded = true }
                        )

                        // Simple loading indicator overlay
                        if (!isImageLoaded) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                LoadingIndicator(
                                    modifier = Modifier.size(24.dp),
                                    color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = banners[page].bannerName,
                                color = Color.White,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .background(
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                        
                        Column(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            if (banners[page].exclusive) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            color = Color(0xFFFFD700).copy(alpha = 0.8f),
                                            shape = RoundedCornerShape(4.dp)
                                        )
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Star,
                                            contentDescription = null,
                                            tint = Color.Black,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = "EXCLUSIVE",
                                            color = Color.Black,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                            
                            if (banners[page].depthEffect) {
                                Box(
                                    modifier = Modifier
                                        .background(
                                            color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.8f),
                                            shape = RoundedCornerShape(4.dp)
                                        )
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Layers,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = "DEPTH",
                                            color = Color.White,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                        }
                    }
                }
            }

                        // Indicator dots inside the banner card
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                                .padding(bottom = 12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Black.copy(alpha = 0.5f))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(banners.size) { index ->
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 3.dp)
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (pagerState.currentPage == index) 
                                            Color.White 
                                        else 
                                            Color.White.copy(alpha = 0.5f)
                                    )
                                    .clickable { 
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(index)
                                        }
                                    }
                            )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun Context.findActivity(): Activity? {
    var context = this
    while (context is ContextWrapper) {
        if (context is Activity) {
            return context
        }
        context = context.baseContext
    }
    return null
}