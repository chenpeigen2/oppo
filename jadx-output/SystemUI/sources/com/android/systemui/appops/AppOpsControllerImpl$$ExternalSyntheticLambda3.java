package com.android.systemui.appops;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsControllerImpl appOpsControllerImpl = this.f$0;
        appOpsControllerImpl.mAudioRecordingCallback.onRecordingConfigChanged(appOpsControllerImpl.mAudioManager.getActiveRecordingConfigurations());
    }
}
