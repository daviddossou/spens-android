package me.spens.app.nav

import android.os.Bundle
import android.view.View
import com.google.android.material.appbar.AppBarLayout
import dev.hotwire.core.turbo.webview.HotwireWebView
import dev.hotwire.navigation.R
import dev.hotwire.navigation.destinations.HotwireDestinationDeepLink
import dev.hotwire.navigation.fragments.HotwireWebBottomSheetFragment

/**
 * Handles modal destinations — sign-in, sign-up, OTP verification,
 * new transaction, edit forms, etc.
 *
 * Rendered as an Android bottom sheet dialog. URL patterns that match
 * "hotwire://fragment/web/modal/sheet" in the path configuration land here.
 */
@HotwireDestinationDeepLink(uri = "hotwire://fragment/web/modal/sheet")
class ModalWebFragment : HotwireWebBottomSheetFragment() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<AppBarLayout>(R.id.app_bar)?.visibility = View.GONE
    }

    override fun onWebViewAttached(webView: HotwireWebView) {
        super.onWebViewAttached(webView)
        val ua = webView.settings.userAgentString
        if (!ua.contains("Turbo Native")) {
            webView.settings.userAgentString = "Turbo Native Android $ua"
        }
    }
}
