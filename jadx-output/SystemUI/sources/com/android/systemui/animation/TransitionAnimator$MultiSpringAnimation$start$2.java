package com.android.systemui.animation;

import android.view.Choreographer;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransitionAnimator$MultiSpringAnimation$start$2 implements Choreographer.FrameCallback {
    public /* synthetic */ TransitionAnimator.MultiSpringAnimation this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.this$0.initAndStartSprings(j / 1000000);
    }
}
