package com.example.bakumeter_simulator

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.bakumeter_simulator.ui.theme.*

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BrawlScreen(
    onBackClick: () -> Unit = {},
    onManualClick: () -> Unit = {},
    onCardsClick: () -> Unit = {},
    selectedCards: List<BakuganCard?> = listOf(null, null, null),
    isEnglish: Boolean = false,
    deckName: String = ""
) {
    var displayValue by remember { mutableStateOf("0") }
    var pendingValue by remember { mutableLongStateOf(0L) }
    var currentOperation by remember { mutableStateOf<String?>(null) }
    var isNewEntry by remember { mutableStateOf(true) }
    var zoomedCard by remember { mutableStateOf<BakuganCard?>(null) }
    
    val cardClickStates = remember { mutableStateListOf(false, false, false) }
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    if (zoomedCard != null) {
        Dialog(onDismissRequest = { zoomedCard = null }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(if (isLandscape) 0.6f else 0.95f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFF1A1A1A),
                border = BorderStroke(2.dp, zoomedCard!!.cardColor.color)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = zoomedCard!!.name.uppercase(),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 8.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.72f)
                            .background(Color.Black, RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        CardImageOrText(card = zoomedCard!!, isSmall = false, isEnglish = isEnglish, isZoomed = true)
                    }
                    
                    TextButton(
                        onClick = { zoomedCard = null },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(if (isEnglish) "CLOSE" else "FECHAR", color = zoomedCard!!.cardColor.color)
                    }
                }
            }
        }
    }

    if (isLandscape) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp)
        ) {
            // Lado Esquerdo: Cards e Display
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("BRAWL MODE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        if (deckName.isNotEmpty()) {
                            Text(
                                text = deckName.uppercase(),
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    IconButton(onClick = onCardsClick, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Style, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(90.dp)
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    selectedCards.forEachIndexed { index, card ->
                        val isClicked = cardClickStates[index]
                        CardSurface(
                            card = card,
                            isClicked = isClicked,
                            onClick = { if (card != null) cardClickStates[index] = !cardClickStates[index] },
                            onLongClick = { if (card != null) zoomedCard = card },
                            modifier = Modifier.weight(1f).padding(horizontal = 2.dp),
                            isEnglish = isEnglish
                        )
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth().height(60.dp).padding(vertical = 4.dp),
                    color = Color.DarkGray.copy(alpha = 0.3f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, Color.Gray)
                ) {
                    Box(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), contentAlignment = Alignment.CenterEnd) {
                        Text(text = displayValue, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = onManualClick) { Text("MANUAL", color = MaterialTheme.colorScheme.primary, fontSize = 12.sp) }
                    TextButton(onClick = onBackClick) { Text(if (isEnglish) "BACK" else "VOLTAR", color = Color.Gray, fontSize = 12.sp) }
                }
            }

            // Lado Direito: Calculadora
            Column(
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxHeight()
                    .padding(start = 16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                val buttons = listOf(
                    listOf("7", "8", "9", "+"),
                    listOf("4", "5", "6", "-"),
                    listOf("1", "2", "3", "C"),
                    listOf("0", "00", "=", "⌫")
                )

                buttons.forEach { row ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        row.forEach { label ->
                            CalculatorButton(
                                label = label,
                                modifier = Modifier.weight(1f).aspectRatio(1.8f).padding(2.dp),
                                onClick = {
                                    val result = handleCalculatorClick(label, displayValue, pendingValue, currentOperation, isNewEntry)
                                    displayValue = result.displayValue
                                    pendingValue = result.pendingValue
                                    currentOperation = result.currentOperation
                                    isNewEntry = result.isNewEntry
                                }
                            )
                        }
                    }
                }

                Button(
                    onClick = {
                        val randomG = (1..50).random() * 10
                        if (currentOperation == null) {
                            pendingValue = displayValue.toLongOrNull() ?: 0L
                            currentOperation = "+"
                        }
                        displayValue = randomG.toString()
                        isNewEntry = false
                    },
                    modifier = Modifier.fillMaxWidth().height(40.dp).padding(top = 4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("G-POWER", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    } else {
        // Layout Original (Retrato)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("BRAWL MODE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                    if (deckName.isNotEmpty()) {
                        Text(
                            text = deckName.uppercase(),
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(onClick = onCardsClick) {
                    Icon(imageVector = Icons.Default.Style, contentDescription = "Ver Deck", tint = MaterialTheme.colorScheme.primary)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().height(110.dp).padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                selectedCards.forEachIndexed { index, card ->
                    val isClicked = cardClickStates[index]
                    CardSurface(
                        card = card,
                        isClicked = isClicked,
                        onClick = { if (card != null) cardClickStates[index] = !cardClickStates[index] },
                        onLongClick = { if (card != null) zoomedCard = card },
                        modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                        isEnglish = isEnglish
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth().height(80.dp).padding(vertical = 4.dp),
                color = Color.DarkGray.copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(1.dp, Color.Gray)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
                    Text(text = "G-POWER", modifier = Modifier.align(Alignment.CenterStart), color = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f), style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                    Text(text = displayValue, modifier = Modifier.align(Alignment.CenterEnd), style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold, letterSpacing = 2.sp), color = MaterialTheme.colorScheme.primary)
                }
            }

            val buttons = listOf(
                listOf("7", "8", "9", "+"),
                listOf("4", "5", "6", "-"),
                listOf("1", "2", "3", "C"),
                listOf("0", "00", "=", "⌫")
            )

            buttons.forEach { row ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    row.forEach { label ->
                        CalculatorButton(
                            label = label,
                            modifier = Modifier.weight(1f).aspectRatio(1.5f).padding(2.dp),
                            onClick = {
                                val result = handleCalculatorClick(label, displayValue, pendingValue, currentOperation, isNewEntry)
                                displayValue = result.displayValue
                                pendingValue = result.pendingValue
                                currentOperation = result.currentOperation
                                isNewEntry = result.isNewEntry
                            }
                        )
                    }
                }
            }

            Button(
                onClick = {
                    val randomG = (1..50).random() * 10
                    if (currentOperation == null) {
                        pendingValue = displayValue.toLongOrNull() ?: 0L
                        currentOperation = "+"
                    }
                    displayValue = randomG.toString()
                    isNewEntry = false
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("G-POWER", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                TextButton(onClick = onManualClick) { Text("MANUAL", color = MaterialTheme.colorScheme.primary) }
                TextButton(onClick = onBackClick) { Text(if (isEnglish) "BACK" else "VOLTAR", color = Color.Gray) }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CardSurface(
    card: BakuganCard?,
    isClicked: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier,
    isEnglish: Boolean = false
) {
    val cardColor = card?.cardColor?.color ?: Color.Gray
    Surface(
        modifier = modifier
            .fillMaxHeight()
            .combinedClickable(onClick = onClick, onLongClick = onLongClick),
        color = Color.DarkGray,
        shape = RoundedCornerShape(4.dp),
        border = BorderStroke(width = if (isClicked) 2.dp else 1.dp, color = if (isClicked) Color.White else cardColor)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (card != null) {
                CardImageOrText(card = card, isSmall = true, isEnglish = isEnglish)
                if (isClicked) Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.6f)))
            } else {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text(if (isEnglish) "Empty" else "Vazio", color = Color.Gray, fontSize = 8.sp)
                }
            }
        }
    }
}

data class CalcResult(val displayValue: String, val pendingValue: Long, val currentOperation: String?, val isNewEntry: Boolean)

fun handleCalculatorClick(label: String, currentDisplay: String, currentPending: Long, currentOp: String?, currentIsNew: Boolean): CalcResult {
    var displayValue = currentDisplay
    var pendingValue = currentPending
    var currentOperation = currentOp
    var isNewEntry = currentIsNew

    try {
        when (label) {
            in "0".."9", "00" -> {
                if (isNewEntry) {
                    displayValue = if (label == "00") "0" else label
                    isNewEntry = false
                } else {
                    if (displayValue == "0") {
                        if (label != "00") displayValue = label
                    } else {
                        if (displayValue.length < 9) displayValue += label
                    }
                }
            }
            "C" -> {
                displayValue = "0"
                pendingValue = 0L
                currentOperation = null
                isNewEntry = true
            }
            "⌫" -> {
                if (!isNewEntry && displayValue != "0") {
                    displayValue = if (displayValue.length > 1) displayValue.dropLast(1) else { isNewEntry = true; "0" }
                }
            }
            "+", "-" -> {
                val current = displayValue.toLongOrNull() ?: 0L
                if (currentOperation != null && !isNewEntry) {
                    val result = when (currentOperation) {
                        "+" -> pendingValue + current
                        "-" -> pendingValue - current
                        else -> current
                    }
                    pendingValue = result
                    displayValue = result.toString()
                } else {
                    pendingValue = current
                }
                currentOperation = label
                isNewEntry = true
            }
            "=" -> {
                val current = displayValue.toLongOrNull() ?: 0L
                val result = when (currentOperation) {
                    "+" -> pendingValue + current
                    "-" -> pendingValue - current
                    else -> current
                }
                displayValue = result.toString()
                pendingValue = result
                currentOperation = null
                isNewEntry = true
            }
        }
    } catch (e: Exception) {
        displayValue = "Err"
        isNewEntry = true
    }
    return CalcResult(displayValue, pendingValue, currentOperation, isNewEntry)
}

@Composable
fun CalculatorButton(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = when (label) {
            "+", "-", "=", "C", "⌫" -> MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
            else -> Color.DarkGray.copy(alpha = 0.5f)
        },
        border = BorderStroke(1.dp, Color.Gray.copy(alpha = 0.5f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = label, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold, fontSize = if (label.length > 1) 16.sp else 20.sp), color = if (label in listOf("+", "-", "=", "C", "⌫")) MaterialTheme.colorScheme.onPrimary else Color.White)
        }
    }
}
