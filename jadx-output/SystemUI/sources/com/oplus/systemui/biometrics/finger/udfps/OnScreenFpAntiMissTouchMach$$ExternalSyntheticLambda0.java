package com.oplus.systemui.biometrics.finger.udfps;

import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpAntiMissTouchMach;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OnScreenFpAntiMissTouchMach$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OnScreenFpAntiMissTouchMach onScreenFpAntiMissTouchMach = (OnScreenFpAntiMissTouchMach) obj;
                Log.d("OnScreenFpAntiMistouchMech", "mLockoutRunnable: mProximityNear= " + onScreenFpAntiMissTouchMach.shouldStartFpAuth());
                if (onScreenFpAntiMissTouchMach.shouldStartFpAuth() && onScreenFpAntiMissTouchMach.mDetecting) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().resetShowStateInAod();
                    onScreenFpAntiMissTouchMach.mWakeUpCallback.onWakeUp(-1);
                    OplusWakeUpController.Companion.getInstance(onScreenFpAntiMissTouchMach.mContext).setHideAlarm();
                    break;
                }
                break;
            default:
                ((OnScreenFpAntiMissTouchMach.AnonymousClass1) obj).this$0.mFpControl.notifyCancelFpAuth(!r2.mContinueUsingFp, "motionMoveStop");
                break;
        }
    }
}
