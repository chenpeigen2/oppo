package com.oplus.keyguard;

import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusLockIconViewControllerExImpl$viewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ OplusLockIconViewControllerExImpl this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        OplusLockIconViewControllerExImpl oplusLockIconViewControllerExImpl = this.this$0;
        oplusLockIconViewControllerExImpl.qsExpansionFraction = f;
        oplusLockIconViewControllerExImpl.checkUpdateLockAreaVisibility();
    }
}
