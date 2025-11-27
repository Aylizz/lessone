package com.example.lessone.iu.detail.main.on_boardd

class onBoardingPreferences {

    package your.package.name.utils   // ← change this to your package

    import android.content.Context

    object AppPrefs {

        private const val onBoardingPreferences = "app_prefs"
        private const val KEY_ONBOARD_SHOWN = "onboard_shown"

        private fun prefs(context: Context) =
            context.getSharedPreferences(onBoardingPreferences, Context.MODE_PRIVATE)

        fun isOnboardShown(context: Context): Boolean {
            return prefs(context).getBoolean(KEY_ONBOARD_SHOWN, false)
        }

        fun setOnboardShown(context: Context) {
            prefs(context).edit()
                .putBoolean(KEY_ONBOARD_SHOWN, true)
                .apply()
        }
    }

}


