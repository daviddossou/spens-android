package me.spens.app

import android.os.Bundle
import dev.hotwire.navigation.activities.HotwireActivity
import dev.hotwire.navigation.navigator.NavigatorConfiguration
import me.spens.app.nav.MainNavHostFragment

class MainActivity : HotwireActivity() {

    override fun navigatorConfigurations() = listOf(
        NavigatorConfiguration(
            name = "main",
            startLocation = MainNavHostFragment.BASE_URL,
            navigatorHostId = R.id.main_nav_host
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
