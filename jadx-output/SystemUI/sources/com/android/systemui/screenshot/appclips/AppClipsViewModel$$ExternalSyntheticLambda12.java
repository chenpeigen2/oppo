package com.android.systemui.screenshot.appclips;

import android.app.TaskInfo;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                InternalTaskInfo internalTaskInfo = (InternalTaskInfo) obj;
                return String.format("getBacklinksDataForTaskId for taskId %d; topActivity %s", Integer.valueOf(internalTaskInfo.getTaskId()), internalTaskInfo.getTopActivityNameForDebugLogging());
            case 1:
                InternalTaskInfo internalTaskInfo2 = (InternalTaskInfo) obj;
                return String.format("getBacklinksDataFromAssistContent taskId %d; topActivity %s", Integer.valueOf(internalTaskInfo2.getTaskId()), internalTaskInfo2.getTopActivityNameForDebugLogging());
            default:
                TaskInfo taskInfo = (TaskInfo) obj;
                return String.format("shouldIncludeTask taskId %d; topActivity %s", Integer.valueOf(taskInfo.taskId), taskInfo.topActivity);
        }
    }
}
