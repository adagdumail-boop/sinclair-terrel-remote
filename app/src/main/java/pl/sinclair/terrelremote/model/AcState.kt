package pl.sinclair.terrelremote.model

enum class TransportMode {
    WIFI,
    IR
}

enum class AcMode(val greeCode: Int, val labelPl: String, val shortLabel: String) {
    AUTO(0, "Auto", "AUTO"),
    COOL(1, "Chłodzenie", "COOL"),
    DRY(2, "Osuszanie", "DRY"),
    FAN(3, "Wentylacja", "FAN"),
    HEAT(4, "Grzanie", "HEAT");

    fun next(): AcMode {
        val all = entries
        return all[(ordinal + 1) % all.size]
    }

    companion object {
        fun fromGreeCode(code: Int): AcMode = entries.firstOrNull { it.greeCode == code } ?: AUTO
    }
}

enum class FanSpeed(
    val greeCode: Int,
    val irCode: Int,
    val labelPl: String,
    val subtitlePl: String,
    val bars: Int
) {
    AUTO(0, 0, "Auto", "Automatyczny dobór", 0),
    LOW(1, 1, "Bieg 1", "Bardzo delikatny", 1),
    MED_LOW(2, 1, "Bieg 2", "Niski", 2),
    MEDIUM(3, 2, "Bieg 3", "Średni", 3),
    MED_HIGH(4, 2, "Bieg 4", "Średnio-wysoki", 4),
    HIGH(5, 3, "Bieg 5", "Maksymalny", 5);

    fun next(): FanSpeed {
        val all = entries
        return all[(ordinal + 1) % all.size]
    }

    companion object {
        fun fromGreeCode(code: Int): FanSpeed = entries.firstOrNull { it.greeCode == code } ?: AUTO
    }
}

enum class VerticalSwing(
    val greeCode: Int,
    val labelPl: String,
    val subtitlePl: String,
    val shortLabel: String,
    val isSweep: Boolean
) {
    OFF(0, "Wyłączona", "Zatrzymana żaluzja", "WYŁ", false),
    FULL(1, "Pełny zakres", "Ruch góra–dół (1–5)", "PEŁNY", true),
    POS_1(2, "Pozycja 1", "Kąt najwyższy (góra)", "POZ 1", false),
    POS_2(3, "Pozycja 2", "Kąt górno-środkowy", "POZ 2", false),
    POS_3(4, "Pozycja 3", "Kąt środkowy", "POZ 3", false),
    POS_4(5, "Pozycja 4", "Kąt dolno-środkowy", "POZ 4", false),
    POS_5(6, "Pozycja 5", "Kąt najniższy (dół)", "POZ 5", false),
    SWING_TOP(11, "Zakres górny", "Wahanie poz. 1–3", "GÓRA", true),
    SWING_MID(9, "Zakres środkowy", "Wahanie poz. 2–4", "ŚRODEK", true),
    SWING_BOTTOM(7, "Zakres dolny", "Wahanie poz. 3–5", "DÓŁ", true);

    companion object {
        fun fromGreeCode(code: Int): VerticalSwing = when (code) {
            0 -> OFF
            1 -> FULL
            2 -> POS_1
            3 -> POS_2
            4 -> POS_3
            5 -> POS_4
            6 -> POS_5
            7 -> SWING_BOTTOM
            8, 9 -> SWING_MID
            10, 11 -> SWING_TOP
            else -> FULL
        }
    }
}

enum class HorizontalSwing(
    val greeCode: Int,
    val labelPl: String,
    val subtitlePl: String,
    val shortLabel: String,
    val isSweep: Boolean
) {
    OFF(0, "Wyłączona", "Zatrzymane skrzydełka", "WYŁ", false),
    FULL(1, "Pełny zakres", "Ruch lewo–prawo", "PEŁNY", true),
    LEFT(2, "Skrajnie lewo", "Kąt maksymalnie w lewo", "LEWO", false),
    MID_LEFT(3, "Lekko w lewo", "Kąt pośredni lewy", "ŚR-L", false),
    CENTER(4, "Środek", "Nawiew prosto", "ŚRODEK", false),
    MID_RIGHT(5, "Lekko w prawo", "Kąt pośredni prawy", "ŚR-P", false),
    RIGHT(6, "Skrajnie prawo", "Kąt maksymalnie w prawo", "PRAWO", false),
    WIDE(12, "Szeroki (na boki)", "Rozproszenie na boki", "NA BOKI", true);

    companion object {
        fun fromGreeCode(code: Int): HorizontalSwing = when (code) {
            0 -> OFF
            1 -> FULL
            2 -> LEFT
            3 -> MID_LEFT
            4 -> CENTER
            5 -> MID_RIGHT
            6 -> RIGHT
            12 -> WIDE
            else -> if (code > 0) FULL else OFF
        }
    }
}

data class AcState(
    val power: Boolean = false,
    val mode: AcMode = AcMode.COOL,
    val temperature: Int = 22,
    val roomTemperature: Int? = null,
    val fanSpeed: FanSpeed = FanSpeed.AUTO,
    val turbo: Boolean = false,
    val quiet: Boolean = false,
    val verticalSwing: VerticalSwing = VerticalSwing.OFF,
    val horizontalSwing: HorizontalSwing = HorizontalSwing.OFF,
    val light: Boolean = true,
    val xFan: Boolean = false,
    val health: Boolean = false,
    val sleep: Boolean = false,
    val heating8C: Boolean = false,
    val eco: Boolean = false
)

data class DiscoveredAcDevice(
    val ip: String,
    val mac: String,
    val name: String,
    val version: String,
    val useGcm: Boolean
)

data class SavedAcDevice(
    val ip: String,
    val mac: String,
    val name: String,
    val key: String,
    val useGcm: Boolean
)
