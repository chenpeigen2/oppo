package com.android.systemui.appops;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AppOpsControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AppOpsControllerImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        AppOpsControllerImpl appOpsControllerImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        String str = this.f$3;
        boolean z = this.f$4;
        int[] iArr = AppOpsControllerImpl.OPS_CAMERA;
        appOpsControllerImpl.notifySuscribersWorker(i, i2, str, z);
    }
}
