package me.spens.app

import android.app.Application
import dev.hotwire.core.config.Hotwire
import dev.hotwire.core.turbo.config.PathConfiguration
import dev.hotwire.navigation.config.defaultFragmentDestination
import dev.hotwire.navigation.config.registerFragmentDestinations
import me.spens.app.nav.MainNavHostFragment
import me.spens.app.nav.ModalWebFragment
import me.spens.app.nav.WebFragment

class SpensApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // Load path configuration from local asset (instant) and remote endpoint (overrides on next launch)
        Hotwire.loadPathConfiguration(
            context = this,
            location = PathConfiguration.Location(
                assetFilePath = "json/path_configuration.json",
                remoteFileUrl = "${MainNavHostFragment.BASE_URL}/.well-known/turbo/native-path-configuration"
            )
        )

        // Register fragment destinations
        Hotwire.defaultFragmentDestination = WebFragment::class
        Hotwire.registerFragmentDestinations(
            WebFragment::class,
            ModalWebFragment::class
        )

        // Global config
        Hotwire.config.debugLoggingEnabled = BuildConfig.DEBUG
        // Identifies this as a native app so the server's turbo_native_app? helper
        // returns true, which bypasses Rails' allow_browser version check.
        Hotwire.config.applicationUserAgentPrefix = "Turbo Native Android"
    }
}
