package com.oplus.flexibletask;

import android.app.ActivityManager;
import android.content.res.Configuration;
import com.oplus.flexibletask.FlexibleController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexibleController.FlexibleTaskListener f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ FlexibleController$FlexibleTaskListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onDisplayConfigurationChanged$6(this.f$1, (Configuration) this.f$2);
                break;
            default:
                this.f$0.lambda$notifySystemEvent$4((ActivityManager.RunningTaskInfo) this.f$2, this.f$1);
                break;
        }
    }
}
