package com.android.wm.shell.bubbles;

import android.annotation.Nullable;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.View;
import android.window.WindowAnimationState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface BubbleExpandedViewTransitionAnimator {
    void animateConvert(SurfaceControl.Transaction transaction, Rect rect, float f, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Runnable runnable);

    void animateExpand(@Nullable BubbleViewProvider bubbleViewProvider, @Nullable Runnable runnable);

    boolean canExpandView(BubbleViewProvider bubbleViewProvider);

    @Nullable
    WindowAnimationState cancelAnimation();

    boolean isExpanded();

    @Nullable
    BubbleViewProvider prepareConvertedView(BubbleViewProvider bubbleViewProvider);

    void removeViewFromTransition(View view);
}
