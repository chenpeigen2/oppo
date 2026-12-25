package com.oplus.systemui.keyguard.presentation.controller;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import com.oplus.systemui.keyguard.presentation.view.PresentationEditInputWidget;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationPasswordViewController$textWatcher$1 implements TextWatcher {
    public /* synthetic */ PresentationPasswordViewController this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPasswordViewController-->PresentationPasswordViewController afterTextChanged");
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPasswordViewController-->PresentationPasswordViewController beforeTextChanged");
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        PresentationEditInputWidget editInputWidget = this.this$0.getEditInputWidget();
        if (TextUtils.isEmpty(String.valueOf(editInputWidget != null ? editInputWidget.getEntry() : null))) {
            return;
        }
        PresentationEditInputWidget editInputWidget2 = this.this$0.getEditInputWidget();
        if (String.valueOf(editInputWidget2 != null ? editInputWidget2.getEntry() : null).length() == 1) {
            this.this$0.displayDefaultSecurityMessage(false);
        }
    }
}
