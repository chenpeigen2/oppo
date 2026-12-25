package com.android.wm.shell.flexibletask;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda39 implements Runnable {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ IBinder f$3;
    public /* synthetic */ ArrayList f$4;
    public /* synthetic */ TransitionInfo f$5;
    public /* synthetic */ Transitions.TransitionFinishCallback f$6;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.lambda$mergeExchangeAnimIfNeed$17(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6);
    }
}
