package com.oplus.systemui.keyguard.presentation.controller;

import android.util.Log;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationPinViewController$keyboardClickItemListener$1 implements COUINumericKeyboard.OnClickItemListener {
    public /* synthetic */ PresentationPinViewController this$0;

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPinViewController-->PresentationPinViewController onClickLeft");
        }
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPinViewController-->PresentationPinViewController onClickNumber");
        }
        if (i < 0 || i >= 10) {
            return;
        }
        this.this$0.onNumberClick(i);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationPinViewController-->PresentationPinViewController onClickRight");
        }
        this.this$0.onDeleteClick();
    }
}
