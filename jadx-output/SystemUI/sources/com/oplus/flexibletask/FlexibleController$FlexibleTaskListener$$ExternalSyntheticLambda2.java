package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import com.oplus.flexibletask.FlexibleController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleController.FlexibleTaskListener f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ SurfaceControl f$2;

    public /* synthetic */ FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onFlexibleTaskChanged$1(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$onFlexibleTaskAppeared$0(this.f$1, this.f$2);
                break;
        }
    }
}
