package codes.chriskeenan.home.server.backend.core.data.db.adapter

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement

/**
 * A [DatabaseAdapter] implementation that stores [JsonElement] values as JSON encoded [String]
 * values in the database.
 *
 * @property [json] The [Json] instance used to encode and decode the [JsonElement]s. Defaults to
 * [Json.Default].
 *
 * @see [DatabaseAdapter.Companion.jsonElementAsString] for creating an instance of this class.
 */
public class JsonElementAsStringDatabaseAdapter public constructor(
    private val json: Json = Json.Default
) : DatabaseAdapter<JsonElement, String> {

    override fun decode(databaseValue: String): JsonElement =
        json.decodeFromString(
            deserializer = JsonElement.serializer(),
            string = databaseValue
        )

    override fun encode(value: JsonElement): String =
        json.encodeToString(
            serializer = JsonElement.serializer(),
            value = value
        )
}