package com.cinematy.video

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager

object IconSwitcher {
    private val aliases = arrayOf(".OceanAlias", ".SunsetAlias", ".RoseAlias")

    /** One launcher icon since 0.6.6: the chosen prism mark on MainActivity.
     *  The per-palette aliases stay disabled so only one icon is ever shown. */
    fun apply(context: Context, palette: Int) {
        try {
            val pm = context.packageManager
            val pkg = context.packageName
            aliases.forEachIndexed { i, alias ->
                val state = PackageManager.COMPONENT_ENABLED_STATE_DISABLED
                pm.setComponentEnabledSetting(
                    ComponentName(pkg, pkg + alias),
                    state,
                    PackageManager.DONT_KILL_APP,
                )
            }
        } catch (_: Throwable) {
        }
    }
}
