package com.android.wm.shell.unfold;

import android.window.TransitionInfo;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnfoldTransitionHandler$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ UnfoldTaskAnimator f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        UnfoldTransitionHandler.lambda$startAnimation$1(this.f$0, (TransitionInfo.Change) obj);
    }
}
