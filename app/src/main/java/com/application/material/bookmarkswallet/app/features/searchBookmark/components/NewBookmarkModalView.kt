package com.application.material.bookmarkswallet.app.features.searchBookmark.components

import android.content.res.Configuration
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentPaste
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.application.material.bookmarkswallet.app.R
import com.application.material.bookmarkswallet.app.ui.MaterialBookmarkMaterialTheme
import com.application.material.bookmarkswallet.app.ui.style.MbColor
import com.application.material.bookmarkswallet.app.ui.style.expandedBottomSheetState

data class BookmarkCategoryItem(
    val id: String,
    val name: String,
    val count: Int,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewBookmarkModalBottomSheetView(
    modifier: Modifier = Modifier,
    bottomSheetState: SheetState,
    initialUrl: String = "https://ecosia.org/search?q=design",
    initialTitle: String = "Sustainable Design Patterns 2025 – G",
    onCloseCallback: () -> Unit,
    onSaveWithAI: (url: String, title: String, isPinned: Boolean, category: String, isEcosiaEnabled: Boolean) -> Unit = { _, _, _, _, _ -> },
    onSaveSimple: (url: String, title: String, isPinned: Boolean, category: String) -> Unit = { _, _, _, _ -> }
) {
    MbBaseBottomSheetView(
        modifier = modifier,
        hasDragHandle = true,
        bottomSheetState = bottomSheetState,
        onCloseCallback = onCloseCallback
    ) {
        NewBookmarkModalContent(
            initialUrl = initialUrl,
            initialTitle = initialTitle,
            onClose = onCloseCallback,
            onSaveWithAI = onSaveWithAI,
            onSaveSimple = onSaveSimple
        )
    }
}

@Composable
fun NewBookmarkModalContent(
    modifier: Modifier = Modifier,
    initialUrl: String = "https://ecosia.org/search?q=design",
    initialTitle: String = "Sustainable Design Patterns 2025 – G",
    onClose: () -> Unit = {},
    onSaveWithAI: (url: String, title: String, isPinned: Boolean, category: String, isEcosiaEnabled: Boolean) -> Unit = { _, _, _, _, _ -> },
    onSaveSimple: (url: String, title: String, isPinned: Boolean, category: String) -> Unit = { _, _, _, _ -> }
) {
    var urlText by remember { mutableStateOf(initialUrl) }
    var titleText by remember { mutableStateOf(initialTitle) }
    var isEcosiaEnabled by remember { mutableStateOf(true) }
    var isPinned by remember { mutableStateOf(false) }
    var selectedCategoryIndex by remember { mutableIntStateOf(0) }

    val categories = remember {
        listOf(
            BookmarkCategoryItem("design", "Design", 14, Icons.Default.SportsEsports),
            BookmarkCategoryItem("inspiration", "Inspiration", 8, Icons.Default.Lightbulb),
            BookmarkCategoryItem("tech", "Tech", 21, Icons.Default.Terminal)
        )
    }

    val isDark = isSystemInDarkTheme()
    val clipboardManager = LocalClipboardManager.current

    val backgroundColor = if (isDark) MbColor.DarkGray2 else Color(0xFFF9FAFC)
    val cardBgColor = if (isDark) Color(0xFF1E222A) else Color.White
    val textPrimaryColor = if (isDark) Color.White else Color(0xFF111827)
    val textSecondaryColor = if (isDark) Color(0xFF9CA3AF) else Color(0xFF6B7280)
    val sectionHeaderColor = if (isDark) Color(0xFF9CA3AF) else Color(0xFF6B7280)
    val inputBorderColor = if (isDark) Color(0xFF374151) else Color(0xFFE5E7EB)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(backgroundColor)
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // --- HEADER ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MbColor.Yellow),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_bookmark),
                    contentDescription = null,
                    tint = MbColor.Black,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Nuovo Segnalibro",
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = textPrimaryColor
                )
            )

            Spacer(modifier = Modifier.weight(1f))

            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(if (isDark) Color(0xFF2D333F) else Color(0xFFE5E7EB))
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Chiudi",
                    tint = textPrimaryColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // --- SECTION 1: COLLEGAMENTO WEB ---
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "COLLEGAMENTO WEB",
                    style = TextStyle(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = sectionHeaderColor,
                        letterSpacing = 0.5.sp
                    )
                )

                // Green dot Auto-detect badge
                Row(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(if (isDark) Color(0xFF163828) else Color(0xFFEDFBF3))
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF10B981))
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = "Auto-detect",
                        style = TextStyle(
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isDark) Color(0xFF34D399) else Color(0xFF047857)
                        )
                    )
                }
            }

            // Web Link Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(cardBgColor)
                    .border(1.dp, inputBorderColor, RoundedCornerShape(18.dp))
                    .padding(14.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Top Input Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(if (isDark) Color(0xFF2D333F) else Color(0xFFF3F4F6)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Link,
                                contentDescription = null,
                                tint = textSecondaryColor,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        BasicTextField(
                            value = urlText,
                            onValueChange = { urlText = it },
                            modifier = Modifier.weight(1f),
                            textStyle = TextStyle(
                                fontSize = 14.sp,
                                color = textPrimaryColor,
                                fontWeight = FontWeight.Normal
                            ),
                            maxLines = 2,
                            decorationBox = { innerTextField ->
                                if (urlText.isEmpty()) {
                                    Text(
                                        text = "https://example.com",
                                        style = TextStyle(fontSize = 14.sp, color = textSecondaryColor)
                                    )
                                }
                                innerTextField()
                            }
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        // Incolla (Paste) Button
                        Row(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(if (isDark) Color(0xFF2D333F) else Color(0xFFE5E7EB))
                                .clickable {
                                    val clipText = clipboardManager.getText()?.text
                                    if (!clipText.isNullOrBlank()) {
                                        urlText = clipText
                                    }
                                }
                                .padding(horizontal = 12.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.ContentPaste,
                                contentDescription = null,
                                tint = textPrimaryColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Incolla",
                                style = TextStyle(
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textPrimaryColor
                                )
                            )
                        }
                    }

                    // Bottom metadata row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Language,
                            contentDescription = null,
                            tint = textSecondaryColor,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = extractDomain(urlText),
                            style = TextStyle(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimaryColor
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "•",
                            style = TextStyle(fontSize = 12.sp, color = textSecondaryColor)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Motore di ricerca etico",
                            style = TextStyle(
                                fontSize = 12.sp,
                                color = textSecondaryColor
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Spacer(modifier = Modifier.weight(1f))

                        Text(
                            text = "HTTPS Confermato",
                            style = TextStyle(
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isDark) Color(0xFFFBBF24) else Color(0xFF92400E)
                            )
                        )
                    }
                }
            }
        }

        // --- SECTION 2: CERCA & ANTEPRIMA CON ECOSIA ---
        val ecosiaBorderColor = if (isEcosiaEnabled) MbColor.Yellow else inputBorderColor
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(if (isDark) Color(0xFF1E222A) else Color(0xFFFFFDF0))
                .border(2.dp, ecosiaBorderColor, RoundedCornerShape(18.dp))
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(if (isDark) Color(0xFF263327) else Color(0xFFE8F5E9)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_leaf_dark),
                        contentDescription = null,
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "Cerca & Anteprima con Ecosia",
                            style = TextStyle(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimaryColor
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (isDark) Color(0xFF374151) else Color(0xFFE8ECEF))
                                .padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "ECO-CLEAN",
                                style = TextStyle(
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textSecondaryColor
                                ),
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Pianta alberi e rimuovi banner invasivi",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = textSecondaryColor
                        )
                    )
                }

                Switch(
                    checked = isEcosiaEnabled,
                    onCheckedChange = { isEcosiaEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MbColor.Black,
                        checkedTrackColor = MbColor.Yellow,
                        uncheckedThumbColor = textSecondaryColor,
                        uncheckedTrackColor = if (isDark) Color(0xFF374151) else Color(0xFFE5E7EB)
                    )
                )
            }
        }

        // --- SECTION 3: FISSA IN ALTO ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(cardBgColor)
                .border(1.dp, inputBorderColor, RoundedCornerShape(18.dp))
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(if (isDark) Color(0xFF2D333F) else Color(0xFFF3F4F6)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_pin),
                        contentDescription = null,
                        tint = textPrimaryColor,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Fissa in alto",
                        style = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = textPrimaryColor
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Tieni sempre visibile sulla schermata principale",
                        style = TextStyle(
                            fontSize = 12.sp,
                            color = textSecondaryColor
                        )
                    )
                }

                Switch(
                    checked = isPinned,
                    onCheckedChange = { isPinned = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MbColor.Black,
                        checkedTrackColor = MbColor.Yellow,
                        uncheckedThumbColor = textSecondaryColor,
                        uncheckedTrackColor = if (isDark) Color(0xFF374151) else Color(0xFFE5E7EB)
                    )
                )
            }
        }

        // --- SECTION 4: TITOLO RICONOSCIUTO ---
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TITOLO RICONOSCIUTO",
                    style = TextStyle(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = sectionHeaderColor,
                        letterSpacing = 0.5.sp
                    )
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { }
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = if (isDark) MbColor.Yellow else Color(0xFF887B00),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Riepilogo AI",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isDark) MbColor.Yellow else Color(0xFF887B00)
                        )
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(cardBgColor)
                    .border(1.dp, inputBorderColor, RoundedCornerShape(18.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BasicTextField(
                        value = titleText,
                        onValueChange = { titleText = it },
                        modifier = Modifier.weight(1f),
                        textStyle = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = textPrimaryColor
                        ),
                        maxLines = 2,
                        decorationBox = { innerTextField ->
                            if (titleText.isEmpty()) {
                                Text(
                                    text = "Inserisci un titolo...",
                                    style = TextStyle(fontSize = 15.sp, color = textSecondaryColor)
                                )
                            }
                            innerTextField()
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(if (isDark) Color(0xFF2D333F) else Color(0xFFF3F4F6))
                            .clickable { },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_edit_dark),
                            contentDescription = "Modifica Titolo",
                            tint = textPrimaryColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }

        // --- SECTION 5: SELEZIONA CATEGORIA ---
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SELEZIONA CATEGORIA",
                    style = TextStyle(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = sectionHeaderColor,
                        letterSpacing = 0.5.sp
                    )
                )

                Text(
                    text = "1 selezionata",
                    style = TextStyle(
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = textSecondaryColor
                    )
                )
            }

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(categories) { index, category ->
                    val isSelected = selectedCategoryIndex == index
                    val chipBg = if (isSelected) {
                        if (isDark) Color.White else Color(0xFF111827)
                    } else {
                        cardBgColor
                    }
                    val chipText = if (isSelected) {
                        if (isDark) Color.Black else Color.White
                    } else {
                        textPrimaryColor
                    }
                    val badgeBg = if (isSelected) MbColor.Yellow else (if (isDark) Color(0xFF374151) else Color(0xFFE5E7EB))
                    val badgeText = if (isSelected) MbColor.Black else textSecondaryColor

                    Row(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(chipBg)
                            .border(
                                width = if (isSelected) 0.dp else 1.dp,
                                color = inputBorderColor,
                                shape = CircleShape
                            )
                            .clickable { selectedCategoryIndex = index }
                            .padding(horizontal = 14.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = category.icon,
                            contentDescription = null,
                            tint = chipText,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = category.name,
                            style = TextStyle(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = chipText
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(badgeBg)
                                .padding(horizontal = 7.dp, vertical = 2.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = category.count.toString(),
                                style = TextStyle(
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = badgeText
                                )
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // --- ACTION BUTTONS ---
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            // Button 1: Salva e Cataloga con AI (Yellow)
            Button(
                onClick = {
                    val cat = categories.getOrNull(selectedCategoryIndex)?.name ?: "General"
                    onSaveWithAI(urlText, titleText, isPinned, cat, isEcosiaEnabled)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MbColor.Yellow,
                    contentColor = MbColor.Black
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ElectricBolt,
                        contentDescription = null,
                        tint = MbColor.Black,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Salva e Cataloga con AI",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = MbColor.Black
                        )
                    )
                }
            }

            // Button 2: Salva Segnalibro Semplice (Dark/Black)
            Button(
                onClick = {
                    val cat = categories.getOrNull(selectedCategoryIndex)?.name ?: "General"
                    onSaveSimple(urlText, titleText, isPinned, cat)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isDark) Color(0xFF2D333F) else Color(0xFF111827),
                    contentColor = Color.White
                )
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_bookmark),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Salva Segnalibro Semplice",
                        style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    )
                }
            }
        }
    }
}

private fun extractDomain(url: String): String {
    return try {
        val cleanUrl = url.removePrefix("https://").removePrefix("http://")
        val domain = cleanUrl.split("/").firstOrNull() ?: cleanUrl
        domain.removePrefix("www.")
    } catch (e: Exception) {
        "ecosia.org"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "Light Mode")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark Mode")
@Composable
fun NewBookmarkModalContentPreview() {
    MaterialBookmarkMaterialTheme {
        NewBookmarkModalContent()
    }
}
