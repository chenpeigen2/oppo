package com.oplus.systemui.aod.bitmoji.triggers;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.aod.bitmoji.triggers.LieInTrigger;
import com.oplus.systemui.aod.bitmoji.util.BitmojiAodUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LieInTrigger$mUpdateCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ LieInTrigger this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        boolean z2 = ((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing;
        LieInTrigger lieInTrigger = this.this$0;
        if (lieInTrigger.mIsLocked == z2) {
            return;
        }
        lieInTrigger.mIsLocked = z2;
        if (z2) {
            lieInTrigger.mLockTime = System.currentTimeMillis();
        } else {
            lieInTrigger.mLockTime = 0L;
        }
        lieInTrigger.changeTrigger(LieInTrigger.TRIGGER_ID, lieInTrigger.isActive());
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onTimeChanged() {
        LieInTrigger lieInTrigger = this.this$0;
        LieInTrigger.Companion companion = LieInTrigger.Companion;
        boolean z = !BitmojiAodUtils.INSTANCE.isWorkDay() && BitmojiAodUtils.isInTime(8, 11);
        if (z != lieInTrigger.mInLieInTime) {
            lieInTrigger.mInLieInTime = z;
            lieInTrigger.changeTrigger(LieInTrigger.TRIGGER_ID, lieInTrigger.isActive());
        }
    }
}
