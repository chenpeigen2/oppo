package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda4 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    public /* synthetic */ StageTaskListener$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        WindowDecorViewModel windowDecorViewModel = (WindowDecorViewModel) obj;
        switch (i) {
            case 0:
                windowDecorViewModel.onTaskInfoChanged(runningTaskInfo);
                break;
            default:
                windowDecorViewModel.onTaskVanished(runningTaskInfo);
                break;
        }
    }
}
