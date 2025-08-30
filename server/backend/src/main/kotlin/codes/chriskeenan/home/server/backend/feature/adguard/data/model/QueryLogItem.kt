package codes.chriskeenan.home.server.backend.feature.adguard.data.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class QueryLogItem public constructor(
    @SerialName(value = "client") public val clientIpAddress: String? = null,
    @SerialName(value = "client_id") public val clientId: String? = null,
    @SerialName(value = "question") public val question: DnsQuestion? = null,
    @SerialName(value = "answer") public val answer: List<DnsAnswer>? = null,
    @SerialName(value = "original_answer") public val originalAnswer: List<DnsAnswer>? = null,
    @SerialName(value = "cached") val cached: Boolean? = null,
    @SerialName(value = "answer_dnssec") val answerDnssec: Boolean? = null,
    @SerialName(value = "result") public val result: QueryResult,
    @SerialName(value = "time") public val time: Instant,
    @SerialName(value = "upstream") public val upstream: String? = null,
    @SerialName(value = "elapsedMs") public val elapsedMs: String? = null,
    @SerialName(value = "service_name") val serviceName: String? = null,
    @SerialName(value = "status") val status: String? = null
)