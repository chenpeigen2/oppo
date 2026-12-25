package com.android.systemui.lifecycle;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class UnlockViewLifecycleOwner$updateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ UnlockViewLifecycleOwner this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        UnlockViewLifecycleOwner unlockViewLifecycleOwner = this.this$0;
        unlockViewLifecycleOwner.keyguardShow = z;
        unlockViewLifecycleOwner.updateState$2();
    }
}
