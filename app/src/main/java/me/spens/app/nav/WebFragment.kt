package me.spens.app.nav

import android.os.Bundle
import android.view.View
import androidx.appcompat.widget.Toolbar
import com.google.android.material.appbar.AppBarLayout
import dev.hotwire.core.turbo.webview.HotwireWebView
import dev.hotwire.navigation.R
import dev.hotwire.navigation.destinations.HotwireDestinationDeepLink
import dev.hotwire.navigation.fragments.HotwireWebFragment

/**
 * Handles all standard (full-screen) web destinations.
 *
 * Navigation rules, the start URL, and the user-agent prefix
 * are configured globally in SpensApplication via Hotwire.config.
 */
@HotwireDestinationDeepLink(uri = "hotwire://fragment/web")
class WebFragment : HotwireWebFragment() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // The web app provides its own navigation — hide the native app bar.
        view.findViewById<AppBarLayout>(R.id.app_bar)?.visibility = View.GONE
    }

    // Return null so the NavController doesn't try to configure a title/back
    // button on the (now hidden) toolbar.
    override fun toolbarForNavigation(): Toolbar? = null

    /**
     * Explicitly prepend "Turbo Native Android" to the WebView UA so the Rails server's
     * turbo_native_app? helper returns true, bypassing the allow_browser :modern check.
     */
    override fun onWebViewAttached(webView: HotwireWebView) {
        super.onWebViewAttached(webView)
        val ua = webView.settings.userAgentString
        if (!ua.contains("Turbo Native")) {
            webView.settings.userAgentString = "Turbo Native Android $ua"
        }
    }
}
