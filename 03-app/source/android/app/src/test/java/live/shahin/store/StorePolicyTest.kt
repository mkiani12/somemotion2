package live.shahin.store

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StorePolicyTest {
    @Test
    fun storeBuildsBlockPaymentGatewaysAndTheirSubdomains() {
        listOf(StorePolicy.BAZAAR, StorePolicy.MYKET).forEach { channel ->
            assertTrue(StorePolicy.blocksPaymentGateway(channel, "gateway.zibal.ir"))
            assertTrue(StorePolicy.blocksPaymentGateway(channel, "zibal.ir"))
            assertTrue(StorePolicy.blocksPaymentGateway(channel, "SEP.Shaparak.ir"))
        }
    }

    @Test
    fun theDirectBuildKeepsZibal() {
        assertFalse(StorePolicy.blocksPaymentGateway(StorePolicy.DIRECT, "gateway.zibal.ir"))
    }

    @Test
    fun ordinaryHostsAndLookalikesAreNotBlocked() {
        assertFalse(StorePolicy.blocksPaymentGateway(StorePolicy.MYKET, "my.shahin.live"))
        assertFalse(StorePolicy.blocksPaymentGateway(StorePolicy.MYKET, "notzibal.ir"))
        assertFalse(StorePolicy.blocksPaymentGateway(StorePolicy.MYKET, null))
    }

    @Test
    fun eachStoreBuildPointsOnlyAtItsOwnStore() {
        val bazaar = StorePolicy.appDetailsTargets(StorePolicy.BAZAAR, "com.example")
        assertEquals("bazaar://details?id=com.example" to "com.farsitel.bazaar", bazaar.first())
        assertTrue(bazaar.all { (uri, _) -> "bazaar" in uri })

        val myket = StorePolicy.appDetailsTargets(StorePolicy.MYKET, "com.example")
        assertEquals("myket://details?id=com.example" to "ir.mservices.market", myket.first())
        assertTrue(myket.all { (uri, _) -> "myket" in uri })

        val direct = StorePolicy.appDetailsTargets(StorePolicy.DIRECT, "com.example")
        assertEquals("market://details?id=com.example", direct.first().first)
    }
}
