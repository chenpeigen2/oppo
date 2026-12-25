package com.android.systemui.screenshot.appclips;

import android.app.TaskInfo;
import com.android.systemui.log.DebugLogger;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda8 implements Predicate {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Set set = this.f$1;
        TaskInfo taskInfo = (TaskInfo) obj;
        appClipsViewModel.getClass();
        DebugLogger debugLogger = DebugLogger.INSTANCE;
        AppClipsViewModel$$ExternalSyntheticLambda12 appClipsViewModel$$ExternalSyntheticLambda12 = new AppClipsViewModel$$ExternalSyntheticLambda12(2);
        appClipsViewModel$$ExternalSyntheticLambda12.f$0 = taskInfo;
        VarHandle.storeStoreFence();
        debugLogger.logcatMessage(appClipsViewModel, appClipsViewModel$$ExternalSyntheticLambda12);
        return !set.contains(Integer.valueOf(taskInfo.taskId)) && taskInfo.isVisible && taskInfo.isRunning && taskInfo.numActivities > 0 && taskInfo.topActivity != null && taskInfo.topActivityInfo != null && taskInfo.getActivityType() == 1;
    }
}
