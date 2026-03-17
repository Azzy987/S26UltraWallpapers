@file:OptIn(
    androidx.compose.material3.ExperimentalMaterial3ExpressiveApi::class,
    androidx.compose.material3.ExperimentalMaterial3Api::class
)

package com.droidates.s26ultrawallpapers.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.droidates.s26ultrawallpapers.model.PremiumFeature
import com.droidates.s26ultrawallpapers.navigation.NavigationState
import com.droidates.s26ultrawallpapers.viewmodel.AuthViewModel
import com.droidates.s26ultrawallpapers.viewmodel.PremiumViewModel
import android.util.Log
import android.widget.Toast
import android.content.Intent
import android.net.Uri
import com.droidates.s26ultrawallpapers.model.PlanType
import com.droidates.s26ultrawallpapers.model.PremiumPlan
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import kotlinx.coroutines.delay
import androidx.compose.ui.text.style.TextOverflow
import com.droidates.s26ultrawallpapers.viewmodel.PremiumViewModel.PurchaseState
import androidx.activity.compose.BackHandler
import java.util.*
import android.app.Activity
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.draw.shadow
import androidx.compose.material.icons.filled.Check
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.ui.draw.rotate
import com.droidates.s26ultrawallpapers.config.AppConfig
import com.droidates.s26ultrawallpapers.R
import com.droidates.s26ultrawallpapers.utils.PolicyContent
import com.droidates.s26ultrawallpapers.ui.components.ContentDialog
import com.droidates.s26ultrawallpapers.ui.components.PolicyBottomSheet
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.LinearProgressIndicator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PremiumScreen(
    navigationState: NavigationState,
    premiumViewModel: PremiumViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val isPremium by premiumViewModel.isPremium.collectAsState()
    val userData by authViewModel.userData.collectAsState()
    val successMessage by premiumViewModel.successMessage.collectAsState()

    // Loading state for subscription details
    var isLoadingSubscriptionDetails by remember { mutableStateOf(false) }

    // FIXED: Remove LaunchedEffect that causes repeated refreshing
    // Premium status will be updated only when user manually refreshes or navigates

    // Add BackHandler to handle system back button press
    BackHandler {
        Log.d("PremiumScreen", "System back button pressed")
        navigationState.navigateBack()
    }

    // Format premium expiry date if available
    val premiumExpiryFormatted = userData?.premiumExpiry?.let { expiryDate ->
        val dateFormat = java.text.SimpleDateFormat("MMMM dd, yyyy", java.util.Locale.getDefault())
        dateFormat.format(expiryDate)
    } ?: "Lifetime"

    val premiumSinceFormatted = userData?.premiumSince?.let { sinceDate ->
        val dateFormat = java.text.SimpleDateFormat("MMMM dd, yyyy", java.util.Locale.getDefault())
        dateFormat.format(sinceDate)
    } ?: "Unknown"

    val premiumTypeFormatted = userData?.premiumType?.let {
        when (it.lowercase()) {
            "monthly" -> "Monthly"
            "yearly" -> "Yearly"
            "lifetime" -> "Lifetime"
            else -> it.replaceFirstChar { char -> if (char.isLowerCase()) char.titlecase(Locale.getDefault()) else char.toString() }
        }
    } ?: "Unknown"

    // Show premium subscription management or purchase screen based on premium status
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Show different content based on premium status
        if (isPremium) {
            // Subscription Management UI
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Workspace Premium icon with 32dp top spacing
                Spacer(modifier = Modifier.height(32.dp))

                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                            shape = CircleShape
                        )
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = "Premium",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Title
                Text(
                    text = "Premium Active",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Subscription type
                Text(
                    text = "Plan: $premiumTypeFormatted",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Subscription details card with loading state
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF252530)
                    ),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (isLoadingSubscriptionDetails) {
                            // Show loading indicator
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                LinearProgressIndicator(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Loading subscription details...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.7f),
                                    textAlign = TextAlign.Center
                                )
                            }
                        } else {
                            // Subscription type
                            SubscriptionDetailRow(
                                title = "Subscription Type",
                                value = premiumTypeFormatted
                            )

                            // Started date
                            SubscriptionDetailRow(
                                title = "Started On",
                                value = premiumSinceFormatted
                            )

                            // Expiry date - only show for non-lifetime subscriptions
                            if (userData?.premiumType?.lowercase() != "lifetime") {
                                SubscriptionDetailRow(
                                    title = "Expires On",
                                    value = premiumExpiryFormatted
                                )
                            } else {
                                // For lifetime plans, show that it never expires
                                SubscriptionDetailRow(
                                    title = "Expires On",
                                    value = "Never (Lifetime)"
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Premium features grid like in purchase screen
                Text(
                    text = "Premium Features",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Features in a 2x2 grid (showing 4 features after filtering depth effects)
                val filteredFeatures = remember {
                    premiumViewModel.premiumFeatures.filter { feature ->
                        !feature.title.contains("depth", ignoreCase = true)
                    }.take(4) // Only take 4 features for clean 2x2 grid
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp) // Reduced height for 2 rows only (was 240dp for 3 rows)
                ) {
                    items(filteredFeatures) { feature ->
                        FeatureGridItem(feature = feature)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Cancel subscription button - only shown for non-lifetime plans with custom color
                if (userData?.premiumType != "lifetime") {
                    Button(
                        onClick = {
                            // Open Google Play subscription management
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data =
                                    Uri.parse("https://play.google.com/store/account/subscriptions")
                            }
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFd62828), // Custom red color
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Manage Subscription",
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "To cancel your subscription, please go to Google Play Store → Account → Subscriptions.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.6f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            // Original PremiumScreen UI for non-premium users
            PremiumPurchaseContent(
                navigationState = navigationState,
                premiumViewModel = premiumViewModel,
                authViewModel = authViewModel
            )
        }
    }

    // Show toast for success message
    LaunchedEffect(successMessage) {
        successMessage?.let { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun SubscriptionDetailRow(
    title: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = Color.White.copy(alpha = 0.7f)
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White
        )
    }
}

@Composable
fun PremiumPurchaseContent(
    navigationState: NavigationState,
    premiumViewModel: PremiumViewModel,
    authViewModel: AuthViewModel
) {
    val context = LocalContext.current
    val isSignedIn by authViewModel.isSignedIn.collectAsState()
    val purchaseState by premiumViewModel.purchaseState.collectAsState()
    var showSignInPrompt by remember { mutableStateOf(false) }
    var hasShownSignInPrompt by remember { mutableStateOf(false) }
    var showTermsDialog by remember { mutableStateOf(false) }
    var showPrivacySheet by remember { mutableStateOf(false) }
    var shouldAutoPurchase by remember { mutableStateOf(false) }

    // Get list of premium features excluding depth effects
    val features = remember {
        premiumViewModel.premiumFeatures.filter { feature ->
            !feature.title.contains("depth", ignoreCase = true)
        }
    }

    val plans = premiumViewModel.premiumPlans.collectAsState().value
    val lifetimePlan = remember(plans) { plans.find { it.type == PlanType.LIFETIME } }

    // Only show sign-in prompt once when screen loads if not signed in
    LaunchedEffect(Unit) {
        if (!isSignedIn && !hasShownSignInPrompt) {
            showSignInPrompt = true
            hasShownSignInPrompt = true
        }
    }

    // Auto-purchase after sign-in if continue was pressed while not signed in
    LaunchedEffect(isSignedIn, shouldAutoPurchase) {
        if (isSignedIn && shouldAutoPurchase) {
            shouldAutoPurchase = false
            Log.d("PremiumScreen", "Auto-starting purchase after sign-in")
            premiumViewModel.purchasePlan(context as Activity)
        }
    }

    // Refresh user data when purchase is successful
    LaunchedEffect(purchaseState) {
        if (purchaseState is PremiumViewModel.PurchaseState.Success) {
            withContext(Dispatchers.IO) {
                authViewModel.refreshUserData(forceServerFetch = true)
            }
            delay(2000)
            withContext(Dispatchers.IO) {
                authViewModel.refreshUserData(forceServerFetch = true)
            }
            delay(1000)
            withContext(Dispatchers.IO) {
                authViewModel.refreshUserData(forceServerFetch = true)
            }
        }
    }

    val displayPrice = lifetimePlan?.formattedPrice ?: AppConfig.BILLING_LIFETIME_FALLBACK_PRICE

    // Single Column — no overlap
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
            // ── Header ──────────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.align(Alignment.CenterStart)) {
                    Text(
                        text = "GO PREMIUM",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = "Unlock Everything",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                IconButton(
                    onClick = { navigationState.navigateBack() },
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(36.dp)
                        .background(
                            MaterialTheme.colorScheme.onBackground.copy(alpha = 0.12f),
                            CircleShape
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // ── Carousel — takes remaining space above features ──────────────
            WallpaperCarousel(modifier = Modifier.weight(1f))

            Spacer(modifier = Modifier.height(16.dp))

            // ── Feature checklist ────────────────────────────────────────────
            Column(
                modifier = Modifier.padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PremiumFeatureCheckItem("Ad-free experience")
                PremiumFeatureCheckItem("4K Exclusive wallpapers")
                PremiumFeatureCheckItem("Unlock all premium filters")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ── Bottom action card ────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 24.dp,
                        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
                        ambientColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                        spotColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                    )
                    .background(
                        MaterialTheme.colorScheme.surface,
                        RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
                    )
                    .navigationBarsPadding()
                    .padding(24.dp)
            ) {
                PriceOptionCard(displayPrice = displayPrice)

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (!isSignedIn) {
                            shouldAutoPurchase = true
                            showSignInPrompt = true
                        } else {
                            premiumViewModel.purchasePlan(context as Activity)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    enabled = purchaseState != PurchaseState.InProgress
                ) {
                    if (purchaseState == PurchaseState.InProgress) {
                        LoadingIndicator(
                            modifier = Modifier.size(18.dp),
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            "Processing...",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Text(
                            "Get Lifetime Access  $displayPrice",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = { showPrivacySheet = true },
                        contentPadding = PaddingValues(horizontal = 6.dp)
                    ) {
                        Text(
                            "Privacy Policy",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        "·",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall
                    )
                    TextButton(
                        onClick = { showTermsDialog = true },
                        contentPadding = PaddingValues(horizontal = 6.dp)
                    ) {
                        Text(
                            "Terms",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        "·",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall
                    )
                    TextButton(
                        onClick = { if (purchaseState != PurchaseState.InProgress) premiumViewModel.restorePurchases() },
                        contentPadding = PaddingValues(horizontal = 6.dp)
                    ) {
                        Text(
                            "Restore",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
    }

    if (showSignInPrompt) {
        SignInPromptDialog(
            onDismiss = {
                showSignInPrompt = false
                shouldAutoPurchase = false
            },
            onSignIn = {
                showSignInPrompt = false
                authViewModel.signIn()
            }
        )
    }

    if (showTermsDialog) {
        ContentDialog(
            title = "Terms of Use",
            content = PolicyContent.termsOfUse,
            onDismiss = { showTermsDialog = false }
        )
    }

    if (showPrivacySheet) {
        PolicyBottomSheet(
            title = "Privacy Policy",
            content = PolicyContent.privacyPolicy,
            onDismiss = { showPrivacySheet = false }
        )
    }
}

@Composable
private fun PremiumFeatureCheckItem(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.Verified,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp)
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

@Composable
fun FeatureGridItem(feature: PremiumFeature) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp) // Fixed height for uniform appearance
            .padding(4.dp), // Increased back from 2.dp
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent // Transparent to show gradient background
        ),
        shape = RoundedCornerShape(24.dp) // More rounded corners for appeal
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF232526),
                            Color(0xFF414345)
                        )
                    ),
                    shape = RoundedCornerShape(24.dp)
                )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp), // Increased padding for better spacing
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Feature icon with enhanced styling
                Box(
                    modifier = Modifier
                        .size(32.dp) // Larger icon container
                        .background(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    // Handle both ImageVector and drawable resources
                    when {
                        feature.iconDrawableRes != null -> {
                            // Drawable resource
                            Icon(
                                painter = painterResource(id = feature.iconDrawableRes),
                                contentDescription = null,
                                tint = Color.White, // White color
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        feature.icon != null -> {
                            // ImageVector
                            Icon(
                                imageVector = feature.icon,
                                contentDescription = null,
                                tint = Color.White, // White color
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp)) // Increased spacing

                // Feature title with better typography
                Text(
                    text = feature.title,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Medium // Better font weight
                    ),
                    color = Color.White, // White text
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun PlanCard(
    plan: PremiumPlan,
    isSelected: Boolean,
    onPlanSelected: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Border modifier for selected plan
    val borderModifier = if (isSelected) {
        Modifier.border(
            width = 4.dp,
            color = MaterialTheme.colorScheme.primary,
            shape = RoundedCornerShape(24.dp) // Reduced from 16.dp
        )
    } else {
        Modifier
    }

    val planTypeText = when (plan.type) {
        PlanType.MONTHLY -> "Monthly"
        PlanType.YEARLY -> "Yearly"
        PlanType.LIFETIME -> "Lifetime"
    }

    Card(
        modifier = modifier
            .then(borderModifier)
            .height(
                150.dp
            ) // Increase height by 10dp when selected
            .padding(horizontal = 4.dp), // Reduced from 4.dp
        shape = RoundedCornerShape(24.dp), // Reduced from 16.dp
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.surfaceVariant
            else
                MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        onClick = onPlanSelected
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp), // Reduced from 16.dp
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Calculate base price in standard units for discount calculations
            val basePriceInStandardUnits = plan.priceAmountMicros / 1_000_000.0

            // Plan price at the top
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Check if there's a valid discount (discountedPrice exists and is different from base price)
                val hasDiscount = plan.discountedPrice != null &&
                        plan.discountedPrice > 0 &&
                        plan.discountedPrice < basePriceInStandardUnits

                // Debug logging with more details
                Log.d("PlanCard", "${plan.name} pricing details:")
                Log.d("PlanCard", "  - plan.price: ${plan.price}")
                Log.d("PlanCard", "  - plan.formattedPrice: ${plan.formattedPrice}")
                Log.d("PlanCard", "  - plan.priceAmountMicros: ${plan.priceAmountMicros}")
                Log.d("PlanCard", "  - basePriceInStandardUnits: $basePriceInStandardUnits")
                Log.d("PlanCard", "  - plan.discountedPrice: ${plan.discountedPrice}")
                Log.d("PlanCard", "  - hasDiscount: $hasDiscount")

                if (hasDiscount) {
                    Log.d("PlanCard", "${plan.name} - Showing DISCOUNT pricing")
                    // Show original price with strikethrough
                    Text(
                        text = plan.price, // Base price with strikethrough (should be ₹99)
                        style = MaterialTheme.typography.bodySmall.copy(
                            textDecoration = TextDecoration.LineThrough
                        ),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )

                    // Show discounted price prominently
                    Text(
                        text = "₹${plan.discountedPrice!!.toInt()}", // Discounted price (should be ₹50)
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Log.d("PlanCard", "${plan.name} - Showing REGULAR pricing")
                    // No discount - show regular price
                    Text(
                        text = plan.price, // Should be base price (₹99 if no discount, or ₹50 if this is the issue)
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Display discount badge if applicable
            if (plan.discountedPrice != null &&
                plan.discountedPrice > 0 &&
                plan.discountedPrice < basePriceInStandardUnits
            ) {

                val originalPrice = basePriceInStandardUnits
                val discountedPrice = plan.discountedPrice
                val discountPercent =
                    ((originalPrice - discountedPrice) / originalPrice * 100).toInt()

                Log.d("PlanCard", "${plan.name} discount calculation:")
                Log.d("PlanCard", "  - originalPrice: $originalPrice")
                Log.d("PlanCard", "  - discountedPrice: $discountedPrice")
                Log.d("PlanCard", "  - discountPercent: $discountPercent%")

                if (discountPercent > 0) {
                    Box(
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "$discountPercent% OFF",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Plan type at the bottom with background
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                        shape = RoundedCornerShape(4.dp)
                    )
                    .padding(vertical = 4.dp), // Reduced from 4.dp
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = planTypeText,
                    style = MaterialTheme.typography.bodyMedium, // Reduced from bodyMedium
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface.copy(
                        alpha = 0.8f
                    ),
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun SignInPromptDialog(
    onDismiss: () -> Unit,
    onSignIn: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Sign In Required") },
        text = { Text("Please sign in to purchase premium subscription") },
        confirmButton = {
            Button(
                onClick = onSignIn
            ) {
                Text("Sign In")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Later")
            }
        }
    )
} 