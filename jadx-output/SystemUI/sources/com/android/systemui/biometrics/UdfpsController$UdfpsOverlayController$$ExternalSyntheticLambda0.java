package com.android.systemui.biometrics;

import com.android.systemui.biometrics.UdfpsController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UdfpsController.UdfpsOverlayController f$0;

    public /* synthetic */ UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        UdfpsController.UdfpsOverlayController udfpsOverlayController = this.f$0;
        switch (i) {
            case 0:
                udfpsOverlayController.lambda$hideUdfpsOverlay$2();
                break;
            case 1:
                udfpsOverlayController.lambda$onAcquired$3();
                break;
            case 2:
                udfpsOverlayController.lambda$onAcquired$4();
                break;
            default:
                udfpsOverlayController.lambda$setDebugMessage$6();
                break;
        }
    }
}
