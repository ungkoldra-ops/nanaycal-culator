package com.ungkoldra.nanaycalculator

import android.inputmethodservice.InputMethodService
import android.inputmethodservice.Keyboard
import android.inputmethodservice.KeyboardView
import android.view.View
import android.view.inputmethod.EditorInfo

class NanayCalculatorInputMethod : InputMethodService(), KeyboardView.OnKeyboardActionListener {

    private lateinit var keyboard: Keyboard
    private lateinit var keyboardView: KeyboardView

    override fun onCreateInputView(): View {
        keyboardView = layoutInflater.inflate(R.layout.keyboard_view, null) as KeyboardView
        keyboard = Keyboard(this, R.xml.calculator_keyboard)
        keyboardView.keyboard = keyboard
        keyboardView.setOnKeyboardActionListener(this)
        return keyboardView
    }

    override fun onKey(primaryCode: Int, keyCodes: IntArray?) {
        val inputConnection = currentInputConnection ?: return

        when (primaryCode) {
            Keyboard.KEYCODE_DELETE -> inputConnection.deleteSurroundingText(1, 0)
            Keyboard.KEYCODE_DONE -> {
                val action = currentInputEditorInfo?.actionId
                    ?.takeIf { it != EditorInfo.IME_ACTION_UNSPECIFIED }
                    ?: currentInputEditorInfo?.imeOptions?.and(EditorInfo.IME_MASK_ACTION)
                    ?: EditorInfo.IME_ACTION_DONE
                inputConnection.performEditorAction(action)
            }
            -3 -> inputConnection.deleteSurroundingText(Int.MAX_VALUE, Int.MAX_VALUE)
            else -> inputConnection.commitText(primaryCode.toChar().toString(), 1)
        }
    }

    override fun onPress(primaryCode: Int) = Unit
    override fun onRelease(primaryCode: Int) = Unit
    override fun onText(text: CharSequence?) = Unit
    override fun swipeLeft() = Unit
    override fun swipeRight() = Unit
    override fun swipeDown() = Unit
    override fun swipeUp() = Unit
}
