package app.hiddentrail.vpn.core

import java.net.URI
import java.util.Base64

enum class ProxyProtocol(val scheme: String) {
    VLESS("vless"),
    VMESS("vmess"),
    TROJAN("trojan"),
    SHADOWSOCKS("ss"),
    HYSTERIA2("hysteria2"),
    TUIC("tuic")
}

data class ParsedSource(
    val protocol: ProxyProtocol,
    val raw: String,
    val host: String?,
    val port: Int?
)

object ProtocolParser {
    fun parseLine(input: String): ParsedSource? {
        val raw = input.trim().substringBefore("#").trim()
        if (raw.isEmpty()) return null
        val scheme = raw.substringBefore("://", "").lowercase()
        val protocol = when (scheme) {
            "vless" -> ProxyProtocol.VLESS
            "vmess" -> ProxyProtocol.VMESS
            "trojan" -> ProxyProtocol.TROJAN
            "ss" -> ProxyProtocol.SHADOWSOCKS
            "hysteria2", "hy2" -> ProxyProtocol.HYSTERIA2
            "tuic" -> ProxyProtocol.TUIC
            else -> return null
        }
        if (protocol == ProxyProtocol.VMESS) {
            val encoded = raw.substringAfter("://", "").substringBefore("#")
            val decoded = runCatching {
                String(Base64.getDecoder().decode(encoded))
            }.getOrNull() ?: return null
            val host = Regex(""add"\\s*:\\s*"([^"]+)"").find(decoded)?.groupValues?.get(1)
            val port = Regex(""port"\\s*:\\s*"?(\\d+)").find(decoded)?.groupValues?.get(1)?.toIntOrNull()
            return ParsedSource(protocol, raw, host, port)
        }
        val uri = runCatching { URI(raw) }.getOrNull() ?: return null
        val host = uri.host ?: runCatching {
            URI(raw.replaceFirst("://", "://user@")).host
        }.getOrNull()
        return ParsedSource(protocol, raw, host, uri.port.takeIf { it > 0 })
    }

    fun supportedProtocols(): List<String> = listOf(
        "VLESS Reality", "VLESS TLS", "Shadowsocks",
        "Hysteria2", "VMess", "Trojan", "TUIC"
    )
}
