package com.android.wm.shell.transition;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DefaultMixedTransition$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ BubbleTransitions f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;
    public /* synthetic */ Transitions.TransitionFinishCallback f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DefaultMixedTransition.lambda$animateEnterBubblesFromBubble$3(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Transitions.TransitionHandler) obj);
    }
}
