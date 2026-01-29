package com.example.bakumeter_simulator

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class RuleData(val title: String, val content: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManualScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    isEnglish: Boolean = false
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    val rules = if (isEnglish) listOf(
        RuleData(
            "BASIC SETUP (MANDATORY)",
            "To start a match, each player must have:\n\n" +
                    "3 Bakugan\n" +
                    "• Can be the same or different attributes\n\n" +
                    "3 Gate Cards\n" +
                    "• 1 Gold\n" +
                    "• 1 Silver\n" +
                    "• 1 Copper\n\n" +
                    "3 Ability Cards\n" +
                    "• 1 Red\n" +
                    "• 1 Blue\n" +
                    "• 1 Green"
        ),
        RuleData(
            "OPTIONAL ITEMS",
            "Support Items (max. 2 total)\n" +
                    "A player can use up to 2 support items, chosen from:\n" +
                    "• Mechtogan\n" +
                    "• Mechtogan Titan\n" +
                    "• Mobile Assault\n" +
                    "• Battle Gear\n" +
                    "• Trap\n\n" +
                    "Rule: Only 1 support item can be used per battle (per Gate Card)\n\n" +
                    "Independent Items (do not count as support)\n" +
                    "• Up to 3 BakuNano, in any attribute combination\n" +
                    "• BakuMeter / Gauntlets\n\n" +
                    "These items do not count towards the support item limit and can be used according to their specific rules."
        ),
        RuleData(
            "CARD TYPES",
            "Gate Cards\n" +
                    "• Metal cards placed on the field\n" +
                    "• Activate when two opposing Bakugan land on them\n" +
                    "• G-Power bonus is applied only at the end of the battle\n\n" +
                    "Ability Cards\n" +
                    "• Cards used during the battle\n" +
                    "• Each card can be used only once per game\n" +
                    "• Normally affect only the player's Bakugan\n" +
                    "• Some require a minimum Power Level"
        ),
        RuleData(
            "HOW BATTLE WORKS",
            "1. Two Bakugan from different players land on the same Gate Card\n" +
                    "2. The Gate Card is revealed\n" +
                    "3. The player who landed last starts the use of abilities\n" +
                    "4. Players alternate using Ability Cards\n" +
                    "5. Final G-Power of each Bakugan is summed\n\n" +
                    "If a Bakugan opens outside the card but was activated by it, it counts as valid."
        ),
        RuleData(
            "SPECIAL CONDITIONS",
            "BakuCrystal\n" +
                    "At the start of battle:\n" +
                    "• Automatically copies the opponent's attribute\n" +
                    "• If both use BakuCrystal: Each player chooses the attribute\n" +
                    "• Functions as Clear Bakugan and counts as Special Treatment\n\n" +
                    "BakuLyte / BakuNeon / BakuSolar / Translucent\n" +
                    "At the start of battle, the owner can:\n" +
                    "• Keep the original attribute or copy the opponent's attribute\n" +
                    "• Count as Special Treatment\n\n" +
                    "BakuMutation\n" +
                    "• At the start of battle, can copy the opponent's attribute only if the opponent's Bakugan is a Special Treatment\n" +
                    "• Otherwise, keeps original attribute\n\n" +
                    "Light Up Bakugan\n" +
                    "• Have LEDs that light up when entering battle\n" +
                    "• No extra bonuses\n" +
                    "• Function as normal Bakugan\n" +
                    "• Count as Special Treatment / Special Attack and can activate cards affecting special Bakugan"
        ),
        RuleData(
            "POWER LEVEL AND VICTORY",
            "Power Level = total Gate Cards already won by both players\n\n" +
                    "Example: You won 1 and the opponent won 1 → Power Level = 2\n\n" +
                    "Victory Conditions:\n" +
                    "• The Bakugan with higher G-Power wins the battle\n" +
                    "• In case of a tie, the one who landed first on the Gate Card wins\n" +
                    "• The winner takes the Gate Card as a point\n" +
                    "• The match is won by the first to collect 3 Gate Cards"
        )
    ) else listOf(
        RuleData(
            "Configuração básica (obrigatória)",
            "Para iniciar uma partida, cada jogador deve ter:\n\n" +
                    "3 Bakugan\n" +
                    "• Podem ser iguais ou de atributos diferentes\n\n" +
                    "3 Gate Cards (Cartas de portal)\n" +
                    "• 1 Gold (Dourada)\n" +
                    "• 1 Silver (Prata)\n" +
                    "• 1 Copper (Cobre)\n\n" +
                    "3 Ability Cards (Cartas de habilidade)\n" +
                    "• 1 Vermelha (Red)\n" +
                    "• 1 Azul (Blue)\n" +
                    "• 1 Verde (Green)"
        ),
        RuleData(
            "Itens opcionais",
            "Itens de suporte (máx. 2 no total)\n" +
                    "O jogador pode usar até 2 itens de suporte, escolhidos entre:\n" +
                    "• Mechtogan\n" +
                    "• Mechtogan Titan\n" +
                    "• Mobile Assault\n" +
                    "• Battle Gear\n" +
                    "• Trap\n\n" +
                    "Regra: Apenas 1 item de suporte pode ser usado por batalha (por Gate Card)\n\n" +
                    "Itens independentes (não contam como suporte)\n" +
                    "• Até 3 BakuNano, em qualquer combinação de atributo\n" +
                    "• BakuMeter / Gauntlets\n\n" +
                    "Estes itens não entram no limite de itens de suporte e podem ser usados conforme suas regras específicas."
        ),
        RuleData(
            "Tipos de carta",
            "Gate Cards\n" +
                    "• Cartas metálicas colocadas no campo\n" +
                    "• Ativam quando dois Bakugan adversários param sobre elas\n" +
                    "• O bônus de G-Power é aplicado apenas no final da batalha\n\n" +
                    "Ability Cards\n" +
                    "• Cartas usadas durante a batalha\n" +
                    "• Cada carta pode ser usada apenas uma vez por jogo\n" +
                    "• Normalmente afetam somente o Bakugan do jogador\n" +
                    "• Algumas exigem um Power Level mínimo"
        ),
        RuleData(
            "Como funciona a batalha",
            "1. Dois Bakugan de jogadores diferentes param na mesma Gate Card\n" +
                    "2. A Gate Card é revelada\n" +
                    "3. O jogador que caiu por último inicia o uso de habilidades\n" +
                    "4. Os jogadores alternam o uso de Ability Cards\n" +
                    "5. Soma-se o G-Power final de cada Bakugan\n\n" +
                    "Se um Bakugan abrir fora da carta, mas foi ativado por ela, ele conta como válido."
        ),
        RuleData(
            "Condições especiais",
            "BakuCrystal\n" +
                    "No início da batalha:\n" +
                    "• Copia automaticamente o atributo do oponente\n" +
                    "• Se ambos usarem BakuCrystal: Cada jogador escolhe o atributo\n" +
                    "• Funciona como Bakugan Clear e conta como Special Treatment\n\n" +
                    "BakuLyte / BakuNeon / BakuSolar / Translucent\n" +
                    "No início da batalha, o dono pode:\n" +
                    "• Manter o atributo original ou copiar o atributo do oponente\n" +
                    "• Contam como Special Treatment\n\n" +
                    "BakuMutation\n" +
                    "• No início da batalha, pode copiar o atributo do oponente somente se o Bakugan adversário for um Special Treatment\n" +
                    "• Caso contrário, mantém o atributo original\n\n" +
                    "Light Up Bakugan\n" +
                    "• Possuem LEDs que acendem ao entrar em batalha\n" +
                    "• Não recebem bônus extras\n" +
                    "• Funcionam como Bakugan normal\n" +
                    "• Contam como Special Treatment / Special Attack e podem ativar cartas que afetem Bakugan especiais"
        ),
        RuleData(
            "Power level e vitória",
            "Power Level = total de Gate Cards já vencidas por ambos os jogadores\n\n" +
                    "Exemplo: Você venceu 1 e o oponente venceu 1 → Power Level = 2\n\n" +
                    "Condições de vitória:\n" +
                    "• O Bakugan com maior G-Power vence a batalha\n" +
                    "• Em caso de empate, vence quem chegou primeiro na Gate Card\n" +
                    "• O vencedor fica com a Gate Card como ponto\n" +
                    "• Vence o jogo quem conquistar 3 Gate Cards"
        )
    )

    Scaffold(
        modifier = modifier,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (isEnglish) "GAME RULES" else "Regras do jogo", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = if (isEnglish) "Back" else "Voltar",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(padding)
        ) {
            if (isLandscape) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(rules) { rule ->
                        ExpandableRuleSection(rule.title, rule.content)
                    }
                    item { CreditsSection(isEnglish) }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(rules) { rule ->
                        ExpandableRuleSection(rule.title, rule.content)
                    }
                    item { CreditsSection(isEnglish) }
                    item { Spacer(modifier = Modifier.height(32.dp)) }
                }
            }
        }
    }
}

