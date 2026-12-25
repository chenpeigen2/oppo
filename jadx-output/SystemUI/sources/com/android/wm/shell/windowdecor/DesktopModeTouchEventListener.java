package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.input.InputManager;
import android.os.IBinder;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.common.InputPilferer;
import com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DesktopModeTouchEventListener extends GestureDetector.SimpleOnGestureListener implements View.OnClickListener, WindowDecorLinearLayout.GestureInterceptor, View.OnLongClickListener, View.OnGenericMotionListener, DragDetector.MotionEventHandler {
    private static final long APP_HANDLE_HOLD_TO_DRAG_DURATION_MS = 100;
    private static final long APP_HEADER_HOLD_TO_DRAG_DURATION_MS = 0;
    private static final String TAG = "DesktopModeTouchEventListener";

    @NonNull
    private final DesktopModeWindowDecorViewModel.AppHandleMotionEventHandler mAppHandleMotionEventHandler;
    private final DesktopModeWindowDecorViewModel.CaptionTouchStatusListener mCaptionTouchStatusListener;

    @NonNull
    private final Context mContext;

    @NonNull
    private final DesktopModeUiEventLogger mDesktopModeUiEventLogger;

    @NonNull
    private final DesktopTasksController mDesktopTasksController;

    @NonNull
    private final DesktopUserRepositories mDesktopUserRepositories;
    private boolean mDragInterrupted;

    @NonNull
    private final DragPositioningCallback mDragPositioningCallback;
    private final GestureDetector mGestureDetector;

    @NonNull
    private final WindowDecorationGestureExclusionTracker mGestureExclusionTracker;
    private final DragDetector mHandleDragDetector;
    private final DragDetector mHeaderDragDetector;
    private final InputManager mInputManager;

    @NonNull
    private final InputPilferer mInputPilferer;
    private boolean mIsCustomHeaderGesture;
    private boolean mIsDragging;
    private boolean mIsResizeGesture;
    private boolean mLongClickDisabled;

    @NonNull
    private final MultiDisplayDragMoveIndicatorController mMultiDisplayDragMoveIndicatorController;
    private final PinnedLayerController mPinnedLayerController;

    @NonNull
    private final ShellDesktopState mShellDesktopState;
    private final int mTaskId;

    @NonNull
    private final TaskOperations mTaskOperations;

    @NonNull
    private final Supplier<SurfaceControl.Transaction> mTransactionFactory;

    @NonNull
    private final WindowDecorationActions mWindowDecorationActions;

    @NonNull
    private final Function<Integer, WindowDecorationWrapper> mWindowDecorationFinder;
    private final Rect mOnDragStartInitialBounds = new Rect();
    private final Rect mCurrentBounds = new Rect();
    private int mDragPointerId = -1;
    private DesktopModeEventLogger.Companion.InputMethod mInputMethod = DesktopModeEventLogger.getInputMethodType(0);
    private int mCurrentPointerIconType = 1000;

    public DesktopModeTouchEventListener(@NonNull Context context, @NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull DragPositioningCallback dragPositioningCallback, @NonNull Function<Integer, WindowDecorationWrapper> function, @NonNull DesktopTasksController desktopTasksController, @NonNull TaskOperations taskOperations, @NonNull DesktopModeUiEventLogger desktopModeUiEventLogger, @NonNull WindowDecorationActions windowDecorationActions, @NonNull DesktopUserRepositories desktopUserRepositories, @NonNull WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker, @NonNull InputPilferer inputPilferer, InputManager inputManager, @NonNull ShellDesktopState shellDesktopState, @NonNull MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, @NonNull Supplier<SurfaceControl.Transaction> supplier, DesktopModeWindowDecorViewModel.CaptionTouchStatusListener captionTouchStatusListener, @NonNull DesktopModeWindowDecorViewModel.AppHandleMotionEventHandler appHandleMotionEventHandler, PinnedLayerController pinnedLayerController) {
        this.mContext = context;
        this.mDragPositioningCallback = dragPositioningCallback;
        this.mWindowDecorationFinder = function;
        this.mDesktopTasksController = desktopTasksController;
        this.mTaskOperations = taskOperations;
        this.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
        this.mWindowDecorationActions = windowDecorationActions;
        this.mDesktopUserRepositories = desktopUserRepositories;
        this.mGestureExclusionTracker = windowDecorationGestureExclusionTracker;
        this.mInputPilferer = inputPilferer;
        this.mInputManager = inputManager;
        this.mShellDesktopState = shellDesktopState;
        this.mMultiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        this.mTransactionFactory = supplier;
        this.mCaptionTouchStatusListener = captionTouchStatusListener;
        this.mAppHandleMotionEventHandler = appHandleMotionEventHandler;
        this.mPinnedLayerController = pinnedLayerController;
        this.mTaskId = runningTaskInfo.taskId;
        int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mHandleDragDetector = new DragDetector(this, 100L, scaledTouchSlop);
        this.mHeaderDragDetector = new DragDetector(this, APP_HEADER_HOLD_TO_DRAG_DURATION_MS, scaledTouchSlop);
        this.mGestureDetector = new GestureDetector(context, this);
    }

    private DesktopModeEventLogger.Companion.InputMethod getInputMethod(MotionEvent motionEvent) {
        return DesktopModeEventLogger.getInputMethodFromMotionEvent(motionEvent);
    }

    @NonNull
    private String getResourceName(View view) {
        if (view == null) {
            return "null";
        }
        int id = view.getId();
        return id == R.id.back_button ? "back_button" : id == R.id.caption_handle ? "caption_handle" : id == R.id.close_window ? "close_window" : id == R.id.desktop_mode_caption ? "desktop_mode_caption" : id == R.id.maximize_window ? "maximize_window" : id == R.id.minimize_window ? "minimize_window" : id == R.id.open_menu_button ? "open_menu_button" : "unknown";
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r6 != 3) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean handleFreeformMotionEvent(com.android.wm.shell.windowdecor.WindowDecorationWrapper r26, android.app.ActivityManager.RunningTaskInfo r27, android.view.View r28, android.view.MotionEvent r29) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeTouchEventListener.handleFreeformMotionEvent(com.android.wm.shell.windowdecor.WindowDecorationWrapper, android.app.ActivityManager$RunningTaskInfo, android.view.View, android.view.MotionEvent):boolean");
    }

    private boolean handleNonFreeformMotionEvent(WindowDecorationWrapper windowDecorationWrapper, View view, MotionEvent motionEvent) {
        int id = view.getId();
        String resourceName = getResourceName(view);
        WdLog.motionEventLogD(TAG, this.mTaskId, "handleNonFreeformMotionEvent(%s)", resourceName);
        if (id != R.id.caption_handle) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "handleNonFreeformMotionEvent(%s) unsupported view, ignoring", resourceName);
            return false;
        }
        DesktopModeWindowDecorViewModel.AppHandleMotionEventHandler appHandleMotionEventHandler = this.mAppHandleMotionEventHandler;
        DesktopModeTouchEventListener$$ExternalSyntheticLambda0 desktopModeTouchEventListener$$ExternalSyntheticLambda0 = new DesktopModeTouchEventListener$$ExternalSyntheticLambda0();
        desktopModeTouchEventListener$$ExternalSyntheticLambda0.f$0 = this;
        desktopModeTouchEventListener$$ExternalSyntheticLambda0.f$1 = resourceName;
        desktopModeTouchEventListener$$ExternalSyntheticLambda0.f$2 = windowDecorationWrapper;
        VarHandle.storeStoreFence();
        appHandleMotionEventHandler.onMotionEvent(motionEvent, windowDecorationWrapper, desktopModeTouchEventListener$$ExternalSyntheticLambda0);
        boolean z = this.mIsDragging;
        updateDragStatus(windowDecorationWrapper, motionEvent);
        boolean z2 = true;
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            z2 = false;
        }
        WdLog.motionEventLogD(TAG, this.mTaskId, "handleNonFreeformMotionEvent(%s) wasDragging=%b isDragging=%b upOrCancel=%b", resourceName, Boolean.valueOf(z), Boolean.valueOf(this.mIsDragging), Boolean.valueOf(z2));
        if (z && z2) {
            view.setPressed(false);
        }
        return z;
    }

    private static boolean isAppHeader(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.isFreeform();
    }

    private boolean isPinned(ActivityManager.RunningTaskInfo runningTaskInfo) {
        PinnedLayerController pinnedLayerController = this.mPinnedLayerController;
        return pinnedLayerController != null && pinnedLayerController.isPinned(runningTaskInfo.taskId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleNonFreeformMotionEvent$0(String str, WindowDecorationWrapper windowDecorationWrapper) {
        WdLog.logD(TAG, this.mTaskId, "handleNonFreeformMotionEvent(%s) drag interrupted", str);
        this.mDragInterrupted = true;
        setIsDragging(windowDecorationWrapper, false);
    }

    private void setIsDragging(WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        this.mIsDragging = z;
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.setIsDragging(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void updateDragStatus(com.android.wm.shell.windowdecor.WindowDecorationWrapper r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            int r0 = r5.getActionMasked()
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L10
            r1 = 3
            if (r0 == r1) goto L18
            goto L1e
        L10:
            boolean r0 = r3.mDragInterrupted
            if (r0 != 0) goto L1e
            r3.setIsDragging(r4, r1)
            goto L1e
        L18:
            r0 = 0
            r3.mDragInterrupted = r0
            r3.setIsDragging(r4, r0)
        L1e:
            int r4 = r3.mTaskId
            int r5 = r5.getAction()
            java.lang.String r5 = android.view.MotionEvent.actionToString(r5)
            boolean r0 = r3.mIsDragging
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r3 = r3.mDragInterrupted
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r5, r0, r3}
            java.lang.String r5 = "DesktopModeTouchEventListener"
            java.lang.String r0 = "updateDragStatus action=%s updated mIsDragging=%b mDragInterrupted=%b"
            com.android.wm.shell.windowdecor.WdLog.motionEventLogD(r5, r4, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeTouchEventListener.updateDragStatus(com.android.wm.shell.windowdecor.WindowDecorationWrapper, android.view.MotionEvent):void");
    }

    private void updatePointerIcon(MotionEvent motionEvent, int i, IBinder iBinder, int i2) {
        if (this.mCurrentPointerIconType == i2) {
            return;
        }
        WdLog.logD(TAG, this.mTaskId, "updatePointerIcon: iconType=%d, displayId=%d", Integer.valueOf(i2), Integer.valueOf(motionEvent.getDisplayId()));
        this.mInputManager.setPointerIcon(PointerIcon.getSystemIcon(this.mContext, i2), motionEvent.getDisplayId(), motionEvent.getDeviceId(), motionEvent.getPointerId(i), iBinder);
        this.mCurrentPointerIconType = i2;
    }

    private WindowDecorationWrapper updateStateOnTouchEvent(View view, MotionEvent motionEvent, String str) {
        this.mInputMethod = getInputMethod(motionEvent);
        String resourceName = getResourceName(view);
        WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) action=%s", str, resourceName, MotionEvent.actionToString(motionEvent.getAction()));
        int id = view.getId();
        WindowDecorationWrapper windowDecorationWrapperApply = this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapperApply == null) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) but decoration is null, ignoring", str, resourceName);
            return null;
        }
        boolean z = (motionEvent.getSource() & 4098) == 4098;
        this.mLongClickDisabled = (z || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) ? false : true;
        WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) isTouchscreen=%b longClickDisabled=%b", str, resourceName, Boolean.valueOf(z), Boolean.valueOf(this.mLongClickDisabled));
        if (id != R.id.caption_handle && id != R.id.desktop_mode_caption && id != R.id.open_menu_button && id != R.id.close_window && id != R.id.maximize_window && id != R.id.minimize_window) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) unsupported view, ignoring", str, resourceName);
            return null;
        }
        if (motionEvent.isSynthesizedTouchpadGesture()) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) but is touchpad gesture, ignoring", str, resourceName);
            return null;
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = actionMasked == 0;
        boolean z3 = actionMasked == 3 || actionMasked == 1;
        if (z2) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            boolean zCheckTouchEventInCustomizableRegion = windowDecorationWrapperApply.checkTouchEventInCustomizableRegion(motionEvent);
            boolean zContains = this.mGestureExclusionTracker.getExclusionRegion(motionEvent.getDisplayId()).contains(rawX, rawY);
            boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(windowDecorationWrapperApply.getTaskInfo());
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            this.mIsResizeGesture = windowDecorationWrapperApply.shouldResizeListenerHandleEvent(motionEvent, new Point(iArr[0], iArr[1]));
            this.mIsCustomHeaderGesture = zCheckTouchEventInCustomizableRegion && zContains && zIsTransparentCaptionBarAppearance;
            WdLog.motionEventLogD(TAG, this.mTaskId, "%s(%s) handling DOWN(%d, %d) - mIsCustomHeaderGesture=%b, downInCustomizableCaptionRegion=%b, downInExclusionRegion=%b, isTransparentCaption=%b, mIsResizeGesture=%b", str, resourceName, Integer.valueOf(rawX), Integer.valueOf(rawY), Boolean.valueOf(this.mIsCustomHeaderGesture), Boolean.valueOf(zCheckTouchEventInCustomizableRegion), Boolean.valueOf(zContains), Boolean.valueOf(zIsTransparentCaptionBarAppearance), Boolean.valueOf(this.mIsResizeGesture));
        }
        if (z3) {
            this.mIsCustomHeaderGesture = false;
            this.mIsResizeGesture = false;
        }
        return windowDecorationWrapperApply;
    }

    private void updateTouchStatus(MotionEvent motionEvent) {
        if (this.mCaptionTouchStatusListener == null) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mCaptionTouchStatusListener.onCaptionPressed();
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.mCaptionTouchStatusListener.onCaptionReleased();
        }
    }

    @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
    public boolean handleMotionEvent(View view, MotionEvent motionEvent) {
        String resourceName = getResourceName(view);
        WdLog.motionEventLogD(TAG, this.mTaskId, "handleMotionEvent(%s) action=%s", resourceName, MotionEvent.actionToString(motionEvent.getAction()));
        WindowDecorationWrapper windowDecorationWrapperApply = this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapperApply == null) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "handleMotionEvent(%s) but decoration is null, ignoring", resourceName);
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapperApply.getTaskInfo();
        return (!this.mShellDesktopState.canEnterDesktopModeOrShowAppHandle() || isAppHeader(taskInfo)) ? handleFreeformMotionEvent(windowDecorationWrapperApply, taskInfo, view, motionEvent) : handleNonFreeformMotionEvent(windowDecorationWrapperApply, view, motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String resourceName = getResourceName(view);
        WdLog.logD(TAG, this.mTaskId, "onClick(%s)", resourceName);
        if (this.mIsDragging) {
            WdLog.logD(TAG, this.mTaskId, "onClick(%s) while dragging in progress, ignoring", resourceName);
            this.mIsDragging = false;
            return;
        }
        WindowDecorationWrapper windowDecorationWrapperApply = this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapperApply == null) {
            WdLog.logD(TAG, this.mTaskId, "onClick(%s) but decoration is null, ignoring", resourceName);
            return;
        }
        int id = view.getId();
        if (id == R.id.close_window) {
            this.mWindowDecorationActions.onClose(windowDecorationWrapperApply.getTaskInfo());
            return;
        }
        if (id == R.id.back_button) {
            this.mTaskOperations.injectBackKey(windowDecorationWrapperApply.getTaskInfo().displayId);
            return;
        }
        int i = R.id.caption_handle;
        if (id == i || id == R.id.open_menu_button) {
            if (id == i && !windowDecorationWrapperApply.getTaskInfo().isFreeform()) {
                this.mDesktopModeUiEventLogger.log(windowDecorationWrapperApply.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_TAP);
            }
            if (windowDecorationWrapperApply.getHandleMenuController() == null || windowDecorationWrapperApply.getHandleMenuController().isHandleMenuActive()) {
                return;
            }
            this.mWindowDecorationActions.onCaptionViewReceivedInteraction(windowDecorationWrapperApply.getTaskInfo());
            this.mWindowDecorationActions.onOpenHandleMenu(this.mTaskId);
            return;
        }
        if (id != R.id.maximize_window) {
            if (id == R.id.minimize_window) {
                this.mWindowDecorationActions.onMinimize(windowDecorationWrapperApply.getTaskInfo());
            }
        } else {
            boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(windowDecorationWrapperApply.getTaskInfo().userId).isTaskInFullImmersiveState(windowDecorationWrapperApply.getTaskInfo().taskId);
            WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
            if (zIsTaskInFullImmersiveState) {
                windowDecorationActions.onImmersiveOrRestore(windowDecorationWrapperApply.getTaskInfo());
            } else {
                windowDecorationActions.onMaximizeOrRestore(windowDecorationWrapperApply.getTaskInfo().taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, this.mInputMethod);
            }
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(@NonNull MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.mIsDragging || (!(actionMasked == 1 || actionMasked == 3) || this.mDesktopUserRepositories.getCurrent().isTaskInFullImmersiveState(this.mTaskId))) {
            return false;
        }
        this.mWindowDecorationActions.onMaximizeOrRestore(this.mTaskId, ToggleTaskSizeInteraction.AmbiguousSource.DOUBLE_TAP, this.mInputMethod);
        return true;
    }

    @Override // android.view.View.OnGenericMotionListener
    public boolean onGenericMotion(View view, MotionEvent motionEvent) {
        this.mInputMethod = getInputMethod(motionEvent);
        WindowDecorationWrapper windowDecorationWrapperApply = this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapperApply == null) {
            return false;
        }
        int id = view.getId();
        if (motionEvent.getAction() == 9 && id == R.id.maximize_window) {
            if (windowDecorationWrapperApply.getLayoutMenuController() == null) {
                return false;
            }
            windowDecorationWrapperApply.getLayoutMenuController().setHeaderMaximizeButtonHovered(true);
            if (!windowDecorationWrapperApply.getLayoutMenuController().isLayoutMenuActive()) {
                windowDecorationWrapperApply.getLayoutMenuController().onLayoutButtonHoverEnter();
            }
            return true;
        }
        if (motionEvent.getAction() != 10 || id != R.id.maximize_window || windowDecorationWrapperApply.getLayoutMenuController() == null) {
            return false;
        }
        windowDecorationWrapperApply.getLayoutMenuController().setHeaderMaximizeButtonHovered(false);
        windowDecorationWrapperApply.getLayoutMenuController().onLayoutButtonHoverStateChanged();
        if (!windowDecorationWrapperApply.getLayoutMenuController().isLayoutMenuActive()) {
            windowDecorationWrapperApply.getLayoutMenuController().onLayoutButtonHoverExit();
        }
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorLinearLayout.GestureInterceptor
    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent) {
        WindowDecorationWrapper windowDecorationWrapperUpdateStateOnTouchEvent = updateStateOnTouchEvent(viewGroup, motionEvent, "onInterceptTouchEvent");
        if (windowDecorationWrapperUpdateStateOnTouchEvent == null) {
            return false;
        }
        String resourceName = getResourceName(viewGroup);
        boolean z = this.mIsCustomHeaderGesture;
        if (z || this.mIsResizeGesture) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "onInterceptTouchEvent(%s) but mIsCustomHeaderGesture=%b IsResizeGesture=%b, ignoring", resourceName, Boolean.valueOf(z), Boolean.valueOf(this.mIsResizeGesture));
            return false;
        }
        boolean zOnInterceptTouchEvent = isAppHeader(windowDecorationWrapperUpdateStateOnTouchEvent.getTaskInfo()) ? this.mHeaderDragDetector.onInterceptTouchEvent(viewGroup, motionEvent) : this.mHandleDragDetector.onInterceptTouchEvent(viewGroup, motionEvent);
        if (zOnInterceptTouchEvent) {
            this.mInputPilferer.pilferPointers(viewGroup);
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        String resourceName = getResourceName(view);
        WdLog.logD(TAG, this.mTaskId, "onLongClick(%s)", resourceName);
        if (view.getId() != R.id.maximize_window) {
            WdLog.logD(TAG, this.mTaskId, "onLongClick(%s) but view is unsupported, ignoring", resourceName);
            return false;
        }
        if (this.mLongClickDisabled) {
            WdLog.logD(TAG, this.mTaskId, "onLongClick(%s) but long click is disabled, ignoring", resourceName);
            return false;
        }
        WindowDecorationWrapper windowDecorationWrapperApply = this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapperApply == null) {
            WdLog.logD(TAG, this.mTaskId, "onLongClick(%s) but decoration is null, ignoring", resourceName);
            return false;
        }
        this.mWindowDecorationActions.onCaptionViewReceivedInteraction(windowDecorationWrapperApply.getTaskInfo());
        if (windowDecorationWrapperApply.getIsDragging()) {
            WdLog.logD(TAG, this.mTaskId, "onLongClick(%s) but is dragging, skip creating layout menu", resourceName);
            return true;
        }
        if (windowDecorationWrapperApply.getLayoutMenuController() != null && !windowDecorationWrapperApply.getLayoutMenuController().isLayoutMenuActive()) {
            WdLog.logD(TAG, this.mTaskId, "onLongClick(%s) creating layout menu", resourceName);
            windowDecorationWrapperApply.getLayoutMenuController().createLayoutMenu();
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        WindowDecorationWrapper windowDecorationWrapperUpdateStateOnTouchEvent = updateStateOnTouchEvent(view, motionEvent, "onTouch");
        if (windowDecorationWrapperUpdateStateOnTouchEvent == null) {
            return false;
        }
        boolean z = motionEvent.getActionMasked() == 0;
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapperUpdateStateOnTouchEvent.getTaskInfo();
        if (z) {
            this.mWindowDecorationActions.onCaptionViewReceivedInteraction(taskInfo);
        }
        String resourceName = getResourceName(view);
        boolean z2 = this.mIsCustomHeaderGesture;
        if (z2 || this.mIsResizeGesture) {
            WdLog.motionEventLogD(TAG, this.mTaskId, "onTouch(%s) but mIsCustomHeaderGesture=%b mIsResizeGesture=%b, ignoring", resourceName, Boolean.valueOf(z2), Boolean.valueOf(this.mIsResizeGesture));
            return false;
        }
        if (z) {
            this.mInputPilferer.pilferPointers(view);
        }
        return isAppHeader(taskInfo) ? this.mHeaderDragDetector.onMotionEvent(view, motionEvent) : this.mHandleDragDetector.onMotionEvent(view, motionEvent);
    }
}
