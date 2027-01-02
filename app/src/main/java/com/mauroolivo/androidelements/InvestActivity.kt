package com.mauroolivo.androidelements

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mauroolivo.androidelements.ui.theme.AndroidElementsTheme

class InvestActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidElementsTheme {
                InvestNavHost()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun InvestDestinationScreen(title: String, onUp: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF34798B), Color(0xFF15323B), Color(0xFF07171B))
                )
            )
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            topBar = {
                TopAppBar(
                    title = { Text(title) },
                    navigationIcon = {
                        IconButton(onClick = onUp) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Navigate up"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        navigationIconContentColor = Color.White,
                        titleContentColor = Color.White
                    )
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp)
            )
        }
    }
}

@Composable
internal fun InvestScreen(
    onGetStarted: () -> Unit,
    onPopularFirst: () -> Unit,
    onAssetSelected: (String) -> Unit
) {
    var selectedGroup by rememberSaveable { mutableStateOf(AssetGroup.ETFS) }
    val assets = if (selectedGroup == AssetGroup.STOCKS) stocks else etfs

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF34798B),
                        Color(0xFF15323B),
                        Color(0xFF07171B)
                    )
                )
            )
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp)
                .padding(top = 34.dp, bottom = 12.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = maxHeight)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Grow your\nwealth",
                        color = Color.White,
                        fontSize = 42.sp,
                        lineHeight = 46.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = "Start investing from €1.",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 18.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(48.dp))

                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onGetStarted,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),
                        shape = RoundedCornerShape(percent = 50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White.copy(alpha = 0.2f),
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = "Get started",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    Spacer(Modifier.height(28.dp))

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        color = Color(0xFF1B2D32).copy(alpha = 0.96f)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(onClick = onPopularFirst),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Popular first investments",
                                    color = Color.White.copy(alpha = 0.72f),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "›",
                                    color = Color.White.copy(alpha = 0.72f),
                                    fontSize = 24.sp,
                                    lineHeight = 24.sp
                                )
                            }

                            Spacer(Modifier.height(12.dp))
                            AssetGroupSelector(
                                selectedGroup = selectedGroup,
                                onGroupSelected = { selectedGroup = it }
                            )
                            Spacer(Modifier.height(20.dp))

                            assets.chunked(4).forEachIndexed { index, rowAssets ->
                                if (index > 0) Spacer(Modifier.height(14.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    rowAssets.forEach { asset ->
                                        AssetTile(
                                            asset = asset,
                                            modifier = Modifier.weight(1f),
                                            onClick = { onAssetSelected(asset.name) }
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
}

private enum class AssetGroup(val label: String) {
    STOCKS("Stocks"),
    ETFS("ETFs")
}

private data class InvestAsset(
    val name: String,
    val mark: String,
    val color: Color,
    val change: String,
    val isPositive: Boolean,
    val darkMark: Boolean = false
)

@Composable
private fun AssetGroupSelector(
    selectedGroup: AssetGroup,
    onGroupSelected: (AssetGroup) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .clip(CircleShape)
            .background(Color(0xFF304147))
            .selectableGroup()
            .padding(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AssetGroup.entries.forEach { group ->
            val isSelected = selectedGroup == group
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(36.dp)
                    .clip(CircleShape)
                    .background(
                        if (isSelected) Color(0xFF58666A) else Color.Transparent
                    )
                    .selectable(
                        selected = isSelected,
                        role = Role.Tab,
                        onClick = { onGroupSelected(group) }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = group.label,
                    color = Color.White.copy(alpha = if (isSelected) 1f else 0.65f),
                    fontSize = 16.sp,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
private fun AssetTile(
    asset: InvestAsset,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(asset.color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = asset.mark,
                color = if (asset.darkMark) Color(0xFF101A1D) else Color.White,
                fontSize = if (asset.mark.length > 2) 16.sp else 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
        Spacer(Modifier.height(7.dp))
        Text(
            text = asset.name,
            color = Color.White,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
        Text(
            text = "${if (asset.isPositive) "▲" else "▼"} ${asset.change}",
            color = if (asset.isPositive) Color(0xFF4CC99A) else Color(0xFFFF5964),
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            maxLines = 1
        )
    }
}

private val stocks = listOf(
    InvestAsset("AAPL", "A", Color(0xFF52565A), "0.42%", false),
    InvestAsset("NVDA", "N", Color(0xFF77B900), "1.18%", true, darkMark = true),
    InvestAsset("TSLA", "T", Color(0xFFE82127), "0.64%", false),
    InvestAsset("AMZN", "a", Color(0xFF202C3A), "0.31%", true),
    InvestAsset("MSFT", "M", Color(0xFF1673C9), "0.27%", true),
    InvestAsset("GOOGL", "G", Color(0xFF4285F4), "0.52%", false),
    InvestAsset("META", "∞", Color(0xFF0866FF), "0.36%", true),
    InvestAsset("NFLX", "N", Color(0xFFE50914), "0.81%", false)
)

private val etfs = listOf(
    InvestAsset("VUAA", "V", Color(0xFF922522), "0.59%", false),
    InvestAsset("VWCE", "V", Color(0xFF922522), "0.62%", false),
    InvestAsset("LKOR", "Amundi", Color(0xFF439EDD), "0.06%", true),
    InvestAsset("UBUD", "UBS", Color(0xFFD9281D), "0.35%", false),
    InvestAsset("HNDX", "Amundi", Color(0xFF439EDD), "0.73%", false),
    InvestAsset("EUNL", "iShares", Color(0xFF7BD34F), "0.60%", false, darkMark = true),
    InvestAsset("EMBH", "Amundi", Color(0xFF439EDD), "0.14%", true),
    InvestAsset("LYTR", "Amundi", Color(0xFF439EDD), "0.58%", false)
)

@Preview(showBackground = true)
@Composable
private fun InvestScreenPreview() {
    AndroidElementsTheme {
        InvestScreen(
            onGetStarted = {},
            onPopularFirst = {},
            onAssetSelected = {}
        )
    }
}

//@Preview(name = "Small screen", widthDp = 360, heightDp = 640, showBackground = true)
//@Composable
//private fun InvestScreenSmallPreview() {
//    AndroidElementsTheme {
//        InvestScreen(
//            onGetStarted = {},
//            onPopularFirst = {},
//            onAssetSelected = {}
//        )
//    }
//}