@Composable
fun CreditsSection(isEnglish: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
            .background(Color.DarkGray.copy(alpha = 0.3f), MaterialTheme.shapes.medium)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = if (isEnglish) "CREDITS" else "CRÉDITOS",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        CreditItem(
            if (isEnglish) "Arts & Cards" else "Artes e Cartas",
            "bakugan.wiki/wiki/Card_series_in_Bakugan_Battle_Brawlers"
        )
        CreditItem(
            if (isEnglish) "Rules Source" else "Fonte das Regras",
            "web.archive.org/web/20160307195748/bakugan.com/gameplay/faqs"
        )
        CreditItem(
            if (isEnglish) "Development" else "Programação e Geral",
            if (isEnglish) "João Guilherme & AI Assistant" else "João Guilherme e Assistente IA"
        )

        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Bakugan © Spin Master Ltd. All rights reserved. This is a fan-made project for simulation purposes.",
            style = MaterialTheme.typography.labelSmall,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp
        )
    }
}

@Composable
fun CreditItem(title: String, content: String) {
    Column(
        modifier = Modifier.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
        Text(content, color = Color.LightGray, fontSize = 10.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun ExpandableRuleSection(title: String, content: String) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.DarkGray.copy(alpha = 0.2f), MaterialTheme.shapes.medium)
            .clickable { expanded = !expanded }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                fontSize = 14.sp
            )
            Icon(
                imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = Color.Gray
            )
        }
        
        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.LightGray,
                    lineHeight = 20.sp,
                    fontSize = 13.sp
                )
            }
        }
    }
}
