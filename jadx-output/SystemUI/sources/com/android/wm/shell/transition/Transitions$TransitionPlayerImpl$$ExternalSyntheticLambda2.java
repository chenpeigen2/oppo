package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ Transitions.TransitionPlayerImpl f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$onTransitionReady$0(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
