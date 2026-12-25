package com.android.systemui.statusbar.lockscreen;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ Runnable $callback;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        this.$callback.run();
    }
}
