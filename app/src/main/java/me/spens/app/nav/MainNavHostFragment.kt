package me.spens.app.nav

import dev.hotwire.navigation.navigator.NavigatorHost
import me.spens.app.BuildConfig

/**
 * The single NavigatorHost for the app — wires together the NavController,
 * the Hotwire session, and the back-stack. Configuration (start URL, path
 * config, registered fragments) is done globally in SpensApplication.
 */
class MainNavHostFragment : NavigatorHost() {

    companion object {
        // Use http://10.0.2.2:3000 when running against a local dev server
        // on an Android emulator (10.0.2.2 maps to the host machine's localhost).
        val BASE_URL: String = if (BuildConfig.DEBUG && BuildConfig.USE_LOCAL_SERVER) {
            "http://10.0.2.2:3000"
        } else {
            "https://spens.me"
        }
    }
}
