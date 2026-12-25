package com.oplus.zoom.ui.floathandle;

import com.oplus.zoom.ui.floathandle.FloatHandleController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FloatHandleController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FloatHandleController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((FloatHandleController) obj).lambda$updateZenModeState$3();
                break;
            case 1:
                ((FloatHandleController) obj).lambda$onDisplayChanged$1();
                break;
            case 2:
                ((FloatHandleController) obj).lambda$refreshFloatHandle$2();
                break;
            case 3:
                ((FloatHandleController) obj).lambda$updateChildModeState$4();
                break;
            case 4:
                ((FloatHandleController) obj).lambda$addFloatHandle$0();
                break;
            default:
                ((FloatHandleController.AnonymousClass1) obj).lambda$handleMessage$0();
                break;
        }
    }
}
