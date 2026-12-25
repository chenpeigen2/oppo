package com.oplus.systemui.keyguard.clock;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClockExtraTextController$mCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ ClockExtraTextController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        if (z) {
            this.this$0.updateExtraText();
        }
    }
}
