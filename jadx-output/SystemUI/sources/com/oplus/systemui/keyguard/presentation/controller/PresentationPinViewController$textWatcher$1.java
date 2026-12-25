package com.oplus.systemui.keyguard.presentation.controller;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import com.oplus.keyguard.security.widget.NumericKeyboardWidget;
import com.oplus.systemui.keyguard.presentation.view.PresentationEditInputWidget;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationPinViewController$textWatcher$1 implements TextWatcher {
    public /* synthetic */ PresentationPinViewController this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPinViewController-->PresentationPinViewController afterTextChanged");
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPinViewController-->PresentationPinViewController beforeTextChanged");
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        PresentationEditInputWidget editInputWidget;
        CharSequence entry;
        String string;
        CharSequence entry2;
        CharSequence entry3;
        String string2;
        NumericKeyboardWidget keyboardWidget;
        NumericKeyboardWidget keyboardWidget2 = this.this$0.getKeyboardWidget();
        String string3 = null;
        if (keyboardWidget2 != null) {
            PresentationEditInputWidget editInputWidget2 = this.this$0.getEditInputWidget();
            keyboardWidget2.setRightStyle((editInputWidget2 == null || (entry3 = editInputWidget2.getEntry()) == null || (string2 = entry3.toString()) == null || string2.length() <= 0 || (keyboardWidget = this.this$0.getKeyboardWidget()) == null) ? null : keyboardWidget.mDeleteStyle);
        }
        PresentationEditInputWidget editInputWidget3 = this.this$0.getEditInputWidget();
        if (editInputWidget3 != null && (entry2 = editInputWidget3.getEntry()) != null) {
            string3 = entry2.toString();
        }
        if (TextUtils.isEmpty(string3) || (editInputWidget = this.this$0.getEditInputWidget()) == null || (entry = editInputWidget.getEntry()) == null || (string = entry.toString()) == null || string.length() != 1) {
            return;
        }
        this.this$0.displayDefaultSecurityMessage(false);
    }
}
