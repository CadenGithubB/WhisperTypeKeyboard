package me.trion.whispertype.debug

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

/**
 * Debug builds only: a minimal native login form (username + password with
 * autofill hints) for testing the keyboard's inline autofill chips:
 *
 *   adb shell am start -n me.trion.whispertype.debug/me.trion.whispertype.debug.AutofillTestActivity
 */
class AutofillTestActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (16 * resources.displayMetrics.density).toInt()
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 3, pad, pad)
            addView(TextView(this@AutofillTestActivity).apply { text = "Autofill test login" ; textSize = 20f })
            addView(EditText(this@AutofillTestActivity).apply {
                hint = "Username"
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
                setAutofillHints(View.AUTOFILL_HINT_USERNAME)
                importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_YES
            })
            addView(EditText(this@AutofillTestActivity).apply {
                hint = "Password"
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                setAutofillHints(View.AUTOFILL_HINT_PASSWORD)
                importantForAutofill = View.IMPORTANT_FOR_AUTOFILL_YES
            })
        })
    }
}
