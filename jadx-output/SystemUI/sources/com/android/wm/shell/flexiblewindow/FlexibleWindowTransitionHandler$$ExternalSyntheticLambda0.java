package com.android.wm.shell.flexiblewindow;

import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.WindowAnimation;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlexibleWindowTransitionHandler$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ Transitions.TransitionFinishCallback f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FlexibleWindowTransitionHandler.lambda$startAnimation$0(this.f$0, this.f$1, (WindowAnimation) obj);
    }
}
