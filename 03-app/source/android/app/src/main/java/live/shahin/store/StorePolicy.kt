package live.shahin.store

/**
 * What each build may do, by its store channel. Pure functions so the rules are
 * unit-tested without a device.
 */
object StorePolicy {
    const val DIRECT = "direct"
    const val BAZAAR = "bazaar"
    const val MYKET = "myket"

    /**
     * Online payment gateways a store build never opens. Bazaar and Myket allow
     * only their own billing for a plan, so a store build sells nothing; the web
     * panel already hides every purchase there and this is the backstop.
     */
    private val GATEWAY_DOMAINS = listOf("zibal.ir", "shaparak.ir")

    fun isStoreBuild(channel: String): Boolean = channel == BAZAAR || channel == MYKET

    /** True when [host] is a payment gateway and this is a store build. */
    fun blocksPaymentGateway(channel: String, host: String?): Boolean {
        if (!isStoreBuild(channel) || host.isNullOrBlank()) return false
        val h = host.lowercase()
        return GATEWAY_DOMAINS.any { h == it || h.endsWith(".$it") }
    }

    /**
     * Where to send the user to update an app ([pkg]), in order of preference.
     * A store build points only at its own store; the direct build keeps the
     * system market link with the Play web page as the fallback.
     * Each entry: the URI and, when set, the store app that must handle it.
     */
    fun appDetailsTargets(channel: String, pkg: String): List<Pair<String, String?>> = when (channel) {
        BAZAAR -> listOf(
            "bazaar://details?id=$pkg" to "com.farsitel.bazaar",
            "https://cafebazaar.ir/app/$pkg" to null,
        )
        MYKET -> listOf(
            "myket://details?id=$pkg" to "ir.mservices.market",
            "https://myket.ir/app/$pkg" to null,
        )
        else -> listOf(
            "market://details?id=$pkg" to null,
            "https://play.google.com/store/apps/details?id=$pkg" to null,
        )
    }
}
