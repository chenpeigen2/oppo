package com.oplus.keyguard.security.view;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPinViewController$textWatcher$1 implements TextWatcher {
    public /* synthetic */ OplusKeyguardPinViewController this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (TextUtils.isEmpty(editable)) {
            return;
        }
        this.this$0.onUserInput();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        if (!TextUtils.isEmpty(charSequence) && i2 == 0 && i3 == 1) {
            this.this$0.displayDefaultSecurityMessage(false);
            if (i == 0) {
                this.this$0.setUserInputStartTime(System.currentTimeMillis());
                KeyguardPasswordUtils.triggerPasswordChannelOpen();
            }
        }
        View keyboardWidget = this.this$0.getKeyboardWidget();
        if (keyboardWidget instanceof COUIPasswordDial) {
            if (charSequence == null || charSequence.length() <= 0) {
                ((COUIPasswordDial) keyboardWidget).setRightStyle(null, true);
                return;
            } else {
                COUIPasswordDial cOUIPasswordDial = (COUIPasswordDial) keyboardWidget;
                cOUIPasswordDial.setRightStyle(cOUIPasswordDial.mDeleteStyle, true);
                return;
            }
        }
        if (keyboardWidget instanceof NumericKeyboardWidget) {
            if (charSequence == null || charSequence.length() <= 0) {
                ((NumericKeyboardWidget) keyboardWidget).setRightStyle(null, true);
            } else {
                NumericKeyboardWidget numericKeyboardWidget = (NumericKeyboardWidget) keyboardWidget;
                numericKeyboardWidget.setRightStyle(numericKeyboardWidget.mDeleteStyle, true);
            }
        }
    }
}
