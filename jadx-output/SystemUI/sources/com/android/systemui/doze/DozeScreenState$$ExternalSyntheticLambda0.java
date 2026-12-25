package com.android.systemui.doze;

import com.android.systemui.biometrics.UdfpsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeScreenState$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeScreenState f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DozeScreenState dozeScreenState = this.f$0;
        UdfpsController udfpsController = dozeScreenState.mUdfpsController;
        if (udfpsController == null || !udfpsController.mOnFingerDown) {
            dozeScreenState.applyScreenState(dozeScreenState.mPendingScreenState);
            dozeScreenState.mPendingScreenState = 0;
        } else {
            DozeLog dozeLog = dozeScreenState.mDozeLog;
            dozeLog.mLogger.logDisplayStateDelayedByUdfps(dozeScreenState.mPendingScreenState);
            dozeScreenState.mHandler.postDelayed(dozeScreenState.mApplyPendingScreenState, 1200L);
        }
    }
}
