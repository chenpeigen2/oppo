package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DragLayout$$ExternalSyntheticLambda0 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Objects.isNull((ActivityManager.RunningTaskInfo) obj);
    }
}
