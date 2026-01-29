package com.example.bakumeter_simulator

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.bakumeter_simulator.ui.theme.BakuMeter_SimulatorTheme
import com.example.bakumeter_simulator.ui.theme.BakuganAttribute

@Composable
fun MenuScreen(
    modifier: Modifier = Modifier,
    onStartClick: () -> Unit = {},
    onCardsClick: () -> Unit = {},
    onExitClick: () -> Unit = {},
    onManualClick: () -> Unit = {},
    onAttributeChange: (BakuganAttribute) -> Unit = {},
    appTheme: Int = 0,
    onThemeChange: (Int) -> Unit = {},
    appLanguage: Int = 0,
    onLanguageChange: (Int) -> Unit = {},
    animationsEnabled: Boolean = true,
    onAnimationsToggle: (Boolean) -> Unit = {}
) {
    var showMenu by remember { mutableStateOf(false) }
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    val isEnglish = appLanguage == 1

    Box(
        modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        // 1. Camada de Fundo: Logo transparente
        AsyncImage(
            model = "https://th.bing.com/th/id/OIP.XGisDq9_v_oE4yYq4n5MhAHaHa?rs=1&pid=ImgDetMain",
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(40.dp),
            alpha = 0.25f,
            contentScale = ContentScale.Fit
        )

        // 2. Camada de Gradiente (apenas no Dark Theme)
        if (MaterialTheme.colorScheme.background == Color.Black || MaterialTheme.colorScheme.background == Color(0xFF1A1A1A)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.7f)
                            )
                        )
                    )
            )
        }

        // 3. Camada de Conteúdo Principal (Logo e Botões)
        if (isLandscape) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bakugan),
                    contentDescription = "Bakugan Logo",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(0.7f),
                    contentScale = ContentScale.Fit
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "BakuTool",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    
                    Text(
                        text = if (isEnglish) "Battle assistance" else "Assistência de batalha",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    val buttonModifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(48.dp)
                        .padding(vertical = 4.dp)

                    Button(onClick = onStartClick, modifier = buttonModifier) {
                        Text(text = if (isEnglish) "BRAWL" else "BATALHAR", fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = {
                            onCardsClick()
                        }, 
                        modifier = buttonModifier,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                    ) {
                        Text(text = if (isEnglish) "CARDS" else "CARTAS", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(onClick = onManualClick, modifier = buttonModifier, border = BorderStroke(1.dp, Color.Gray)) {
                        Text(text = if (isEnglish) "MANUAL" else "MANUAL", color = MaterialTheme.colorScheme.onBackground)
                    }
                    OutlinedButton(onClick = onExitClick, modifier = buttonModifier, border = BorderStroke(1.dp, Color.Gray)) {
                        Text(text = if (isEnglish) "EXIT" else "SAIR", color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bakugan),
                    contentDescription = "Bakugan Logo",
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .padding(top = 20.dp),
                    contentScale = ContentScale.Fit
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "BakuTool",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 2.sp
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
                
                Text(
                    text = if (isEnglish) "Battle assistance" else "Assistência de batalha",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                val buttonModifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(vertical = 4.dp)

                Button(onClick = onStartClick, modifier = buttonModifier) {
                    Text(text = if (isEnglish) "BRAWL" else "BATALHAR", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        onCardsClick()
                    },
                    modifier = buttonModifier,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                ) {
                    Text(text = if (isEnglish) "CARDS" else "CARTAS", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = onManualClick,
                    modifier = buttonModifier,
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text(text = if (isEnglish) "MANUAL" else "MANUAL", color = MaterialTheme.colorScheme.onBackground)
                }

                OutlinedButton(
                    onClick = onExitClick,
                    modifier = buttonModifier,
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Text(text = if (isEnglish) "EXIT" else "SAIR", color = MaterialTheme.colorScheme.onBackground)
                }
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }

        // 4. Camada de Overlay (Sempre no topo): Versão e Configurações
        Text(
            text = "v2.0.0", // Atualizado de v1.0.0 para v2.0.0 para bater com o build.gradle
            color = Color.Gray,
            fontSize = 10.sp,
            modifier = Modifier.padding(16.dp).align(Alignment.TopStart)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = if (isEnglish) "Settings" else "Configurações",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false },
                    offset = DpOffset(x = (0).dp, y = 0.dp),
                    modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                ) {
                    Text(
                        text = if (isEnglish) "CHOOSE ATTRIBUTE" else "Escolha seu atributo",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    BakuganAttribute.entries.forEach { attr ->
                        DropdownMenuItem(
                            text = { 
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = attr.iconRes),
                                        contentDescription = null,
                                        modifier = Modifier.size(32.dp),
                                        contentScale = ContentScale.Fit
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    val attrName = if (isEnglish) attr.name else attr.name.lowercase().replaceFirstChar { it.uppercase() }
                                    Text(attrName, color = MaterialTheme.colorScheme.onSurface)
                                }
                            },
                            onClick = {
                                onAttributeChange(attr)
                                showMenu = false
                            }
                        )
                    }
                    
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    
                    Text(
                        text = if (isEnglish) "THEME" else "Tema",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    
                    val themes = if (isEnglish) listOf("Auto", "Light", "Dark") else listOf("Auto", "Claro", "Escuro")
                    themes.forEachIndexed { index, name ->
                        DropdownMenuItem(
                            text = { 
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(selected = appTheme == index, onClick = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(name, color = MaterialTheme.colorScheme.onSurface)
                                }
                            },
                            onClick = { onThemeChange(index) }
                        )
                    }
                    
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    
                    Text(
                        text = if (isEnglish) "LANGUAGE" else "Idioma",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray
                    )
                    
                    val langs = listOf("Português", "English")
                    langs.forEachIndexed { index, name ->
                        DropdownMenuItem(
                            text = { 
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    RadioButton(selected = appLanguage == index, onClick = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(name, color = MaterialTheme.colorScheme.onSurface)
                                }
                            },
                            onClick = { onLanguageChange(index) }
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

                    DropdownMenuItem(
                        text = {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(if (isEnglish) "Animations" else "Animações", color = MaterialTheme.colorScheme.onSurface)
                                Switch(
                                    checked = animationsEnabled,
                                    onCheckedChange = null,
                                    modifier = Modifier.scale(0.7f)
                                )
                            }
                        },
                        onClick = { onAnimationsToggle(!animationsEnabled) }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 800, heightDp = 400)
@Composable
fun MenuScreenLandscapePreview() {
    BakuMeter_SimulatorTheme(darkTheme = true) {
        Surface(color = MaterialTheme.colorScheme.background) {
            MenuScreen()
        }
    }
}
