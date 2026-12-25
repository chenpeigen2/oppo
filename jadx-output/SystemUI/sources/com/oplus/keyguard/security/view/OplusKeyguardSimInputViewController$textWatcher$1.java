package com.oplus.keyguard.security.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimInputViewController$textWatcher$1 implements TextWatcher {
    public /* synthetic */ OplusKeyguardSimInputViewController this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        View keyboardWidget = this.this$0.getKeyboardWidget();
        if (charSequence == null || charSequence.length() <= 0) {
            if (keyboardWidget instanceof COUIPasswordDial) {
                ((COUIPasswordDial) keyboardWidget).setRightStyle(null, true);
                return;
            } else {
                if (keyboardWidget instanceof NumericKeyboardWidget) {
                    ((NumericKeyboardWidget) keyboardWidget).setRightStyle(null, true);
                    return;
                }
                return;
            }
        }
        if (keyboardWidget instanceof COUIPasswordDial) {
            COUIPasswordDial cOUIPasswordDial = (COUIPasswordDial) keyboardWidget;
            cOUIPasswordDial.setRightStyle(cOUIPasswordDial.mDeleteStyle, true);
        } else if (keyboardWidget instanceof NumericKeyboardWidget) {
            NumericKeyboardWidget numericKeyboardWidget = (NumericKeyboardWidget) keyboardWidget;
            numericKeyboardWidget.setRightStyle(numericKeyboardWidget.mDeleteStyle, true);
        }
    }
}
