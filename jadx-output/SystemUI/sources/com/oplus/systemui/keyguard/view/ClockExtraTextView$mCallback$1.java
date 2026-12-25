package com.oplus.systemui.keyguard.view;

import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clock.ClockExtraTextController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockExtraTextView$mCallback$1 implements ClockExtraTextController.ClockExtraTextCallback {
    public /* synthetic */ ClockExtraTextView this$0;

    @Override // com.oplus.systemui.keyguard.clock.ClockExtraTextController.ClockExtraTextCallback
    public final void updateExtraTextInfo(String str) {
        KeyguardVFXController$$ExternalSyntheticOutline0.m("updateExtraTextInfo, text: ", str, "ClockExtraTextView");
        this.this$0.setText(str);
    }
}
