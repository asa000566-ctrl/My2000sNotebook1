package com.retro.notebook2000s

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

data class AppThemePalette(
    val id: String,
    val name: String,
    val bgColor: Color,
    val accentColor: Color,
    val lineColor: Color,
    val textColor: Color
)

val AppThemes = listOf(
    AppThemePalette(
        id = "butter_denim",
        name = "Butter Yellow & Denim",
        bgColor = Color(0xFFF6EACC),
        accentColor = Color(0xFF5E83AE),
        lineColor = Color(0xFFDCCBA4),
        textColor = Color(0xFF2D435E)
    ),
    AppThemePalette(
        id = "strawberry_masala",
        name = "Strawberry Mousse & Masala",
        bgColor = Color(0xFFF0CDD2),
        accentColor = Color(0xFF9B5555),
        lineColor = Color(0xFFD9AAB1),
        textColor = Color(0xFF5C2B2B)
    ),
    AppThemePalette(
        id = "matcha_cherry",
        name = "Matcha & Cherry",
        bgColor = Color(0xFFBAD797),
        accentColor = Color(0xFF670626),
        lineColor = Color(0xFFA0C27A),
        textColor = Color(0xFF3E0417)
    ),
    AppThemePalette(
        id = "honey_cocoa",
        name = "Honey & Cocoa",
        bgColor = Color(0xFFF3D77B),
        accentColor = Color(0xFF604238),
        lineColor = Color(0xFFD9BA5B),
        textColor = Color(0xFF3D2821)
    )
)

data class StickyColorOption(
    val id: String,
    val name: String,
    val bg: Color,
    val text: Color
)

val StickyColors = listOf(
    StickyColorOption("matcha", "Матча", Color(0xFFBAD797), Color(0xFF2A3B16)),
    StickyColorOption("cherry", "Вишня", Color(0xFF670626), Color(0xFFFFE6EC)),
    StickyColorOption("honey", "Мёд", Color(0xFFF3D77B), Color(0xFF4A3128)),
    StickyColorOption("cocoa", "Какао", Color(0xFF604238), Color(0xFFFFF3E0))
)

val TapeColors = listOf(
    "Зелёный скотч" to Color(0x998BC34A),
    "Розовый скотч" to Color(0x99F48FB1),
    "Джинсовый скотч" to Color(0x995E83AE),
    "Медовый скотч" to Color(0x99FFD54F)
)

enum class RepeatType(val label: String) {
    ONCE("Один раз"),
    DAILY("Каждый день"),
    WEEKLY("По дням недели"),
    YEARLY("Раз в год")
}

data class HabitItem(
    val id: Long,
    val title: String,
    val time: String,
    val dateKey: String, // "YYYY-MM-DD"
    val repeat: RepeatType = RepeatType.ONCE,
    val stickyColorId: String = "matcha",
    val tapeIndex: Int = 0,
    val kaomoji: String = "(*'∀')",
    val isDone: Boolean = false
)

enum class MoodType(val label: String, val color: Color, val phrases: List<String>) {
    JOY("Радость", Color(0xFFFFD54F), listOf(
        "Ты сегодня сияешь ярче солнышка! Так держать ✨",
        "Отличный настрой! Запиши этот момент в дневник 💛",
        "Твоя энергия сегодня просто волшебная! (*^▽^*)",
        "Пусть эта радость продлится до самого вечера!",
        "Ты молодец, что замечаешь хорошее вокруг 🌸",
        "Улыбка тебе очень идёт! Продолжай в том же духе!",
        "Сегодня твой день — наслаждайся каждой минуткой!",
        "Счастье складывается из таких тёплых мгновений ✨",
        "Поделись своим хорошим настроением с миром!",
        "Твоё сердечко сегодня поёт — это прекрасно 💛"
    )),
    CALM("Спокойствие", Color(0xFF81C784), listOf(
        "Гармония и уют — идеальный ритм для сегодняшнего дня 🍃",
        "Тихое счастье и внутренний покой — это суперсила!",
        "Ты в балансе с собой, и это чувствуется (´• ω •`)",
        "Отличный день для любимого чая и неспешных дел 🍵",
        "Спокойствие помогает принимать самые верные решения.",
        "Пусть этот мягкий и ровный день подарит много сил!",
        "Ты никуда не спешишь, и всё успеваешь вовремя 🌿",
        "Уют внутри тебя создаёт уют вокруг.",
        "Замечательное ровное настроение — береги его!",
        "Пусть ничто не нарушит твою сегодняшнюю гармонию 💚"
    )),
    LOVE("Восторг / Любовь", Color(0xFFF48FB1), listOf(
        "Сердечко порхает от нежности! Какой чудесный день 💖",
        "Вдохновение и тепло переполняют тебя сегодня!",
        "Пусть всё, за что ты берёшься, приносит радость 🌸",
        "Ты заслуживаешь самой искренней заботы и тепла!",
        "Волшебное настроение, как в любимой сказке 2000-х ✨",
        "Твоя доброта делает этот мир намного светлее!",
        "Сохрани это тёплое чувство в памяти надолго 💕",
        "Сегодня вокруг тебя витает настоящая магия!",
        "Любовь к себе и жизни — лучший источник сил!",
        "Сияй, мечтай и радуйся каждому мгновению 🎀"
    )),
    SAD("Грусть", Color(0xFF64B5F6), listOf(
        "Ты сегодня немного грустишь — скушай вкусную шоколадку и порадуй себя 🍫",
        "Обнимаю тебя крепко-крепко! Иногда поплакать или погрустить — это нормально 💙",
        "Укутайся в тёплый плед и посмотри любимый мультик из детства 🧸",
        "Даже за самыми серыми тучками всегда прячется солнышко ☁️",
        "Будь к себе сегодня максимально бережной и нежной.",
        "Завари ароматный какао с зефирками — станет чуточку теплее ☕",
        "Грусть пройдёт, а ты у себя одна — позаботься о себе!",
        "Разреши себе сегодня просто отдохнуть и ничего не требовать 💙",
        "Маленький шаг или любимая песня помогут согреть сердечко 🎵",
        "Завтра обязательно будет легче, а сегодня я рядом (つ´∀`)つ"
    )),
    ANGER("Злость", Color(0xFFE57373), listOf(
        "Сделай глубокий вдох и медленный выдох... Ты сильнее любых раздражителей ❤️",
        "Похоже, день выдался напряжённым. Выпей стакан прохладной воды и выдохни!",
        "Твои эмоции важны — выпусти пар безопасно и порадуй себя чем-то вкусным 🍓",
        "Никто не стоит твоих нервных клеточек! Береги своё спокойствие.",
        "Иногда лучший выход — поставить всё на паузу на 10 минут 🌿",
        "Ты имеешь право злиться, но не позволяй этому испортить твой вечер!",
        "Встряхни ручками, потянись и улыбнись себе в зеркало ✨",
        "Всё наладится, а сейчас просто сделай перерыв от суеты.",
        "Пусть вся лишняя злость улетит, как мыльный пузырь 🫧",
        "Ты справишься с любой ситуацией — я в тебя верю!"
    ))
}

