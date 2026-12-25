package com.oplus.systemui.shared.clocks;

import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockController$DualClockFaceController$events$1 extends OplusClockFaceEvents {
    public /* synthetic */ DualClockController this$0;

    @Override // com.oplus.systemui.shared.clocks.OplusClockFaceEvents, com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final /* bridge */ /* synthetic */ void onTargetRegionChanged(long j) {
    }

    @Override // com.oplus.systemui.shared.clocks.OplusClockFaceEvents, com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents
    public final void onTimeTick() throws Resources.NotFoundException {
        DualClockView dualClockView;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DualClockController-->onTimeTick");
        }
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && (dualClockView = this.this$0.mLockClockContainer) != null) {
            dualClockView.refresh(false);
        }
    }
}
