package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import com.android.wm.shell.bubbles.BubbleHelper;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda10 implements Function {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return StageTaskListener.lambda$onTaskVanished$12(this.f$0, (BubbleHelper) obj);
    }
}
