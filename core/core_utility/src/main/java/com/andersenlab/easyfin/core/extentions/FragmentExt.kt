@file:Suppress("NOTHING_TO_INLINE")

package com.andersenlab.easyfin.core.extentions

import android.content.Context
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment

inline fun Fragment.requireAppCompatActivity() = requireActivity() as AppCompatActivity

fun Fragment.checkPermission(permission: String) =
    ContextCompat.checkSelfPermission(context!!, permission) == PackageManager.PERMISSION_GRANTED

fun Fragment.getDrawable(drawable: Int): Drawable = ContextCompat.getDrawable(context!!, drawable)!!

fun <T : Fragment> T.args(block: Bundle.() -> Unit): T {
    val bundle = Bundle()
    bundle.block()
    arguments = bundle
    return this
}

fun Fragment.showToast(@StringRes textResId: Int) {
    Toast.makeText(context, textResId, Toast.LENGTH_SHORT)
        .show()
}

fun Fragment.showToast(text: String?) {
    text ?: return
    Toast.makeText(context, text, Toast.LENGTH_SHORT)
        .show()
}

fun Fragment.requireApp(): Context = requireContext().applicationContext
