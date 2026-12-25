package com.oplus.zoom.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.transition.Transitions;
import com.oplus.zoom.ZoomRootTaskManager;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomTransitionController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean[] f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ Transitions.TransitionFinishCallback f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ZoomTransitionController.lambda$startAnimation$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (ZoomRootTaskManager) obj);
    }
}
