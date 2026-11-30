package com.liuxing.daily.ui.lock

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import androidx.preference.PreferenceManager
import com.liuxing.daily.R
import com.liuxing.daily.databinding.ActivityUnlockBinding
import com.liuxing.daily.ui.settings.SettingsConst
import com.liuxing.daily.util.ThemeUtil

class UnlockActivity : AppCompatActivity() {

    private lateinit var unlockBinding: ActivityUnlockBinding

    private val sharedPreferences by lazy {
        PreferenceManager.getDefaultSharedPreferences(this)
    }

    private val appLockIndex: Int
        get() = sharedPreferences.getInt(SettingsConst.APP_LOCK_OPTIONS_INDEX_KEY, 0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ThemeUtil.applyTheme(this)
        unlockBinding = ActivityUnlockBinding.inflate(layoutInflater)
        setContentView(unlockBinding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
                    insets
        }
    }

    override fun onStart() {
        super.onStart()
        changeFragmentWithIndex()
    }

    private fun changeFragmentWithIndex() {
        val navController = findNavController(R.id.fragmentContainerView)
        if (appLockIndex == 1) {
            navController.navigate(R.id.passwordFragment)
        } else {
            navController.navigate(R.id.pinFragment)
        }
    }

}