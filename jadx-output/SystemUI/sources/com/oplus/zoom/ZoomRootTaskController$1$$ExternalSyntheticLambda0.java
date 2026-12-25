package com.oplus.zoom;

import com.oplus.zoom.ZoomRootTaskController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomRootTaskController$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomRootTaskController.AnonymousClass1 f$0;

    public /* synthetic */ ZoomRootTaskController$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ZoomRootTaskController.AnonymousClass1 anonymousClass1 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass1.lambda$onSettingChanged$1();
                break;
            default:
                anonymousClass1.lambda$onUserSwitched$0();
                break;
        }
    }
}
