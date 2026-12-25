package com.android.wm.shell.bubbles.animation;

import android.annotation.NonNull;
import android.graphics.PointF;
import com.android.wm.shell.bubbles.BubbleExpandedView;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ExpandedViewAnimationController {
    void animateBackToExpanded();

    void animateCollapse(Runnable runnable, Runnable runnable2, PointF pointF);

    void animateExpansion(long j, Runnable runnable, PointF pointF, PointF pointF2);

    void animateForImeVisibilityChange(boolean z);

    void cancelClipAnimation();

    void dump(@NonNull PrintWriter printWriter);

    void reset();

    void setExpandedView(BubbleExpandedView bubbleExpandedView);

    void setSwipeVelocity(float f);

    boolean shouldAnimateExpansion();

    boolean shouldCollapse();

    void updateDrag(float f);
}
