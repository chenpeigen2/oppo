package com.android.wm.shell.windowdecor;

import android.R;
import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.DisplayAreaInfo;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import android.window.WindowContainerTransaction;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.LatencyTracker;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.compatui.CompatUIController;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.impl.CompatUIRequests;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.SnapController;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeUtilsKt;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.gamecontrols.GameControlsHelper;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerUiState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.ExclusionRegionListener;
import com.android.wm.shell.windowdecor.common.InputPilfererImpl;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.InsetsStateKt;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DesktopModeWindowDecorViewModel implements WindowDecorViewModel, FocusTransitionListener, SnapEventHandler, LockTaskChangeListener.LockTaskModeChangedListener, AppToWebRepository {
    private static final String TAG = "DesktopModeWindowDecorViewModel";
    private final Optional<DesktopActivityOrientationChangeHandler> mActivityOrientationChangeHandler;
    private final ActivityTaskManager mActivityTaskManager;
    private final AppHandleEducationController mAppHandleEducationController;
    private final AppHandleMotionEventHandler mAppHandleMotionEventHandler;
    private final AppHandleViewHolder.Factory mAppHandleViewHolderFactory;
    private final AppHeaderViewHolder.Factory mAppHeaderViewHolderFactory;
    private final AppToWebRepository mAppToWebRepository;
    private final AssistContentRequester mAssistContentRequester;

    @ShellBackgroundThread
    private final ShellExecutor mBgExecutor;

    @ShellBackgroundThread
    private final CoroutineScope mBgScope;
    private CaptionTouchStatusListener mCaptionTouchStatusListener;
    private final CaptionVisibilityHelper mCaptionVisibilityHelper;
    private final CompatUIHandler mCompatUI;
    private final Context mContext;
    private final DecorThemeUtil.Factory mDecorThemeUtilFactory;
    private final DesksOrganizer mDesksOrganizer;
    private final DesktopConfig mDesktopConfig;
    private final DesktopImmersiveController mDesktopImmersiveController;
    private final DesktopModeCompatPolicy mDesktopModeCompatPolicy;
    private final DesktopModeEventLogger mDesktopModeEventLogger;
    private final DesktopModeKeyguardChangeListener mDesktopModeKeyguardChangeListener;
    private final DesktopModeUiEventLogger mDesktopModeUiEventLogger;
    private final DesktopTasksController mDesktopTasksController;
    private final DesktopTilingDecorViewModel mDesktopTilingDecorViewModel;
    private final DesktopUserRepositories mDesktopUserRepositories;
    private final DisplayController mDisplayController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final DragPositioningCallbackUtility.DragEventListener mDragEventListener;
    private final Rect mDragToDesktopAnimationStartBounds;
    private SparseArray<EventReceiver> mEventReceiversByDisplay;
    private final ExclusionRegionListener mExclusionRegionListener;
    private final FluidTaskResizer mFluidTaskResizer;
    private final FocusTransitionObserver mFocusTransitionObserver;
    private final AppToWebGenericLinksParser mGenericLinksParser;
    private final WindowDecorationGestureExclusionTracker mGestureExclusionTracker;
    private boolean mInImmersiveMode;
    private final InputManager mInputManager;
    private final InputMonitorFactory mInputMonitorFactory;
    private final InteractionJankMonitor mInteractionJankMonitor;
    private final LatencyTracker mLatencyTracker;
    private final LockTaskChangeListener mLockTaskChangeListener;
    private final Choreographer mMainChoreographer;

    @ShellMainThread
    private final MainCoroutineDispatcher mMainDispatcher;
    private final ShellExecutor mMainExecutor;

    @ShellMainThread
    private final Handler mMainHandler;

    @ShellMainThreadImmediate
    private final CoroutineScope mMainImmediateScope;

    @ShellMainThread
    private final CoroutineScope mMainScope;
    private MoveToDesktopAnimator mMoveToDesktopAnimator;
    private final MultiDisplayDragMoveIndicatorController mMultiDisplayDragMoveIndicatorController;
    private final MultiDisplayTaskMover mMultiDisplayTaskMover;
    private final MultiInstanceHelper mMultiInstanceHelper;
    private final DisplayChangeController.OnDisplayChangingListener mOnDisplayChangingListener;
    private final PinnedLayerController mPinnedLayerController;
    private final PinnedLayerUiState mPinnedLayerUiState;
    private final PerDisplayRecentsTransitionStateListener mRecentsTransitionStateListener;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final ShellDesktopState mShellDesktopState;
    private SplitScreenController mSplitScreenController;
    private final SyncTransactionQueue mSyncQueue;
    private final String mSysUIPackageName;
    private TaskOperations mTaskOperations;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TaskPositionerFactory mTaskPositionerFactory;
    private final WindowDecorTaskResourceLoader mTaskResourceLoader;
    private final Supplier<SurfaceControl.Transaction> mTransactionFactory;
    private boolean mTransitionDragActive;
    private final Transitions mTransitions;
    private final UserProfileContexts mUserProfileContexts;
    private final VeiledTaskResizer mVeiledTaskResizer;
    private final SparseArray<WindowDecorationWrapper> mWindowDecorByTaskId;
    private final WindowDecorCaptionRepository mWindowDecorCaptionRepository;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> mWindowDecorViewHostSupplier;
    private final WindowDecorationWrapper.Factory mWindowDecoratioWrapperFactory;
    private final WindowDecorationActions mWindowDecorationActions;
    private final Function<Integer, WindowDecorationWrapper> mWindowDecorationFinder;
    private final IWindowManager mWindowManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface AppHandleMotionEventHandler {
        void onMotionEvent(MotionEvent motionEvent, WindowDecorationWrapper windowDecorationWrapper, Runnable runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CaptionTouchStatusListener {
        void onCaptionPressed();

        void onCaptionReleased();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DesktopModeKeyguardChangeListener implements KeyguardChangeListener {
        public DesktopModeKeyguardChangeListener() {
        }

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = DesktopModeWindowDecorViewModel.this;
            DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0();
            desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0.f$0 = z;
            desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0.f$1 = z2;
            VarHandle.storeStoreFence();
            desktopModeWindowDecorViewModel.forAllWindowDecorations(desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0, true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class DesktopModeOnInsetsChangedListener implements DisplayInsetsController.OnInsetsChangedListener {
        public DesktopModeOnInsetsChangedListener() {
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(int i, @NonNull InsetsState insetsState) {
            for (int size = DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
                WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.valueAt(size);
                if (windowDecorationWrapper != null) {
                    if (windowDecorationWrapper.getTaskInfo().displayId == i) {
                        windowDecorationWrapper.onInsetsStateChanged(insetsState);
                    }
                    if (!DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
                        DesktopModeWindowDecorViewModel.this.mInImmersiveMode = !InsetsStateKt.isVisible(insetsState, WindowInsets.Type.statusBars());
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class EventReceiver extends InputEventReceiver {
        private InputMonitor mInputMonitor;
        private int mTasksOnDisplay;

        public EventReceiver(InputMonitor inputMonitor, InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
            this.mInputMonitor = inputMonitor;
            this.mTasksOnDisplay = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void decrementTaskNumber() {
            this.mTasksOnDisplay--;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getTasksOnDisplay() {
            return this.mTasksOnDisplay;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void incrementTaskNumber() {
            this.mTasksOnDisplay++;
        }

        public void dispose() {
            InputMonitor inputMonitor = this.mInputMonitor;
            if (inputMonitor != null) {
                inputMonitor.dispose();
                this.mInputMonitor = null;
            }
            super.dispose();
        }

        public void onInputEvent(InputEvent inputEvent) {
            boolean z;
            if (inputEvent instanceof MotionEvent) {
                DesktopModeWindowDecorViewModel.this.handleReceivedMotionEvent((MotionEvent) inputEvent, getToken());
                z = true;
            } else {
                z = false;
            }
            finishInputEvent(inputEvent, z);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mTasksOnDisplay, "}", new StringBuilder("EventReceiver{tasksOnDisplay="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InputMonitorFactory {
        public InputMonitor create(InputManager inputManager, int i) {
            return inputManager.monitorGestureInput("caption-touch", i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class TaskPositionerFactory {
        public TaskPositioner create(ShellTaskOrganizer shellTaskOrganizer, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, Transitions transitions, InteractionJankMonitor interactionJankMonitor, Supplier<SurfaceControl.Transaction> supplier, Handler handler, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, DesktopState desktopState, DesktopConfig desktopConfig, DesktopTasksController desktopTasksController, DesktopUserRepositories desktopUserRepositories, FluidTaskResizer fluidTaskResizer, VeiledTaskResizer veiledTaskResizer, MultiDisplayTaskMover multiDisplayTaskMover) {
            String packageName = ComponentUtils.getPackageName(windowDecorationWrapper.getTaskInfo());
            return new FixedAspectRatioTaskPositionerDecorator(windowDecorationWrapper, (!desktopConfig.isVeiledResizeEnabled() || (packageName != null && CompatChanges.isChangeEnabled(460405642L, packageName, windowDecorationWrapper.getUser()))) ? new ResizeTaskPositioner(windowDecorationWrapper, displayController, multiDisplayTaskMover, fluidTaskResizer, transitions, handler, desktopTasksController, desktopUserRepositories, interactionJankMonitor) : new MultiDisplayVeiledResizeTaskPositioner(shellTaskOrganizer, windowDecorationWrapper, displayController, transitions, interactionJankMonitor, handler, multiDisplayDragMoveIndicatorController, desktopState, desktopTasksController, desktopUserRepositories));
        }
    }

    @VisibleForTesting
    public DesktopModeWindowDecorViewModel(Context context, ShellExecutor shellExecutor, @ShellMainThread Handler handler, Choreographer choreographer, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread CoroutineScope coroutineScope3, @ShellBackgroundThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional<DesktopTasksController> optional, DesktopImmersiveController desktopImmersiveController, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepository appToWebRepository, AssistContentRequester assistContentRequester, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorationWrapper.Factory factory, InputMonitorFactory inputMonitorFactory, Supplier<SurfaceControl.Transaction> supplier, AppHeaderViewHolder.Factory factory2, AppHandleViewHolder.Factory factory3, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SparseArray<WindowDecorationWrapper> sparseArray, InteractionJankMonitor interactionJankMonitor, AppHandleEducationController appHandleEducationController, CaptionVisibilityHelper captionVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional<DesktopActivityOrientationChangeHandler> optional2, TaskPositionerFactory taskPositionerFactory, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, CompatUIHandler compatUIHandler, DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, PinnedLayerUiState pinnedLayerUiState, FluidTaskResizer fluidTaskResizer, VeiledTaskResizer veiledTaskResizer, MultiDisplayTaskMover multiDisplayTaskMover, SnapController snapController, DecorThemeUtil.Factory factory4) {
        this.mEventReceiversByDisplay = new SparseArray<>();
        int i = 0;
        this.mExclusionRegionListener = new ExclusionRegionListenerImpl(this, i);
        this.mDragEventListener = new DesktopModeDragEventListener(this, i);
        this.mWindowDecorationFinder = new Function<Integer, WindowDecorationWrapper>() { // from class: com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.1
            @Override // java.util.function.Function
            public WindowDecorationWrapper apply(Integer num) {
                return (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(num.intValue());
            }
        };
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAppHandleMotionEventHandler = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2;
        this.mDragToDesktopAnimationStartBounds = new Rect();
        this.mDesktopModeKeyguardChangeListener = new DesktopModeKeyguardChangeListener();
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mMainChoreographer = choreographer;
        this.mMainDispatcher = mainCoroutineDispatcher;
        this.mMainScope = coroutineScope;
        this.mMainImmediateScope = coroutineScope2;
        this.mBgScope = coroutineScope3;
        this.mBgExecutor = shellExecutor2;
        this.mActivityTaskManager = (ActivityTaskManager) context.getSystemService(ActivityTaskManager.class);
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDesktopUserRepositories = desktopUserRepositories;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mSyncQueue = syncTransactionQueue;
        this.mTransitions = transitions;
        DesktopTasksController desktopTasksController = optional.get();
        this.mDesktopTasksController = desktopTasksController;
        this.mDesktopImmersiveController = desktopImmersiveController;
        this.mMultiInstanceHelper = multiInstanceHelper;
        this.mShellCommandHandler = shellCommandHandler;
        this.mWindowManager = iWindowManager;
        this.mWindowDecoratioWrapperFactory = factory;
        this.mInputMonitorFactory = inputMonitorFactory;
        this.mTransactionFactory = supplier;
        this.mAppHeaderViewHolderFactory = factory2;
        this.mAppHandleViewHolderFactory = factory3;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mGenericLinksParser = appToWebGenericLinksParser;
        this.mAppToWebRepository = appToWebRepository;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mWindowDecorByTaskId = sparseArray;
        this.mSysUIPackageName = context.getResources().getString(R.string.config_systemUi);
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mAppHandleEducationController = appHandleEducationController;
        this.mCaptionVisibilityHelper = captionVisibilityHelper;
        this.mWindowDecorCaptionRepository = windowDecorCaptionRepository;
        this.mActivityOrientationChangeHandler = optional2;
        this.mAssistContentRequester = assistContentRequester;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.mCompatUI = compatUIHandler;
        this.mUserProfileContexts = userProfileContexts;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda3 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda3();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDisplayChangingListener = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3;
        this.mTaskPositionerFactory = taskPositionerFactory;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mDesktopModeEventLogger = desktopModeEventLogger;
        this.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
        this.mTaskResourceLoader = windowDecorTaskResourceLoader;
        this.mDesktopModeCompatPolicy = desktopModeCompatPolicy;
        this.mDesktopTilingDecorViewModel = desktopTilingDecorViewModel;
        snapController.start(this);
        this.mMultiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        this.mLatencyTracker = LatencyTracker.getInstance(context);
        this.mDesksOrganizer = desksOrganizer;
        this.mShellDesktopState = shellDesktopState;
        this.mDesktopConfig = desktopConfig;
        this.mWindowDecorationActions = new DefaultWindowDecorationActions(this, desktopTasksController, context, desktopModeUiEventLogger, compatUIHandler);
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda4 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda4 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda4();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mGestureExclusionTracker = new WindowDecorationGestureExclusionTracker(context, iWindowManager, displayController, shellExecutor, shellInit, desktopModeWindowDecorViewModel$$ExternalSyntheticLambda4);
        this.mLockTaskChangeListener = lockTaskChangeListener;
        this.mPinnedLayerController = pinnedLayerController;
        this.mPinnedLayerUiState = pinnedLayerUiState;
        this.mDecorThemeUtilFactory = factory4;
        this.mFluidTaskResizer = fluidTaskResizer;
        this.mVeiledTaskResizer = veiledTaskResizer;
        this.mMultiDisplayTaskMover = multiDisplayTaskMover;
        this.mRecentsTransitionStateListener = perDisplayRecentsTransitionStateListener;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda5 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda5();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5, this);
    }

    private int checkNumberOfOtherInstances(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        String packageName = ComponentUtils.getPackageName(runningTaskInfo);
        Stream stream = this.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 1, runningTaskInfo.userId).stream();
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda6();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6.f$0 = runningTaskInfo;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6.f$1 = packageName;
        VarHandle.storeStoreFence();
        return stream.filter(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda6).toList().size();
    }

    private void closeDesktopTask(ActivityManager.RunningTaskInfo runningTaskInfo, Boolean bool) {
        if (!DesktopExperienceFlags.CLOSE_FULLSCREEN_AND_SPLITSCREEN_KEYBOARD_SHORTCUT.isTrue() && this.mWindowDecorByTaskId.get(runningTaskInfo.taskId) == null && ProtoLogImpl_938057023.Cache.WM_SHELL_WINDOW_DECORATION_enabled[4]) {
            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, 8539870949418481596L, 4L, TAG, Long.valueOf(runningTaskInfo.taskId));
        }
        this.mDesktopTasksController.closeTask(runningTaskInfo, bool.booleanValue());
    }

    private void closePinnedTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mPinnedLayerController.closeTask(runningTaskInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeTask(ActivityManager.RunningTaskInfo runningTaskInfo, Boolean bool) {
        PinnedLayerController pinnedLayerController = this.mPinnedLayerController;
        if (pinnedLayerController == null || !pinnedLayerController.isPinned(runningTaskInfo.taskId)) {
            closeDesktopTask(runningTaskInfo, bool);
        } else {
            closePinnedTask(runningTaskInfo);
        }
    }

    private void createInputChannel(int i) {
        InputMonitor inputMonitorCreate = this.mInputMonitorFactory.create((InputManager) this.mContext.getSystemService(InputManager.class), i);
        this.mEventReceiversByDisplay.put(i, new EventReceiver(inputMonitorCreate, inputMonitorCreate.getInputChannel(), Looper.myLooper()));
    }

    private ToggleTaskSizeInteraction createToggleSizeInteraction(@NonNull WindowDecorationWrapper windowDecorationWrapper, @NonNull ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        if (displayLayout == null) {
            return null;
        }
        boolean zIsTaskMaximized = DesktopModeUtils.isTaskMaximized(taskInfo, displayLayout);
        return new ToggleTaskSizeInteraction(zIsTaskMaximized ? ToggleTaskSizeInteraction.Direction.RESTORE : ToggleTaskSizeInteraction.Direction.MAXIMIZE, ToggleTaskSizeUtilsKt.toSource(ambiguousSource, zIsTaskMaximized), inputMethod);
    }

    private void createWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapperFromDesktopDecoration;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo2.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.close();
        }
        Context displayContext = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() ? getDisplayContext(runningTaskInfo) : this.mContext;
        if (DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
            windowDecorationWrapperFromDesktopDecoration = this.mWindowDecoratioWrapperFactory.fromDefaultDecoration(new DefaultWindowDecoration(runningTaskInfo2, surfaceControl, displayContext, this.mContext.createContextAsUser(UserHandle.of(runningTaskInfo2.userId), 0), this.mDisplayController, this.mTaskResourceLoader, this.mSplitScreenController, this.mDesktopUserRepositories, this.mTaskOrganizer, this.mMainHandler, this.mMainExecutor, this.mMainDispatcher, this.mMainScope, this.mMainImmediateScope, this.mBgExecutor, this.mBgScope, this.mTransitions, this.mMainChoreographer, this.mSyncQueue, this.mRootTaskDisplayAreaOrganizer, this.mWindowDecorViewHostSupplier, this.mMultiInstanceHelper, this.mWindowDecorCaptionRepository, this.mDesktopModeUiEventLogger, this.mDesktopModeCompatPolicy, this.mShellDesktopState, this.mDesktopConfig, this.mWindowDecorationActions, this.mAppToWebRepository, this.mCaptionVisibilityHelper, this.mFocusTransitionObserver, this.mRecentsTransitionStateListener, this.mLockTaskChangeListener, this.mPinnedLayerController, this.mDesktopTasksController, this.mDecorThemeUtilFactory));
        } else {
            DesktopModeWindowDecoration desktopModeWindowDecoration = new DesktopModeWindowDecoration(displayContext, this.mUserProfileContexts.getOrCreate(runningTaskInfo2.userId), this.mDisplayController, this.mTaskResourceLoader, this.mSplitScreenController, this.mDesktopUserRepositories, this.mTaskOrganizer, runningTaskInfo, surfaceControl, this.mMainHandler, this.mMainExecutor, this.mMainDispatcher, this.mMainScope, this.mBgExecutor, this.mTransitions, this.mMainChoreographer, this.mSyncQueue, this.mAppHeaderViewHolderFactory, this.mAppHandleViewHolderFactory, this.mRootTaskDisplayAreaOrganizer, this.mGenericLinksParser, this.mAssistContentRequester, this.mWindowDecorViewHostSupplier, this.mMultiInstanceHelper, this.mWindowDecorCaptionRepository, this.mDesktopModeEventLogger, this.mDesktopModeUiEventLogger, this.mDesktopModeCompatPolicy, this.mShellDesktopState, this.mDesktopConfig, this.mWindowDecorationActions, this.mLockTaskChangeListener, this.mFocusTransitionObserver, this.mPinnedLayerController, this.mDesktopTasksController, this.mDecorThemeUtilFactory);
            runningTaskInfo2 = runningTaskInfo;
            windowDecorationWrapperFromDesktopDecoration = this.mWindowDecoratioWrapperFactory.fromDesktopDecoration(desktopModeWindowDecoration);
        }
        this.mWindowDecorByTaskId.put(runningTaskInfo2.taskId, windowDecorationWrapperFromDesktopDecoration);
        WindowDecorationWrapper windowDecorationWrapper2 = windowDecorationWrapperFromDesktopDecoration;
        TaskPositioner taskPositionerCreate = this.mTaskPositionerFactory.create(this.mTaskOrganizer, windowDecorationWrapper2, this.mDisplayController, this.mTransitions, this.mInteractionJankMonitor, this.mTransactionFactory, this.mMainHandler, this.mMultiDisplayDragMoveIndicatorController, this.mShellDesktopState, this.mDesktopConfig, this.mDesktopTasksController, this.mDesktopUserRepositories, this.mFluidTaskResizer, this.mVeiledTaskResizer, this.mMultiDisplayTaskMover);
        windowDecorationWrapper2.setTaskDragResizer(taskPositionerCreate);
        DesktopModeTouchEventListener desktopModeTouchEventListener = new DesktopModeTouchEventListener(this.mContext, runningTaskInfo, taskPositionerCreate, this.mWindowDecorationFinder, this.mDesktopTasksController, this.mTaskOperations, this.mDesktopModeUiEventLogger, this.mWindowDecorationActions, this.mDesktopUserRepositories, this.mGestureExclusionTracker, new InputPilfererImpl(this.mInputManager), this.mInputManager, this.mShellDesktopState, this.mMultiDisplayDragMoveIndicatorController, this.mTransactionFactory, this.mCaptionTouchStatusListener, this.mAppHandleMotionEventHandler, this.mPinnedLayerController);
        windowDecorationWrapper2.setCaptionListeners(desktopModeTouchEventListener, desktopModeTouchEventListener, desktopModeTouchEventListener, desktopModeTouchEventListener);
        windowDecorationWrapper2.setExclusionRegionListener(this.mExclusionRegionListener);
        windowDecorationWrapper2.setDragPositioningCallback(taskPositionerCreate);
        windowDecorationWrapper2.addDragResizeListener(this.mDragEventListener);
        windowDecorationWrapper2.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mGestureExclusionTracker.getExclusionRegion(runningTaskInfo.displayId), true, surfaceControl);
        if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            return;
        }
        incrementEventReceiverTasks(runningTaskInfo.displayId);
    }

    private void disposeInputChannel(int i) {
        EventReceiver eventReceiver = (EventReceiver) this.mEventReceiversByDisplay.removeReturnOld(i);
        if (eventReceiver != null) {
            eventReceiver.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + TAG);
        printWriter.println(strM + "DesktopModeStatus=" + this.mShellDesktopState.canEnterDesktopMode());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mTransitionDragActive=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(sb, this.mTransitionDragActive, printWriter, strM, "mEventReceiversByDisplay=");
        sbM.append(this.mEventReceiversByDisplay);
        printWriter.println(sbM.toString());
        printWriter.println(strM + "mGestureExclusionTracker=" + this.mGestureExclusionTracker);
    }

    private void endDragToDesktop(MotionEvent motionEvent, WindowDecorationWrapper windowDecorationWrapper) {
        DesktopModeVisualIndicator.IndicatorType indicatorTypeOnDragPositioningEndThroughStatusBar = this.mDesktopTasksController.onDragPositioningEndThroughStatusBar(motionEvent.getDisplayId(), new PointF(motionEvent.getRawX(), motionEvent.getRawY()), windowDecorationWrapper.getTaskInfo(), windowDecorationWrapper.getTaskSurface());
        if (indicatorTypeOnDragPositioningEndThroughStatusBar == DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_LEFT_INDICATOR || indicatorTypeOnDragPositioningEndThroughStatusBar == DesktopModeVisualIndicator.IndicatorType.TO_SPLIT_RIGHT_INDICATOR) {
            windowDecorationWrapper.disposeStatusBarInputLayer();
            int splitPosition = this.mSplitScreenController.getSplitPosition(windowDecorationWrapper.getTaskInfo().taskId);
            if (splitPosition != -1) {
                ActivityManager.RunningTaskInfo taskInfo = this.mSplitScreenController.getTaskInfo(splitPosition == 0 ? 1 : 0);
                if (taskInfo != null) {
                    this.mWindowDecorByTaskId.get(taskInfo.taskId).disposeStatusBarInputLayer();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forAllWindowDecorations(Consumer<WindowDecorationWrapper> consumer, boolean z) {
        int size = this.mWindowDecorByTaskId.size();
        if (z) {
            for (int i = size - 1; i >= 0; i--) {
                WindowDecorationWrapper windowDecorationWrapperValueAt = this.mWindowDecorByTaskId.valueAt(i);
                if (windowDecorationWrapperValueAt != null) {
                    consumer.accept(windowDecorationWrapperValueAt);
                }
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            WindowDecorationWrapper windowDecorationWrapperValueAt2 = this.mWindowDecorByTaskId.valueAt(i2);
            if (windowDecorationWrapperValueAt2 != null) {
                consumer.accept(windowDecorationWrapperValueAt2);
            }
        }
    }

    private Context getDisplayContext(ActivityManager.RunningTaskInfo runningTaskInfo) {
        Context displayContext = this.mDisplayController.getDisplayContext(runningTaskInfo.displayId);
        if (displayContext != null) {
            return displayContext;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_WINDOW_DECORATION_enabled[3]) {
            ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, -5053508583108690501L, 0L, TAG);
        }
        return this.mContext.createDisplayContext(this.mDisplayController.getDisplay(runningTaskInfo.displayId));
    }

    private WindowDecorationWrapper getFocusedDecor() {
        for (int size = this.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
            WindowDecorationWrapper windowDecorationWrapperValueAt = this.mWindowDecorByTaskId.valueAt(size);
            if (windowDecorationWrapperValueAt != null && windowDecorationWrapperValueAt.isFocused()) {
                return windowDecorationWrapperValueAt;
            }
        }
        return null;
    }

    private WindowDecorationWrapper getRelevantWindowDecor(MotionEvent motionEvent) {
        int draggingTaskId = this.mDesktopTasksController.getDraggingTaskId();
        if (draggingTaskId != -1) {
            return this.mWindowDecorByTaskId.get(draggingTaskId);
        }
        WindowDecorationWrapper focusedDecor = getFocusedDecor();
        if (focusedDecor == null) {
            return null;
        }
        SplitScreenController splitScreenController = this.mSplitScreenController;
        boolean z = false;
        boolean z2 = splitScreenController != null && splitScreenController.isSplitScreenVisible();
        SplitScreenController splitScreenController2 = this.mSplitScreenController;
        if (splitScreenController2 != null && splitScreenController2.isTaskInSplitScreen(focusedDecor.getTaskInfo().taskId)) {
            z = true;
        }
        if (!z2 || !z) {
            return getFocusedDecor();
        }
        WindowDecorationWrapper splitScreenDecor = getSplitScreenDecor(motionEvent);
        return splitScreenDecor == null ? getFocusedDecor() : splitScreenDecor;
    }

    private WindowDecorationWrapper getSplitScreenDecor(MotionEvent motionEvent) {
        ActivityManager.RunningTaskInfo taskInfo = this.mSplitScreenController.getTaskInfo(0);
        ActivityManager.RunningTaskInfo taskInfo2 = this.mSplitScreenController.getTaskInfo(1);
        if (taskInfo != null && taskInfo.getConfiguration().windowConfiguration.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return this.mWindowDecorByTaskId.get(taskInfo.taskId);
        }
        if (taskInfo2 == null || !taskInfo2.getConfiguration().windowConfiguration.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return null;
        }
        Rect bounds = taskInfo2.getConfiguration().windowConfiguration.getBounds();
        motionEvent.offsetLocation(-bounds.left, -bounds.top);
        return this.mWindowDecorByTaskId.get(taskInfo2.taskId);
    }

    private int getStatusBarHeight(int i) {
        return this.mDisplayController.getDisplayLayout(i).stableInsets().top;
    }

    private ArrayList<Pair<Integer, TaskSnapshot>> getTaskSnapshots(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        ArrayList<Pair<Integer, TaskSnapshot>> arrayList = new ArrayList<>();
        try {
            List<ActivityManager.RecentTaskInfo> recentTasks = this.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 1, ActivityManager.getService().getCurrentUser().id);
            String packageName = ComponentUtils.getPackageName(runningTaskInfo);
            if (packageName == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 2314720131834262479L, 4L, TAG, Long.valueOf(runningTaskInfo.taskId));
                }
                return new ArrayList<>();
            }
            for (ActivityManager.RecentTaskInfo recentTaskInfo : recentTasks) {
                if (packageName.equals(ComponentUtils.getPackageName(recentTaskInfo))) {
                    try {
                        TaskSnapshot taskSnapshot = TaskSnapshotManager.getInstance().getTaskSnapshot(recentTaskInfo.taskId, 1);
                        if (taskSnapshot == null) {
                            taskSnapshot = TaskSnapshotManager.getInstance().takeTaskSnapshot(recentTaskInfo.taskId, false);
                        }
                        arrayList.add(new Pair<>(Integer.valueOf(recentTaskInfo.taskId), taskSnapshot));
                    } catch (RemoteException e) {
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                            ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 7805765827156784674L, 4L, TAG, Long.valueOf(recentTaskInfo.taskId), String.valueOf(e));
                        }
                        return new ArrayList<>();
                    }
                }
            }
            return arrayList;
        } catch (RemoteException e2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, 7051807756433567854L, 0L, TAG, String.valueOf(e2));
            }
            return new ArrayList<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCaptionThroughStatusBar(MotionEvent motionEvent, WindowDecorationWrapper windowDecorationWrapper, Runnable runnable) {
        DesktopModeVisualIndicator.DragStartState dragStartState;
        if (windowDecorationWrapper == null) {
            if (motionEvent.getActionMasked() == 1) {
                this.mMoveToDesktopAnimator = null;
                this.mTransitionDragActive = false;
                return;
            }
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            windowDecorationWrapper.checkTouchEvent(motionEvent);
            windowDecorationWrapper.updateHoverAndPressStatus(motionEvent);
            this.mDragToDesktopAnimationStartBounds.set(windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getBounds());
            int windowingMode = windowDecorationWrapper.getTaskInfo().getWindowingMode();
            boolean z = (this.mShellDesktopState.canEnterDesktopMode() || BubbleFlagHelper.enableBubbleToFullscreen()) && (windowingMode == 1 || windowingMode == 6);
            boolean z2 = windowDecorationWrapper.checkTouchEventInFocusedCaptionHandle(motionEvent) || DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue();
            if (z && z2) {
                this.mTransitionDragActive = true;
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.mTransitionDragActive) {
                    if ((motionEvent.getRawY() >= (this.mDisplayController.getDisplayLayout(windowDecorationWrapper.getTaskInfo().displayId).stableInsets().top * 2) + windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getBounds().top || this.mMoveToDesktopAnimator != null) && (dragStartState = DesktopModeVisualIndicator.DragStartState.getDragStartState(windowDecorationWrapper.getTaskInfo())) != null) {
                        this.mDesktopTasksController.updateVisualIndicator(windowDecorationWrapper.getTaskInfo(), windowDecorationWrapper.getTaskSurface(), motionEvent.getDisplayId(), motionEvent.getRawX(), motionEvent.getRawY(), dragStartState);
                        if (this.mMoveToDesktopAnimator == null) {
                            Context displayContext = this.mDisplayController.getDisplayContext(motionEvent.getDisplayId());
                            if (displayContext == null) {
                                displayContext = this.mContext;
                            }
                            this.mMoveToDesktopAnimator = new MoveToDesktopAnimator(displayContext, this.mDragToDesktopAnimationStartBounds, windowDecorationWrapper.getTaskInfo(), windowDecorationWrapper.getTaskSurface());
                            DesktopTasksController desktopTasksController = this.mDesktopTasksController;
                            ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
                            MoveToDesktopAnimator moveToDesktopAnimator = this.mMoveToDesktopAnimator;
                            SurfaceControl taskSurface = windowDecorationWrapper.getTaskSurface();
                            DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda15 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda15 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda15();
                            desktopModeWindowDecorViewModel$$ExternalSyntheticLambda15.f$0 = this;
                            desktopModeWindowDecorViewModel$$ExternalSyntheticLambda15.f$1 = windowDecorationWrapper;
                            desktopModeWindowDecorViewModel$$ExternalSyntheticLambda15.f$2 = runnable;
                            VarHandle.storeStoreFence();
                            desktopTasksController.startDragToDesktop(taskInfo, moveToDesktopAnimator, taskSurface, desktopModeWindowDecorViewModel$$ExternalSyntheticLambda15);
                        }
                        MoveToDesktopAnimator moveToDesktopAnimator2 = this.mMoveToDesktopAnimator;
                        if (moveToDesktopAnimator2 != null) {
                            moveToDesktopAnimator2.updatePosition(motionEvent);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 7 || actionMasked == 9 || actionMasked == 10) {
                    windowDecorationWrapper.updateHoverAndPressStatus(motionEvent);
                    return;
                }
                return;
            }
        }
        if (this.mTransitionDragActive) {
            DesktopModeVisualIndicator.DragStartState dragStartState2 = DesktopModeVisualIndicator.DragStartState.getDragStartState(windowDecorationWrapper.getTaskInfo());
            if (dragStartState2 == null) {
                return;
            }
            this.mDesktopTasksController.updateVisualIndicator(windowDecorationWrapper.getTaskInfo(), windowDecorationWrapper.getTaskSurface(), motionEvent.getDisplayId(), motionEvent.getRawX(), motionEvent.getRawY(), dragStartState2);
            this.mTransitionDragActive = false;
            if (this.mMoveToDesktopAnimator != null) {
                windowDecorationWrapper.updateHoverAndPressStatus(motionEvent);
                if (motionEvent.getActionMasked() == 3) {
                    this.mDesktopTasksController.onDragPositioningCancelThroughStatusBar(windowDecorationWrapper.getTaskInfo());
                } else {
                    endDragToDesktop(motionEvent, windowDecorationWrapper);
                }
                this.mMoveToDesktopAnimator = null;
                return;
            }
            this.mDesktopTasksController.releaseVisualIndicator();
        }
        windowDecorationWrapper.checkTouchEvent(motionEvent);
    }

    private void handleEventOutsideCaption(MotionEvent motionEvent, WindowDecorationWrapper windowDecorationWrapper) {
        if (windowDecorationWrapper == null || windowDecorationWrapper.checkTouchEventInCaption(motionEvent)) {
            return;
        }
        windowDecorationWrapper.updateHoverAndPressStatus(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleReceivedMotionEvent(MotionEvent motionEvent, IBinder iBinder) {
        WindowDecorationWrapper relevantWindowDecor = getRelevantWindowDecor(motionEvent);
        if (this.mShellDesktopState.canEnterDesktopMode() && !this.mInImmersiveMode && (relevantWindowDecor == null || relevantWindowDecor.getTaskInfo().getWindowingMode() != 5 || this.mTransitionDragActive)) {
            handleCaptionThroughStatusBar(motionEvent, relevantWindowDecor, new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda12());
        }
        handleEventOutsideCaption(motionEvent, relevantWindowDecor);
        if (this.mShellDesktopState.canEnterDesktopMode() && this.mTransitionDragActive) {
            ((InputManager) this.mContext.getSystemService(InputManager.class)).pilferPointers(iBinder);
        }
    }

    private void incrementEventReceiverTasks(int i) {
        if (this.mEventReceiversByDisplay.contains(i)) {
            this.mEventReceiversByDisplay.get(i).incrementTaskNumber();
        } else {
            createInputChannel(i);
        }
    }

    private void initializeTiling(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DesktopRepository current = this.mDesktopUserRepositories.getCurrent();
        Integer activeDeskId = current.getActiveDeskId(runningTaskInfo.displayId);
        if (activeDeskId == null) {
            return;
        }
        Integer leftTiledTask = current.getLeftTiledTask(activeDeskId.intValue());
        Integer rightTiledTask = current.getRightTiledTask(activeDeskId.intValue());
        boolean zIsTrue = DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue();
        if (leftTiledTask != null && leftTiledTask.intValue() == runningTaskInfo.taskId && zIsTrue) {
            snapPersistedTaskToHalfScreen(runningTaskInfo, runningTaskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.LEFT);
        }
        if (rightTiledTask != null && rightTiledTask.intValue() == runningTaskInfo.taskId && zIsTrue) {
            snapPersistedTaskToHalfScreen(runningTaskInfo, runningTaskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.RIGHT);
        }
    }

    private boolean isTaskInSplitScreen(int i) {
        SplitScreenController splitScreenController = this.mSplitScreenController;
        return splitScreenController != null && splitScreenController.isTaskInSplitScreen(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$checkNumberOfOtherInstances$15(ActivityManager.RunningTaskInfo runningTaskInfo, String str, ActivityManager.RecentTaskInfo recentTaskInfo) {
        if (recentTaskInfo.taskId == runningTaskInfo.taskId) {
            return false;
        }
        return str != null && str.equals(ComponentUtils.getPackageName(recentTaskInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleCaptionThroughStatusBar$14(WindowDecorationWrapper windowDecorationWrapper, Runnable runnable) {
        this.mTransitionDragActive = false;
        this.mMoveToDesktopAnimator = null;
        windowDecorationWrapper.handleDragInterrupted();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleReceivedMotionEvent$13() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        for (int i4 = 0; i4 < this.mWindowDecorByTaskId.size(); i4++) {
            WindowDecorationWrapper windowDecorationWrapperValueAt = this.mWindowDecorByTaskId.valueAt(i4);
            if (windowDecorationWrapperValueAt != null) {
                ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapperValueAt.getTaskInfo();
                if (i == taskInfo.displayId && i2 % 2 != i3 % 2) {
                    Rect validDragArea = windowDecorationWrapperValueAt.getValidDragArea();
                    if (validDragArea == null) {
                        return;
                    }
                    Rect rect = new Rect(taskInfo.configuration.windowConfiguration.getBounds());
                    if (DragPositioningCallbackUtility.snapTaskBoundsIfNecessary(rect, validDragArea)) {
                        windowContainerTransaction.setBounds(taskInfo.token, rect);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$new$1(Integer num, Region region) {
        onExclusionRegionChanged(num.intValue(), region);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onExclusionRegionChanged$8(int i, Region region, WindowDecorationWrapper windowDecorationWrapper) {
        if (windowDecorationWrapper.getTaskInfo().displayId == i) {
            windowDecorationWrapper.onExclusionRegionChanged(region);
        }
    }

    private /* synthetic */ Unit lambda$onInit$2(Integer num) {
        this.mWindowDecorationActions.onOpenHandleMenu(num.intValue());
        return Unit.INSTANCE;
    }

    private /* synthetic */ Unit lambda$onInit$3(Integer num, DesktopModeTransitionSource desktopModeTransitionSource) {
        moveToDesktop(num.intValue(), desktopModeTransitionSource);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onInit$4(ActivityManager.RunningTaskInfo runningTaskInfo) {
        onTaskInfoChanged(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onInit$5(ActivityManager.RunningTaskInfo runningTaskInfo) {
        onTaskVanished(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onLockTaskModeChanged$7(WindowDecorationWrapper windowDecorationWrapper) {
        windowDecorationWrapper.relayout(windowDecorationWrapper.getTaskInfo(), windowDecorationWrapper.getHasGlobalFocus(), windowDecorationWrapper.getExclusionRegion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onManageWindows$11(WindowDecorationWrapper windowDecorationWrapper, ArrayList arrayList) {
        if (windowDecorationWrapper.getManageWindowsMenuController() == null) {
            return;
        }
        windowDecorationWrapper.getManageWindowsMenuController().createManageWindowsMenu(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onManageWindows$12(WindowDecorationWrapper windowDecorationWrapper) {
        ArrayList<Pair<Integer, TaskSnapshot>> taskSnapshots = getTaskSnapshots(windowDecorationWrapper.getTaskInfo());
        if (taskSnapshots.isEmpty()) {
            return;
        }
        ShellExecutor shellExecutor = this.mMainExecutor;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0(2);
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$1 = windowDecorationWrapper;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = taskSnapshots;
        VarHandle.storeStoreFence();
        shellExecutor.execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openHandleMenu$10(WindowDecorationWrapper windowDecorationWrapper) {
        int iCheckNumberOfOtherInstances = checkNumberOfOtherInstances(windowDecorationWrapper.getTaskInfo());
        ShellExecutor shellExecutor = this.mMainExecutor;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda13 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda13 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda13();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda13.f$0 = windowDecorationWrapper;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda13.f$1 = iCheckNumberOfOtherInstances;
        VarHandle.storeStoreFence();
        shellExecutor.execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openHandleMenu$9(WindowDecorationWrapper windowDecorationWrapper, int i) {
        if (windowDecorationWrapper.getHandleMenuController() == null) {
            return;
        }
        windowDecorationWrapper.getHandleMenuController().createHandleMenu(i >= 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchNewWindow(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        this.mDesktopTasksController.openNewWindow(windowDecorationWrapper.getTaskInfo());
        this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MULTI_INSTANCE_NEW_WINDOW_CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.taskId;
        boolean zHasGlobalFocus = this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo);
        int i2 = runningTaskInfo.displayId;
        if (zHasGlobalFocus) {
            WdLog.motionEventLogD(TAG, i, "moveTaskToFront already had global focus, skipping  display=%d globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(i2), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedDisplayId()));
            return;
        }
        WdLog.logD(TAG, i, "moveTaskToFront display=%d globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(i2), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedDisplayId()));
        PinnedLayerController pinnedLayerController = this.mPinnedLayerController;
        if (pinnedLayerController != null && pinnedLayerController.isPinned(i)) {
            this.mPinnedLayerController.requestFocus(runningTaskInfo);
        } else {
            this.mDesktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_TAP_TO_REFOCUS);
            this.mDesktopTasksController.moveTaskToFront(runningTaskInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToDesktop(int i, DesktopModeTransitionSource desktopModeTransitionSource) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        int windowingMode = windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getWindowingMode();
        InteractionJankMonitor interactionJankMonitor = this.mInteractionJankMonitor;
        if (windowingMode == 6) {
            interactionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), this.mContext, this.mMainHandler, SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
        } else {
            interactionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), this.mContext, this.mMainHandler, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
        this.mLatencyTracker.onActionStart(31);
        windowDecorationWrapper.addCaptionInset(windowContainerTransaction);
        if (!this.mDesktopTasksController.moveTaskToDefaultDeskAndActivate(i, windowContainerTransaction, desktopModeTransitionSource, null, null, null)) {
            this.mLatencyTracker.onActionCancel(31);
        }
        if (desktopModeTransitionSource == DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON) {
            this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_DESKTOP_MODE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToFloat(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.disposeStatusBarInputLayer();
        this.mDesktopTasksController.requestFloat(windowDecorationWrapper.getTaskInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToFullscreen(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        if (isTaskInSplitScreen(i)) {
            this.mSplitScreenController.moveTaskToFullscreen(i, 12);
        } else {
            this.mDesktopTasksController.moveToFullscreen(i, DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON, null);
        }
        this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_FULL_SCREEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToSplit(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        this.mDesktopTasksController.requestSplit(windowDecorationWrapper.getTaskInfo(), this.mDisplayController.getDisplayContext(windowDecorationWrapper.getTaskInfo().displayId).getResources().getConfiguration().orientation == 1);
        this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_MENU_TAP_TO_SPLIT_SCREEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEnterOrExitImmersive(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        boolean zIsTaskInFullImmersiveState = this.mDesktopUserRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId);
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.mDesktopModeUiEventLogger;
        if (zIsTaskInFullImmersiveState) {
            desktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE);
            this.mDesktopImmersiveController.moveTaskToNonImmersive(windowDecorationWrapper.getTaskInfo(), DesktopImmersiveController.ExitReason.USER_INTERACTION);
        } else {
            desktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_IMMERSIVE);
            removeTaskIfTiled(windowDecorationWrapper.getTaskInfo().displayId, windowDecorationWrapper.getTaskInfo().taskId);
            this.mDesktopImmersiveController.moveTaskToImmersive(windowDecorationWrapper.getTaskInfo());
        }
    }

    private void onExclusionRegionChanged(int i, @NonNull Region region) {
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda11 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda11.f$0 = i;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda11.f$1 = region;
        VarHandle.storeStoreFence();
        forAllWindowDecorations(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mShellController.addKeyguardChangeListener(this.mDesktopModeKeyguardChangeListener);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda8 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda8();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda8, this);
        this.mDisplayInsetsController.addGlobalInsetsChangedListener(new DesktopModeOnInsetsChangedListener());
        int i = 0;
        this.mDesktopTasksController.setOnTaskResizeAnimationListener(new DesktopModeOnTaskResizeAnimationListener(this, i));
        this.mDesktopTasksController.setOnTaskRepositionAnimationListener(new DesktopModeOnTaskRepositionAnimationListener(this, i));
        PinnedLayerController pinnedLayerController = this.mPinnedLayerController;
        if (pinnedLayerController != null) {
            pinnedLayerController.setOnTaskRepositionAnimationListener(new DesktopModeOnTaskRepositionAnimationListener(this, i));
        }
        PinnedLayerUiState pinnedLayerUiState = this.mPinnedLayerUiState;
        if (pinnedLayerUiState != null) {
            pinnedLayerUiState.setOnTaskResizeAnimationListener(new DesktopModeOnTaskResizeAnimationListener(this, i));
        }
        this.mDisplayController.addDisplayChangingController(this.mOnDisplayChangingListener);
        this.mShellDesktopState.canEnterDesktopModeOrShowAppHandle();
        this.mFocusTransitionObserver.setLocalFocusTransitionListener(this, this.mMainExecutor);
        DesksOrganizer desksOrganizer = this.mDesksOrganizer;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(i);
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        desksOrganizer.addOnDesktopTaskInfoChangedListener(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9);
        DesksOrganizer desksOrganizer2 = this.mDesksOrganizer;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda92 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(1);
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda92.f$0 = this;
        VarHandle.storeStoreFence();
        desksOrganizer2.addOnDesktopTaskVanishedListener(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda92);
        this.mLockTaskChangeListener.addListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onManageWindows(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        ShellExecutor shellExecutor = this.mBgExecutor;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0(1);
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = this;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$1 = windowDecorationWrapper;
        VarHandle.storeStoreFence();
        shellExecutor.execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onToggleSizeInteraction(int i, @NonNull ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
        ToggleTaskSizeInteraction toggleTaskSizeInteractionCreateToggleSizeInteraction;
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null || (toggleTaskSizeInteractionCreateToggleSizeInteraction = createToggleSizeInteraction(windowDecorationWrapper, ambiguousSource, inputMethod)) == null) {
            return;
        }
        if (toggleTaskSizeInteractionCreateToggleSizeInteraction.getCujTracing() != null) {
            this.mInteractionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), this.mContext, this.mMainHandler, toggleTaskSizeInteractionCreateToggleSizeInteraction.getCujTracing().intValue(), toggleTaskSizeInteractionCreateToggleSizeInteraction.getJankTag());
        }
        this.mDesktopTasksController.toggleDesktopTaskSize(windowDecorationWrapper.getTaskInfo(), toggleTaskSizeInteractionCreateToggleSizeInteraction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openHandleMenu(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        ShellExecutor shellExecutor = this.mBgExecutor;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0(0);
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = this;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$1 = windowDecorationWrapper;
        VarHandle.storeStoreFence();
        shellExecutor.execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openInBrowser(int i, @NonNull Intent intent) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        openInBrowser(intent, windowDecorationWrapper.getUser(), windowDecorationWrapper.getTaskInfo().displayId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openIntent(int i, Intent intent) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        this.mContext.startActivityAsUser(intent, windowDecorationWrapper.getUser());
    }

    private void removeTaskFromEventReceiver(int i) {
        EventReceiver eventReceiver;
        if (this.mEventReceiversByDisplay.contains(i) && (eventReceiver = this.mEventReceiversByDisplay.get(i)) != null) {
            eventReceiver.decrementTaskNumber();
            if (eventReceiver.getTasksOnDisplay() == 0) {
                disposeInputChannel(i);
            }
        }
    }

    private boolean shouldCreateWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue() && DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS.isTrue()) {
            return true;
        }
        return this.mCaptionVisibilityHelper.shouldCreateCaption(runningTaskInfo, false);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void clearAllFirstRunPromptAckedPackages(int i) {
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void clearFirstRunPromptAckedPackages(int i, String str) {
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.close();
        int i = runningTaskInfo.displayId;
        if (this.mEventReceiversByDisplay.contains(i) && !DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            removeTaskFromEventReceiver(i);
        }
        this.mWindowDecorByTaskId.remove(runningTaskInfo.taskId);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public Object getAppToWebIntent(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, @NonNull Continuation continuation) {
        return null;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    @NonNull
    public Rect getDividerBounds(int i) {
        return this.mDesktopTilingDecorViewModel.getDividerBounds(i);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public Rect getLeftSnapBoundsIfTiled(int i) {
        return this.mDesktopTilingDecorViewModel.getLeftSnapBoundsIfTiled(i);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public Rect getRightSnapBoundsIfTiled(int i) {
        return this.mDesktopTilingDecorViewModel.getRightSnapBoundsIfTiled(i);
    }

    public boolean hasWindowDecoration(int i) {
        return this.mWindowDecorByTaskId.get(i) != null;
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public Object isBrowserSessionAvailable(ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull Continuation continuation) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        return windowDecorationWrapper == null ? Boolean.FALSE : Boolean.valueOf(windowDecorationWrapper.isBrowserSessionAvailable());
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public boolean isCapturedLinkAvailable(int i) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return false;
        }
        return windowDecorationWrapper.isCapturedLinkAvailable();
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public boolean isFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean moveTaskToFrontIfTiled(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.mDesktopTilingDecorViewModel.moveTaskToFrontIfTiled(runningTaskInfo);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void notifyTilingOfExplodedViewReorder(int i, int i2) {
        this.mDesktopTilingDecorViewModel.onExplodedViewReorder(i, i2);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void onCapturedLinkUsed(int i) {
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskActivated(int i, int i2) {
        if (this.mDesktopTilingDecorViewModel.tilingDeskActive(i)) {
            return;
        }
        DesktopRepository current = this.mDesktopUserRepositories.getCurrent();
        Integer leftTiledTask = current.getLeftTiledTask(i);
        Integer rightTiledTask = current.getRightTiledTask(i);
        if (leftTiledTask != null && this.mWindowDecorByTaskId.get(leftTiledTask.intValue()) != null) {
            ActivityManager.RunningTaskInfo taskInfo = this.mWindowDecorByTaskId.get(leftTiledTask.intValue()).getTaskInfo();
            snapPersistedTaskToHalfScreen(taskInfo, taskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.LEFT);
        }
        if (rightTiledTask == null || this.mWindowDecorByTaskId.get(rightTiledTask.intValue()) == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo2 = this.mWindowDecorByTaskId.get(rightTiledTask.intValue()).getTaskInfo();
        snapPersistedTaskToHalfScreen(taskInfo2, taskInfo2.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.RIGHT);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskDeactivated(int i) {
        this.mDesktopTilingDecorViewModel.onDeskDeactivated(i);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskRemoved(int i) {
        this.mDesktopTilingDecorViewModel.onDeskRemoved(i);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskSwitchAnimationEnded(int i, int i2) {
        this.mDesktopTilingDecorViewModel.onDeskSwitchAnimationEnded(i, i2);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDeskSwitchAnimationStarting(int i, int i2, int i3) {
        this.mDesktopTilingDecorViewModel.onDeskSwitchAnimationStarting(i, i2, i3);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDisplayDisconnected(int i) {
        this.mDesktopTilingDecorViewModel.onDisplayDisconnected(i);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onDisplayLayoutChange(int i, Configuration configuration, @NonNull Rect rect, double d) {
        this.mDesktopTilingDecorViewModel.onDisplayLayoutChange(i, configuration, rect, d);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void onFirstRunPromptAcked(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void onFirstRunPromptShown(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(windowDecorationWrapper.getTaskInfo(), z2, windowDecorationWrapper.getExclusionRegion());
        }
    }

    @Override // com.android.wm.shell.common.LockTaskChangeListener.LockTaskModeChangedListener
    public void onLockTaskModeChanged(int i) {
        forAllWindowDecorations(new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda7());
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onRecentsAnimationEndedToSameDesk() {
        this.mDesktopTilingDecorViewModel.onOverviewAnimationEndedToSameDesk();
    }

    public void onSnapResize(int i, boolean z, DesktopModeEventLogger.Companion.InputMethod inputMethod, boolean z2) throws Resources.NotFoundException {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        if (z2) {
            this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), z ? DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_LEFT : DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_RIGHT);
        }
        this.mInteractionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), this.mContext, this.mMainHandler, 118, "maximize_menu_resizable");
        this.mDesktopTasksController.handleInstantSnapResizingTask(windowDecorationWrapper.getTaskInfo(), z ? DesktopTasksController.SnapPosition.LEFT : DesktopTasksController.SnapPosition.RIGHT, z ? DesktopModeEventLogger.Companion.ResizeTrigger.SNAP_LEFT_MENU : DesktopModeEventLogger.Companion.ResizeTrigger.SNAP_RIGHT_MENU, inputMethod);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldCreateWindowDecor(runningTaskInfo)) {
            if (windowDecorationWrapper != null) {
                destroyWindowDecoration(runningTaskInfo);
            }
        } else if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mGestureExclusionTracker.getExclusionRegion(runningTaskInfo.displayId), true, surfaceControl);
        } else {
            createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
            initializeTiling(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, false, false, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mGestureExclusionTracker.getExclusionRegion(runningTaskInfo.displayId), true, null);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        if (runningTaskInfo.displayId != taskInfo.displayId && !DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            removeTaskFromEventReceiver(taskInfo.displayId);
            incrementEventReceiverTasks(runningTaskInfo.displayId);
        }
        windowDecorationWrapper.relayout(runningTaskInfo, windowDecorationWrapper.getHasGlobalFocus(), windowDecorationWrapper.getExclusionRegion());
        Optional<DesktopActivityOrientationChangeHandler> optional = this.mActivityOrientationChangeHandler;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda14 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda14 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda14();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda14.f$0 = taskInfo;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda14.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda14);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onTaskLaunchStarted() {
        this.mDesktopTilingDecorViewModel.onTaskLaunchStarted();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!shouldCreateWindowDecor(runningTaskInfo)) {
            return false;
        }
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean z = this.mTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId) == null;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_DESKTOP_MODE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -2894319029625802502L, 13L, Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(z));
        }
        if (z) {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void onUserChange(int i) {
        this.mDesktopTilingDecorViewModel.onUserChange(i);
    }

    public void registerCaptionTouchStatusListener(CaptionTouchStatusListener captionTouchStatusListener) {
        this.mCaptionTouchStatusListener = captionTouchStatusListener;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public void removeTaskIfTiled(int i, int i2) {
        this.mDesktopTilingDecorViewModel.removeTaskIfTiled(i, i2);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public void setCapturedLink(int i, @NonNull Uri uri, long j) {
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.mTaskOperations = new TaskOperations(freeformTaskTransitionStarter, this.mContext);
        this.mDesktopTasksController.setFreeformTaskTransitionStarter(freeformTaskTransitionStarter);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public void setSplitScreenController(SplitScreenController splitScreenController) {
        this.mSplitScreenController = splitScreenController;
        this.mCaptionVisibilityHelper.setSplitScreenController(splitScreenController);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public boolean shouldShowFirstRunPrompt(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean snapPersistedTaskToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        return this.mDesktopTilingDecorViewModel.snapToHalfScreen(runningTaskInfo, this.mWindowDecorByTaskId.get(runningTaskInfo.taskId), snapPosition, rect, rect);
    }

    @Override // com.android.wm.shell.windowdecor.tiling.SnapEventHandler
    public boolean snapToHalfScreen(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull Rect rect, @NonNull DesktopTasksController.SnapPosition snapPosition) {
        return this.mDesktopTilingDecorViewModel.snapToHalfScreen(runningTaskInfo, this.mWindowDecorByTaskId.get(runningTaskInfo.taskId), snapPosition, rect, null);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    @Deprecated
    public boolean updateAppToWebEducationRequestTimestamp(int i, long j) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return false;
        }
        return windowDecorationWrapper.updateAppToWebEducationRequestTimestamp(j);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DesktopModeDragEventListener implements DragPositioningCallbackUtility.DragEventListener {
        private DesktopModeDragEventListener() {
        }

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public void onDragMove(int i) {
        }

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public void onDragResizeEnded(int i, @NonNull DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod, @NonNull Rect rect) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            DesktopModeWindowDecorViewModel.this.mDesktopModeEventLogger.logTaskResizingEnded(resizeTrigger, inputMethod, windowDecorationWrapper.getTaskInfo(), Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), DesktopModeWindowDecorViewModel.this.mDisplayController, DesktopModeWindowDecorViewModel.this.mDesktopUserRepositories.getProfile(windowDecorationWrapper.getTaskInfo().userId).getDeskIdForTask(i));
        }

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public void onDragResizeStarted(int i, @NonNull DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod, @NonNull Rect rect) {
            ActivityManager.RunningTaskInfo taskInfo = ((WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i)).getTaskInfo();
            DesktopModeWindowDecorViewModel.this.mDesktopModeEventLogger.logTaskResizingStarted(resizeTrigger, inputMethod, taskInfo, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), DesktopModeWindowDecorViewModel.this.mDisplayController, DesktopModeWindowDecorViewModel.this.mDesktopUserRepositories.getProfile(taskInfo.userId).getDeskIdForTask(i));
        }

        public /* synthetic */ DesktopModeDragEventListener(DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DesktopModeOnTaskRepositionAnimationListener implements OnTaskRepositionAnimationListener {
        private DesktopModeOnTaskRepositionAnimationListener() {
        }

        @Override // com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener
        public void onAnimationEnd(int i) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper != null) {
                windowDecorationWrapper.setAnimatingTaskResizeOrReposition(false);
            }
        }

        @Override // com.android.wm.shell.windowdecor.OnTaskRepositionAnimationListener
        public void onAnimationStart(int i) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper != null) {
                windowDecorationWrapper.setAnimatingTaskResizeOrReposition(true);
            }
        }

        public /* synthetic */ DesktopModeOnTaskRepositionAnimationListener(DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DesktopModeOnTaskResizeAnimationListener implements OnTaskResizeAnimationListener {
        private DesktopModeOnTaskResizeAnimationListener() {
        }

        @Override // com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener
        public void onAnimationEnd(int i) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            windowDecorationWrapper.hideResizeVeil();
            windowDecorationWrapper.setAnimatingTaskResizeOrReposition(false);
            windowDecorationWrapper.requestFocusMaximizeButton();
        }

        @Override // com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener
        public boolean onAnimationStart(int i, SurfaceControl.Transaction transaction, Rect rect) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                transaction.apply();
                return true;
            }
            windowDecorationWrapper.showResizeVeil(transaction, rect);
            windowDecorationWrapper.setAnimatingTaskResizeOrReposition(true);
            return true;
        }

        @Override // com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener
        public boolean onBoundsChange(int i, SurfaceControl.Transaction transaction, Rect rect) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) DesktopModeWindowDecorViewModel.this.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return false;
            }
            windowDecorationWrapper.updateResizeVeil(transaction, rect);
            return true;
        }

        public /* synthetic */ DesktopModeOnTaskResizeAnimationListener(DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ExclusionRegionListenerImpl implements ExclusionRegionListener {
        private ExclusionRegionListenerImpl() {
        }

        @Override // com.android.wm.shell.windowdecor.common.ExclusionRegionListener
        public void onExclusionRegionChanged(int i, Region region) {
            DesktopModeWindowDecorViewModel.this.mDesktopTasksController.onExclusionRegionChanged(i, region);
        }

        @Override // com.android.wm.shell.windowdecor.common.ExclusionRegionListener
        public void onExclusionRegionDismissed(int i) {
            DesktopModeWindowDecorViewModel.this.mDesktopTasksController.removeExclusionRegionForTask(i);
        }

        public /* synthetic */ ExclusionRegionListenerImpl(DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel, int i) {
            this();
        }
    }

    public void closeTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        closeTask(runningTaskInfo, Boolean.FALSE);
    }

    private void openInBrowser(@NonNull Intent intent, @NonNull UserHandle userHandle, int i) {
        this.mContext.startActivityAsUser(intent, ActivityOptions.makeBasic().setLaunchDisplayId(i).toBundle(), userHandle);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    class DefaultWindowDecorationActions implements WindowDecorationActions {
        private final CompatUIHandler mCompatUI;
        private final Context mContext;
        private final DesktopModeUiEventLogger mDesktopModeUiEventLogger;
        private final DesktopTasksController mDesktopTasksController;
        private final DesktopModeWindowDecorViewModel mViewModel;

        public DefaultWindowDecorationActions(@NonNull DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel, @NonNull DesktopTasksController desktopTasksController, @NonNull Context context, @NonNull DesktopModeUiEventLogger desktopModeUiEventLogger, @NonNull CompatUIHandler compatUIHandler) {
            this.mViewModel = desktopModeWindowDecorViewModel;
            this.mDesktopTasksController = desktopTasksController;
            this.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
            this.mCompatUI = compatUIHandler;
            this.mContext = context;
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onCaptionViewReceivedInteraction(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to bring task=%d to front", Integer.valueOf(runningTaskInfo.taskId));
            this.mViewModel.moveTaskToFront(runningTaskInfo);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onChangeAspectRatio(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to launch aspect ratio settings for task=%d", Integer.valueOf(runningTaskInfo.taskId));
            CompatUIController.launchUserAspectRatioSettingsNoAnimation(this.mContext, runningTaskInfo);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onClose(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to close task=%d with forceKeepDesktop=%b", Integer.valueOf(runningTaskInfo.taskId), Boolean.valueOf(z));
            this.mViewModel.closeTask(runningTaskInfo, Boolean.valueOf(z));
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onImmersiveOrRestore(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to enter or restore from immersive for task=%d", Integer.valueOf(runningTaskInfo.taskId));
            this.mViewModel.onEnterOrExitImmersive(runningTaskInfo);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onLaunchGameControls(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) throws Resources.NotFoundException {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to launch game controls for task=%d", Integer.valueOf(runningTaskInfo.taskId));
            GameControlsHelper.onLaunchGameControls(this.mContext, runningTaskInfo);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onLeftSnap(int i, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod) throws Resources.NotFoundException {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to snap left task=%d", Integer.valueOf(i));
            this.mViewModel.onSnapResize(i, true, inputMethod, true);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onManageWindows(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to opening manage windows for task=%d", Integer.valueOf(i));
            this.mViewModel.onManageWindows(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onMaximizeOrRestore(int i, ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger.Companion.InputMethod inputMethod) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to maximize or restore task=%d", Integer.valueOf(i));
            this.mViewModel.onToggleSizeInteraction(i, ambiguousSource, inputMethod);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onMinimize(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to minimize task=%d", Integer.valueOf(runningTaskInfo.taskId));
            this.mDesktopTasksController.minimizeTask(runningTaskInfo, DesktopModeEventLogger.Companion.MinimizeReason.MINIMIZE_BUTTON);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onNewWindow(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to launch new window for task=%d", Integer.valueOf(i));
            this.mViewModel.launchNewWindow(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onOpenHandleMenu(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to open handle menu for task=%d", Integer.valueOf(i));
            this.mViewModel.openHandleMenu(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onOpenInBrowser(int i, @NonNull Intent intent) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to open in browser for task=%d using intent=%s", Integer.valueOf(i), intent.toString());
            this.mViewModel.openInBrowser(i, intent);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onOpenInstance(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to open new instance for task=%d", Integer.valueOf(runningTaskInfo.taskId));
            this.mDesktopTasksController.openInstance(runningTaskInfo, i);
            this.mDesktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MULTI_INSTANCE_MANAGE_WINDOWS_ICON_CLICK);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onOpenIntent(int i, Intent intent) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to open intent=%s for task=%d", intent.toString(), Integer.valueOf(i));
            this.mViewModel.openIntent(i, intent);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onRestart(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to show restart dialog for task=%d", Integer.valueOf(i));
            this.mCompatUI.sendCompatUIRequest(new CompatUIRequests.DisplayCompatShowRestartDialog(i));
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onRightSnap(int i, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod) throws Resources.NotFoundException {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to snap right task=%d", Integer.valueOf(i));
            this.mViewModel.onSnapResize(i, false, inputMethod, true);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onSwitchToBrowser(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull Intent intent) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to switch to browser for task=%d using intent=%s", Integer.valueOf(runningTaskInfo.taskId), intent.toString());
            onOpenInBrowser(runningTaskInfo.taskId, intent);
            onClose(runningTaskInfo, true);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onToDesktop(int i, @NonNull DesktopModeTransitionSource desktopModeTransitionSource) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to enter desktop for task=%d", Integer.valueOf(i));
            this.mViewModel.moveToDesktop(i, desktopModeTransitionSource);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onToFloat(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to enter float for task=%d", Integer.valueOf(i));
            this.mViewModel.moveToFloat(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onToFullscreen(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to enter fullscreen for task=%d", Integer.valueOf(i));
            this.mViewModel.moveToFullscreen(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onToSplitScreen(int i) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to enter split for task=%d", Integer.valueOf(i));
            this.mViewModel.moveToSplit(i);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public void onClose(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
            WdLog.logD(DesktopModeWindowDecorViewModel.TAG, "Using DefaultWindowDecorationActions to close task=%d", Integer.valueOf(runningTaskInfo.taskId));
            this.mViewModel.closeTask(runningTaskInfo, Boolean.FALSE);
        }
    }

    private void forAllWindowDecorations(Consumer<WindowDecorationWrapper> consumer) {
        forAllWindowDecorations(consumer, false);
    }

    public DesktopModeWindowDecorViewModel(Context context, ShellExecutor shellExecutor, @ShellMainThread Handler handler, Choreographer choreographer, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread CoroutineScope coroutineScope3, @ShellBackgroundThread ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional<DesktopTasksController> optional, DesktopImmersiveController desktopImmersiveController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, InteractionJankMonitor interactionJankMonitor, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepository appToWebRepository, AssistContentRequester assistContentRequester, @NonNull WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, AppHandleEducationController appHandleEducationController, CaptionVisibilityHelper captionVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional<DesktopActivityOrientationChangeHandler> optional2, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, CompatUIHandler compatUIHandler, DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, PinnedLayerUiState pinnedLayerUiState, FluidTaskResizer fluidTaskResizer, VeiledTaskResizer veiledTaskResizer, MultiDisplayTaskMover multiDisplayTaskMover, SnapController snapController, DecorThemeUtil.Factory factory) {
        this(context, shellExecutor, handler, choreographer, mainCoroutineDispatcher, coroutineScope, coroutineScope2, coroutineScope3, shellExecutor2, shellInit, shellCommandHandler, iWindowManager, shellTaskOrganizer, desktopUserRepositories, displayController, shellController, displayInsetsController, syncTransactionQueue, transitions, optional, desktopImmersiveController, appToWebGenericLinksParser, appToWebRepository, assistContentRequester, windowDecorViewHostSupplier, multiInstanceHelper, new WindowDecorationWrapper.Factory(), new InputMonitorFactory(), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new AppHeaderViewHolder.DefaultFactory(), new AppHandleViewHolder.Factory(), rootTaskDisplayAreaOrganizer, new SparseArray(), interactionJankMonitor, appHandleEducationController, captionVisibilityHelper, windowDecorCaptionRepository, optional2, new TaskPositionerFactory(), focusTransitionObserver, desktopModeEventLogger, desktopModeUiEventLogger, windowDecorTaskResourceLoader, perDisplayRecentsTransitionStateListener, desktopModeCompatPolicy, desktopTilingDecorViewModel, multiDisplayDragMoveIndicatorController, compatUIHandler, desksOrganizer, shellDesktopState, desktopConfig, userProfileContexts, lockTaskChangeListener, pinnedLayerController, pinnedLayerUiState, fluidTaskResizer, veiledTaskResizer, multiDisplayTaskMover, snapController, factory);
    }
}
