package com.android.wm.shell.back;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.RemoteTransition;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BackAnimationController$BackTransitionHandler$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BackAnimationController.BackTransitionHandler.AnonymousClass1 f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ IBinder f$3;
    public /* synthetic */ RemoteTransition f$4;
    public /* synthetic */ Transitions.TransitionFinishCallback f$5;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        this.f$0.lambda$onTransitionFinished$0(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
