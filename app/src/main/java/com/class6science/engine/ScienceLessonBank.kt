package com.class6science.engine

import com.class6science.domain.model.ScienceCategory
import com.class6science.domain.model.ScienceLesson

object ScienceLessonBank {

    val all: List<ScienceLesson> = listOf(
        lesson(1, "Food Components", ScienceCategory.LIFE, "🥗", "🍎",
            listOf(
                "Food gives us energy and helps us grow.",
                "Carbohydrates give energy; proteins build muscles.",
                "Fats store energy; vitamins and minerals keep us healthy.",
                "A balanced diet has grains, pulses, fruits, and vegetables.",
                "Eating variety keeps our body strong."
            ),
            "Which nutrient helps build muscles?",
            listOf("Proteins", "Only sugar", "Only water", "Air"), 0),
        lesson(2, "Separation Methods", ScienceCategory.MATTER, "🔬", "🧪",
            listOf(
                "Substances in a mixture can be separated by different methods.",
                "Handpicking removes stones from rice.",
                "Filtration separates insoluble solids from liquids.",
                "Evaporation gets salt from salt water.",
                "Choosing the right method depends on the mixture."
            ),
            "Which method separates salt from salt water?",
            listOf("Evaporation", "Handpicking", "Using a magnet", "Colouring"), 0),
        lesson(3, "Changes Around Us", ScienceCategory.MATTER, "🔄", "⚗️",
            listOf(
                "Some changes can be reversed, like melting ice.",
                "Some changes cannot be reversed, like burning wood.",
                "Rusting of iron is a slow chemical change.",
                "Curdling of milk is another change we see at home.",
                "Scientists observe changes to understand materials."
            ),
            "Which is a reversible change?",
            listOf("Melting ice", "Burning paper", "Rusting iron", "Cooking an egg"), 0),
        lesson(4, "Acids, Bases & Neutral", ScienceCategory.MATTER, "🧪", "🍋",
            listOf(
                "Acids taste sour, like lemon juice and curd.",
                "Bases feel soapy and include baking soda and lime water.",
                "Indicators change colour in acids and bases.",
                "Litmus turns red in acid and blue in base.",
                "Neutral substances are neither acidic nor basic."
            ),
            "What colour does blue litmus turn in acid?",
            listOf("Red", "Blue", "Green", "Black"), 0),
        lesson(5, "Electricity Circuits", ScienceCategory.PHYSICS, "💡", "🔋",
            listOf(
                "Electric current flows through a complete circuit.",
                "A cell, wire, and bulb are parts of a simple circuit.",
                "A switch opens or closes the circuit.",
                "If the path breaks, the bulb will not glow.",
                "Never touch bare wires with wet hands."
            ),
            "When does a bulb glow in a circuit?",
            listOf("When the circuit is complete", "When wire is cut", "Without a cell", "In an open switch"), 0),
        lesson(6, "Magnets", ScienceCategory.PHYSICS, "🧲", "🧭",
            listOf(
                "A magnet attracts objects made of iron, nickel, or cobalt.",
                "Every magnet has a north pole and a south pole.",
                "Like poles repel; unlike poles attract.",
                "A magnetic compass needle points north-south.",
                "Magnets are used in speakers, toys, and fridge doors."
            ),
            "What happens when two north poles are brought close?",
            listOf("They repel", "They attract", "They melt", "They disappear"), 0),
        lesson(7, "Light & Shadows", ScienceCategory.PHYSICS, "🔦", "🌑",
            listOf(
                "Light travels in straight lines.",
                "Opaque objects block light and form shadows.",
                "Transparent objects let most light pass through.",
                "The shadow size changes when the object moves near or far from the source.",
                "The Sun is a natural source of light."
            ),
            "What kind of object forms a clear shadow?",
            listOf("Opaque object", "Transparent glass", "Clear water", "Air only"), 0),
        lesson(8, "Motion Distance-Time", ScienceCategory.PHYSICS, "🏃", "📏",
            listOf(
                "Motion means a change in position with time.",
                "Distance is how far an object moves.",
                "Speed tells how fast something moves.",
                "A distance-time graph can show uniform motion.",
                "Priya measures how far she runs in 10 seconds."
            ),
            "What do we measure to know how far something moved?",
            listOf("Distance", "Colour", "Taste", "Smell"), 0),
        lesson(9, "Fibres to Fabric", ScienceCategory.LIFE, "🧵", "👕",
            listOf(
                "Fibres are thin threads from plants, animals, or chemicals.",
                "Cotton comes from cotton plants; wool from sheep.",
                "Spinning turns fibres into yarn; weaving makes fabric.",
                "Clothes keep us warm, cool, and protected.",
                "Handloom and powerloom are ways to weave cloth."
            ),
            "Cotton fibre comes from?",
            listOf("Cotton plant", "Rocks", "Plastic factory only", "Coal"), 0),
        lesson(10, "Sorting Materials", ScienceCategory.MATTER, "📦", "🔍",
            listOf(
                "Materials can be sorted by appearance, hardness, and solubility.",
                "Metals are often shiny and conduct electricity.",
                "Wood and paper are non-metals used in daily life.",
                "Some materials float; others sink in water.",
                "Sorting helps recycling and choosing the right material."
            ),
            "Which material is usually shiny and conducts electricity?",
            listOf("Metal", "Wood", "Paper", "Rubber only"), 0),
        lesson(11, "Living Organisms", ScienceCategory.LIFE, "🦋", "🌿",
            listOf(
                "Living things move, grow, respire, and reproduce.",
                "Plants make food; animals eat plants or other animals.",
                "Microorganisms are tiny living things seen with a microscope.",
                "All living organisms need food, water, and air.",
                "Scientists classify organisms into groups."
            ),
            "Which is a characteristic of living things?",
            listOf("Growth", "Never changes", "Made of metal", "Cannot move ever"), 0),
        lesson(12, "Body Movements", ScienceCategory.LIFE, "🦴", "💪",
            listOf(
                "Bones and muscles work together for movement.",
                "Joints at shoulders, elbows, and knees allow bending.",
                "The skull protects the brain; ribs protect the heart and lungs.",
                "Exercise keeps muscles strong and joints flexible.",
                "Earthworms and snails also show interesting movement."
            ),
            "What protects the brain?",
            listOf("Skull", "Ribs only", "Spine only", "Skin only"), 0)
    )

    fun byId(id: Int): ScienceLesson = all.first { it.id == id }

    fun byIndex(index: Int): ScienceLesson = all[index.coerceIn(0, all.lastIndex)]

    private fun lesson(
        id: Int,
        title: String,
        category: ScienceCategory,
        emoji: String,
        stickerReward: String,
        storyLines: List<String>,
        quizQuestion: String,
        options: List<String>,
        correctIndex: Int
    ): ScienceLesson = ScienceLesson(
        id = id,
        title = title,
        category = category,
        storyLines = storyLines,
        emoji = emoji,
        quizQuestion = quizQuestion,
        quizOptions = options,
        quizCorrectIndex = correctIndex,
        stickerReward = stickerReward
    )
}
