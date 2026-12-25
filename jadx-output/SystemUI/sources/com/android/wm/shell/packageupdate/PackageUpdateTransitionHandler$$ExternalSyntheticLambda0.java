package com.android.wm.shell.packageupdate;

import android.animation.Animator;
import android.view.SurfaceControl;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PackageUpdateTransitionHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ PackageUpdateTransitionHandler f$1;
    public /* synthetic */ UpdateChanges f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return PackageUpdateTransitionHandler.startAnimation$lambda$3(this.f$0, this.f$1, this.f$2, this.f$3, (Animator) obj);
    }
}
