package com.universalac.remote.ui

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import com.universalac.remote.data.Brand
import com.universalac.remote.data.Catalog
import com.universalac.remote.data.CodeRepository

/** Brand picker grid with search. */
class BrandActivity : Activity() {
    private lateinit var grid: LinearLayout
    private lateinit var catalog: Catalog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        catalog = Catalog.get(this)
        val content = scaffold("Choose your AC brand")
        val search = EditText(this).apply {
            hint = "Search brands"; setHintTextColor(Palette.TEXT_FAINT); setTextColor(Palette.TEXT)
            setSingleLine(); textSize = 15f
            setPadding(dp(18), dp(14), dp(18), dp(14))
            background = rounded(Palette.SURFACE, dp(16).toFloat(), Palette.STROKE, dp(1))
        }
        content.addView(search)
        grid = vbox()
        content.addView(grid, lp().margins(t = dp(14)))
        val customCount = CodeRepository.get(this).customSets().size
        if (customCount > 0) {
            content.addView(secondaryButton("Use my imported codes ($customCount)") {
                startActivity(Intent(this, SetupActivity::class.java).putExtra("brand", SetupActivity.CUSTOM_BRAND)); finish()
            }, lp().margins(t = dp(8)))
        }
        content.addView(text("Brand not listed? Pick any brand and choose \"Try all code sets\", or import learned codes in Settings.",
            12f, Palette.TEXT_FAINT).apply { maxLines = 4 }, lp().margins(t = dp(16)))
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun onTextChanged(s: CharSequence?, a: Int, b: Int, c: Int) {}
            override fun afterTextChanged(s: Editable?) { fill(s.toString()) }
        })
        fill("")
    }

    private fun fill(q: String) {
        grid.removeAllViews()
        val cols = if (resources.displayMetrics.widthPixels > dp(600)) 4 else if (resources.displayMetrics.widthPixels > dp(400)) 3 else 2
        val brands = catalog.brands.filter { it.name.contains(q.trim(), ignoreCase = true) }
        brands.chunked(cols).forEach { rowBrands ->
            val row = hbox()
            rowBrands.forEach { row.addView(brandCard(it), lp(0, -2, 1f).margins(l = dp(4), r = dp(4), b = dp(8))) }
            repeat(cols - rowBrands.size) { row.addView(FrameLayout(this), lp(0, -2, 1f).margins(l = dp(4), r = dp(4))) }
            grid.addView(row)
        }
    }

    private fun brandCard(b: Brand) = vbox().apply {
        setGravity(Gravity.CENTER_HORIZONTAL)
        setPadding(dp(8), dp(18), dp(8), dp(14))
        background = ripple(rounded(Palette.SURFACE, dp(20).toFloat(), Palette.STROKE, dp(1)), dp(20).toFloat())
        val mono = TextView(context).apply {
            text = b.name.take(1); setTextColor(Color.WHITE); textSize = 20f; gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.create("sans-serif-medium", android.graphics.Typeface.NORMAL)
            background = gradient(intArrayOf(b.color, TempDialView.blend(b.color, Color.BLACK, 0.45f)), dp(24).toFloat())
        }
        addView(mono, lp(dp(48), dp(48)))
        addView(text(b.name, 14f, bold = true).apply { gravity = Gravity.CENTER; maxLines = 2 }, lp().margins(t = dp(10)))
        val n = b.documented.size
        val sub = when {
            n > 0 -> "$n reference code set${if (n > 1) "s" else ""}"
            b.related.isNotEmpty() -> "Related + generic sets"
            else -> "Generic OEM sets"
        } + if (b.wifi != null) " · Wi-Fi" else ""
        addView(text(sub, 11f, Palette.TEXT_DIM).apply { gravity = Gravity.CENTER; maxLines = 2 }, lp().margins(t = dp(2)))
        setOnClickListener {
            haptic(this)
            startActivity(Intent(this@BrandActivity, SetupActivity::class.java).putExtra("brand", b.id)); finish()
        }
        pressAnim(this)
    }
}
