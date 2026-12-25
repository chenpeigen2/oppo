package com.android.systemui.appops;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsControllerImpl appOpsControllerImpl = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        if (i == 2) {
            appOpsControllerImpl.mCameraDisabled = z;
        } else {
            boolean z2 = true;
            if (i == 1) {
                if (!appOpsControllerImpl.mAudioManager.isMicrophoneMute() && !z) {
                    z2 = false;
                }
                appOpsControllerImpl.mMicMuted = z2;
            } else {
                int[] iArr = AppOpsControllerImpl.OPS_CAMERA;
            }
        }
        appOpsControllerImpl.updateSensorDisabledStatus();
    }
}
