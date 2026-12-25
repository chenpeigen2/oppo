package com.oplus.systemui.aon;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonManager$userSwitchingCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ AonManager this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        this.this$0.destroyAon();
    }
}
