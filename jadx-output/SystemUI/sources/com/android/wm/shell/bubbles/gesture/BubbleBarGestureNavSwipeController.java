package com.android.wm.shell.bubbles.gesture;

import android.content.Context;
import android.view.ViewConfiguration;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubblesNavBarGestureTracker;
import com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler;
import com.android.wm.shell.bubbles.animation.OverScroll;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleBarGestureNavSwipeController {
    private static final float COLLAPSE_THRESHOLD = 0.02f;
    private static final Companion Companion = new Companion(null);
    private final BubbleData bubbleData;
    private final BubblesNavBarGestureTracker bubblesNavBarGestureTracker;
    private final int minFlingVelocity;
    private final BubblePositioner positioner;
    private final BubblesNavBarMotionEventHandler.MotionEventListener swipeListener = new BubblesNavBarMotionEventHandler.MotionEventListener() { // from class: com.android.wm.shell.bubbles.gesture.BubbleBarGestureNavSwipeController$swipeListener$1
        @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
        public void onCancel() {
        }

        @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
        public void onDown(float f, float f2) {
        }

        @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
        public void onMove(float f, float f2) {
            if (this.this$0.bubbleData.isExpanded()) {
                this.this$0.updateSwipeAmount((int) (-Math.min(f2, 0.0f)));
            } else {
                BubbleLog.e$default("BubbleBarGestureNavSwipeListener - gesture monitor (%s) is registered while we're collapsed", new Object[]{this}, null, 4, null);
                this.this$0.stopMonitoring();
            }
        }

        @Override // com.android.wm.shell.bubbles.BubblesNavBarMotionEventHandler.MotionEventListener
        public void onUp(float f, float f2) {
            if (this.this$0.shouldCollapse(f2)) {
                this.this$0.bubbleData.setExpanded(false);
            }
            this.this$0.updateSwipeAmount(0);
        }
    };
    private int swipedAmount;

    public BubbleBarGestureNavSwipeController(Context context, BubbleData bubbleData, BubblePositioner bubblePositioner) {
        this.bubbleData = bubbleData;
        this.positioner = bubblePositioner;
        this.bubblesNavBarGestureTracker = new BubblesNavBarGestureTracker(context, bubblePositioner);
        this.minFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    private final boolean isPastCollapseThreshold() {
        return this.bubbleData.isExpanded() && ((float) this.swipedAmount) > ((float) this.positioner.getExpandedViewHeightForBubbleBar(false)) * COLLAPSE_THRESHOLD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldCollapse(float f) {
        float fAbs = f < 0.0f ? Math.abs(f) : 0.0f;
        if (fAbs > this.minFlingVelocity) {
            BubbleLog.d$default("BubbleBarGestureNavSwipeListener.shouldCollapse() collapse, swipe up velocity=%f minV=%d", new Object[]{Float.valueOf(fAbs), Integer.valueOf(this.minFlingVelocity)}, null, 4, null);
            return true;
        }
        if (isPastCollapseThreshold()) {
            BubbleLog.d$default("BubbleBarGestureNavSwipeListener.shouldCollapse() collapse  past threshold, swiped=%d", new Object[]{Integer.valueOf(this.swipedAmount)}, null, 4, null);
            return true;
        }
        BubbleLog.d$default("BubbleBarGestureNavSwipeListener.shouldCollapse() not collapsing", null, null, 6, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSwipeAmount(int i) {
        if (this.bubbleData.isExpanded()) {
            this.swipedAmount = OverScroll.dampedScroll(i, this.positioner.getExpandedViewHeightForBubbleBar(false));
        }
    }

    public final BubblesNavBarMotionEventHandler.MotionEventListener getSwipeListener() {
        return this.swipeListener;
    }

    public final void startMonitoring() {
        this.bubblesNavBarGestureTracker.start(this.swipeListener);
    }

    public final void stopMonitoring() {
        this.bubblesNavBarGestureTracker.stop();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
