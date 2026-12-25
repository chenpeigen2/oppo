package com.android.wm.shell.recents;

import android.app.ActivityManager;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda8 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return RecentsTransitionHandler.RecentsController.lambda$startSyntheticTransition$3((ActivityManager.RunningTaskInfo) obj);
    }
}
