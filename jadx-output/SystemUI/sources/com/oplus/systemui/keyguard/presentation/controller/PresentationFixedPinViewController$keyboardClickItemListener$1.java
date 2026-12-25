package com.oplus.systemui.keyguard.presentation.controller;

import android.util.Log;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationFixedPinViewController$keyboardClickItemListener$1 implements COUINumericKeyboard.OnClickItemListener {
    public /* synthetic */ PresentationFixedPinViewController this$0;

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationInputViewController-->PresentationFixedPinViewController onClickLeft");
        }
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i) {
        if (i < 0 || i >= 10) {
            return;
        }
        this.this$0.onNumberClick(i);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PresentationInputViewController-->PresentationFixedPinViewController onClickRight");
        }
        PresentationFixedPinViewController presentationFixedPinViewController = this.this$0;
        String entry = presentationFixedPinViewController.getEntry();
        int maxEntryLength = presentationFixedPinViewController.getMaxEntryLength();
        int length = entry.length();
        if (1 > length || length >= maxEntryLength) {
            return;
        }
        presentationFixedPinViewController.setEntry(entry.substring(0, entry.length() - 1));
    }
}
