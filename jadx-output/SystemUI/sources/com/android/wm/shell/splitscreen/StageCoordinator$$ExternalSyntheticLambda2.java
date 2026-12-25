package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.window.WindowContainerTransaction;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ WindowContainerTransaction f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StageCoordinator.lambda$prepareExitSplitScreen$20(this.f$0, this.f$1, (ActivityManager.RunningTaskInfo) obj);
    }
}
