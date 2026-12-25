package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.window.TaskSnapshot;
import android.window.WindowContainerTransaction;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.DialogLifecycleListener;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopHandleManageWindowsMenu;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.ManageWindowsMenuController;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleIdentifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppHandleController extends CaptionController<WindowDecorLinearLayout> implements HandleMenuController, ManageWindowsMenuController {
    private final AppHandleViewHolder.Factory appHandleViewHolderFactory;
    private final AppToWebRepository appToWebRepository;
    private final CaptionController.CaptionType captionType;
    private final DecorThemeUtil.Factory decorThemeUtilFactory;
    private final Context decorWindowContext;
    private final SurfaceControl decorationSurface;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopState desktopState;
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private final FocusTransitionObserver focusTransitionObserver;
    private HandleMenu handleMenu;
    private final AppHandleController handleMenuController;
    private Job handleMenuCreationJob;
    private final HandleMenu.HandleMenuFactory handleMenuFactory;
    private final MainCoroutineDispatcher mainDispatcher;
    private final Handler mainHandler;
    private final CoroutineScope mainScope;
    private DesktopHandleManageWindowsMenu manageWindowsMenu;
    private final AppHandleController manageWindowsMenuController;
    private final MultiInstanceHelper multiInstanceHelper;
    private final List<OccludingElement> occludingElements;
    private final View.OnTouchListener onCaptionTouchListener;
    private OpenByDefaultDialog openByDefaultDialog;
    private final PinnedLayerController pinnedLayerController;
    private final PerDisplayRecentsTransitionStateListener recentsTransitionStateListener;
    private final SplitScreenController splitScreenController;
    private final Function0 surfaceControlTransactionSupplier;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final SurfaceControl taskSurface;
    private final Transitions transitions;
    private final Context userContext;
    private AppHandleViewHolder viewHolder;
    private final WindowDecorCaptionRepository windowDecorHandleRepository;
    private final WindowDecorationActions windowDecorationActions;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.AppHandleController$createHandleMenu$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isAppToWebEnabled;
        final /* synthetic */ boolean $minimumInstancesFound;
        boolean Z$0;
        boolean Z$1;
        int label;
        final /* synthetic */ AppHandleController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, AppHandleController appHandleController, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$isAppToWebEnabled = z;
            this.this$0 = appHandleController;
            this.$minimumInstancesFound = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$isAppToWebEnabled, this.this$0, this.$minimumInstancesFound, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HandleMenu.AppToWebData appToWebData;
            boolean zIsBrowserApp;
            boolean z;
            Intent intent;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                appToWebData = null;
                intent = null;
                if (this.$isAppToWebEnabled) {
                    zIsBrowserApp = this.this$0.isBrowserApp();
                    if (AppToWebUtils.canShowAppLinks(this.this$0.getDisplay(), this.this$0.desktopState)) {
                        AppToWebRepository appToWebRepository = this.this$0.appToWebRepository;
                        ActivityManager.RunningTaskInfo taskInfo = this.this$0.getTaskInfo();
                        this.Z$0 = zIsBrowserApp;
                        this.Z$1 = zIsBrowserApp;
                        this.label = 1;
                        Object appToWebIntent = appToWebRepository.getAppToWebIntent(taskInfo, zIsBrowserApp, this);
                        if (appToWebIntent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = zIsBrowserApp;
                        obj = appToWebIntent;
                    }
                    appToWebData = new HandleMenu.AppToWebData(zIsBrowserApp, intent);
                }
                this.this$0.createHandleMenu(appToWebData, this.$minimumInstancesFound);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.Z$1;
            ResultKt.throwOnFailure(obj);
            intent = (Intent) obj;
            zIsBrowserApp = z;
            appToWebData = new HandleMenu.AppToWebData(zIsBrowserApp, intent);
            this.this$0.createHandleMenu(appToWebData, this.$minimumInstancesFound);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ AppHandleController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier windowDecorViewHostSupplier, Context context, Transitions transitions, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Handler handler, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, View.OnTouchListener onTouchListener, AppToWebRepository appToWebRepository, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory, HandleMenu.HandleMenuFactory handleMenuFactory, AppHandleViewHolder.Factory factory2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runningTaskInfo, windowDecorViewHostSupplier, context, transitions, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, surfaceControl, surfaceControl2, handler, mainCoroutineDispatcher, coroutineScope, coroutineScope2, windowManagerWrapper, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopState, windowDecorationActions, context2, onTouchListener, appToWebRepository, perDisplayRecentsTransitionStateListener, focusTransitionObserver, pinnedLayerController, desktopTasksController, factory, (i & 536870912) != 0 ? HandleMenu.HandleMenuFactory.INSTANCE : handleMenuFactory, (i & 1073741824) != 0 ? new AppHandleViewHolder.Factory() : factory2, (i & Integer.MIN_VALUE) != 0 ? new AppHandleController$$ExternalSyntheticLambda7() : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    private final void closeHandleMenu() {
        if (isHandleMenuActive()) {
            AppHandleViewHolder appHandleViewHolder = this.viewHolder;
            if (appHandleViewHolder == null) {
                appHandleViewHolder = null;
            }
            appHandleViewHolder.onHandleMenuClosed();
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.close();
            }
            this.handleMenu = null;
            notifyCaptionStateChanged(getCaptionLayoutResult());
        }
    }

    private final void closeManageWindowsMenu() {
        DesktopHandleManageWindowsMenu desktopHandleManageWindowsMenu = this.manageWindowsMenu;
        if (desktopHandleManageWindowsMenu != null) {
            desktopHandleManageWindowsMenu.animateClose();
        }
        this.manageWindowsMenu = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createHandleMenu(HandleMenu.AppToWebData appToWebData, boolean z) {
        boolean zSupportsMultiInstanceSplit = this.multiInstanceHelper.supportsMultiInstanceSplit(getTaskInfo().baseActivity, getTaskInfo().userId);
        int i = 0;
        boolean z2 = zSupportsMultiInstanceSplit && z;
        HandleMenu.Companion companion = HandleMenu.Companion;
        boolean zShouldShowChangeAspectRatioButton = companion.shouldShowChangeAspectRatioButton(getTaskInfo());
        boolean zShouldShowGameControlsButton = companion.shouldShowGameControlsButton(this.userContext, getTaskInfo());
        boolean zShouldShowRestartButton = companion.shouldShowRestartButton(getTaskInfo());
        AppHandleViewHolder appHandleViewHolder = this.viewHolder;
        if (appHandleViewHolder == null) {
            appHandleViewHolder = null;
        }
        appHandleViewHolder.onHandleMenuOpened();
        HandleMenu.HandleMenuFactory handleMenuFactory = this.handleMenuFactory;
        MainCoroutineDispatcher mainCoroutineDispatcher = this.mainDispatcher;
        CoroutineScope coroutineScope = this.mainScope;
        Context context = this.decorWindowContext;
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        SurfaceControl surfaceControl = this.decorationSurface;
        Display display = getDisplay();
        WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
        int i2 = R.layout.desktop_mode_app_handle;
        SplitScreenController splitScreenController = this.splitScreenController;
        boolean zCanEnterDesktopModeOrShowAppHandle = this.desktopState.canEnterDesktopModeOrShowAppHandle();
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(getDisplay());
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        AppHandleViewHolder appHandleViewHolder2 = this.viewHolder;
        if (appHandleViewHolder2 == null) {
            appHandleViewHolder2 = null;
        }
        HandleMenu handleMenuCreate$default = HandleMenu.HandleMenuFactory.create$default(handleMenuFactory, mainCoroutineDispatcher, coroutineScope, context, taskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i2, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, zSupportsMultiInstanceSplit, z2, zShouldShowChangeAspectRatioButton, zShouldShowGameControlsButton, zIsDesktopModeSupportedOnDisplay, zShouldShowRestartButton, appToWebData, desktopModeUiEventLogger, appHandleViewHolder2.getCaptionHandle(), getCaptionLayoutResult().getCaptionWidth(), getCaptionLayoutResult().getCaptionHeight(), getCaptionLayoutResult().getCaptionX(), getCaptionLayoutResult().getCaptionY(), this.decorThemeUtilFactory, null, null, null, 469762048, null);
        AppHandleController$$ExternalSyntheticLambda0 appHandleController$$ExternalSyntheticLambda0 = new AppHandleController$$ExternalSyntheticLambda0(i);
        appHandleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda1 = new AppHandleController$$ExternalSyntheticLambda1(i);
        appHandleController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda12 = new AppHandleController$$ExternalSyntheticLambda1(1);
        appHandleController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda13 = new AppHandleController$$ExternalSyntheticLambda1(2);
        appHandleController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda14 = new AppHandleController$$ExternalSyntheticLambda1(3);
        appHandleController$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        handleMenuCreate$default.show(appHandleController$$ExternalSyntheticLambda0, appHandleController$$ExternalSyntheticLambda1, appHandleController$$ExternalSyntheticLambda12, appHandleController$$ExternalSyntheticLambda13, appHandleController$$ExternalSyntheticLambda14, true);
        this.handleMenu = handleMenuCreate$default;
        notifyCaptionStateChanged(getCaptionLayoutResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$11$lambda$10(AppHandleController appHandleController) {
        appHandleController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$11$lambda$6(AppHandleController appHandleController, Intent intent) {
        appHandleController.windowDecorationActions.onOpenInBrowser(appHandleController.getTaskInfo().taskId, intent);
        appHandleController.appToWebRepository.onCapturedLinkUsed(appHandleController.getTaskInfo().taskId);
        appHandleController.windowDecorHandleRepository.onAppToWebUsage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$11$lambda$7(AppHandleController appHandleController) {
        appHandleController.createOpenByDefaultDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$11$lambda$8(AppHandleController appHandleController) {
        appHandleController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$11$lambda$9(AppHandleController appHandleController) {
        appHandleController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$13(AppHandleController appHandleController, int i) {
        appHandleController.closeManageWindowsMenu();
        appHandleController.windowDecorationActions.onOpenInstance(appHandleController.getTaskInfo(), i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$14(AppHandleController appHandleController) {
        appHandleController.closeManageWindowsMenu();
        return Unit.INSTANCE;
    }

    private final void createOpenByDefaultDialog() {
        if (isOpenByDefaultDialogActive()) {
            return;
        }
        Context context = this.decorWindowContext;
        Context context2 = this.userContext;
        Transitions transitions = this.transitions;
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        SurfaceControl surfaceControl = this.taskSurface;
        DisplayController displayController = this.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
        final Function0 function0 = this.surfaceControlTransactionSupplier;
        this.openByDefaultDialog = new OpenByDefaultDialog(context, context2, transitions, taskInfo, surfaceControl, displayController, windowDecorTaskResourceLoader, new Supplier() { // from class: com.android.wm.shell.windowdecor.caption.AppHandleController$sam$java_util_function_Supplier$0
            @Override // java.util.function.Supplier
            public final /* synthetic */ Object get() {
                return function0.invoke();
            }
        }, this.mainScope, new DialogLifecycleListener() { // from class: com.android.wm.shell.windowdecor.caption.AppHandleController.createOpenByDefaultDialog.1
            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogDismissed() {
                AppHandleController.this.openByDefaultDialog = null;
            }
        }, this.desktopModeUiEventLogger);
    }

    private final void disposeStatusBarInputLayer() {
        AppHandleViewHolder appHandleViewHolder = this.viewHolder;
        if (appHandleViewHolder == null) {
            appHandleViewHolder = null;
        }
        appHandleViewHolder.disposeStatusBarInputLayer();
    }

    private final AppHandleIdentifier getAppHandleIdentifier(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        return new AppHandleIdentifier(getCurrentAppHandleBounds(captionRelayoutResult), getTaskInfo().displayId, getTaskInfo().taskId, getAppHandleIdentifierWindowingMode());
    }

    private final AppHandleIdentifier.AppHandleWindowingMode getAppHandleIdentifierWindowingMode() {
        return (!BubbleFlagHelper.enableBubbleToFullscreen() || this.desktopState.isDesktopModeSupportedOnDisplay(getDisplay())) ? this.splitScreenController.isTaskInSplitScreen(getTaskInfo().taskId) ? AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_SPLIT_SCREEN : AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_FULLSCREEN : AppHandleIdentifier.AppHandleWindowingMode.APP_HANDLE_WINDOWING_MODE_BUBBLE;
    }

    private final Rect getCurrentAppHandleBounds(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        Rect rect = new Rect(captionRelayoutResult.getCaptionX(), captionRelayoutResult.getCaptionY(), captionRelayoutResult.getCaptionWidth() + captionRelayoutResult.getCaptionX(), captionRelayoutResult.getCaptionHeight() + captionRelayoutResult.getCaptionY());
        if (this.splitScreenController.getSplitPosition(getTaskInfo().taskId) == 1) {
            if (this.splitScreenController.isLeftRightSplit()) {
                Rect rect2 = new Rect();
                this.splitScreenController.getStageBounds(new Rect(), rect2);
                rect.offset(rect2.left, 0);
                return rect;
            }
            Rect rect3 = new Rect();
            this.splitScreenController.getRefStageBounds(new Rect(), rect3);
            rect.offset(0, rect3.top);
        }
        return rect;
    }

    private final Point getHandlePosition(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        Point point = new Point(captionRelayoutResult.getCaptionX(), captionRelayoutResult.getCaptionY());
        if (this.splitScreenController.getSplitPosition(getTaskInfo().taskId) == 1) {
            if (this.splitScreenController.isLeftRightSplit()) {
                Rect rect = new Rect();
                this.splitScreenController.getStageBounds(rect, new Rect());
                point.x = rect.width() + point.x;
                return point;
            }
            Rect rect2 = new Rect();
            this.splitScreenController.getRefStageBounds(new Rect(), rect2);
            point.y += rect2.top;
        }
        return point;
    }

    private final boolean getShowInputLayer() {
        return isCaptionVisible() && !isRecentsTransitionRunning();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBrowserApp() {
        ComponentName componentName = getTaskInfo().baseActivity;
        if (componentName != null) {
            return AppToWebUtils.isBrowserApp(this.userContext, componentName.getPackageName(), this.userContext.getUserId());
        }
        return false;
    }

    private final boolean isOpenByDefaultDialogActive() {
        return this.openByDefaultDialog != null;
    }

    private final boolean isRecentsTransitionRunning() {
        return this.recentsTransitionStateListener.isRecentsAnimationActive(getDisplay().getDisplayId());
    }

    private final void notifyCaptionStateChanged(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        if (!isCaptionVisible()) {
            notifyNoCaption();
        } else {
            this.windowDecorHandleRepository.notifyCaptionChanged(new CaptionState.AppHandle(getTaskInfo(), isHandleMenuActive(), getCurrentAppHandleBounds(captionRelayoutResult), getAppHandleIdentifier(captionRelayoutResult), getHasGlobalFocus()));
        }
    }

    private final void notifyNoCaption() {
        this.windowDecorHandleRepository.notifyCaptionChanged(new CaptionState.NoCaption(getTaskInfo().taskId));
    }

    private final PointF offsetCaptionLocation(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        ActivityManager.RunningTaskInfo runningTaskInfo = getTaskOrganizer().getRunningTaskInfo(getTaskInfo().taskId);
        if (runningTaskInfo == null) {
            return pointF;
        }
        Point point = runningTaskInfo.positionInParent;
        pointF.offset(-point.x, -point.y);
        return pointF;
    }

    private final void updateViewHolder(CaptionController.CaptionRelayoutResult captionRelayoutResult) {
        AppHandleViewHolder appHandleViewHolder = null;
        String str = Trace.isTagEnabled(4096L) ? "AppHandleController#updateViewHolder" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            AppHandleViewHolder appHandleViewHolder2 = this.viewHolder;
            if (appHandleViewHolder2 != null) {
                appHandleViewHolder = appHandleViewHolder2;
            }
            appHandleViewHolder.bindData(new AppHandleViewHolder.HandleData(getTaskInfo(), getHandlePosition(captionRelayoutResult), captionRelayoutResult.getCaptionWidth(), captionRelayoutResult.getCaptionHeight(), getShowInputLayer(), isCaptionVisible()));
            if (z) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public final boolean checkTouchEventInCaption(MotionEvent motionEvent) {
        PointF pointFOffsetCaptionLocation = offsetCaptionLocation(motionEvent);
        if (pointFOffsetCaptionLocation.x < getCaptionLayoutResult().getCaptionX()) {
            return false;
        }
        if (pointFOffsetCaptionLocation.x > getCaptionLayoutResult().getCaptionWidth() + getCaptionLayoutResult().getCaptionX()) {
            return false;
        }
        float f = pointFOffsetCaptionLocation.y;
        return f >= 0.0f && f <= ((float) getCaptionLayoutResult().getCaptionHeight());
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        closeHandleMenu();
        closeManageWindowsMenu();
        disposeStatusBarInputLayer();
        AppHandleViewHolder appHandleViewHolder = this.viewHolder;
        if (appHandleViewHolder == null) {
            appHandleViewHolder = null;
        }
        appHandleViewHolder.close();
        notifyNoCaption();
        return super.close(windowContainerTransaction, transaction);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public WindowDecorationViewHolder<AppHandleViewHolder.HandleData> createCaptionView() {
        AppHandleViewHolder appHandleViewHolderCreate = this.appHandleViewHolderFactory.create(null, this.decorWindowContext, this.windowDecorationActions, this.onCaptionTouchListener, this.windowManagerWrapper, this.mainHandler, this.desktopModeUiEventLogger, getHandleMenuController(), this.focusTransitionObserver, this.pinnedLayerController, this.desktopTasksController);
        this.viewHolder = appHandleViewHolderCreate;
        return appHandleViewHolderCreate;
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public void createManageWindowsMenu(ArrayList<Pair<Integer, TaskSnapshot>> arrayList) {
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        SplitScreenController splitScreenController = this.splitScreenController;
        int captionX = getCaptionLayoutResult().getCaptionX();
        int captionWidth = getCaptionLayoutResult().getCaptionWidth();
        WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
        DesktopState desktopState = this.desktopState;
        Context context = this.decorWindowContext;
        AppHandleController$$ExternalSyntheticLambda0 appHandleController$$ExternalSyntheticLambda0 = new AppHandleController$$ExternalSyntheticLambda0(1);
        appHandleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppHandleController$$ExternalSyntheticLambda1 appHandleController$$ExternalSyntheticLambda1 = new AppHandleController$$ExternalSyntheticLambda1(4);
        appHandleController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageWindowsMenu = new DesktopHandleManageWindowsMenu(taskInfo, splitScreenController, captionX, captionWidth, windowManagerWrapper, desktopState, context, arrayList, appHandleController$$ExternalSyntheticLambda0, appHandleController$$ExternalSyntheticLambda1);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionHeight() {
        return SystemBarUtils.getStatusBarHeight(this.decorWindowContext.getResources(), getDisplay().getCutout());
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionType getCaptionType() {
        return this.captionType;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionWidth() {
        return this.decorWindowContext.getResources().getDimensionPixelSize(R.dimen.desktop_mode_fullscreen_decor_caption_width);
    }

    public final HandleMenu getHandleMenu() {
        return this.handleMenu;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public List<OccludingElement> getOccludingElements() {
        return this.occludingElements;
    }

    public final void handleDragInterrupted() {
        AppHandleViewHolder appHandleViewHolder = this.viewHolder;
        if (appHandleViewHolder == null) {
            appHandleViewHolder = null;
        }
        appHandleViewHolder.setHandleHovered(false);
        AppHandleViewHolder appHandleViewHolder2 = this.viewHolder;
        (appHandleViewHolder2 != null ? appHandleViewHolder2 : null).setHandlePressed(false);
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public boolean isHandleMenuActive() {
        return this.handleMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionRelayoutResult relayout(WindowDecoration2.RelayoutParams relayoutParams, SurfaceControl surfaceControl, Display display, Context context, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        String str = Trace.isTagEnabled(32L) ? "AppHandleController#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            boolean z2 = (relayoutParams.getRunningTaskInfo().configuration.diff(getTaskInfo().configuration) & 1073742340) != 0;
            CaptionController.CaptionRelayoutResult captionRelayoutResultRelayout = super.relayout(relayoutParams, surfaceControl, display, context, transaction, transaction2, windowContainerTransaction);
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.relayout(transaction, getTaskInfo().configuration, captionRelayoutResultRelayout.getCaptionX(), captionRelayoutResultRelayout.getCaptionY());
            }
            if (z2 && isOpenByDefaultDialogActive()) {
                OpenByDefaultDialog openByDefaultDialog = this.openByDefaultDialog;
                if (openByDefaultDialog != null) {
                    openByDefaultDialog.dismiss();
                }
                createOpenByDefaultDialog();
            } else {
                OpenByDefaultDialog openByDefaultDialog2 = this.openByDefaultDialog;
                if (openByDefaultDialog2 != null) {
                    openByDefaultDialog2.relayout(getTaskInfo());
                }
            }
            updateViewHolder(captionRelayoutResultRelayout);
            if (!relayoutParams.getHasGlobalFocus()) {
                closeHandleMenu();
                closeManageWindowsMenu();
            }
            notifyCaptionStateChanged(captionRelayoutResultRelayout);
            if (z) {
                Trace.traceEnd(32L);
            }
            return captionRelayoutResultRelayout;
        } finally {
        }
    }

    public final void setHandleMenu(HandleMenu handleMenu) {
        this.handleMenu = handleMenu;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public AppHandleController getHandleMenuController() {
        return this.handleMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public AppHandleController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    public AppHandleController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Context context, Transitions transitions, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, @ShellMainThread Handler handler, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, View.OnTouchListener onTouchListener, AppToWebRepository appToWebRepository, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory, HandleMenu.HandleMenuFactory handleMenuFactory, AppHandleViewHolder.Factory factory2, Function0 function0) {
        super(runningTaskInfo, windowDecorViewHostSupplier, shellTaskOrganizer, coroutineScope2);
        this.userContext = context;
        this.transitions = transitions;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.splitScreenController = splitScreenController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.taskSurface = surfaceControl;
        this.decorationSurface = surfaceControl2;
        this.mainHandler = handler;
        this.mainDispatcher = mainCoroutineDispatcher;
        this.mainScope = coroutineScope;
        this.windowManagerWrapper = windowManagerWrapper;
        this.multiInstanceHelper = multiInstanceHelper;
        this.windowDecorHandleRepository = windowDecorCaptionRepository;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.desktopState = desktopState;
        this.windowDecorationActions = windowDecorationActions;
        this.decorWindowContext = context2;
        this.onCaptionTouchListener = onTouchListener;
        this.appToWebRepository = appToWebRepository;
        this.recentsTransitionStateListener = perDisplayRecentsTransitionStateListener;
        this.focusTransitionObserver = focusTransitionObserver;
        this.pinnedLayerController = pinnedLayerController;
        this.desktopTasksController = desktopTasksController;
        this.decorThemeUtilFactory = factory;
        this.handleMenuFactory = handleMenuFactory;
        this.appHandleViewHolderFactory = factory2;
        this.surfaceControlTransactionSupplier = function0;
        this.captionType = CaptionController.CaptionType.APP_HANDLE;
        this.handleMenuController = this;
        this.manageWindowsMenuController = this;
        this.occludingElements = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        Job job = this.handleMenuCreationJob;
        if (job == null || !job.isActive()) {
            this.handleMenuCreationJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(this.desktopState.isDesktopModeSupportedOnDisplay(getTaskInfo().displayId), this, z, null), 3);
        }
    }
}