data class MoodStar(
    val id: Long,
    val dateKey: String,
    val mood: MoodType,
    val note: String = ""
)

data class DiaryElement(
    val id: Long,
    val type: String, // "text", "sticker", "photo"
    val content: String, // text, stickerId, or photo URI string
    val caption: String = "",
    val x: Float = 40f,
    val y: Float = 60f,
    val isPinned: Boolean = false
)

object DailyContentBank {
    val quotes = listOf(
        "Маленькие шаги каждый день приводят к большим чудесам ✨",
        "Ты уже делаешь достаточно — просто продолжай в своём темпе 🌸",
        "Твоя жизнь — это твой личный дневник, украшай его красиво 🎀",
        "Даже 5 минут заботы о себе меняют весь день к лучшему 💛",
        "Не сравнивай своё начало с чьей-то серединой пути 🌿",
        "Волшебство случается там, где есть любовь к мелочам ★",
        "Сегодня идеальный день, чтобы попробовать что-то новое!",
        "Верь в себя так же сильно, как в любимую мечту ✨",
        "Каждая выполненная привычка — это кирпичик твоего счастья 🧱",
        "Будь для себя самым добрым и понимающим другом 💖"
    )

    val facts = listOf(
        "Сердце ёжика бьётся со скоростью около 300 ударов в минуту 🦔",
        "Выдры держатся за лапки во сне, чтобы их не унесло течением 🦦",
        "Слово «петрикор» означает приятный запах земли после дождя 🌧️",
        "У кошек на передних лапках по 5 пальцев, а на задних — по 4 🐾",
        "Мёд никогда не портится — его находили съедобным даже спустя тысячи лет 🍯",
        "Коалы спят до 20 часов в сутки и почти не пьют воду 🐨",
        "Снежинки всегда имеют ровно шесть лучей, но ни одна не повторяется ❄️",
        "Фламинго становятся розовыми благодаря питанию рачками и водорослями 🦩",
        "Пчёлы умеют запоминать человеческие лица и танцевать, объясняя путь 🐝",
        "Клубника — единственная ягода, у которой семечки находятся снаружи 🍓"
    )

    val holidays = mapOf(
        "01-01" to "Новый год 🎄",
        "02-14" to "День всех влюблённых 💖",
        "02-23" to "День защитника Отечества ⭐",
        "03-08" to "Международный женский день 🌷",
        "04-12" to "День космонавтики 🚀",
        "05-01" to "Праздник Весны и Труда 🌸",
        "05-09" to "День Победы 🎖️",
        "06-01" to "День защиты детей 🎈",
        "08-03" to "Всемирный день арбуза 🍉",
        "09-01" to "День знаний 📚",
        "10-31" to "Хэллоуин 🎃",
        "12-31" to "Канун Нового года ✨"
    )

    private val extraHolidays = listOf(
        "День тёплых объятий 🤗",
        "День хорошего настроения ☀️",
        "День любимой музыки 🎧",
        "День вкусного чая и печенек 🍪",
        "День маленьких радостей 🌸",
        "День комика и весёлых шуток 🎭",
        "День звёздного неба и желаний 🌟",
        "День уютного пледа и книг 📖",
        "День пушистых котиков 🐱",
        "День ярких наклеек и блокнотов 📒"
    )

    fun getForDayOfYear(dayOfYear: Int, monthDay: String): Triple<String, String, String> {
        val quote = quotes[dayOfYear % quotes.size]
        val fact = facts[(dayOfYear * 3 + 1) % facts.size]
        val holiday = holidays[monthDay] ?: extraHolidays[dayOfYear % extraHolidays.size]
        return Triple(quote, fact, holiday)
    }
}

fun getAppFontFamily(fontIndex: Int): FontFamily {
    return when (fontIndex) {
        1 -> FontFamily.Cursive // Декоративный рукописный с завитками
        2 -> FontFamily.SansSerif // Обычный читаемый
        else -> FontFamily.Rounded // Округлый ретро
    }
}
