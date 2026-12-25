package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StageTaskListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
        switch (this.$r8$classId) {
            case 0:
                return StageTaskListener.lambda$getTopChildTaskUid$5(runningTaskInfo);
            case 1:
                return StageTaskListener.lambda$getTopChildTaskId$6(runningTaskInfo);
            case 2:
                return StageTaskListener.lambda$getTopVisibleChildTaskId$2(runningTaskInfo);
            case 3:
                return runningTaskInfo.isFocused;
            default:
                return StageTaskListener.lambda$getAllVisibleChildTaskIds$3(runningTaskInfo);
        }
    }
}
