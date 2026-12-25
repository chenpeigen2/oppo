package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallback;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.oplus.onehanded.OneHandedConstant;
import java.util.ArrayList;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class FluidResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler {
    private static final long LONG_CUJ_TIMEOUT_MS = 10000;
    private final DragPositioningCallbackUtility.ChangeBoundsResult mChangeBoundsResult;
    private int mCtrlType;
    private final DesktopState mDesktopState;
    private DisplayController mDisplayController;
    private ArrayList<DragPositioningCallbackUtility.DragEventListener> mDragEventListeners;
    private IBinder mDragResizeEndTransition;

    @ShellMainThread
    private final Handler mHandler;
    private boolean mHasDragResized;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private boolean mIsResizingOrAnimatingResize;
    private final PointF mRepositionStartPoint;
    private final Rect mRepositionTaskBounds;
    private int mRotation;
    private final Rect mStableBounds;
    private final Rect mTaskBoundsAtDragStart;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final Supplier<SurfaceControl.Transaction> mTransactionSupplier;
    private final Transitions mTransitions;
    private final WindowDecorationWrapper mWindowDecoration;

    public FluidResizeTaskPositioner(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, Supplier<SurfaceControl.Transaction> supplier, DesktopState desktopState, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler) {
        this.mDragEventListeners = new ArrayList<>();
        this.mStableBounds = new Rect();
        this.mTaskBoundsAtDragStart = new Rect();
        this.mRepositionStartPoint = new PointF();
        this.mRepositionTaskBounds = new Rect();
        this.mChangeBoundsResult = new DragPositioningCallbackUtility.ChangeBoundsResult();
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mTransitions = transitions;
        this.mWindowDecoration = windowDecorationWrapper;
        this.mDisplayController = displayController;
        this.mTransactionSupplier = supplier;
        this.mDesktopState = desktopState;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mHandler = handler;
    }

    private InteractionJankMonitor.Configuration.Builder createLongTimeoutJankConfigBuilder(int i) {
        return InteractionJankMonitor.Configuration.Builder.withSurface(i, this.mWindowDecoration.getDecorWindowContext(), this.mWindowDecoration.getTaskSurface(), this.mHandler).setTimeout(LONG_CUJ_TIMEOUT_MS);
    }

    private boolean isResizing() {
        int i = this.mCtrlType;
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mDragEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void close() {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public boolean isResizingOrAnimating() {
        return this.mIsResizingOrAnimatingResize;
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningEnd(int i, float f, float f2) {
        if (isResizing() && this.mHasDragResized) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setDragResizing(this.mWindowDecoration.getTaskInfo().token, false);
            DragPositioningCallbackUtility.changeBounds(this.mCtrlType, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mStableBounds, DragPositioningCallbackUtility.calculateDelta(f, f2, this.mRepositionStartPoint), this.mDisplayController, this.mWindowDecoration, this.mDesktopState.canEnterDesktopMode(), this.mChangeBoundsResult);
            if (this.mChangeBoundsResult.boundsChanged) {
                windowContainerTransaction.setBounds(this.mWindowDecoration.getTaskInfo().token, this.mRepositionTaskBounds);
            }
            this.mDragResizeEndTransition = this.mTransitions.startTransition(6, windowContainerTransaction, this);
        } else if (this.mCtrlType == 0) {
            DragPositioningCallbackUtility.updateTaskBounds(this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mRepositionStartPoint, f, f2);
            this.mInteractionJankMonitor.end(OneHandedConstant.ARROW_BITMAP_WIDTH);
        }
        this.mTaskBoundsAtDragStart.setEmpty();
        this.mRepositionStartPoint.set(0.0f, 0.0f);
        this.mCtrlType = 0;
        this.mHasDragResized = false;
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningMove(int i, float f, float f2) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        DragPositioningCallbackUtility.changeBounds(this.mCtrlType, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mStableBounds, DragPositioningCallbackUtility.calculateDelta(f, f2, this.mRepositionStartPoint), this.mDisplayController, this.mWindowDecoration, this.mDesktopState.canEnterDesktopMode(), this.mChangeBoundsResult);
        if (isResizing() && this.mChangeBoundsResult.boundsChanged) {
            if (!this.mHasDragResized) {
                ArrayList<DragPositioningCallbackUtility.DragEventListener> arrayList = this.mDragEventListeners;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    DragPositioningCallbackUtility.DragEventListener dragEventListener = arrayList.get(i2);
                    i2++;
                    dragEventListener.onDragMove(this.mWindowDecoration.getTaskInfo().taskId);
                }
                windowContainerTransaction.setDragResizing(this.mWindowDecoration.getTaskInfo().token, true);
            }
            windowContainerTransaction.setBounds(this.mWindowDecoration.getTaskInfo().token, this.mRepositionTaskBounds);
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
            this.mHasDragResized = true;
            this.mIsResizingOrAnimatingResize = true;
        } else if (this.mCtrlType == 0) {
            this.mInteractionJankMonitor.begin(createLongTimeoutJankConfigBuilder(OneHandedConstant.ARROW_BITMAP_WIDTH));
            SurfaceControl.Transaction transaction = this.mTransactionSupplier.get();
            DragPositioningCallbackUtility.setPositionOnDrag(this.mWindowDecoration, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mRepositionStartPoint, transaction, f, f2);
            transaction.apply();
        }
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningStart(@DragPositioningCallback.CtrlType int i, int i2, float f, float f2, @DragPositioningCallback.InputMethodType int i3) {
        this.mCtrlType = i;
        this.mTaskBoundsAtDragStart.set(this.mWindowDecoration.getTaskInfo().configuration.windowConfiguration.getBounds());
        this.mRepositionStartPoint.set(f, f2);
        if (isResizing()) {
            this.mInteractionJankMonitor.begin(createLongTimeoutJankConfigBuilder(106));
        }
        this.mRepositionTaskBounds.set(this.mTaskBoundsAtDragStart);
        int displayRotation = this.mWindowDecoration.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        if (this.mStableBounds.isEmpty() || this.mRotation != displayRotation) {
            this.mRotation = displayRotation;
            this.mDisplayController.getDisplayLayout(this.mWindowDecoration.getDisplay().getDisplayId()).getStableBounds(this.mStableBounds);
        }
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (iBinder.equals(this.mDragResizeEndTransition)) {
            this.mIsResizingOrAnimatingResize = false;
            this.mDragResizeEndTransition = null;
            this.mInteractionJankMonitor.end(106);
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void removeDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mDragEventListeners.remove(dragEventListener);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            Point endRelOffset = change.getEndRelOffset();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
        }
        transaction.apply();
        if (iBinder.equals(this.mDragResizeEndTransition)) {
            this.mIsResizingOrAnimatingResize = false;
            this.mDragResizeEndTransition = null;
        }
        transitionFinishCallback.onTransitionFinished(null);
        this.mInteractionJankMonitor.end(106);
        return true;
    }

    public FluidResizeTaskPositioner(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, DesktopState desktopState, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler) {
        this(shellTaskOrganizer, transitions, windowDecorationWrapper, displayController, new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), desktopState, interactionJankMonitor, handler);
    }
}
