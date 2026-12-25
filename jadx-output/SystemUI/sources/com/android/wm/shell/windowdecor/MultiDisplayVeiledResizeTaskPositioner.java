package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.display.DisplayTopology;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiDisplayDragMoveBoundsCalculator;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallback;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.oplus.onehanded.OneHandedConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MultiDisplayVeiledResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler, Transitions.TransitionObserver, DisplayController.OnDisplaysChangedListener {
    private static final String TAG = "MultiDisplayVeiledResizeTaskPositioner";
    private final DragPositioningCallbackUtility.ChangeBoundsResult changeBoundsResult;
    private int ctrlType;
    private DesktopRepository desktopRepository;
    private final DesktopState desktopState;
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final Set<Integer> displayIds;
    private final List<DragPositioningCallbackUtility.DragEventListener> dragEventListeners;
    private final Handler handler;
    private boolean hasMoved;
    private boolean hasMovedTaskSurfaceOffScreen;
    private DesktopModeEventLogger.Companion.InputMethod inputMethod;
    private final InteractionJankMonitor interactionJankMonitor;
    private boolean isResizingOrAnimatingResize;
    private final MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController;
    private IBinder pendingResizeTransition;
    private final PointF repositionStartPoint;
    private final Rect repositionTaskBounds;
    private DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger;
    private int rotation;
    private boolean shouldRestoreBoundsOnMove;
    private final Rect stableBounds;
    private int startDisplayId;
    private final Rect taskBoundsAtDragStart;
    private final ShellTaskOrganizer taskOrganizer;
    private final Function0 transactionSupplier;
    private final Transitions transitions;
    private final WindowDecorationWrapper windowDecoration;
    public static final Companion Companion = new Companion(null);
    private static final long LONG_CUJ_TIMEOUT_MS = 10000;
    private static final float ALPHA_FOR_WINDOW_ON_DISPLAY_WITH_CURSOR = 1.0f;
    private static final float ALPHA_FOR_WINDOW_ON_NON_CURSOR_DISPLAY = 0.7f;

    public MultiDisplayVeiledResizeTaskPositioner(ShellTaskOrganizer shellTaskOrganizer, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, Function0 function0, Transitions transitions, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, DesktopState desktopState, DesktopTasksController desktopTasksController, DesktopUserRepositories desktopUserRepositories) {
        this.taskOrganizer = shellTaskOrganizer;
        this.windowDecoration = windowDecorationWrapper;
        this.displayController = displayController;
        this.transactionSupplier = function0;
        this.transitions = transitions;
        this.interactionJankMonitor = interactionJankMonitor;
        this.handler = handler;
        this.multiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        this.desktopState = desktopState;
        this.desktopTasksController = desktopTasksController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.dragEventListeners = new ArrayList();
        this.stableBounds = new Rect();
        this.taskBoundsAtDragStart = new Rect();
        this.repositionStartPoint = new PointF();
        this.repositionTaskBounds = new Rect();
        this.changeBoundsResult = new DragPositioningCallbackUtility.ChangeBoundsResult();
        this.displayIds = new LinkedHashSet();
        this.resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.UNKNOWN_RESIZE_TRIGGER;
        this.inputMethod = DesktopModeEventLogger.Companion.InputMethod.UNKNOWN_INPUT_METHOD;
        displayController.addDisplayWindowListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    private final Rect calculateOnMoveRestoredBounds(Rect rect, Rect rect2, float f) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f2 = iWidth;
        float fWidth = f - ((int) (((f - rect2.left) / rect2.width()) * f2));
        int i = rect2.top;
        return new Rect((int) fWidth, i, (int) (fWidth + f2), iHeight + i);
    }

    private final InteractionJankMonitor.Configuration.Builder createLongTimeoutJankConfigBuilder(int i) {
        return InteractionJankMonitor.Configuration.Builder.withSurface(i, this.windowDecoration.getDecorWindowContext(), this.windowDecoration.getTaskSurface(), this.handler).setTimeout(LONG_CUJ_TIMEOUT_MS);
    }

    @DragPositioningCallback.CtrlType
    private static /* synthetic */ void getCtrlType$annotations() {
    }

    private static /* synthetic */ void getRotation$annotations() {
    }

    private final boolean isResizing() {
        int i = this.ctrlType;
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    private final void resetVeilIfVisible() {
        if (this.isResizingOrAnimatingResize) {
            this.windowDecoration.hideResizeVeil();
            this.isResizingOrAnimatingResize = false;
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.dragEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void close() {
        this.displayController.removeDisplayWindowListener(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public boolean isResizingOrAnimating() {
        return this.isResizingOrAnimatingResize;
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningEnd(int i, float f, float f2) {
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: taskId=%d, displayId=%d, x=%f, y=%f", Integer.valueOf(this.windowDecoration.getTaskInfo().taskId), Integer.valueOf(i), Float.valueOf(f), Float.valueOf(f2));
        PointF pointFCalculateDelta = DragPositioningCallbackUtility.calculateDelta(f, f2, this.repositionStartPoint);
        if (isResizing()) {
            boolean zAreEqual = Intrinsics.areEqual(this.taskBoundsAtDragStart, this.repositionTaskBounds);
            WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: boundsChanged=%b", Boolean.valueOf(!zAreEqual));
            if (zAreEqual) {
                resetVeilIfVisible();
            } else {
                DragPositioningCallbackUtility.changeBounds(this.ctrlType, this.repositionTaskBounds, this.taskBoundsAtDragStart, this.stableBounds, pointFCalculateDelta, this.displayController, this.windowDecoration, this.desktopState.canEnterDesktopMode(), this.changeBoundsResult);
                Iterator<DragPositioningCallbackUtility.DragEventListener> it = this.dragEventListeners.iterator();
                while (it.hasNext()) {
                    it.next().onDragResizeEnded(this.windowDecoration.getTaskInfo().taskId, this.resizeTrigger, this.inputMethod, this.repositionTaskBounds);
                }
                this.windowDecoration.updateResizeVeil(this.repositionTaskBounds);
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(this.windowDecoration.getTaskInfo().token, this.repositionTaskBounds);
                DesktopModeUtils.getFreeformCaptionInsets(this.windowDecoration.getTaskInfo());
                IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, this);
                DesktopTasksController desktopTasksController = this.desktopTasksController;
                iBinderStartTransition.getClass();
                desktopTasksController.onDragResizeTransitionStarted(iBinderStartTransition);
            }
            this.desktopTasksController.getDesktopScrimController().updateDesktopScrimOnResize(i, this.windowDecoration.getTaskInfo().taskId, this.repositionTaskBounds);
        } else {
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.startDisplayId);
            DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i);
            if (this.startDisplayId == i || displayLayout == null || displayLayout2 == null) {
                WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: falling back to single-display move (sameDisplay=%b, startLayout=%s, currentLayout=%s)", Boolean.valueOf(this.startDisplayId == i), displayLayout, displayLayout2);
                DragPositioningCallbackUtility.updateTaskBounds(this.repositionTaskBounds, this.taskBoundsAtDragStart, this.repositionStartPoint, f, f2);
            } else {
                this.repositionTaskBounds.set(MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(MultiDisplayDragMoveBoundsCalculator.calculateGlobalDpBoundsForDrag(displayLayout, this.repositionStartPoint, this.taskBoundsAtDragStart, displayLayout2, f, f2), displayLayout2));
            }
            this.interactionJankMonitor.end(OneHandedConstant.ARROW_BITMAP_WIDTH);
        }
        this.ctrlType = 0;
        this.taskBoundsAtDragStart.setEmpty();
        this.repositionStartPoint.set(0.0f, 0.0f);
        this.hasMovedTaskSurfaceOffScreen = false;
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningEnd: bounds=%s", this.repositionTaskBounds);
        return new Rect(this.repositionTaskBounds);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x01ec  */
    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Rect onDragPositioningMove(int r22, float r23, float r24) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.MultiDisplayVeiledResizeTaskPositioner.onDragPositioningMove(int, float, float):android.graphics.Rect");
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningStart(int i, int i2, float f, float f2, int i3) {
        this.ctrlType = i;
        this.startDisplayId = i2;
        this.hasMovedTaskSurfaceOffScreen = false;
        this.taskBoundsAtDragStart.set(this.windowDecoration.getTaskInfo().configuration.windowConfiguration.getBounds());
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningStart: taskId=%d, ctrlType=%d, displayId=%d, x=%f, y=%f, taskBounds=%s", Integer.valueOf(this.windowDecoration.getTaskInfo().taskId), Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f), Float.valueOf(f2), this.taskBoundsAtDragStart);
        if (DesktopExperienceFlags.ENABLE_BOUNDS_RESTORING_ON_DRAG_EXIT.isTrue()) {
            DesktopRepository profile = this.desktopUserRepositories.getProfile(this.windowDecoration.getTaskInfo().userId);
            this.desktopRepository = profile;
            if (profile == null) {
                profile = null;
            }
            boolean zHasBoundsBeforeSnapOrMaximize = profile.hasBoundsBeforeSnapOrMaximize(this.windowDecoration.getTaskInfo());
            this.shouldRestoreBoundsOnMove = zHasBoundsBeforeSnapOrMaximize;
            if (zHasBoundsBeforeSnapOrMaximize) {
                WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onDragPositioningStart: shouldRestoreBoundsOnMove", new Object[0]);
            }
        }
        this.repositionStartPoint.set(f, f2);
        this.hasMoved = false;
        this.inputMethod = DesktopModeEventLogger.Companion.getInputMethodType(i3);
        if (isResizing()) {
            this.resizeTrigger = (i == 1 || i == 2 || i == 4 || i == 8) ? DesktopModeEventLogger.Companion.ResizeTrigger.EDGE : DesktopModeEventLogger.Companion.ResizeTrigger.CORNER;
            Iterator<DragPositioningCallbackUtility.DragEventListener> it = this.dragEventListeners.iterator();
            while (it.hasNext()) {
                it.next().onDragResizeStarted(this.windowDecoration.getTaskInfo().taskId, this.resizeTrigger, this.inputMethod, this.taskBoundsAtDragStart);
            }
            if (!this.taskBoundsAtDragStart.contains((int) f, (int) f2) && !this.windowDecoration.getHasGlobalFocus()) {
                this.desktopTasksController.moveTaskToFront(this.windowDecoration.getTaskInfo());
            }
            this.interactionJankMonitor.begin(createLongTimeoutJankConfigBuilder(106));
        }
        this.repositionTaskBounds.set(this.taskBoundsAtDragStart);
        this.rotation = this.windowDecoration.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.windowDecoration.getTaskInfo().displayId);
        if (displayLayout != null) {
            displayLayout.getStableBounds(this.stableBounds);
        }
        return new Rect(this.repositionTaskBounds);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onTopologyChanged(DisplayTopology displayTopology) {
        this.displayIds.clear();
        if (displayTopology == null) {
            return;
        }
        this.displayIds.addAll(displayTopology.allNodesIdMap().keySet());
        WdLog.logD(TAG, this.windowDecoration.getTaskInfo().taskId, "onTopologyChanged: displayIds=%s", this.displayIds);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (Intrinsics.areEqual(iBinder, this.pendingResizeTransition)) {
            this.pendingResizeTransition = null;
            this.transitions.unregisterObserver(this);
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskDragResizer
    public void removeDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.dragEventListeners.remove(dragEventListener);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null) {
                SurfaceControl leash = change.getLeash();
                Rect endAbsBounds = change.getEndAbsBounds();
                Point endRelOffset = change.getEndRelOffset();
                transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
                transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            }
        }
        transaction.apply();
        resetVeilIfVisible();
        this.ctrlType = 0;
        transitionFinishCallback.onTransitionFinished(null);
        this.isResizingOrAnimatingResize = false;
        this.interactionJankMonitor.end(106);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MultiDisplayVeiledResizeTaskPositioner(ShellTaskOrganizer shellTaskOrganizer, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, Transitions transitions, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, DesktopState desktopState, DesktopTasksController desktopTasksController, DesktopUserRepositories desktopUserRepositories) {
        this(shellTaskOrganizer, windowDecorationWrapper, displayController, new MultiDisplayVeiledResizeTaskPositioner$$ExternalSyntheticLambda0(), transitions, interactionJankMonitor, handler, multiDisplayDragMoveIndicatorController, desktopState, desktopTasksController, desktopUserRepositories);
    }
}
