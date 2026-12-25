package com.oplus.systemui.notification.row.menupanel.session.policies;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardOccludedOverlayMenuPolicy$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardOccludedOverlayMenuPolicy this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardOccludeChange(boolean z, boolean z2) {
        KeyguardOccludedOverlayMenuPolicy.access$maybeInterrupt(this.this$0);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        KeyguardOccludedOverlayMenuPolicy.access$maybeInterrupt(this.this$0);
    }
}
