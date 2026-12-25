package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 implements Predicate {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return DesktopModeWindowDecorViewModel.lambda$checkNumberOfOtherInstances$15(this.f$0, this.f$1, (ActivityManager.RecentTaskInfo) obj);
    }
}
