package com.android.wm.shell.desktopmode.multidesks;

import android.view.SurfaceControl;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeskSwitchTransitionHandler$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Ref$IntRef f$0;
    public /* synthetic */ DeskSwitchTransitionHandler f$1;
    public /* synthetic */ DeskSwitchTransitionHandler.DeskSwitchChanges f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ Transitions.TransitionFinishCallback f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return DeskSwitchTransitionHandler.startAnimation$lambda$14(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
