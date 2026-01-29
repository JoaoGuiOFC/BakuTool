package com.example.bakumeter_simulator

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import com.example.bakumeter_simulator.ui.theme.BakuganAttribute

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun CardsScreen(
    onBackClick: () -> Unit = {},
    selectedCards: MutableList<BakuganCard?> = remember { mutableStateListOf(null, null, null) },
    preferenceManager: PreferenceManager? = null,
    activeDeckIndex: Int = 0,
    onDeckChange: (Int) -> Unit = {},
    isEnglish: Boolean = false,
    onCardSelect: (Int, BakuganCard?) -> Unit = { _, _ -> }
) {
    var searchQuery by remember { mutableStateOf("") }
    var zoomedCard by remember { mutableStateOf<BakuganCard?>(null) }
    var selectedColorFilter by remember { mutableStateOf<CardColor?>(null) }
    var showOnlyFavorites by remember { mutableStateOf(false) }
    
    var showRenameDialog by remember { mutableStateOf(false) }
    var newDeckName by remember { mutableStateOf("") }
    
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    
    val favoriteIds = remember { mutableStateListOf<String>().apply { 
        addAll(preferenceManager?.getFavorites() ?: emptySet()) 
    } }

    val cardList = CardRepository.allCards
    
    // Estados para as Temporadas
    var bbbExpanded by remember { mutableStateOf(true) } // Aberto por padrão
    var nvExpanded by remember { mutableStateOf(false) }

    // Estados para as Séries internas
    val seriesExpandedStates = remember { mutableStateMapOf<String, Boolean>().apply {
        cardList.map { it.series }.distinct().forEach { put(it, false) }
    } }

    val filteredCardList = remember(searchQuery, cardList, selectedColorFilter, showOnlyFavorites, favoriteIds.toList()) {
        cardList.filter { card ->
            (searchQuery.isBlank() || card.id.contains(searchQuery, ignoreCase = true) || card.name.contains(searchQuery, ignoreCase = true)) &&
            (selectedColorFilter == null || card.cardColor == selectedColorFilter) &&
            (!showOnlyFavorites || favoriteIds.contains(card.id))
        }
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false },
            title = { Text(if (isEnglish) "Rename Deck" else "Renomear deck") },
            text = {
                OutlinedTextField(
                    value = newDeckName,
                    onValueChange = { newDeckName = it },
                    label = { Text(if (isEnglish) "Deck Name" else "Nome do deck") },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    preferenceManager?.saveDeckName(activeDeckIndex, newDeckName)
                    showRenameDialog = false
                }) {
                    Text(if (isEnglish) "SAVE" else "SALVAR")
                }
            },
            dismissButton = {
                TextButton(onClick = { showRenameDialog = false }) {
                    Text(if (isEnglish) "CANCEL" else "CANCELAR")
                }
            }
        )
    }

    if (zoomedCard != null) {
        val isFav = favoriteIds.contains(zoomedCard!!.id)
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {
                            if (isFav) {
                                favoriteIds.remove(zoomedCard!!.id)
                            } else {
                                favoriteIds.add(zoomedCard!!.id)
                            }
                            preferenceManager?.saveFavorites(favoriteIds.toSet())
                        }) {
                            Icon(
                                imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = if (isFav) Color.Red else Color.Gray
                            )
                        }
                        
                        Text(
                            text = zoomedCard!!.name.uppercase(),
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        
                        IconButton(onClick = { zoomedCard = null }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                        }
                    }
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.72f)
                            .background(Color.Black, RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        CardImageOrText(card = zoomedCard!!, isSmall = false, isZoomed = true, isEnglish = isEnglish)
                    }
                    
                    TextButton(
                        onClick = { zoomedCard = null },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(if (isEnglish) "BACK" else "Voltar", color = zoomedCard!!.cardColor.color)
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (isEnglish) "Collection" else "Coleção", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showOnlyFavorites = !showOnlyFavorites }) {
                        Icon(
                            imageVector = if (showOnlyFavorites) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Filter Favorites",
                            tint = if (showOnlyFavorites) Color.Red else Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Sidebar Esquerda (Deck e Filtros) na Horizontal
            if (isLandscape) {
                Column(
                    modifier = Modifier
                        .width(240.dp)
                        .fillMaxHeight()
                        .padding(16.dp)
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                        .padding(8.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        if (isEnglish) "My decks" else "Meus decks",
                        color = Color.Gray,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        repeat(3) { index ->
                            val deckName = preferenceManager?.getDeckName(index) ?: "D${index + 1}"
                            val isSelected = activeDeckIndex == index
                            
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(32.dp)
                                    .background(
                                        if (isSelected) MaterialTheme.colorScheme.primary else Color.DarkGray,
                                        RoundedCornerShape(4.dp)
                                    )
                                    .combinedClickable(
                                        onClick = { onDeckChange(index) },
                                        onLongClick = {
                                            newDeckName = deckName
                                            onDeckChange(index)
                                            showRenameDialog = true
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    deckName.take(3).uppercase(),
                                    color = if (isSelected) Color.Black else Color.White,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val currentDeckName = preferenceManager?.getDeckName(activeDeckIndex) ?: "Deck"
                        Text(
                            if (isEnglish) currentDeckName else currentDeckName.lowercase().replaceFirstChar { it.uppercase() },
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                newDeckName = preferenceManager?.getDeckName(activeDeckIndex) ?: ""
                                showRenameDialog = true
                            },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(Icons.Default.Edit, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        repeat(3) { index ->
                            val card = selectedCards.getOrNull(index)
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(0.7f)
                                    .background(Color.DarkGray, RoundedCornerShape(4.dp))
                                    .border(1.dp, card?.cardColor?.color ?: Color.Gray, RoundedCornerShape(4.dp))
                                    .combinedClickable(
                                        onClick = { onCardSelect(index, null) },
                                        onLongClick = { if (card != null) zoomedCard = card }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (card != null) {
                                    CardImageOrText(card = card, isSmall = true, isEnglish = isEnglish)
                                } else {
                                    Text("...", color = Color.Gray, fontSize = 10.sp)
                                }
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text(if (isEnglish) "Search..." else "Buscar...", color = Color.Gray, fontSize = 12.sp) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(18.dp)) },
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = MaterialTheme.colorScheme.onBackground,
                            unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = Color.Gray
                        )
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(if (isEnglish) "Filters" else "Filtros", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        FilterChip(
                            selected = selectedColorFilter == null,
                            onClick = { selectedColorFilter = null },
                            label = { Text(if (isEnglish) "All" else "Tudo", fontSize = 10.sp) },
                            modifier = Modifier.height(32.dp)
                        )
                        CardColor.values().filter { it != CardColor.NONE && it != CardColor.GOLD && it != CardColor.SILVER && it != CardColor.COPPER }.forEach { color ->
                            FilterChip(
                                selected = selectedColorFilter == color,
                                onClick = { selectedColorFilter = color },
                                label = { Text(if (isEnglish) color.name else color.displayName, fontSize = 10.sp) },
                                modifier = Modifier.height(32.dp)
                            )
                        }
                    }
                }
            }

            // Área Principal das Cartas
            Column(modifier = Modifier.weight(1f)) {
                if (!isLandscape) {
                    // Barra de seleção de Deck
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        repeat(3) { index ->
                            val deckName = preferenceManager?.getDeckName(index) ?: "D${index + 1}"
                            val isSelected = activeDeckIndex == index
                            FilterChip(
                                selected = isSelected,
                                onClick = { onDeckChange(index) },
                                label = { Text(deckName) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Nome do Deck e Edição
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val currentDeckName = preferenceManager?.getDeckName(activeDeckIndex) ?: "Meu deck"
                        Text(
                            if (isEnglish) currentDeckName else currentDeckName.lowercase().replaceFirstChar { it.uppercase() },
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = {
                            newDeckName = preferenceManager?.getDeckName(activeDeckIndex) ?: ""
                            showRenameDialog = true
                        }) {
                            Icon(Icons.Default.Edit, contentDescription = null, tint = Color.Gray)
                        }
                    }
                    
                    // Deck Atual (Sempre visível)
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        repeat(3) { index ->
                            val card = selectedCards.getOrNull(index)
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .aspectRatio(0.7f)
                                    .padding(4.dp)
                                    .background(Color.DarkGray, RoundedCornerShape(8.dp))
                                    .border(2.dp, card?.cardColor?.color ?: Color.Gray, RoundedCornerShape(8.dp))
                                    .combinedClickable(
                                        onClick = { onCardSelect(index, null) },
                                        onLongClick = { if (card != null) zoomedCard = card }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (card != null) {
                                    CardImageOrText(card = card, isSmall = true, isEnglish = isEnglish)
                                } else {
                                    Text(if (isEnglish) "Empty" else "Vazio", color = Color.Gray, fontSize = 10.sp)
                                }
                            }
                        }
                    }

                    HorizontalDivider(modifier = Modifier.padding(top = 16.dp, start = 16.dp, end = 16.dp, bottom = 8.dp), color = Color.DarkGray)

                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        placeholder = { Text(if (isEnglish) "Search..." else "Pesquisar...", color = Color.Gray, fontSize = 14.sp) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    LazyRow(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(selected = selectedColorFilter == null, onClick = { selectedColorFilter = null }, label = { Text(if (isEnglish) "All" else "Todas") })
                        }
                        CardColor.values().filter { it != CardColor.NONE && it != CardColor.GOLD && it != CardColor.SILVER && it != CardColor.COPPER }.forEach { color ->
                            item {
                                FilterChip(selected = selectedColorFilter == color, onClick = { selectedColorFilter = color }, label = { Text(if (isEnglish) color.name else color.displayName) })
                            }
                        }
                    }
                }

                // Agrupa as cartas da Temporada 1 (Battle Brawlers)
                val bbbCardsBySeries = filteredCardList.filter { it.series != "PROMO" }
                    .groupBy { it.series }
                    .toList()
                    .sortedBy { it.first }
                
                val promoCards = filteredCardList.filter { it.series == "PROMO" }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(if (isLandscape) 5 else 3),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(12.dp)
                ) {
                    // SEÇÃO 1: BAKUGAN: BATTLE BRAWLERS (TEMPORADA 1)
                    item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                        SeasonHeader(
                            title = "BAKUGAN: BATTLE BRAWLERS",
                            isExpanded = bbbExpanded,
                            onToggle = { bbbExpanded = !bbbExpanded }
                        )
                    }
                    
                    if (bbbExpanded) {
                        // Séries Internas da Season 1
                        bbbCardsBySeries.forEach { (series, cards) ->
                            val isExpanded = seriesExpandedStates[series] ?: false
                            item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                                ExpandableSeriesHeader(
                                    series = if (isEnglish) "Series $series" else "Série $series",
                                    count = cards.size,
                                    isExpanded = isExpanded,
                                    isEnglish = isEnglish,
                                    onToggle = { seriesExpandedStates[series] = !isExpanded },
                                    isInternal = true
                                )
                            }
                            if (isExpanded) {
                                items(cards) { card ->
                                    val isSelected = selectedCards.any { it?.id == card.id }
                                    CardItem(
                                        card = card,
                                        isSelected = isSelected,
                                        isFavorite = favoriteIds.contains(card.id),
                                        isEnglish = isEnglish,
                                        onClick = {
                                            if (isSelected) {
                                                val index = selectedCards.indexOfFirst { it?.id == card.id }
                                                if (index != -1) onCardSelect(index, null)
                                            } else {
                                                val emptyIndex = selectedCards.indexOf(null)
                                                if (emptyIndex != -1) onCardSelect(emptyIndex, card)
                                            }
                                        },
                                        onLongClick = { zoomedCard = card }
                                    )
                                }
                            }
                        }

                        // PROMOCIONAIS da Season 1 (Sempre no fim da lista da temporada)
                        if (promoCards.isNotEmpty()) {
                            val promoExpanded = seriesExpandedStates["PROMO"] ?: false
                            item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                                ExpandableSeriesHeader(
                                    series = if (isEnglish) "PROMO" else "PROMOCIONAIS",
                                    count = promoCards.size,
                                    isExpanded = promoExpanded,
                                    isEnglish = isEnglish,
                                    onToggle = { seriesExpandedStates["PROMO"] = !promoExpanded },
                                    isInternal = true
                                )
                            }
                            if (promoExpanded) {
                                item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                                    Text(
                                        text = if (isEnglish) 
                                            "* Some promo cards are extremely powerful or game-breaking. Validate use with your opponent." 
                                            else "* Muitas cartas promo são desequilibradas ou inusáveis. Valide o uso com seu oponente.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontStyle = FontStyle.Italic,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        fontSize = 11.sp
                                    )
                                }
                                items(promoCards) { card ->
                                    val isSelected = selectedCards.any { it?.id == card.id }
                                    CardItem(
                                        card = card,
                                        isSelected = isSelected,
                                        isFavorite = favoriteIds.contains(card.id),
                                        isEnglish = isEnglish,
                                        onClick = {
                                            if (isSelected) {
                                                val index = selectedCards.indexOfFirst { it?.id == card.id }
                                                if (index != -1) onCardSelect(index, null)
                                            } else {
                                                val emptyIndex = selectedCards.indexOf(null)
                                                if (emptyIndex != -1) onCardSelect(emptyIndex, card)
                                            }
                                        },
                                        onLongClick = { zoomedCard = card }
                                    )
                                }
                            }
                        }
                    }

                    // SEÇÃO 2: NEW VESTROIA
                    item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                        SeasonHeader(
                            title = "BAKUGAN: NEW VESTROIA",
                            isExpanded = nvExpanded,
                            onToggle = { nvExpanded = !nvExpanded }
                        )
                    }

                    if (nvExpanded) {
                        item(span = { GridItemSpan(if (isLandscape) 5 else 3) }) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 40.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isEnglish) "COMING SOON" else "EM BREVE",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = Color.Gray,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 2.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SeasonHeader(title: String, isExpanded: Boolean, onToggle: () -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 4.dp)
            .clickable { onToggle() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                letterSpacing = 1.sp
            )
            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun ExpandableSeriesHeader(
    series: String, 
    count: Int, 
    isExpanded: Boolean, 
    isEnglish: Boolean, 
    onToggle: () -> Unit,
    isInternal: Boolean = false
) {
    Surface(
        color = if (isInternal) Color.DarkGray.copy(alpha = 0.3f) else Color.DarkGray.copy(alpha = 0.2f),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 12.dp) // Mais recuo para parecer interno
            .clickable { onToggle() }
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Gray,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = series,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
            if (count > 0) {
                Text(
                    text = if (isEnglish) "$count cards" else "$count cartas",
                    color = Color.Gray,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CardItem(card: BakuganCard, isSelected: Boolean, isFavorite: Boolean, isEnglish: Boolean, onClick: () -> Unit, onLongClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(4.dp)
            .aspectRatio(0.7f)
            .combinedClickable(
                onClick = onClick,
                onLongClick = onLongClick
            ),
        color = Color(0xFF222222),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) Color.White else card.cardColor.color
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            CardImageOrText(card = card, isSmall = false, isEnglish = isEnglish)
            
            if (isFavorite) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.Red.copy(alpha = 0.8f),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp)
                        .size(16.dp)
                )
            }

            if (isSelected) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.6f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CardImageOrText(card: BakuganCard, isSmall: Boolean, isEnglish: Boolean, isZoomed: Boolean = false) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        if (card.imageRes != null && card.imageRes != 0) {
            AsyncImage(
                model = card.imageRes,
                contentDescription = card.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = if (isZoomed) ContentScale.Fit else ContentScale.Crop,
                filterQuality = FilterQuality.High
            )

            // Especial para BA11
            if (card.id == "BA11") {
                if (isZoomed) {
                    // Efeito no Zoom
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.4f))
                            .padding(12.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = if (isEnglish) "EFFECT:" else "EFEITO:",
                            color = card.cardColor.color,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Play during a battle if your opponent's printed G-Power is at least 150 higher than yours. Your Bakugan gains G-Power based on its Attribute.",
                            color = Color.White,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 18.sp,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            BonusIconItem(BakuganAttribute.AQUOS, "+300")
                            BonusIconItem(BakuganAttribute.SUBTERRA, "+200")
                            BonusIconItem(BakuganAttribute.DARKUS, "+250")
                        }
                    }
                } else {
                    // Nome e ID na Miniatura (Melhor legibilidade)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f)) // Fundo mais escuro para contraste
                            .padding(4.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = card.displayId,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = if(isSmall) 9.sp else 14.sp
                        )
                        Text(
                            text = card.name,
                            color = Color.White, // Mudado de Gray para White para legibilidade
                            fontSize = if(isSmall) 6.sp else 10.sp,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        } else {
            // Cartas sem imagem
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(12.dp)
                    .then(if (isZoomed) Modifier.verticalScroll(rememberScrollState()) else Modifier),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = card.displayId,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = if(isSmall) 10.sp else 24.sp
                )
                Text(
                    text = card.name,
                    color = Color.Gray,
                    fontSize = if(isSmall) 7.sp else 14.sp,
                    textAlign = TextAlign.Center
                )
                if (isZoomed) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (isEnglish) "IMAGE UNAVAILABLE" else "IMAGEM INDISPONÍVEL",
                        color = Color.Gray,
                        fontSize = 10.sp,
                        fontStyle = FontStyle.Italic
                    )
                }
            }
        }
    }
}

@Composable
fun BonusIconItem(attribute: BakuganAttribute, bonus: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = attribute.iconRes),
            contentDescription = null,
            modifier = Modifier.size(24.dp)
        )
        Text(text = bonus, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 10.sp)
    }
}
