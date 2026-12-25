package com.android.keyguard;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusLegacyLockIconViewController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusLegacyLockIconViewController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusLegacyLockIconViewController oplusLegacyLockIconViewController = this.f$0;
        switch (i) {
            case 0:
                oplusLegacyLockIconViewController.onLongPress();
                break;
            default:
                int i2 = OplusLegacyLockIconViewController.sLockIconRadiusPx;
                oplusLegacyLockIconViewController.updateIsUdfpsEnrolled();
                oplusLegacyLockIconViewController.updateConfiguration$4();
                break;
        }
    }
}
