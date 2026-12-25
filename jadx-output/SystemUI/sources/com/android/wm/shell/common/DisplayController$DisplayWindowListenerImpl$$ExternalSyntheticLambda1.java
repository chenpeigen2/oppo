package com.android.wm.shell.common;

import com.android.wm.shell.common.DisplayController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayController.DisplayWindowListenerImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ DisplayController$DisplayWindowListenerImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onDisplayAdded$0(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onDisplayRemoved$2(this.f$1);
                break;
            case 2:
                this.f$0.lambda$onFixedRotationFinished$4(this.f$1);
                break;
            default:
                this.f$0.lambda$onDesktopModeEligibleChanged$6(this.f$1);
                break;
        }
    }
}
