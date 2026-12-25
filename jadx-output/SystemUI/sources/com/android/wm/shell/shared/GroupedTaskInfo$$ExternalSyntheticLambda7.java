package com.android.wm.shell.shared;

import android.app.TaskInfo;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GroupedTaskInfo$$ExternalSyntheticLambda7 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return GroupedTaskInfo.lambda$ensureAllMinimizedIdsPresent$2(this.f$0, (TaskInfo) obj);
    }
}
