package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CarWindowDecorViewModel$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ CarWindowDecorViewModel f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.lambda$insetsChanged$1(this.f$1, (ActivityManager.RunningTaskInfo) obj);
    }
}
