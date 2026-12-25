package com.oplus.systemui.common.manager;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardOrientationManager$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardOrientationManager this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        if (z) {
            OplusKeyguardOrientationManager.access$cancelAnimation(this.this$0);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        if (z) {
            return;
        }
        OplusKeyguardOrientationManager.access$cancelAnimation(this.this$0);
    }
}
