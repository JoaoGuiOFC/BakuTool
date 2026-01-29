package com.example.bakumeter_simulator

import androidx.compose.ui.graphics.Color
import com.example.bakumeter_simulator.ui.theme.*

enum class CardColor(val color: Color, val displayName: String) {
    RED(CardRed, "Vermelha"),
    BLUE(CardBlue, "Azul"),
    GREEN(CardGreen, "Verde"),
    GOLD(CardGold, "Dourada"),
    SILVER(CardSilver, "Prata"),
    COPPER(CardCopper, "Cobre"),
    NONE(Color.Gray, "Nenhuma")
}

data class BakuganCard(
    val id: String,
    val name: String,
    val cardColor: CardColor,
    val imageRes: Int? = null,
    val series: String = "1/48"
) {
    val displayId: String = when {
        id.startsWith("1-") -> id.substringAfter("1-")
        series == "1/15a" || series == "1/48b" || series == "1/48c" || series == "1/48d" -> id.substringBefore("/")
        series == "PROMO" -> id
        else -> id
    }
}

object CardRepository {
    val allCards = listOf(
        // Série 1/48
        BakuganCard(id = "1-25", name = "Marucho's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_25),
        BakuganCard(id = "1-26", name = "Julie's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_26),
        BakuganCard(id = "1-27", name = "Runo's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_27),
        BakuganCard(id = "1-28", name = "Shun's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_28),
        BakuganCard(id = "1-29", name = "Masquerade's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_29),
        BakuganCard(id = "1-30", name = "Dan's Throw", cardColor = CardColor.RED, imageRes = R.drawable.card_1_30),
        BakuganCard(id = "1-31", name = "Evil Power", cardColor = CardColor.RED, imageRes = R.drawable.card_1_31),
        BakuganCard(id = "1-32", name = "Rikimaro's Surprise", cardColor = CardColor.RED, imageRes = R.drawable.card_1_32),
        BakuganCard(id = "1-33", name = "Bright Light", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_33),
        BakuganCard(id = "1-34", name = "G-Power Boost", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_34),
        BakuganCard(id = "1-35", name = "G-Power Bump", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_35),
        BakuganCard(id = "1-36", name = "Blaze", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_36),
        BakuganCard(id = "1-37", name = "Home Advantage", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_37),
        BakuganCard(id = "1-38", name = "Power from Darkness", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_38),
        BakuganCard(id = "1-39", name = "Predictable Opponent", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_39),
        BakuganCard(id = "1-40", name = "Summon Wave", cardColor = CardColor.BLUE, imageRes = R.drawable.card_1_40),
        BakuganCard(id = "1-41", name = "Pyrus", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_41),
        BakuganCard(id = "1-42", name = "Siege Switch", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_42),
        BakuganCard(id = "1-43", name = "Help From Friends", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_43),
        BakuganCard(id = "1-44", name = "Aquos", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_44),
        BakuganCard(id = "1-45", name = "Darkus", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_45),
        BakuganCard(id = "1-46", name = "Doom Card", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_46),
        BakuganCard(id = "1-47", name = "Sub Terra", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_47),
        BakuganCard(id = "1-48", name = "Haos", cardColor = CardColor.GREEN, imageRes = R.drawable.card_1_48),
        
        // Série 1/15a
        BakuganCard(id = "7/15a", name = "Try Again", cardColor = CardColor.RED, series = "1/15a", imageRes = R.drawable.card_1_7a),
        BakuganCard(id = "8/15a", name = "Mega Impact", cardColor = CardColor.BLUE, series = "1/15a", imageRes = R.drawable.card_1_8a),
        BakuganCard(id = "9/15a", name = "Circle of Fire", cardColor = CardColor.RED, series = "1/15a", imageRes = R.drawable.card_1_9a),
        BakuganCard(id = "10/15a", name = "Hot Wind", cardColor = CardColor.BLUE, series = "1/15a", imageRes = R.drawable.card_1_10a),
        BakuganCard(id = "11/15a", name = "Ventus", cardColor = CardColor.GREEN, series = "1/15a", imageRes = R.drawable.card_1_11a),
        BakuganCard(id = "12/15a", name = "Copy Cat", cardColor = CardColor.GREEN, series = "1/15a", imageRes = R.drawable.card_1_12a),
        BakuganCard(id = "13/15a", name = "Attractor", cardColor = CardColor.GREEN, series = "1/15a", imageRes = R.drawable.card_1_13a),
        BakuganCard(id = "14/15a", name = "Do Over", cardColor = CardColor.RED, series = "1/15a", imageRes = R.drawable.card_1_14a),
        BakuganCard(id = "15/15a", name = "Re-Roll", cardColor = CardColor.RED, series = "1/15a", imageRes = R.drawable.card_1_15a),

        // Série 1/48b (Série 3)
        BakuganCard(id = "25/48b", name = "Magnetic Action", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_25b),
        BakuganCard(id = "26/48b", name = "Meeting Place", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_26b),
        BakuganCard(id = "27/48b", name = "Perfect Aim", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_27b),
        BakuganCard(id = "28/48b", name = "Unexpected Guest", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_28b),
        BakuganCard(id = "29/48b", name = "Clean Slate", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_29b),
        BakuganCard(id = "30/48b", name = "A Hand Up", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_30b),
        BakuganCard(id = "31/48b", name = "Marionette", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_31b),
        BakuganCard(id = "32/48b", name = "Stuck", cardColor = CardColor.RED, series = "1/48b", imageRes = R.drawable.card_1_32b),
        BakuganCard(id = "33/48b", name = "Flash", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_33b),
        BakuganCard(id = "34/48b", name = "G-Power Bonus", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_34b),
        BakuganCard(id = "35/48b", name = "G-Power Up", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_35b),
        BakuganCard(id = "36/48b", name = "Dark Growth", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_36b),
        BakuganCard(id = "37/48b", name = "Circle of Fire", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_37b),
        BakuganCard(id = "38/48b", name = "Special Boost", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_38b),
        BakuganCard(id = "39/48b", name = "Special Crush", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_39b),
        BakuganCard(id = "40/48b", name = "Updraft", cardColor = CardColor.BLUE, series = "1/48b", imageRes = R.drawable.card_1_40b),
        BakuganCard(id = "41/48b", name = "Aquos 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_41b),
        BakuganCard(id = "42/48b", name = "Haos 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_42b),
        BakuganCard(id = "43/48b", name = "Preyas Switch", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_43b),
        BakuganCard(id = "44/48b", name = "Tigrerra", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_44b),
        BakuganCard(id = "45/48b", name = "Darkus 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_45b),
        BakuganCard(id = "46/48b", name = "Pyrus 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_46b),
        BakuganCard(id = "47/48b", name = "Sub Terra 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_47b),
        BakuganCard(id = "48/48b", name = "Ventus 2", cardColor = CardColor.GREEN, series = "1/48b", imageRes = R.drawable.card_1_48b),

        // Série 1/48c
        BakuganCard(id = "25/48c", name = "Runo's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_25c),
        BakuganCard(id = "26/48c", name = "Masquerade's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_26c),
        BakuganCard(id = "27/48c", name = "Marucho's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_27c),
        BakuganCard(id = "28/48c", name = "Julie's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_28c),
        BakuganCard(id = "29/48c", name = "Stealin'", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_29c),
        BakuganCard(id = "30/48c", name = "Combo Battle", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_30c),
        BakuganCard(id = "31/48c", name = "Shun's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_31c),
        BakuganCard(id = "32/48c", name = "Dan's Launcher", cardColor = CardColor.RED, series = "1/48c", imageRes = R.drawable.card_1_32c),
        BakuganCard(id = "33/48c", name = "Darkfire Color Shift", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_33c),
        BakuganCard(id = "34/48c", name = "Lightwind Color Shift", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_33c),
        BakuganCard(id = "35/48c", name = "Brushfire", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_35c),
        BakuganCard(id = "36/48c", name = "G-Power Increase", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_36c),
        BakuganCard(id = "37/48c", name = "Triangle of Power", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_37c),
        BakuganCard(id = "38/48c", name = "Power Triangle", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_38c),
        BakuganCard(id = "39/48c", name = "Special Bump", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_39c),
        BakuganCard(id = "40/48c", name = "Special Boost", cardColor = CardColor.BLUE, series = "1/48c", imageRes = R.drawable.card_1_40c),
        BakuganCard(id = "41/48c", name = "Touch with Fire", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_41c),
        BakuganCard(id = "42/48c", name = "Flowing Waters", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_42c),
        BakuganCard(id = "43/48c", name = "See the Light", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_43c),
        BakuganCard(id = "44/48c", name = "Darkness to Victory", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_44c),
        BakuganCard(id = "45/48c", name = "Strong Winds Blow", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_45c),
        BakuganCard(id = "46/48c", name = "Ground", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_46c),
        BakuganCard(id = "47/48c", name = "Bee Striker", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_47c),
        BakuganCard(id = "48/48c", name = "Tentaclear", cardColor = CardColor.GREEN, series = "1/48c", imageRes = R.drawable.card_1_48c),

        // Série 1/48d
        BakuganCard(id = "25/48d", name = "Minefield", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_25d),
        BakuganCard(id = "26/48d", name = "Brainwash", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_26d),
        BakuganCard(id = "27/48d", name = "Distraction", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_27d),
        BakuganCard(id = "28/48d", name = "Go For Perfect", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_28d),
        BakuganCard(id = "29/48d", name = "Take Two", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_29d),
        BakuganCard(id = "30/48d", name = "Mirage", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_30d),
        BakuganCard(id = "31/48d", name = "Restock", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_31d),
        BakuganCard(id = "32/48d", name = "Learn From Experience", cardColor = CardColor.RED, series = "1/48d", imageRes = R.drawable.card_1_32d),
        BakuganCard(id = "33/48d", name = "The Glow", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_33d),
        BakuganCard(id = "34/48d", name = "The Shadow", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_34d),
        BakuganCard(id = "35/48d", name = "The Gust", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_35d),
        BakuganCard(id = "36/48d", name = "Big Brawl", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_36d),
        BakuganCard(id = "37/48d", name = "Pit Fight", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_37d),
        BakuganCard(id = "38/48d", name = "Color Shift", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_38d),
        BakuganCard(id = "39/48d", name = "Late Surge", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_39d),
        BakuganCard(id = "40/48d", name = "Get It Right Next Time", cardColor = CardColor.BLUE, series = "1/48d", imageRes = R.drawable.card_1_40d),
        BakuganCard(id = "41/48d", name = "Earth Shutdown", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_41d),
        BakuganCard(id = "42/48d", name = "Fire Shutdown", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_42d),
        BakuganCard(id = "43/48d", name = "Water Shutdown", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_43d),
        BakuganCard(id = "44/48d", name = "Wind Shutdown", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_44d),
        BakuganCard(id = "45/48d", name = "Lars Lion", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_45d),
        BakuganCard(id = "46/48d", name = "Light Shutdown", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_46d),
        BakuganCard(id = "47/48d", name = "Color Swap", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_47d),
        BakuganCard(id = "48/48d", name = "The Right Tool for the Job", cardColor = CardColor.GREEN, series = "1/48d", imageRes = R.drawable.card_1_48d),

        // PROMOCIONAIS
        BakuganCard(id = "BACN-1", name = "Darkness to Victory", cardColor = CardColor.RED, series = "PROMO", imageRes = R.drawable.card_promo_1_bacn),
        BakuganCard(id = "BA01", name = "Legends of Fire", cardColor = CardColor.RED, series = "PROMO", imageRes = R.drawable.card_promo_1_ba1),
        BakuganCard(id = "BA02", name = "Legends of Darkness", cardColor = CardColor.RED, series = "PROMO", imageRes = R.drawable.card_promo_1_ba2),
        BakuganCard(id = "BA03", name = "Legends of Wind", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba3),
        BakuganCard(id = "BA04", name = "Legends of Light", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba4),
        BakuganCard(id = "BA05", name = "Legends of Water", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba5),
        BakuganCard(id = "BA06", name = "Legends of Earth", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba6),
        BakuganCard(id = "BA07", name = "Teamwork", cardColor = CardColor.GREEN, series = "PROMO", imageRes = R.drawable.card_promo_1_ba7),
        BakuganCard(id = "BA08", name = "Villains", cardColor = CardColor.GREEN, series = "PROMO", imageRes = R.drawable.card_promo_1_ba8),
        BakuganCard(id = "BA09", name = "Earth-Power Boost", cardColor = CardColor.GREEN, series = "PROMO", imageRes = R.drawable.card_promo_1_ba9),
        BakuganCard(id = "BA10", name = "Sun-Power Boost", cardColor = CardColor.GREEN, series = "PROMO", imageRes = R.drawable.card_promo_1_ba10),
        BakuganCard(id = "BA11", name = "Water-Power Boost", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_lost),
        BakuganCard(id = "BA12", name = "Wind-Power Boost", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba12),
        BakuganCard(id = "BA13", name = "Gus's Guns", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba13),
        BakuganCard(id = "BA14", name = "Ice Flame", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba14),
        BakuganCard(id = "BA17", name = "Wind-Power Boost", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba17),
        BakuganCard(id = "BA18", name = "Keel Mermaid", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba18),
        BakuganCard(id = "BA19", name = "Dark-Power Boost", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba19),
        BakuganCard(id = "BA20", name = "Fire-Power Boost", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_ba20),
        
        // PROMOCIONAIS McDONALD'S
        BakuganCard(id = "1/18McD", name = "Ventus Scream", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_1mcd),
        BakuganCard(id = "2/18McD", name = "Skyress Charge", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_2mcd),
        BakuganCard(id = "3/18McD", name = "Oberon Rescue", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_3mcd),
        BakuganCard(id = "4/18McD", name = "Gorem Recharge", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_4mcd),
        BakuganCard(id = "5/18McD", name = "Julie's Charge", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_5mcd),
        BakuganCard(id = "6/18McD", name = "Cycloid Rescue", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_6mcd),
        BakuganCard(id = "7/18McD", name = "Dragonoid Scream", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_7mcd),
        BakuganCard(id = "8/18McD", name = "Dragonoid Charge", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_8mcd),
        BakuganCard(id = "9/18McD", name = "Naga Rundown", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_9mcd),
        BakuganCard(id = "10/18McD", name = "Hydranoid Scream", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_10mcd),
        BakuganCard(id = "11/18McD", name = "Masquerade Charge", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_11mcd),
        BakuganCard(id = "12/18McD", name = "Reaper Burndown", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_12mcd),
        BakuganCard(id = "13/18McD", name = "Falconeer Scream", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_13mcd),
        BakuganCard(id = "14/18McD", name = "Alice's Surprise", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_14mcd),
        BakuganCard(id = "15/18McD", name = "Boost All", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_15mcd),
        BakuganCard(id = "16/18McD", name = "Griffon Scream", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_16mcd),
        BakuganCard(id = "17/18McD", name = "Hal-G's Surprise", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_17mcd),
        BakuganCard(id = "18/18McD", name = "Rising Tide", cardColor = CardColor.BLUE, series = "PROMO", imageRes = R.drawable.card_promo_1_18mcd)
    )
}
