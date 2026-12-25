package com.android.wm.shell.windowdecor.tiling;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.ResizeVeil;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopTilingWindowDecoration implements Transitions.TransitionHandler, ShellTaskOrganizer.TaskVanishedListener, DragPositioningCallbackUtility.DragEventListener, Transitions.TransitionObserver, FocusTransitionListener, DisplayController.OnDisplaysChangedListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopTilingWindowDecoration";
    private static final String TILING_DIVIDER_TAG = "Tiling Divider";
    private final CoroutineScope bgScope;
    private Configuration configuration;
    private Context context;
    private final int deskId;
    private final DesktopModeEventLogger desktopModeEventLogger;
    private final DesktopState desktopState;
    private DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final int displayId;
    private Rect dividerBounds;
    private int dividerWidth;
    private Integer explodedViewTopTaskId;
    private final FocusTransitionObserver focusTransitionObserver;
    private boolean hiddenByOverviewAnimation;
    private final InteractionJankMonitor interactionJankMonitor;
    private boolean isDarkMode;
    private boolean isLaunchInProgress;
    private boolean isResizing;
    private boolean isTilingFocused;
    private boolean isTilingManagerInitialised;
    private AppResizingHelper leftTaskResizingHelper;
    private final MainCoroutineDispatcher mainDispatcher;
    private final ShellExecutor mainExecutor;
    private final CoroutineScope mainImmediateScope;
    private final ReturnToDragStartAnimator returnToDragStartAnimator;
    private AppResizingHelper rightTaskResizingHelper;
    private final RootTaskDisplayAreaOrganizer rootTdaOrganizer;
    private final ShellController shellController;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final SyncTransactionQueue syncQueue;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private final Transitions transitions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppResizingHelper {
        private final CoroutineScope bgScope;
        private final Rect bounds;
        private final Context context;
        private final Context displayContext;
        private final DisplayController displayController;
        private boolean isInitialised;
        private final MainCoroutineDispatcher mainDispatcher;
        private final CoroutineScope mainImmediateScope;
        private Rect newBounds;
        private ResizeVeil resizeVeil;
        private final ActivityManager.RunningTaskInfo taskInfo;
        private final WindowDecorTaskResourceLoader taskResourceLoader;
        private final Supplier<SurfaceControl.Transaction> transactionSupplier;
        private final Context userContext;
        private Function0 visibilityCallback;
        private final WindowDecorationWrapper windowDecoration;

        public AppResizingHelper(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorationWrapper windowDecorationWrapper, Context context, Rect rect, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, Supplier<SurfaceControl.Transaction> supplier) {
            this.taskInfo = runningTaskInfo;
            this.windowDecoration = windowDecorationWrapper;
            this.context = context;
            this.bounds = rect;
            this.displayController = displayController;
            this.taskResourceLoader = windowDecorTaskResourceLoader;
            this.mainDispatcher = mainCoroutineDispatcher;
            this.mainImmediateScope = coroutineScope;
            this.bgScope = coroutineScope2;
            this.transactionSupplier = supplier;
            this.newBounds = new Rect(rect);
            this.displayContext = displayController.getDisplayContext(runningTaskInfo.displayId);
            this.userContext = context.createContextAsUser(UserHandle.of(runningTaskInfo.userId), 0);
        }

        private final BaseIconFactory createIconFactory(Context context, int i) {
            Resources resources = context.getResources();
            return new BaseIconFactory(context, resources.getDisplayMetrics().densityDpi, resources.getDimensionPixelSize(i), false, null, 24);
        }

        private final void initVeil() {
            if (this.displayContext == null) {
                return;
            }
            this.resizeVeil = new ResizeVeil(this.displayContext, this.displayController, this.taskResourceLoader, this.mainDispatcher, this.mainImmediateScope, this.windowDecoration.getTaskSurface(), this.transactionSupplier, null, null, this.taskInfo, 384, null);
        }

        public final void dispose() {
            if (this.isInitialised) {
                ResizeVeil resizeVeil = this.resizeVeil;
                if (resizeVeil == null) {
                    resizeVeil = null;
                }
                resizeVeil.dispose();
            }
        }

        public final CoroutineScope getBgScope() {
            return this.bgScope;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final Context getContext() {
            return this.context;
        }

        public final DisplayController getDisplayController() {
            return this.displayController;
        }

        public final SurfaceControl getLeash() {
            return this.windowDecoration.getTaskSurface();
        }

        public final MainCoroutineDispatcher getMainDispatcher() {
            return this.mainDispatcher;
        }

        public final CoroutineScope getMainImmediateScope() {
            return this.mainImmediateScope;
        }

        public final Rect getNewBounds() {
            return this.newBounds;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final Supplier<SurfaceControl.Transaction> getTransactionSupplier() {
            return this.transactionSupplier;
        }

        public final Function0 getVisibilityCallback() {
            return this.visibilityCallback;
        }

        public final WindowDecorationWrapper getWindowDecoration() {
            return this.windowDecoration;
        }

        public final void hideVeil() {
            ResizeVeil resizeVeil = this.resizeVeil;
            if (resizeVeil == null) {
                resizeVeil = null;
            }
            resizeVeil.hideVeil();
        }

        public final void initIfNeeded() {
            if (this.isInitialised) {
                return;
            }
            initVeil();
            this.isInitialised = true;
        }

        public final boolean isInitialised() {
            return this.isInitialised;
        }

        public final void onAppBecomingVisible() {
            Function0 function0 = this.visibilityCallback;
            if (function0 != null) {
                function0.invoke();
            }
            this.visibilityCallback = null;
        }

        public final void setInitialised(boolean z) {
            this.isInitialised = z;
        }

        public final void setNewBounds(Rect rect) {
            this.newBounds = rect;
        }

        public final void setVisibilityCallback(Function0 function0) {
            this.visibilityCallback = function0;
        }

        public final void showVeil(SurfaceControl.Transaction transaction) {
            ResizeVeil resizeVeil = this.resizeVeil;
            if (resizeVeil == null) {
                resizeVeil = null;
            }
            ResizeVeil.updateTransactionWithShowVeil$default(resizeVeil, transaction, this.windowDecoration.getTaskSurface(), this.bounds, this.taskInfo, false, 16, null);
        }

        public final void updateVeil(SurfaceControl.Transaction transaction) {
            ResizeVeil resizeVeil = this.resizeVeil;
            if (resizeVeil == null) {
                resizeVeil = null;
            }
            resizeVeil.updateTransactionWithResizeVeil(transaction, this.newBounds);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DesktopTasksController.SnapPosition.values().length];
            try {
                iArr[DesktopTasksController.SnapPosition.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DesktopTasksController.SnapPosition.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DesktopTilingWindowDecoration(Context context, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThreadImmediate CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, int i2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, FocusTransitionObserver focusTransitionObserver, @ShellMainThread ShellExecutor shellExecutor, DesktopState desktopState, ShellController shellController, InteractionJankMonitor interactionJankMonitor, Supplier<SurfaceControl.Transaction> supplier) {
        this.context = context;
        this.mainDispatcher = mainCoroutineDispatcher;
        this.mainImmediateScope = coroutineScope;
        this.bgScope = coroutineScope2;
        this.syncQueue = syncTransactionQueue;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.displayId = i;
        this.deskId = i2;
        this.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        this.transitions = transitions;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.toggleResizeDesktopTaskTransitionHandler = toggleResizeDesktopTaskTransitionHandler;
        this.returnToDragStartAnimator = returnToDragStartAnimator;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desktopModeEventLogger = desktopModeEventLogger;
        this.focusTransitionObserver = focusTransitionObserver;
        this.mainExecutor = shellExecutor;
        this.desktopState = desktopState;
        this.shellController = shellController;
        this.interactionJankMonitor = interactionJankMonitor;
        this.transactionSupplier = supplier;
    }

    private final void abandonTilingSession() {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        AppResizingHelper appResizingHelper = this.rightTaskResizingHelper;
        if (appResizingHelper != null && (taskInfo2 = appResizingHelper.getTaskInfo()) != null) {
            removeTaskIfTiled(taskInfo2.taskId, true, true);
        }
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (taskInfo = appResizingHelper2.getTaskInfo()) == null) {
            return;
        }
        removeTaskIfTiled(taskInfo.taskId, true, true);
    }

    private final boolean allTiledTasksVisible() {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return false;
        }
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        return current.isVisibleTask(appResizingHelper2.getTaskInfo().taskId) && current.isVisibleTask(appResizingHelper.getTaskInfo().taskId);
    }

    private final WindowContainerTransaction buildTiledTasksMoveToFront(boolean z) {
        AppResizingHelper appResizingHelper;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return windowContainerTransaction;
        }
        if (z) {
            windowContainerTransaction.reorder(appResizingHelper.getTaskInfo().token, true);
            windowContainerTransaction.reorder(appResizingHelper2.getTaskInfo().token, true);
            return windowContainerTransaction;
        }
        windowContainerTransaction.reorder(appResizingHelper2.getTaskInfo().token, true);
        windowContainerTransaction.reorder(appResizingHelper.getTaskInfo().token, true);
        return windowContainerTransaction;
    }

    private final void checkForUiModeChange(Configuration configuration) {
        if (configuration == null) {
            logW("Unexpected null UI mode when running tiling check.", new Object[0]);
            return;
        }
        boolean zIsInDarkMode = isInDarkMode(configuration.uiMode);
        try {
            if (zIsInDarkMode != this.isDarkMode && this.isTilingManagerInitialised) {
                DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
                if (desktopTilingDividerWindowManager != null) {
                    desktopTilingDividerWindowManager.onUiModeChange(zIsInDarkMode);
                }
            }
        } finally {
            this.isDarkMode = zIsInDarkMode;
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getDesktopTilingDividerWindowManager$annotations() {
    }

    public static final Rect getDividerBoundsForZombieSession(Rect rect, Rect rect2, Rect rect3, Rect rect4, double d, Context context) {
        return Companion.getDividerBoundsForZombieSession(rect, rect2, rect3, rect4, d, context);
    }

    private final Rect getSnapBounds(DesktopTasksController.SnapPosition snapPosition) {
        Context displayContext;
        int i;
        int i2;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
        if (displayLayout != null && (displayContext = this.displayController.getDisplayContext(this.displayId)) != null) {
            this.dividerWidth = displayContext.getResources().getDimensionPixelSize(R.dimen.split_divider_bar_width);
            Rect rect = new Rect();
            displayLayout.getStableBounds(rect);
            AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
            AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
            int iWidth = rect.width() / 2;
            int i3 = WhenMappings.$EnumSwitchMapping$0[snapPosition.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    return new Rect(appResizingHelper == null ? (this.dividerWidth / 2) + (rect.right - iWidth) : this.dividerWidth + appResizingHelper.getBounds().right, rect.top, rect.right, rect.bottom);
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (appResizingHelper2 == null) {
                i = rect.left + iWidth;
                i2 = this.dividerWidth / 2;
            } else {
                i = appResizingHelper2.getBounds().left;
                i2 = this.dividerWidth;
            }
            return new Rect(rect.left, rect.top, i - i2, rect.bottom);
        }
        return new Rect();
    }

    private final void handleTaskBroughtToFront(int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        AppResizingHelper appResizingHelper;
        ActivityManager.RunningTaskInfo taskInfo2;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 != null && (taskInfo2 = appResizingHelper2.getTaskInfo()) != null && i == taskInfo2.taskId) {
            AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
            if (appResizingHelper3 != null) {
                appResizingHelper3.onAppBecomingVisible();
                return;
            }
            return;
        }
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (appResizingHelper4 == null || (taskInfo = appResizingHelper4.getTaskInfo()) == null || i != taskInfo.taskId || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return;
        }
        appResizingHelper.onAppBecomingVisible();
    }

    private final Rect inflateDividerBounds(DisplayLayout displayLayout) {
        Rect bounds;
        Rect bounds2;
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        if (appResizingHelper == null || (bounds = appResizingHelper.getBounds()) == null) {
            return new Rect();
        }
        int i = bounds.right;
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        return (appResizingHelper2 == null || (bounds2 = appResizingHelper2.getBounds()) == null) ? new Rect() : new Rect(i, rect.top, bounds2.left, rect.bottom);
    }

    private final void initTilingApps(AppResizingHelper appResizingHelper, DesktopTasksController.SnapPosition snapPosition, ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        int i;
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        ActivityManager.RunningTaskInfo taskInfo2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[snapPosition.ordinal()];
        if (i2 == 1) {
            AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
            if (appResizingHelper2 != null) {
                removeTaskIfTiled$default(this, appResizingHelper2.getTaskInfo().taskId, false, false, 6, null);
            }
            AppResizingHelper appResizingHelper3 = this.rightTaskResizingHelper;
            if (appResizingHelper3 != null && (taskInfo = appResizingHelper3.getTaskInfo()) != null && (i = runningTaskInfo.taskId) == taskInfo.taskId) {
                removeTaskIfTiled$default(this, i, false, false, 6, null);
            }
            this.leftTaskResizingHelper = appResizingHelper;
            return;
        }
        if (i2 != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (appResizingHelper4 != null) {
            removeTaskIfTiled$default(this, appResizingHelper4.getTaskInfo().taskId, false, false, 6, null);
            desktopTilingWindowDecoration = this;
        } else {
            desktopTilingWindowDecoration = this;
        }
        AppResizingHelper appResizingHelper5 = desktopTilingWindowDecoration.leftTaskResizingHelper;
        if (appResizingHelper5 != null && (taskInfo2 = appResizingHelper5.getTaskInfo()) != null) {
            int i3 = taskInfo2.taskId;
            int i4 = runningTaskInfo.taskId;
            if (i3 == i4) {
                removeTaskIfTiled$default(desktopTilingWindowDecoration, i4, false, false, 6, null);
            }
        }
        desktopTilingWindowDecoration.rightTaskResizingHelper = appResizingHelper;
    }

    private final void initTilingForDisplayIfNeeded(Configuration configuration, boolean z) {
        WindowDecorationWrapper windowDecoration;
        WindowDecorationWrapper windowDecoration2;
        if (this.leftTaskResizingHelper == null || this.rightTaskResizingHelper == null) {
            if (z) {
                this.shellTaskOrganizer.addTaskVanishedListener(this);
                this.displayController.addDisplayWindowListener(this);
                return;
            }
            return;
        }
        if (!this.isTilingManagerInitialised) {
            DesktopTilingDividerWindowManager desktopTilingDividerWindowManagerInitTilingManagerForDisplay = initTilingManagerForDisplay(this.displayId, configuration);
            this.desktopTilingDividerWindowManager = desktopTilingDividerWindowManagerInitTilingManagerForDisplay;
            if (desktopTilingDividerWindowManagerInitTilingManagerForDisplay == null) {
                logE("Could not initialise the tiling divider window manager, abandoning tiling session", new Object[0]);
                abandonTilingSession();
                return;
            } else {
                this.isTilingManagerInitialised = true;
                this.focusTransitionObserver.setLocalFocusTransitionListener(this, this.mainExecutor);
            }
        }
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        if (appResizingHelper != null) {
            appResizingHelper.initIfNeeded();
        }
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        if (appResizingHelper2 != null) {
            appResizingHelper2.initIfNeeded();
        }
        AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
        if (appResizingHelper3 != null && (windowDecoration2 = appResizingHelper3.getWindowDecoration()) != null) {
            windowDecoration2.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.RIGHT, false);
        }
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (appResizingHelper4 == null || (windowDecoration = appResizingHelper4.getWindowDecoration()) == null) {
            return;
        }
        windowDecoration.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.LEFT, false);
    }

    private final DesktopTilingDividerWindowManager initTilingManagerForDisplay(int i, Configuration configuration) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
        WindowDecorationWrapper windowDecoration;
        SurfaceControl taskSurface;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        this.rootTdaOrganizer.attachToDisplayArea(i, builder);
        SurfaceControl surfaceControlBuild = builder.setName(TILING_DIVIDER_TAG).setContainerLayer().build();
        Context displayContext = this.displayController.getDisplayContext(i);
        if (displayContext == null) {
            return null;
        }
        logD("initialising tiling manager for display=%d", Integer.valueOf(i));
        if (displayLayout != null) {
            this.dividerBounds = inflateDividerBounds(displayLayout);
            String str = TAG;
            Supplier<SurfaceControl.Transaction> supplier = this.transactionSupplier;
            Rect rect = this.dividerBounds;
            desktopTilingWindowDecoration = this;
            desktopTilingDividerWindowManager = new DesktopTilingDividerWindowManager(configuration, str, surfaceControlBuild, desktopTilingWindowDecoration, supplier, rect == null ? null : rect, displayContext, this.isDarkMode, this.interactionJankMonitor);
        } else {
            desktopTilingWindowDecoration = this;
            desktopTilingDividerWindowManager = null;
        }
        AppResizingHelper appResizingHelper = desktopTilingWindowDecoration.leftTaskResizingHelper;
        if (appResizingHelper == null || (windowDecoration = appResizingHelper.getWindowDecoration()) == null || (taskSurface = windowDecoration.getTaskSurface()) == null) {
            return null;
        }
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.generateViewHost(taskSurface);
        }
        return desktopTilingDividerWindowManager;
    }

    private final boolean isEnteringPip(TransitionInfo.Change change, int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (change.getTaskInfo() == null || (taskInfo = change.getTaskInfo()) == null || taskInfo.getWindowingMode() != 2) {
            return false;
        }
        return i == 1 || i == 3 || i == 6 || i == 10;
    }

    @VisibleForTesting
    public static /* synthetic */ void isLaunchInProgress$annotations() {
    }

    private final boolean isMinimized(int i, int i2) {
        return i == 4 && i2 == 1020;
    }

    private final boolean isResizeWithinSizeConstraints(Rect rect, Rect rect2, Rect rect3, Rect rect4, Rect rect5) {
        int iWidth = rect.width();
        int iWidth2 = rect3.width();
        DisplayController displayController = this.displayController;
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        if (DragPositioningCallbackUtility.isViolatingWidthConstraints(iWidth, iWidth2, rect5, displayController, appResizingHelper != null ? appResizingHelper.getWindowDecoration() : null, this.desktopState.canEnterDesktopMode())) {
            return true;
        }
        int iWidth3 = rect2.width();
        int iWidth4 = rect4.width();
        DisplayController displayController2 = this.displayController;
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        return DragPositioningCallbackUtility.isViolatingWidthConstraints(iWidth3, iWidth4, rect5, displayController2, appResizingHelper2 != null ? appResizingHelper2.getWindowDecoration() : null, this.desktopState.canEnterDesktopMode());
    }

    private final boolean isTilingFocusRemoved(int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        if (!this.isTilingFocused) {
            return false;
        }
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        if (appResizingHelper != null && (taskInfo2 = appResizingHelper.getTaskInfo()) != null && i == taskInfo2.taskId) {
            return false;
        }
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        return appResizingHelper2 == null || (taskInfo = appResizingHelper2.getTaskInfo()) == null || i != taskInfo.taskId;
    }

    @VisibleForTesting
    public static /* synthetic */ void isTilingManagerInitialised$annotations() {
    }

    private final boolean isTilingRefocused(int i) {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        if (appResizingHelper != null && (taskInfo2 = appResizingHelper.getTaskInfo()) != null && i == taskInfo2.taskId) {
            return true;
        }
        AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
        return (appResizingHelper2 == null || (taskInfo = appResizingHelper2.getTaskInfo()) == null || i != taskInfo.taskId) ? false : true;
    }

    private final boolean isTransitionToFront(int i) {
        return i == 3;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TAG);
        spreadBuilder.addSpread(objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAppTiled$lambda$0(DesktopTilingWindowDecoration desktopTilingWindowDecoration, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        desktopTilingWindowDecoration.initTilingForDisplayIfNeeded(runningTaskInfo.configuration, z);
        boolean zIsDisplayLocalIsFocusedMigrationEnabled = FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled();
        int i = runningTaskInfo.taskId;
        if (zIsDisplayLocalIsFocusedMigrationEnabled) {
            desktopTilingWindowDecoration.moveTiledPairToFront(i, desktopTilingWindowDecoration.focusTransitionObserver.isFocusedOnDisplay(runningTaskInfo));
        } else {
            desktopTilingWindowDecoration.moveTiledPairToFront(i, runningTaskInfo.isFocused);
        }
        return Unit.INSTANCE;
    }

    private final void removeTask(AppResizingHelper appResizingHelper, boolean z, boolean z2) {
        if (appResizingHelper == null) {
            return;
        }
        if (!z) {
            appResizingHelper.getWindowDecoration().removeDragResizeListener(this);
            appResizingHelper.getWindowDecoration().updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z2);
        }
        appResizingHelper.dispose();
    }

    public static /* synthetic */ void removeTask$default(DesktopTilingWindowDecoration desktopTilingWindowDecoration, AppResizingHelper appResizingHelper, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        desktopTilingWindowDecoration.removeTask(appResizingHelper, z, z2);
    }

    public static /* synthetic */ void removeTaskIfTiled$default(DesktopTilingWindowDecoration desktopTilingWindowDecoration, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        desktopTilingWindowDecoration.removeTaskIfTiled(i, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeTaskIfTiled$lambda$8(DesktopTilingWindowDecoration desktopTilingWindowDecoration, boolean z) {
        WindowDecorationWrapper windowDecoration;
        AppResizingHelper appResizingHelper = desktopTilingWindowDecoration.rightTaskResizingHelper;
        if (appResizingHelper != null && (windowDecoration = appResizingHelper.getWindowDecoration()) != null) {
            windowDecoration.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit removeTaskIfTiled$lambda$9(DesktopTilingWindowDecoration desktopTilingWindowDecoration, boolean z) {
        WindowDecorationWrapper windowDecoration;
        AppResizingHelper appResizingHelper = desktopTilingWindowDecoration.leftTaskResizingHelper;
        if (appResizingHelper != null && (windowDecoration = appResizingHelper.getWindowDecoration()) != null) {
            windowDecoration.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void resetTilingSession$default(DesktopTilingWindowDecoration desktopTilingWindowDecoration, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        desktopTilingWindowDecoration.resetTilingSession(z);
    }

    private final void tearDownTiling() {
        if (this.isTilingManagerInitialised) {
            this.focusTransitionObserver.unsetLocalFocusTransitionListener(this);
        }
        if (this.leftTaskResizingHelper == null && this.rightTaskResizingHelper == null) {
            this.shellTaskOrganizer.removeTaskVanishedListener(this);
            this.displayController.removeDisplayWindowListener(this);
        }
        this.isTilingFocused = false;
        this.isTilingManagerInitialised = false;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.release();
        }
        this.desktopTilingDividerWindowManager = null;
    }

    private final void updateDesktopRepository(int i, DesktopTasksController.SnapPosition snapPosition) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[snapPosition.ordinal()];
        if (i2 == 1) {
            this.desktopUserRepositories.getCurrent().addLeftTiledTaskToDesk(this.displayId, i, this.deskId);
        } else if (i2 == 2) {
            this.desktopUserRepositories.getCurrent().addRightTiledTaskToDesk(this.displayId, i, this.deskId);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    private final void updateTiledAppsBounds(Rect rect, double d) throws Resources.NotFoundException {
        Context displayContext;
        Rect bounds;
        Rect bounds2;
        Rect bounds3;
        Rect bounds4;
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
        if (displayLayout == null || (displayContext = this.displayController.getDisplayContext(this.displayId)) == null) {
            return;
        }
        AppResizingHelper appResizingHelper = this.rightTaskResizingHelper;
        Rect bounds5 = appResizingHelper != null ? appResizingHelper.getBounds() : null;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        Rect bounds6 = appResizingHelper2 != null ? appResizingHelper2.getBounds() : null;
        Rect rect2 = new Rect();
        displayLayout.getStableBounds(rect2);
        Rect dividerBoundsForZombieSession = Companion.getDividerBoundsForZombieSession(bounds6, bounds5, rect2, rect, d, displayContext);
        if (dividerBoundsForZombieSession == null) {
            return;
        }
        AppResizingHelper appResizingHelper3 = this.rightTaskResizingHelper;
        if (appResizingHelper3 != null && (bounds4 = appResizingHelper3.getBounds()) != null) {
            bounds4.set(rect2);
        }
        AppResizingHelper appResizingHelper4 = this.leftTaskResizingHelper;
        if (appResizingHelper4 != null && (bounds3 = appResizingHelper4.getBounds()) != null) {
            bounds3.set(rect2);
        }
        AppResizingHelper appResizingHelper5 = this.leftTaskResizingHelper;
        if (appResizingHelper5 != null && (bounds2 = appResizingHelper5.getBounds()) != null) {
            bounds2.right = dividerBoundsForZombieSession.left;
        }
        AppResizingHelper appResizingHelper6 = this.rightTaskResizingHelper;
        if (appResizingHelper6 == null || (bounds = appResizingHelper6.getBounds()) == null) {
            return;
        }
        bounds.left = dividerBoundsForZombieSession.right;
    }

    public final int getDeskId() {
        return this.deskId;
    }

    public final DesktopTilingDividerWindowManager getDesktopTilingDividerWindowManager() {
        return this.desktopTilingDividerWindowManager;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final Rect getDividerBounds() {
        Rect snapBounds = getSnapBounds(DesktopTasksController.SnapPosition.LEFT);
        Rect snapBounds2 = getSnapBounds(DesktopTasksController.SnapPosition.RIGHT);
        Rect rect = new Rect();
        return new Rect(snapBounds.right, rect.top, snapBounds2.left, rect.bottom);
    }

    public final Integer getExplodedViewTopTaskId() {
        return this.explodedViewTopTaskId;
    }

    public final Rect getLeftSnapBoundsIfTiled() {
        return getSnapBounds(DesktopTasksController.SnapPosition.LEFT);
    }

    public final AppResizingHelper getLeftTaskResizingHelper() {
        return this.leftTaskResizingHelper;
    }

    public final Rect getRightSnapBoundsIfTiled() {
        return getSnapBounds(DesktopTasksController.SnapPosition.RIGHT);
    }

    public final AppResizingHelper getRightTaskResizingHelper() {
        return this.rightTaskResizingHelper;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final void hideDividerBar() {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.hideDividerBar();
        }
    }

    public final boolean isInDarkMode(int i) {
        return (i & 48) == 32;
    }

    public final boolean isLaunchInProgress() {
        return this.isLaunchInProgress;
    }

    public final boolean isTilingManagerInitialised() {
        return this.isTilingManagerInitialised;
    }

    public final boolean moveTiledPairToFront(int i, boolean z) {
        AppResizingHelper appResizingHelper;
        ActivityManager.RunningTaskInfo taskInfo;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager;
        ActivityManager.RunningTaskInfo taskInfo2;
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager2;
        if (!this.isTilingManagerInitialised || !z) {
            return false;
        }
        logD("Moving tiled pair to front.", new Object[0]);
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null || !allTiledTasksVisible()) {
            return false;
        }
        boolean z2 = i == appResizingHelper2.getTaskInfo().taskId;
        if (!isTilingRefocused(i)) {
            return false;
        }
        SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        AppResizingHelper appResizingHelper3 = this.leftTaskResizingHelper;
        if (appResizingHelper3 != null && (taskInfo2 = appResizingHelper3.getTaskInfo()) != null && i == taskInfo2.taskId && (desktopTilingDividerWindowManager2 = this.desktopTilingDividerWindowManager) != null) {
            desktopTilingDividerWindowManager2.onRelativeLeashChanged(appResizingHelper2.getLeash(), transaction);
        }
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (appResizingHelper4 != null && (taskInfo = appResizingHelper4.getTaskInfo()) != null && i == taskInfo.taskId && (desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager) != null) {
            desktopTilingDividerWindowManager.onRelativeLeashChanged(appResizingHelper.getLeash(), transaction);
        }
        this.transitions.startTransition(3, buildTiledTasksMoveToFront(z2), null);
        transaction.apply();
        return true;
    }

    public final boolean onAppTiled(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorationWrapper windowDecorationWrapper, DesktopTasksController.SnapPosition snapPosition, Rect rect, Rect rect2) {
        Rect snapBounds = rect2 == null ? getSnapBounds(snapPosition) : rect2;
        AppResizingHelper appResizingHelper = new AppResizingHelper(runningTaskInfo, windowDecorationWrapper, this.context, snapBounds, this.displayController, this.taskResourceLoader, this.mainDispatcher, this.mainImmediateScope, this.bgScope, this.transactionSupplier);
        boolean z = this.leftTaskResizingHelper == null && this.rightTaskResizingHelper == null;
        boolean zAreEqual = Intrinsics.areEqual(snapBounds, runningTaskInfo.configuration.windowConfiguration.getBounds());
        boolean z2 = !zAreEqual;
        initTilingApps(appResizingHelper, snapPosition, runningTaskInfo);
        Configuration lastConfiguration = this.shellController.getLastConfiguration();
        this.configuration = lastConfiguration;
        if (lastConfiguration == null) {
            lastConfiguration = null;
        }
        this.isDarkMode = isInDarkMode(lastConfiguration.uiMode);
        windowDecorationWrapper.addDragResizeListener(this);
        DesktopTilingWindowDecoration$$ExternalSyntheticLambda2 desktopTilingWindowDecoration$$ExternalSyntheticLambda2 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda2();
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$1 = runningTaskInfo;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda2.f$2 = z;
        VarHandle.storeStoreFence();
        updateDesktopRepository(runningTaskInfo.taskId, snapPosition);
        logD("Snapping taskId=%d on deskId=%d to the %s", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(this.deskId), snapPosition.toString());
        if (!zAreEqual) {
            this.toggleResizeDesktopTaskTransitionHandler.startTransition(new WindowContainerTransaction().setBounds(runningTaskInfo.token, snapBounds), rect, desktopTilingWindowDecoration$$ExternalSyntheticLambda2, true);
            return z2;
        }
        if (Intrinsics.areEqual(snapBounds, rect)) {
            desktopTilingWindowDecoration$$ExternalSyntheticLambda2.invoke();
            return z2;
        }
        this.returnToDragStartAnimator.start(runningTaskInfo.taskId, appResizingHelper.getLeash(), rect, snapBounds, desktopTilingWindowDecoration$$ExternalSyntheticLambda2);
        return z2;
    }

    public final void onDensityChanged(Configuration configuration, Rect rect, double d) throws Resources.NotFoundException {
        updateTiledAppsBounds(rect, d);
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.release();
        }
        this.desktopTilingDividerWindowManager = initTilingManagerForDisplay(this.displayId, configuration);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayConfigurationChanged(int i, Configuration configuration) {
        if (i != this.displayId) {
            return;
        }
        if (configuration == null) {
            Path$$ExternalSyntheticBUOutline0.m((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(this.deskId, "Expected non null tiling config for desk: "));
            return;
        }
        Configuration configuration2 = this.configuration;
        if (configuration2 == null) {
            configuration2 = null;
        }
        int iDiff = configuration.diff(configuration2);
        boolean z = ((Integer.MIN_VALUE & iDiff) == 0 && (iDiff & 512) == 0) ? false : true;
        checkForUiModeChange(configuration);
        if (z) {
            onThemeChanged();
        }
        this.configuration = configuration;
    }

    public final void onDividerHandleDragEnd(Rect rect, SurfaceControl.Transaction transaction, MotionEvent motionEvent) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return;
        }
        DesktopModeEventLogger.Companion.InputMethod inputMethodFromMotionEvent = DesktopModeEventLogger.Companion.getInputMethodFromMotionEvent(motionEvent);
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.TILING_DIVIDER;
        desktopModeEventLogger.logTaskResizingEnded(resizeTrigger, inputMethodFromMotionEvent, appResizingHelper2.getTaskInfo(), Integer.valueOf(appResizingHelper2.getNewBounds().width()), Integer.valueOf(appResizingHelper2.getNewBounds().height()), this.displayController, Integer.valueOf(this.deskId));
        this.desktopModeEventLogger.logTaskResizingEnded(resizeTrigger, inputMethodFromMotionEvent, appResizingHelper.getTaskInfo(), Integer.valueOf(appResizingHelper.getNewBounds().width()), Integer.valueOf(appResizingHelper.getNewBounds().height()), this.displayController, Integer.valueOf(this.deskId));
        if (Intrinsics.areEqual(appResizingHelper2.getNewBounds(), appResizingHelper2.getBounds())) {
            appResizingHelper2.hideVeil();
            appResizingHelper.hideVeil();
            this.isResizing = false;
            return;
        }
        appResizingHelper2.getBounds().set(appResizingHelper2.getNewBounds());
        appResizingHelper.getBounds().set(appResizingHelper.getNewBounds());
        onDividerHandleMoved(rect, transaction);
        this.isResizing = false;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(appResizingHelper2.getTaskInfo().token, appResizingHelper2.getBounds());
        windowContainerTransaction.setBounds(appResizingHelper.getTaskInfo().token, appResizingHelper.getBounds());
        this.transitions.startTransition(6, windowContainerTransaction, this);
    }

    public final void onDividerHandleDragStart(MotionEvent motionEvent) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return;
        }
        DesktopModeEventLogger.Companion.InputMethod inputMethodFromMotionEvent = DesktopModeEventLogger.Companion.getInputMethodFromMotionEvent(motionEvent);
        DesktopModeEventLogger desktopModeEventLogger = this.desktopModeEventLogger;
        DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger = DesktopModeEventLogger.Companion.ResizeTrigger.TILING_DIVIDER;
        desktopModeEventLogger.logTaskResizingStarted(resizeTrigger, inputMethodFromMotionEvent, appResizingHelper2.getTaskInfo(), Integer.valueOf(appResizingHelper2.getBounds().width()), Integer.valueOf(appResizingHelper2.getBounds().height()), this.displayController, Integer.valueOf(this.deskId));
        this.desktopModeEventLogger.logTaskResizingStarted(resizeTrigger, inputMethodFromMotionEvent, appResizingHelper.getTaskInfo(), Integer.valueOf(appResizingHelper.getBounds().width()), Integer.valueOf(appResizingHelper.getBounds().height()), this.displayController, Integer.valueOf(this.deskId));
    }

    public final boolean onDividerHandleMoved(Rect rect, SurfaceControl.Transaction transaction) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return false;
        }
        Rect rect2 = new Rect();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
        if (displayLayout != null) {
            displayLayout.getStableBounds(rect2);
        }
        if (rect2.isEmpty()) {
            return false;
        }
        Rect bounds = appResizingHelper2.getBounds();
        Rect bounds2 = appResizingHelper.getBounds();
        Rect rect3 = new Rect(bounds.left, bounds.top, rect.left, bounds.bottom);
        Rect rect4 = new Rect(rect.right, bounds2.top, bounds2.right, bounds2.bottom);
        if (isResizeWithinSizeConstraints(rect3, rect4, bounds, bounds2, rect2)) {
            return false;
        }
        appResizingHelper2.getNewBounds().set(rect3);
        appResizingHelper.getNewBounds().set(rect4);
        if (this.isResizing) {
            appResizingHelper2.updateVeil(transaction);
            appResizingHelper.updateVeil(transaction);
        } else {
            appResizingHelper2.showVeil(transaction);
            appResizingHelper.showVeil(transaction);
            this.isResizing = true;
        }
        transaction.apply();
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
    public void onDragMove(int i) {
        removeTaskIfTiled$default(this, i, false, false, 6, null);
    }

    public final void onExplodedViewReorder(int i) {
        this.explodedViewTopTaskId = Integer.valueOf(i);
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        if (this.isLaunchInProgress) {
            return;
        }
        moveTiledPairToFront(runningTaskInfo.taskId, z);
    }

    public final void onRecentsAnimationEndedToSameDesk() {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.showDividerBar(this.hiddenByOverviewAnimation);
        }
        this.hiddenByOverviewAnimation = false;
    }

    public final void onTaskLaunchStarted() {
        this.isLaunchInProgress = true;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (runningTaskInfo != null) {
            removeTaskIfTiled(runningTaskInfo.taskId, true, true);
        }
    }

    public final void onThemeChanged() {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.onThemeChange();
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        AppResizingHelper appResizingHelper;
        ActivityManager.RunningTaskInfo taskInfo;
        AppResizingHelper appResizingHelper2;
        ActivityManager.RunningTaskInfo taskInfo2;
        if (transitionInfo.getType() == 1021 && this.isTilingManagerInitialised) {
            this.hiddenByOverviewAnimation = true;
            hideDividerBar();
        }
        boolean z = false;
        boolean z2 = false;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
            if (taskInfo3 != null) {
                if (TaskInfoKt.isFullscreen(taskInfo3) || isMinimized(change.getMode(), transitionInfo.getType())) {
                    removeTaskIfTiled(taskInfo3.taskId, false, TaskInfoKt.isFullscreen(taskInfo3));
                } else if (isEnteringPip(change, transitionInfo.getType())) {
                    removeTaskIfTiled(taskInfo3.taskId, true, TaskInfoKt.isFullscreen(taskInfo3));
                } else if (!taskInfo3.isFreeform()) {
                    removeTaskIfTiled(taskInfo3.taskId, true, true);
                } else if (isTransitionToFront(change.getMode())) {
                    handleTaskBroughtToFront(taskInfo3.taskId);
                    z = z || !((appResizingHelper2 = this.leftTaskResizingHelper) == null || (taskInfo2 = appResizingHelper2.getTaskInfo()) == null || taskInfo3.taskId != taskInfo2.taskId);
                    z2 = z2 || !((appResizingHelper = this.rightTaskResizingHelper) == null || (taskInfo = appResizingHelper.getTaskInfo()) == null || taskInfo3.taskId != taskInfo.taskId);
                } else if (taskInfo3.displayId != this.displayId) {
                    removeTaskIfTiled(taskInfo3.taskId, false, false);
                }
            }
        }
        if (z && z2) {
            logD("Tiled tasks brought to front", new Object[0]);
            DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
            if (desktopTilingDividerWindowManager != null) {
                desktopTilingDividerWindowManager.showDividerBar(this.hiddenByOverviewAnimation);
            }
            this.hiddenByOverviewAnimation = false;
        }
        if (transitionInfo.getType() == 1022) {
            Integer num = this.explodedViewTopTaskId;
            if (num != null) {
                moveTiledPairToFront(num.intValue(), true);
            }
            this.explodedViewTopTaskId = null;
        }
        if (this.isLaunchInProgress) {
            this.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration.onTransitionReady.3
                @Override // java.lang.Runnable
                public final void run() {
                    DesktopTilingWindowDecoration.this.setLaunchInProgress(false);
                }
            });
        }
    }

    public final void removeLeftTiledTaskFromDesk() {
        this.desktopUserRepositories.getCurrent().removeLeftTiledTaskFromDesk(this.displayId, this.deskId);
    }

    public final void removeRightTiledTaskFromDesk() {
        this.desktopUserRepositories.getCurrent().removeRightTiledTaskFromDesk(this.displayId, this.deskId);
    }

    public final void removeTaskIfTiled(int i, boolean z, boolean z2) {
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        ActivityManager.RunningTaskInfo taskInfo3;
        ActivityManager.RunningTaskInfo taskInfo4;
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        AppResizingHelper appResizingHelper = this.leftTaskResizingHelper;
        Integer numValueOf = null;
        if (appResizingHelper != null && (taskInfo3 = appResizingHelper.getTaskInfo()) != null && i == taskInfo3.taskId) {
            logD("Removing left tiled task with id=%d", Integer.valueOf(i));
            logV("Stack: %s", Log.getStackTraceString(new Throwable()));
            removeLeftTiledTaskFromDesk();
            removeTask(this.leftTaskResizingHelper, z, z2);
            this.leftTaskResizingHelper = null;
            AppResizingHelper appResizingHelper2 = this.rightTaskResizingHelper;
            if (appResizingHelper2 != null && (taskInfo4 = appResizingHelper2.getTaskInfo()) != null) {
                numValueOf = Integer.valueOf(taskInfo4.taskId);
            }
            DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 desktopTilingWindowDecoration$$ExternalSyntheticLambda0 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(0);
            desktopTilingWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
            desktopTilingWindowDecoration$$ExternalSyntheticLambda0.f$1 = z2;
            VarHandle.storeStoreFence();
            if (numValueOf == null || !current.isVisibleTask(numValueOf.intValue())) {
                AppResizingHelper appResizingHelper3 = this.rightTaskResizingHelper;
                if (appResizingHelper3 != null && appResizingHelper3 != null) {
                    appResizingHelper3.setVisibilityCallback(desktopTilingWindowDecoration$$ExternalSyntheticLambda0);
                }
            } else {
                desktopTilingWindowDecoration$$ExternalSyntheticLambda0.invoke();
            }
            tearDownTiling();
            return;
        }
        AppResizingHelper appResizingHelper4 = this.rightTaskResizingHelper;
        if (appResizingHelper4 == null || (taskInfo = appResizingHelper4.getTaskInfo()) == null || i != taskInfo.taskId) {
            return;
        }
        logD("Removing right tiled task with id=%d", Integer.valueOf(i));
        removeRightTiledTaskFromDesk();
        removeTask(this.rightTaskResizingHelper, z, z2);
        this.rightTaskResizingHelper = null;
        AppResizingHelper appResizingHelper5 = this.leftTaskResizingHelper;
        if (appResizingHelper5 != null && (taskInfo2 = appResizingHelper5.getTaskInfo()) != null) {
            numValueOf = Integer.valueOf(taskInfo2.taskId);
        }
        DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 desktopTilingWindowDecoration$$ExternalSyntheticLambda02 = new DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(1);
        desktopTilingWindowDecoration$$ExternalSyntheticLambda02.f$0 = this;
        desktopTilingWindowDecoration$$ExternalSyntheticLambda02.f$1 = z2;
        VarHandle.storeStoreFence();
        if (numValueOf == null || !current.isVisibleTask(numValueOf.intValue())) {
            AppResizingHelper appResizingHelper6 = this.leftTaskResizingHelper;
            if (appResizingHelper6 != null && appResizingHelper6 != null) {
                appResizingHelper6.setVisibilityCallback(desktopTilingWindowDecoration$$ExternalSyntheticLambda02);
            }
        } else {
            desktopTilingWindowDecoration$$ExternalSyntheticLambda02.invoke();
        }
        tearDownTiling();
    }

    public final void resetTilingSession(boolean z) {
        logD("Resetting tiling session.", new Object[0]);
        if (this.leftTaskResizingHelper != null) {
            if (!z) {
                removeLeftTiledTaskFromDesk();
            }
            removeTask(this.leftTaskResizingHelper, false, true);
            this.leftTaskResizingHelper = null;
        }
        if (this.rightTaskResizingHelper != null) {
            if (!z) {
                removeRightTiledTaskFromDesk();
            }
            removeTask(this.rightTaskResizingHelper, false, true);
            this.rightTaskResizingHelper = null;
        }
        tearDownTiling();
    }

    public final void setDesktopTilingDividerWindowManager(DesktopTilingDividerWindowManager desktopTilingDividerWindowManager) {
        this.desktopTilingDividerWindowManager = desktopTilingDividerWindowManager;
    }

    public final void setExplodedViewTopTaskId(Integer num) {
        this.explodedViewTopTaskId = num;
    }

    public final void setLaunchInProgress(boolean z) {
        this.isLaunchInProgress = z;
    }

    public final void setLeftTaskResizingHelper(AppResizingHelper appResizingHelper) {
        this.leftTaskResizingHelper = appResizingHelper;
    }

    public final void setRightTaskResizingHelper(AppResizingHelper appResizingHelper) {
        this.rightTaskResizingHelper = appResizingHelper;
    }

    public final void setTilingManagerInitialised(boolean z) {
        this.isTilingManagerInitialised = z;
    }

    public final void showDividerBar(boolean z) {
        DesktopTilingDividerWindowManager desktopTilingDividerWindowManager = this.desktopTilingDividerWindowManager;
        if (desktopTilingDividerWindowManager != null) {
            desktopTilingDividerWindowManager.showDividerBar(z);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        AppResizingHelper appResizingHelper;
        AppResizingHelper appResizingHelper2 = this.leftTaskResizingHelper;
        if (appResizingHelper2 == null || (appResizingHelper = this.rightTaskResizingHelper) == null) {
            return false;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height());
        }
        transaction.apply();
        appResizingHelper2.hideVeil();
        appResizingHelper.hideVeil();
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Rect getDividerBoundsForZombieSession(Rect rect, Rect rect2, Rect rect3, Rect rect4, double d, Context context) throws Resources.NotFoundException {
            int iIntValue;
            Resources resources = context.getResources();
            if (resources != null) {
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.split_divider_bar_width);
                int iRoundToInt = MathKt.roundToInt(dimensionPixelSize / d);
                Integer numValueOf = rect2 != null ? Integer.valueOf(rect2.left) : null;
                Integer numValueOf2 = rect != null ? Integer.valueOf(rect.right) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue() - (iRoundToInt / 2);
                } else if (numValueOf2 != null) {
                    iIntValue = numValueOf2.intValue() + (iRoundToInt / 2);
                }
                int iWidth = (rect3.width() * iIntValue) / rect4.width();
                Rect rect5 = new Rect(rect3);
                int i = iWidth - (dimensionPixelSize / 2);
                rect5.left = i;
                rect5.right = i + dimensionPixelSize;
                return rect5;
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DesktopTilingWindowDecoration(Context context, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, int i2, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, ShellController shellController, InteractionJankMonitor interactionJankMonitor, Supplier supplier, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mainCoroutineDispatcher, coroutineScope, coroutineScope2, syncTransactionQueue, displayController, windowDecorTaskResourceLoader, i, i2, rootTaskDisplayAreaOrganizer, transitions, shellTaskOrganizer, toggleResizeDesktopTaskTransitionHandler, returnToDragStartAnimator, desktopUserRepositories, desktopModeEventLogger, focusTransitionObserver, shellExecutor, desktopState, shellController, interactionJankMonitor, (i3 & 2097152) != 0 ? new Supplier() { // from class: com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        } : supplier);
    }
}
