package com.example.bakumeter_simulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.bakumeter_simulator.ui.theme.*

enum class Screen {
    Menu, Brawl, Manual, Cards
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val preferenceManager = PreferenceManager(this)
        val allCards = CardRepository.allCards

        setContent {
            var currentAttribute by rememberSaveable { mutableStateOf(preferenceManager.getAttribute()) }
            var currentScreen by rememberSaveable { mutableStateOf(Screen.Menu) }
            var previousScreen by rememberSaveable { mutableStateOf(Screen.Menu) }
            
            var activeDeckIndex by rememberSaveable { mutableIntStateOf(preferenceManager.getActiveDeckIndex()) }
            var appTheme by rememberSaveable { mutableIntStateOf(preferenceManager.getTheme()) }
            var appLanguage by rememberSaveable { mutableIntStateOf(preferenceManager.getLanguage()) }
            var animationsEnabled by rememberSaveable { mutableStateOf(preferenceManager.areAnimationsEnabled()) }
            
            val isDarkTheme = when (appTheme) {
                1 -> false
                2 -> true
                else -> isSystemInDarkTheme()
            }

            val selectedCards = remember { 
                val initialCardIds = preferenceManager.getSelectedCardIds(activeDeckIndex)
                mutableStateListOf<BakuganCard?>(
                    allCards.find { it.id == initialCardIds.getOrNull(0) },
                    allCards.find { it.id == initialCardIds.getOrNull(1) },
                    allCards.find { it.id == initialCardIds.getOrNull(2) }
                )
            }

            var showColorError by remember { mutableStateOf<String?>(null) }

            // Atualiza o deck quando o índice muda
            LaunchedEffect(activeDeckIndex) {
                val cardIds = preferenceManager.getSelectedCardIds(activeDeckIndex)
                selectedCards[0] = allCards.find { it.id == cardIds.getOrNull(0) }
                selectedCards[1] = allCards.find { it.id == cardIds.getOrNull(1) }
                selectedCards[2] = allCards.find { it.id == cardIds.getOrNull(2) }
                preferenceManager.saveActiveDeckIndex(activeDeckIndex)
            }

            // Salva as cartas sempre que o deck mudar
            LaunchedEffect(selectedCards.toList()) {
                preferenceManager.saveSelectedCards(activeDeckIndex, selectedCards.map { it?.id })
            }

            BakuMeter_SimulatorTheme(attribute = currentAttribute, darkTheme = isDarkTheme) {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (showColorError != null) {
                        AlertDialog(
                            onDismissRequest = { showColorError = null },
                            title = { Text(if (appLanguage == 1) "Invalid Action" else "Ação Inválida") },
                            text = { 
                                Text(if (appLanguage == 1) 
                                    "You already have a ${showColorError} card in your deck. Only one of each color (Red, Blue and Green) is allowed." 
                                    else "Você já possui uma carta da cor ${showColorError} no seu deck. Só é permitido uma de cada cor (Vermelha, Azul e Verde).") 
                            },
                            confirmButton = {
                                TextButton(onClick = { showColorError = null }) {
                                    Text(if (appLanguage == 1) "UNDERSTOOD" else "ENTENDIDO")
                                }
                            }
                        )
                    }

                    AnimatedContent(
                        targetState = currentScreen,
                        transitionSpec = {
                            if (animationsEnabled) {
                                (fadeIn(animationSpec = tween(400)) + scaleIn(initialScale = 0.95f, animationSpec = tween(400)))
                                    .togetherWith(fadeOut(animationSpec = tween(400)))
                            } else {
                                EnterTransition.None togetherWith ExitTransition.None
                            }
                        },
                        label = "ScreenTransition"
                    ) { targetScreen ->
                        when (targetScreen) {
                            Screen.Menu -> MenuScreen(
                                modifier = Modifier.padding(innerPadding),
                                onStartClick = { currentScreen = Screen.Brawl },
                                onCardsClick = { 
                                    previousScreen = Screen.Menu
                                    currentScreen = Screen.Cards 
                                },
                                onExitClick = { finish() },
                                onAttributeChange = { 
                                    currentAttribute = it
                                    preferenceManager.saveAttribute(it)
                                },
                                onManualClick = {
                                    previousScreen = Screen.Menu
                                    currentScreen = Screen.Manual
                                },
                                appTheme = appTheme,
                                onThemeChange = { 
                                    appTheme = it
                                    preferenceManager.saveTheme(it)
                                },
                                appLanguage = appLanguage,
                                onLanguageChange = {
                                    appLanguage = it
                                    preferenceManager.saveLanguage(it)
                                },
                                animationsEnabled = animationsEnabled,
                                onAnimationsToggle = {
                                    animationsEnabled = it
                                    preferenceManager.saveAnimationsEnabled(it)
                                }
                            )
                            Screen.Brawl -> BrawlScreen(
                                onBackClick = { currentScreen = Screen.Menu },
                                onManualClick = {
                                    previousScreen = Screen.Brawl
                                    currentScreen = Screen.Manual
                                },
                                onCardsClick = { 
                                    previousScreen = Screen.Brawl
                                    currentScreen = Screen.Cards 
                                },
                                selectedCards = selectedCards,
                                isEnglish = appLanguage == 1,
                                deckName = preferenceManager.getDeckName(activeDeckIndex)
                            )
                            Screen.Manual -> ManualScreen(
                                onBackClick = { currentScreen = previousScreen },
                                isEnglish = appLanguage == 1
                            )
                            Screen.Cards -> CardsScreen(
                                onBackClick = { currentScreen = previousScreen },
                                selectedCards = selectedCards,
                                preferenceManager = preferenceManager,
                                activeDeckIndex = activeDeckIndex,
                                onDeckChange = { activeDeckIndex = it },
                                isEnglish = appLanguage == 1,
                                onCardSelect = { index, card ->
                                    if (card == null) {
                                        selectedCards[index] = null
                                    } else {
                                        val isColorRestricted = card.cardColor == CardColor.RED || 
                                                              card.cardColor == CardColor.BLUE || 
                                                              card.cardColor == CardColor.GREEN
                                        
                                        if (isColorRestricted) {
                                            val colorAlreadyInDeck = selectedCards.any { 
                                                it != null && it.cardColor == card.cardColor && it.id != selectedCards[index]?.id
                                            }
                                            
                                            if (!colorAlreadyInDeck) {
                                                selectedCards[index] = card
                                            } else {
                                                showColorError = if (appLanguage == 1) card.cardColor.name else card.cardColor.displayName
                                            }
                                        } else {
                                            selectedCards[index] = card
                                        }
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
