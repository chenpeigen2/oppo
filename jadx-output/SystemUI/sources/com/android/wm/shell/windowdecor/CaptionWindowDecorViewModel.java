package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CaptionWindowDecorViewModel implements WindowDecorViewModel, FocusTransitionListener {
    private static final String TAG = "CaptionWindowDecorViewModel";

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;
    private final Context mContext;
    private final DesktopConfig mDesktopConfig;
    private final DesktopState mDesktopState;
    private final DisplayController mDisplayController;
    private FocusTransitionObserver mFocusTransitionObserver;
    private final InputManager mInputManager;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private final Choreographer mMainChoreographer;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private boolean mShouldPilferCaptionEvents;
    private final SyncTransactionQueue mSyncQueue;
    private TaskOperations mTaskOperations;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final Transitions mTransitions;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> mWindowDecorViewHostSupplier;
    private final IWindowManager mWindowManager;
    private final Region mExclusionRegion = Region.obtain();
    private final SparseArray<WindowDecorationWrapper> mWindowDecorByTaskId = new SparseArray<>();
    private final ISystemGestureExclusionListener mGestureExclusionListener = new AnonymousClass1();
    private final WindowDecorationWrapper.Factory mWindowDecorationWrapperFactory = new WindowDecorationWrapper.Factory();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel$1, reason: invalid class name */
    class AnonymousClass1 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSystemGestureExclusionChanged$0(Region region, int i) {
            CaptionWindowDecorViewModel.this.mExclusionRegion.set(region);
            CaptionWindowDecorViewModel captionWindowDecorViewModel = CaptionWindowDecorViewModel.this;
            captionWindowDecorViewModel.onExclusionRegionChanged(i, captionWindowDecorViewModel.mExclusionRegion);
        }

        public void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            if (CaptionWindowDecorViewModel.this.mContext.getDisplayId() != i) {
                return;
            }
            ShellExecutor shellExecutor = CaptionWindowDecorViewModel.this.mMainExecutor;
            CaptionWindowDecorViewModel$1$$ExternalSyntheticLambda0 captionWindowDecorViewModel$1$$ExternalSyntheticLambda0 = new CaptionWindowDecorViewModel$1$$ExternalSyntheticLambda0();
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$0 = this;
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$1 = region;
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(captionWindowDecorViewModel$1$$ExternalSyntheticLambda0);
        }
    }

    public CaptionWindowDecorViewModel(Context context, Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2, Choreographer choreographer, IWindowManager iWindowManager, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SyncTransactionQueue syncTransactionQueue, Transitions transitions, FocusTransitionObserver focusTransitionObserver, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, DesktopState desktopState, DesktopConfig desktopConfig, InteractionJankMonitor interactionJankMonitor) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mBgExecutor = shellExecutor2;
        this.mWindowManager = iWindowManager;
        this.mMainChoreographer = choreographer;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDisplayController = displayController;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mSyncQueue = syncTransactionQueue;
        this.mTransitions = transitions;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mDesktopState = desktopState;
        this.mDesktopConfig = desktopConfig;
        this.mInteractionJankMonitor = interactionJankMonitor;
        CaptionWindowDecorViewModel$$ExternalSyntheticLambda0 captionWindowDecorViewModel$$ExternalSyntheticLambda0 = new CaptionWindowDecorViewModel$$ExternalSyntheticLambda0();
        captionWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(captionWindowDecorViewModel$$ExternalSyntheticLambda0, this);
    }

    private void createWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.close();
        }
        WindowDecorationWrapper.Factory factory = this.mWindowDecorationWrapperFactory;
        Context context = this.mContext;
        WindowDecorationWrapper windowDecorationWrapperFromCaptionDecoration = factory.fromCaptionDecoration(new CaptionWindowDecoration(context, context.createContextAsUser(UserHandle.of(runningTaskInfo.userId), 0), this.mDisplayController, this.mTaskOrganizer, runningTaskInfo, surfaceControl, this.mMainHandler, this.mTransitions, this.mMainExecutor, this.mBgExecutor, this.mMainChoreographer, this.mSyncQueue, this.mWindowDecorViewHostSupplier, this.mDesktopConfig));
        this.mWindowDecorByTaskId.put(runningTaskInfo.taskId, windowDecorationWrapperFromCaptionDecoration);
        FluidResizeTaskPositioner fluidResizeTaskPositioner = new FluidResizeTaskPositioner(this.mTaskOrganizer, this.mTransitions, windowDecorationWrapperFromCaptionDecoration, this.mDisplayController, this.mDesktopState, this.mInteractionJankMonitor, this.mMainHandler);
        CaptionTouchEventListener captionTouchEventListener = new CaptionTouchEventListener(this, runningTaskInfo, fluidResizeTaskPositioner, 0);
        windowDecorationWrapperFromCaptionDecoration.setCaptionListeners(captionTouchEventListener, captionTouchEventListener, null, null);
        windowDecorationWrapperFromCaptionDecoration.setDragPositioningCallback(fluidResizeTaskPositioner);
        windowDecorationWrapperFromCaptionDecoration.setTaskDragResizer(fluidResizeTaskPositioner);
        windowDecorationWrapperFromCaptionDecoration.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, true, surfaceControl);
    }

    private boolean forcesDesktopModeOnExternalDisplays() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "force_desktop_mode_on_external_displays", 0) != 0;
    }

    private boolean isPc() {
        return this.mContext.getPackageManager().hasSystemFeature("android.hardware.type.pc");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExclusionRegionChanged(int i, @NonNull Region region) {
        int size = this.mWindowDecorByTaskId.size();
        for (int i2 = 0; i2 < size; i2++) {
            WindowDecorationWrapper windowDecorationWrapperValueAt = this.mWindowDecorByTaskId.valueAt(i2);
            if (windowDecorationWrapperValueAt.getTaskInfo().displayId == i) {
                windowDecorationWrapperValueAt.onExclusionRegionChanged(region);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        try {
            this.mWindowManager.registerSystemGestureExclusionListener(this.mGestureExclusionListener, this.mContext.getDisplayId());
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to register window manager callbacks", e);
        }
        this.mFocusTransitionObserver.setLocalFocusTransitionListener(this, this.mMainExecutor);
    }

    private boolean shouldShowWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mDisplayController.getDisplay(runningTaskInfo.displayId) == null) {
            return false;
        }
        if (runningTaskInfo.getWindowingMode() == 5) {
            return true;
        }
        if (runningTaskInfo.getWindowingMode() == 2 || runningTaskInfo.getActivityType() != 1) {
            return false;
        }
        DisplayAreaInfo displayAreaInfo = this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(runningTaskInfo.displayId);
        if (displayAreaInfo != null) {
            return displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5;
        }
        if (isPc()) {
            return true;
        }
        return runningTaskInfo.displayId != 0 && forcesDesktopModeOnExternalDisplays();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.removeReturnOld(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.close();
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(windowDecorationWrapper.getTaskInfo(), z2, windowDecorationWrapper.getExclusionRegion());
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            if (windowDecorationWrapper != null) {
                destroyWindowDecoration(runningTaskInfo);
            }
        } else if (windowDecorationWrapper == null) {
            createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        } else {
            windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, true, surfaceControl);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, true, null);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        if (shouldShowWindowDecor(runningTaskInfo)) {
            windowDecorationWrapper.relayout(runningTaskInfo, windowDecorationWrapper.getHasGlobalFocus(), windowDecorationWrapper.getExclusionRegion());
        } else {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            return false;
        }
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId) == null) {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.mTaskOperations = new TaskOperations(freeformTaskTransitionStarter, this.mContext);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setSplitScreenController(SplitScreenController splitScreenController) {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class CaptionTouchEventListener implements View.OnClickListener, WindowDecorLinearLayout.GestureInterceptor, DragDetector.MotionEventHandler {
        private final int mDisplayId;
        private final DragDetector mDragDetector;
        private int mDragPointerId;
        private final DragPositioningCallback mDragPositioningCallback;
        private boolean mIsDragging;
        private final int mTaskId;
        private final WindowContainerToken mTaskToken;

        private CaptionTouchEventListener(ActivityManager.RunningTaskInfo runningTaskInfo, DragPositioningCallback dragPositioningCallback) {
            this.mDragPointerId = -1;
            this.mTaskId = runningTaskInfo.taskId;
            this.mTaskToken = runningTaskInfo.token;
            this.mDragPositioningCallback = dragPositioningCallback;
            this.mDragDetector = new DragDetector(this, 0L, ViewConfiguration.get(CaptionWindowDecorViewModel.this.mContext).getScaledTouchSlop());
            this.mDisplayId = runningTaskInfo.displayId;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
        
            if (r0 != 3) goto L19;
         */
        @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean handleMotionEvent(android.view.View r9, android.view.MotionEvent r10) {
            /*
                r8 = this;
                com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.this
                com.android.wm.shell.ShellTaskOrganizer r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.m8678$$Nest$fgetmTaskOrganizer(r9)
                int r0 = r8.mTaskId
                android.app.ActivityManager$RunningTaskInfo r9 = r9.getRunningTaskInfo(r0)
                int r0 = r9.getWindowingMode()
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L15
                return r1
            L15:
                int r0 = r10.getActionMasked()
                if (r0 == 0) goto Lc1
                r3 = -1
                if (r0 == r2) goto L62
                r4 = 2
                if (r0 == r4) goto L25
                r4 = 3
                if (r0 == r4) goto L62
                goto L47
            L25:
                int r9 = r8.mDragPointerId
                int r9 = r10.findPointerIndex(r9)
                if (r9 != r3) goto L33
                int r9 = r10.getPointerId(r1)
                r8.mDragPointerId = r9
            L33:
                com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.this
                android.util.SparseArray r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.m8680$$Nest$fgetmWindowDecorByTaskId(r9)
                int r0 = r8.mTaskId
                java.lang.Object r9 = r9.get(r0)
                com.android.wm.shell.windowdecor.WindowDecorationWrapper r9 = (com.android.wm.shell.windowdecor.WindowDecorationWrapper) r9
                boolean r9 = r9.isHandlingDragResize()
                if (r9 == 0) goto L48
            L47:
                return r2
            L48:
                int r9 = r8.mDragPointerId
                int r9 = r10.findPointerIndex(r9)
                com.android.wm.shell.windowdecor.DragPositioningCallback r0 = r8.mDragPositioningCallback
                int r1 = r10.getDisplayId()
                float r3 = r10.getRawX(r9)
                float r9 = r10.getRawY(r9)
                r0.onDragPositioningMove(r1, r3, r9)
                r8.mIsDragging = r2
                return r2
            L62:
                int r0 = r8.mDragPointerId
                int r0 = r10.findPointerIndex(r0)
                if (r0 != r3) goto L70
                int r0 = r10.getPointerId(r1)
                r8.mDragPointerId = r0
            L70:
                int r0 = r8.mDragPointerId
                int r0 = r10.findPointerIndex(r0)
                com.android.wm.shell.windowdecor.DragPositioningCallback r2 = r8.mDragPositioningCallback
                int r3 = r10.getDisplayId()
                float r4 = r10.getRawX(r0)
                float r10 = r10.getRawY(r0)
                android.graphics.Rect r10 = r2.onDragPositioningEnd(r3, r4, r10)
                com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel r0 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.this
                android.util.SparseArray r0 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.m8680$$Nest$fgetmWindowDecorByTaskId(r0)
                int r2 = r8.mTaskId
                java.lang.Object r0 = r0.get(r2)
                com.android.wm.shell.windowdecor.WindowDecorationWrapper r0 = (com.android.wm.shell.windowdecor.WindowDecorationWrapper) r0
                android.graphics.Rect r0 = r0.getValidDragArea()
                com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.snapTaskBoundsIfNecessary(r10, r0)
                android.content.res.Configuration r0 = r9.configuration
                android.app.WindowConfiguration r0 = r0.windowConfiguration
                android.graphics.Rect r0 = r0.getBounds()
                if (r10 == r0) goto Lbc
                android.window.WindowContainerTransaction r0 = new android.window.WindowContainerTransaction
                r0.<init>()
                android.window.WindowContainerToken r9 = r9.token
                r0.setBounds(r9, r10)
                com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.this
                com.android.wm.shell.transition.Transitions r9 = com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.m8679$$Nest$fgetmTransitions(r9)
                r10 = 6
                r2 = 0
                r9.startTransition(r10, r0, r2)
            Lbc:
                boolean r9 = r8.mIsDragging
                r8.mIsDragging = r1
                return r9
            Lc1:
                int r9 = r10.getPointerId(r1)
                r8.mDragPointerId = r9
                com.android.wm.shell.windowdecor.DragPositioningCallback r2 = r8.mDragPositioningCallback
                int r4 = r10.getDisplayId()
                float r5 = r10.getRawX(r1)
                float r6 = r10.getRawY(r1)
                int r7 = com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.getInputMethodFromMotionEvent(r10)
                r3 = 0
                r2.onDragPositioningStart(r3, r4, r5, r6, r7)
                r8.mIsDragging = r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.CaptionTouchEventListener.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.close_window) {
                CaptionWindowDecorViewModel.this.mTaskOperations.closeTask(this.mTaskToken);
                return;
            }
            if (id == R.id.back_button) {
                CaptionWindowDecorViewModel.this.mTaskOperations.injectBackKey(this.mDisplayId);
                return;
            }
            if (id == R.id.minimize_window) {
                CaptionWindowDecorViewModel.this.mTaskOperations.minimizeTask(this.mTaskToken, this.mTaskId, false);
            } else if (id == R.id.maximize_window) {
                ActivityManager.RunningTaskInfo runningTaskInfo = CaptionWindowDecorViewModel.this.mTaskOrganizer.getRunningTaskInfo(this.mTaskId);
                CaptionWindowDecorViewModel.this.mTaskOperations.maximizeTask(runningTaskInfo, CaptionWindowDecorViewModel.this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(runningTaskInfo.displayId).configuration.windowConfiguration.getWindowingMode());
            }
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorLinearLayout.GestureInterceptor
        public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.getId() == R.id.caption) {
                if (motionEvent.getAction() == 0) {
                    if (!CaptionWindowDecorViewModel.this.mFocusTransitionObserver.hasGlobalFocus(CaptionWindowDecorViewModel.this.mTaskOrganizer.getRunningTaskInfo(this.mTaskId))) {
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        windowContainerTransaction.reorder(this.mTaskToken, true, true);
                        CaptionWindowDecorViewModel.this.mSyncQueue.queue(windowContainerTransaction);
                    }
                }
                WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) CaptionWindowDecorViewModel.this.mWindowDecorByTaskId.get(this.mTaskId);
                int actionMasked = motionEvent.getActionMasked();
                boolean z = actionMasked == 0;
                boolean z2 = actionMasked == 3 || actionMasked == 1;
                if (z) {
                    boolean zCheckTouchEventInCustomizableRegion = windowDecorationWrapper.checkTouchEventInCustomizableRegion(motionEvent);
                    boolean zContains = CaptionWindowDecorViewModel.this.mExclusionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                    boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(windowDecorationWrapper.getTaskInfo());
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    boolean zShouldResizeListenerHandleEvent = windowDecorationWrapper.shouldResizeListenerHandleEvent(motionEvent, new Point(iArr[0], iArr[1]));
                    CaptionWindowDecorViewModel.this.mShouldPilferCaptionEvents = ((zCheckTouchEventInCustomizableRegion && zContains && zIsTransparentCaptionBarAppearance) || zShouldResizeListenerHandleEvent) ? false : true;
                }
                if (CaptionWindowDecorViewModel.this.mShouldPilferCaptionEvents) {
                    if (CaptionWindowDecorViewModel.this.mInputManager != null) {
                        CaptionWindowDecorViewModel.this.mInputManager.pilferPointers(view.getViewRootImpl().getInputToken());
                    }
                    if (z2) {
                        CaptionWindowDecorViewModel.this.mShouldPilferCaptionEvents = false;
                    }
                    return this.mDragDetector.onMotionEvent(motionEvent);
                }
            }
            return false;
        }

        public /* synthetic */ CaptionTouchEventListener(CaptionWindowDecorViewModel captionWindowDecorViewModel, ActivityManager.RunningTaskInfo runningTaskInfo, DragPositioningCallback dragPositioningCallback, int i) {
            this(runningTaskInfo, dragPositioningCallback);
        }
    }
}
