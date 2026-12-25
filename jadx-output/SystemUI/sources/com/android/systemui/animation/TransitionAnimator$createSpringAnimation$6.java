package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransitionAnimator$createSpringAnimation$6 implements Runnable {
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TransitionAnimator.access$onAnimationStart(this.this$0, this.$controller, this.$isExpandingFullyAbove, this.$windowBackgroundLayer, this.$transitionContainerOverlay, this.$openingWindowSyncViewOverlay);
    }
}
