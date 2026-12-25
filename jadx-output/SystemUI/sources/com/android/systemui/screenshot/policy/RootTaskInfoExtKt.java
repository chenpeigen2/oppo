package com.android.systemui.screenshot.policy;

import android.app.ActivityTaskManager;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RootTaskInfoExtKt {
    public static final int childTaskCount(ActivityTaskManager.RootTaskInfo rootTaskInfo) {
        return rootTaskInfo.childTaskIds.length;
    }

    public static final Sequence childTasksTopDown(ActivityTaskManager.RootTaskInfo rootTaskInfo) {
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.downTo(rootTaskInfo.childTaskIds.length - 1, 0));
        RootTaskInfoExtKt$$ExternalSyntheticLambda0 rootTaskInfoExtKt$$ExternalSyntheticLambda0 = new RootTaskInfoExtKt$$ExternalSyntheticLambda0();
        rootTaskInfoExtKt$$ExternalSyntheticLambda0.f$0 = rootTaskInfo;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.map(sequenceAsSequence, rootTaskInfoExtKt$$ExternalSyntheticLambda0);
    }

    public static final boolean hasChildTasks(ActivityTaskManager.RootTaskInfo rootTaskInfo) {
        return !(rootTaskInfo.childTaskUserIds.length == 0);
    }
}
