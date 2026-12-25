package com.android.wm.shell.flexiblewindow;

import android.view.SurfaceControl;
import android.window.TransitionInfo;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlexibleWindowTransitionHandler$$ExternalSyntheticLambda1 implements BiConsumer {
    public /* synthetic */ TransitionInfo f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        FlexibleWindowTransitionHandler.lambda$startAnimation$1(this.f$0, this.f$1, (TransitionInfo.Change) obj, (Float) obj2);
    }
}
