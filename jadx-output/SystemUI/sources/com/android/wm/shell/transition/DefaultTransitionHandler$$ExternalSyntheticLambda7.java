package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.transition.Transitions;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class DefaultTransitionHandler$$ExternalSyntheticLambda7 implements Consumer {
    public /* synthetic */ DefaultTransitionHandler f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ TransitionInfo f$3;
    public /* synthetic */ Transitions.TransitionFinishCallback f$4;
    public /* synthetic */ SurfaceControl.Transaction f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f$0.lambda$startAnimation$1(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, false, (WindowAnimation) obj);
    }
}
