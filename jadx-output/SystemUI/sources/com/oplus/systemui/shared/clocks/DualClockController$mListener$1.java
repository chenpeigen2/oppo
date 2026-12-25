package com.oplus.systemui.shared.clocks;

import android.animation.AnimatorSet;
import android.widget.TextView;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockController$mListener$1 implements ChargingAnimationImpl.IAnimChargeChangedListener {
    public /* synthetic */ DualClockController this$0;

    @Override // com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.IAnimChargeChangedListener
    public final void animChargeHasChanged(int i, boolean z) {
        DualClockController dualClockController = this.this$0;
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(DualClockController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("animChargeHasChanged, state: ", i, ", isCharging: ", ", mBatteryIsLow: ", z), dualClockController.mBatteryIsLow);
        if (i == dualClockController.mChargingAnimState && z == dualClockController.mIsCharging) {
            KgdLogUtil.w(DualClockController.TAG, "state is same, return");
            return;
        }
        dualClockController.mIsCharging = z;
        dualClockController.mChargingAnimState = i;
        if (z || dualClockController.mBatteryIsLow) {
            return;
        }
        KgdLogUtil.i(DualClockController.TAG, "animChargeHasChanged,setText null");
        TextView textView = dualClockController.mTvExtraContent;
        if (textView != null) {
            textView.setText("");
        }
    }

    @Override // com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.IAnimChargeChangedListener
    public final void onBatteryLevelChange(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onBatteryLevelChange, level: ", DualClockController.TAG);
        this.this$0.mBatteryIsLow = i < 20;
    }

    @Override // com.oplus.systemui.keyguard.charginganim.ChargingAnimationImpl.IAnimChargeChangedListener
    public final void onKeyguardVisibleChanged(boolean z) {
        AnimatorSet animatorSet = this.this$0.mAnimSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
