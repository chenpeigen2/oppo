package com.oplus.systemui.keyguard.tips;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockIconTipsController$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ LockIconTipsController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        super.onStateChanged(i);
        if (((i == 1 && ((StatusBarStateControllerImpl) ((SysuiStatusBarStateController) this.this$0.statusBarStateController.get())).mLastState == 2) || i == 2) && OplusSmartlockController.Companion.getInstance(this.this$0.context).isSmartLockEnable && this.this$0.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser())) {
            this.this$0.updateSlideLockTipsIfNeeded("onStateChanged");
            LockIconTipsController.access$updateTipsWidthIfNeed(this.this$0);
            this.this$0.tipsQueue.clear();
            this.this$0.lastShowTime = 0L;
        }
    }
}
