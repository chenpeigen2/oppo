package com.android.wm.shell.compatui.letterbox.events;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.suppliers.WindowContainerTransactionSupplier;
import com.android.wm.shell.compatui.letterbox.animations.LetterboxAnimationHandler;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ReachabilityGestureListener extends GestureDetector.SimpleOnGestureListener {
    private final Rect activityBounds = new Rect();
    private final LetterboxAnimationHandler animationHandler;
    private final LetterboxState letterboxState;
    private final int taskId;
    private final WindowContainerToken token;
    private final Transitions transitions;
    private final WindowContainerTransactionSupplier wctSupplier;

    public ReachabilityGestureListener(int i, WindowContainerToken windowContainerToken, Transitions transitions, LetterboxAnimationHandler letterboxAnimationHandler, WindowContainerTransactionSupplier windowContainerTransactionSupplier, LetterboxState letterboxState) {
        this.taskId = i;
        this.token = windowContainerToken;
        this.transitions = transitions;
        this.animationHandler = letterboxAnimationHandler;
        this.wctSupplier = windowContainerTransactionSupplier;
        this.letterboxState = letterboxState;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        if (this.activityBounds.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        this.letterboxState.setLastInputSourceId(this.taskId);
        WindowContainerTransaction windowContainerTransaction = this.wctSupplier.get();
        WindowContainerToken windowContainerToken = this.token;
        windowContainerToken.getClass();
        windowContainerTransaction.setReachabilityOffset(windowContainerToken, this.taskId, rawX, rawY);
        this.transitions.startTransition(Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY, windowContainerTransaction, this.animationHandler);
        return true;
    }

    public final void updateActivityBounds(Rect rect) {
        this.activityBounds.set(rect);
    }
}
