package com.android.wm.shell.transition;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        FocusTransitionObserver.lambda$notifyTaskFocusChanged$2(this.f$0, this.f$1, this.f$2, (FocusTransitionListener) obj, (Executor) obj2);
    }
}
