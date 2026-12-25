package com.android.systemui.biometrics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UdfpsController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ UdfpsController f$0;
    public /* synthetic */ long f$1;

    @Override // java.lang.Runnable
    public final void run() {
        UdfpsController udfpsController = this.f$0;
        long j = this.f$1;
        boolean z = UdfpsController.AIDL_SUPPORT;
        udfpsController.mFingerprintManager.onUdfpsUiEvent(2, j, udfpsController.mSensorProps.sensorId);
        udfpsController.mLatencyTracker.onActionEnd(14);
    }
}
