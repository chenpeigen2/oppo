package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.content.res.Resources;
import android.os.IBinder;
import com.android.wm.shell.recents.RecentsTransitionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setupFinishOnTimeout$2((IBinder) this.f$1);
                break;
            case 1:
                this.f$0.lambda$merge$17((ActivityManager.RunningTaskInfo) this.f$1);
                break;
            case 2:
                this.f$0.lambda$merge$18((ActivityManager.RunningTaskInfo) this.f$1);
                break;
            default:
                this.f$0.lambda$merge$19((ActivityManager.RunningTaskInfo) this.f$1);
                break;
        }
    }
}
