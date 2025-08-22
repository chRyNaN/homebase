package codes.chriskeenan.home.client.app.shared.api.units

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class UnitsSystem {
    @SerialName("metric") Metric,
    @SerialName("imperial") Imperial
}

@Serializable
public enum class TemperatureUnit {
    @SerialName("C") Celsius,
    @SerialName("F") Fahrenheit
}

@Serializable
public enum class LengthUnit {
    @SerialName("m") Meter,
    @SerialName("ft") Foot
}

@Serializable
public enum class MassUnit {
    @SerialName("kg") Kilogram,
    @SerialName("lb") Pound
}

@Serializable
public enum class PressureUnit {
    @SerialName("hPa") HectoPascal,
    @SerialName("inHg") InchOfMercury
}

@Serializable
public enum class SpeedUnit {
    @SerialName("m/s") MetersPerSecond,
    @SerialName("km/h") KilometersPerHour,
    @SerialName("mph") MilesPerHour
}

@Serializable
public data class HomeUnits(
    @SerialName("temperature") public val temperature: TemperatureUnit = TemperatureUnit.Celsius,
    @SerialName("length") public val length: LengthUnit = LengthUnit.Meter,
    @SerialName("mass") public val mass: MassUnit = MassUnit.Kilogram,
    @SerialName("pressure") public val pressure: PressureUnit = PressureUnit.HectoPascal,
    @SerialName("speed") public val speed: SpeedUnit = SpeedUnit.MetersPerSecond
) {
    public companion object {
        public fun metric(): HomeUnits = HomeUnits(
            temperature = TemperatureUnit.Celsius,
            length = LengthUnit.Meter,
            mass = MassUnit.Kilogram,
            pressure = PressureUnit.HectoPascal,
            speed = SpeedUnit.MetersPerSecond // or KilometersPerHour if preferred
        )

        public fun imperial(): HomeUnits = HomeUnits(
            temperature = TemperatureUnit.Fahrenheit,
            length = LengthUnit.Foot,
            mass = MassUnit.Pound,
            pressure = PressureUnit.InchOfMercury,
            speed = SpeedUnit.MilesPerHour
        )
    }
}

public fun UnitsSystem.toHomeUnits(): HomeUnits = when (this) {
    UnitsSystem.Metric -> HomeUnits.metric()
    UnitsSystem.Imperial -> HomeUnits.imperial()
}