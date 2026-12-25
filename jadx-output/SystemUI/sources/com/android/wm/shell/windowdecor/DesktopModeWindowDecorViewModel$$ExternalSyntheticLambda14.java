package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda14 implements Consumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DesktopActivityOrientationChangeHandler) obj).handleActivityOrientationChange(this.f$0, this.f$1);
    }
}
