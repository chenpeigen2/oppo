package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowInsets;
import android.window.TaskSnapshot;
import android.window.WindowContainerTransaction;
import com.android.app.tracing.TraceUtilsKt;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebUtils;
import com.android.wm.shell.apptoweb.DialogLifecycleListener;
import com.android.wm.shell.apptoweb.OpenByDefaultDialog;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.CaptionState;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DefaultLayoutMenuFactory;
import com.android.wm.shell.windowdecor.DesktopHeaderManageWindowsMenu;
import com.android.wm.shell.windowdecor.HandleMenu;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.LayoutMenu;
import com.android.wm.shell.windowdecor.LayoutMenuController;
import com.android.wm.shell.windowdecor.LayoutMenuFactory;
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
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.LargeHeaderDimensions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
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
public final class FullscreenHeaderController extends CaptionController<WindowDecorLinearLayout> implements LayoutMenuController, HandleMenuController, ManageWindowsMenuController {
    private static final long CLOSE_LAYOUT_MENU_DELAY_MS = 150;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "FullscreenHeaderController";
    private final AppToWebRepository appToWebRepository;
    private final CaptionController.CaptionType captionType;
    private final Runnable closeLayoutMenuRunnable;
    private final DecorThemeUtil.Factory decorThemeUtilFactory;
    private final Context decorWindowContext;
    private final SurfaceControl decorationSurface;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final LargeHeaderDimensions dimensions;
    private final DisplayController displayController;
    private final FocusTransitionObserver focusTransitionObserver;
    private final FullscreenHeaderViewHolder.Factory fullscreenHeaderViewHolderFactory;
    private final WindowDecorLinearLayout.GestureInterceptor gestureInterceptor;
    private HandleMenu handleMenu;
    private final FullscreenHeaderController handleMenuController;
    private Job handleMenuCreationJob;
    private final HandleMenu.HandleMenuFactory handleMenuFactory;
    private boolean isFullscreenHeaderExitFullscreenButtonHovered;
    private boolean isLayoutMenuHovered;
    private LayoutMenu layoutMenu;
    private final FullscreenHeaderController layoutMenuController;
    private final LayoutMenuFactory layoutMenuFactory;
    private Job loadAppInfoJob;
    private final MainCoroutineDispatcher mainDispatcher;
    private final Handler mainHandler;
    private final CoroutineScope mainScope;
    private DesktopHeaderManageWindowsMenu manageWindowsMenu;
    private final FullscreenHeaderController manageWindowsMenuController;
    private final MultiInstanceHelper multiInstanceHelper;
    private final List<OccludingElement> occludingElements;
    private final View.OnGenericMotionListener onCaptionGenericMotionListener;
    private final View.OnLongClickListener onLongClickListener;
    private OpenByDefaultDialog openByDefaultDialog;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final SplitScreenController splitScreenController;
    private final Function0 surfaceControlBuilderSupplier;
    private final Function0 surfaceControlTransactionSupplier;
    private final SyncTransactionQueue syncQueue;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final SurfaceControl taskSurface;
    private final Transitions transitions;
    private final Context userContext;
    private FullscreenHeaderViewHolder viewHolder;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final WindowDecorationActions windowDecorationActions;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController$createCaptionView$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FullscreenHeaderController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = FullscreenHeaderController.this.taskResourceLoader;
                ActivityManager.RunningTaskInfo taskInfo = FullscreenHeaderController.this.getTaskInfo();
                this.label = 1;
                obj = windowDecorTaskResourceLoader.getNameAndHeaderIcon(taskInfo, (Continuation) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            CharSequence charSequence = (CharSequence) pair.component1();
            Bitmap bitmap = (Bitmap) pair.component2();
            FullscreenHeaderViewHolder fullscreenHeaderViewHolder = FullscreenHeaderController.this.viewHolder;
            if (fullscreenHeaderViewHolder == null) {
                fullscreenHeaderViewHolder = null;
            }
            fullscreenHeaderViewHolder.setAppName(charSequence);
            FullscreenHeaderViewHolder fullscreenHeaderViewHolder2 = FullscreenHeaderController.this.viewHolder;
            (fullscreenHeaderViewHolder2 != null ? fullscreenHeaderViewHolder2 : null).setAppIcon(bitmap);
            FullscreenHeaderController.this.notifyCaptionStateChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController$createHandleMenu$1, reason: invalid class name and case insensitive filesystem */
    final class C19111 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $minimumInstancesFound;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19111(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$minimumInstancesFound = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FullscreenHeaderController.this.new C19111(this.$minimumInstancesFound, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Intent intent;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsBrowserApp = FullscreenHeaderController.this.isBrowserApp();
                if (!AppToWebUtils.canShowAppLinks(FullscreenHeaderController.this.getDisplay(), FullscreenHeaderController.this.desktopState)) {
                    z = zIsBrowserApp;
                    intent = null;
                    FullscreenHeaderController.this.createHandleMenu(new HandleMenu.AppToWebData(z, intent), this.$minimumInstancesFound);
                    return Unit.INSTANCE;
                }
                AppToWebRepository appToWebRepository = FullscreenHeaderController.this.appToWebRepository;
                ActivityManager.RunningTaskInfo taskInfo = FullscreenHeaderController.this.getTaskInfo();
                this.Z$0 = zIsBrowserApp;
                this.label = 1;
                Object appToWebIntent = appToWebRepository.getAppToWebIntent(taskInfo, zIsBrowserApp, this);
                if (appToWebIntent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zIsBrowserApp;
                obj = appToWebIntent;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            intent = (Intent) obj;
            FullscreenHeaderController.this.createHandleMenu(new HandleMenu.AppToWebData(z, intent), this.$minimumInstancesFound);
            return Unit.INSTANCE;
        }
    }

    public FullscreenHeaderController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, Transitions transitions, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver, LayoutMenuFactory layoutMenuFactory, HandleMenu.HandleMenuFactory handleMenuFactory, DecorThemeUtil.Factory factory, FullscreenHeaderViewHolder.Factory factory2, Function0 function0, Function0 function02) {
        super(runningTaskInfo, windowDecorViewHostSupplier, shellTaskOrganizer, coroutineScope2);
        this.userContext = context;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.splitScreenController = splitScreenController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.transitions = transitions;
        this.taskSurface = surfaceControl;
        this.decorationSurface = surfaceControl2;
        this.mainHandler = handler;
        this.mainDispatcher = mainCoroutineDispatcher;
        this.mainScope = coroutineScope;
        this.syncQueue = syncTransactionQueue;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.windowManagerWrapper = windowManagerWrapper;
        this.multiInstanceHelper = multiInstanceHelper;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.desktopState = desktopState;
        this.windowDecorationActions = windowDecorationActions;
        this.decorWindowContext = context2;
        this.gestureInterceptor = gestureInterceptor;
        this.onLongClickListener = onLongClickListener;
        this.onCaptionGenericMotionListener = onGenericMotionListener;
        this.appToWebRepository = appToWebRepository;
        this.focusTransitionObserver = focusTransitionObserver;
        this.layoutMenuFactory = layoutMenuFactory;
        this.handleMenuFactory = handleMenuFactory;
        this.decorThemeUtilFactory = factory;
        this.fullscreenHeaderViewHolderFactory = factory2;
        this.surfaceControlBuilderSupplier = function0;
        this.surfaceControlTransactionSupplier = function02;
        this.captionType = CaptionController.CaptionType.FULLSCREEN_HEADER;
        this.layoutMenuController = this;
        this.handleMenuController = this;
        this.manageWindowsMenuController = this;
        this.closeLayoutMenuRunnable = new Runnable() { // from class: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController$closeLayoutMenuRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.closeLayoutMenu();
            }
        };
        this.dimensions = new LargeHeaderDimensions(context2.getResources());
        this.occludingElements = CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Builder _init_$lambda$0() {
        return new SurfaceControl.Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$1() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Point calculateLayoutMenuPosition(int i, int i2) {
        Point point = new Point();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(getTaskInfo().displayId);
        if (displayLayout == null) {
            return point;
        }
        int iWidth = displayLayout.width();
        int iHeight = displayLayout.height();
        int captionHeight = getCaptionHeight();
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        int i3 = fullscreenHeaderViewHolder.getExitFullscreenButtonPosition()[0];
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder2 = this.viewHolder;
        int exitFullscreenButtonWidth = i3 - ((i - (fullscreenHeaderViewHolder2 != null ? fullscreenHeaderViewHolder2 : null).getExitFullscreenButtonWidth()) / 2);
        int i4 = captionHeight + i2;
        int i5 = exitFullscreenButtonWidth >= 0 ? exitFullscreenButtonWidth + i > iWidth ? iWidth - i : exitFullscreenButtonWidth : 0;
        if (i4 > iHeight) {
            captionHeight = iHeight - i2;
        }
        return new Point(i5, captionHeight);
    }

    private final void closeHandleMenu() {
        if (isHandleMenuActive()) {
            FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
            if (fullscreenHeaderViewHolder == null) {
                fullscreenHeaderViewHolder = null;
            }
            fullscreenHeaderViewHolder.onHandleMenuClosed();
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.close();
            }
            this.handleMenu = null;
            notifyCaptionStateChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeLayoutMenu$lambda$10(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.a11yFocusExitFullscreenButton();
        return Unit.INSTANCE;
    }

    private final void closeManageWindowsMenu() {
        DesktopHeaderManageWindowsMenu desktopHeaderManageWindowsMenu = this.manageWindowsMenu;
        if (desktopHeaderManageWindowsMenu != null) {
            desktopHeaderManageWindowsMenu.animateClose();
        }
        this.manageWindowsMenu = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createCaptionView$lambda$21(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.createLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createHandleMenu(HandleMenu.AppToWebData appToWebData, boolean z) {
        boolean zSupportsMultiInstanceSplit = this.multiInstanceHelper.supportsMultiInstanceSplit(getTaskInfo().baseActivity, getTaskInfo().userId);
        boolean z2 = zSupportsMultiInstanceSplit && z;
        HandleMenu.Companion companion = HandleMenu.Companion;
        boolean zShouldShowChangeAspectRatioButton = companion.shouldShowChangeAspectRatioButton(getTaskInfo());
        boolean zShouldShowGameControlsButton = companion.shouldShowGameControlsButton(this.decorWindowContext, getTaskInfo());
        boolean zShouldShowRestartButton = companion.shouldShowRestartButton(getTaskInfo());
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        fullscreenHeaderViewHolder.onHandleMenuOpened();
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
        int i = R.layout.desktop_mode_fullscreen_header;
        SplitScreenController splitScreenController = this.splitScreenController;
        boolean zCanEnterDesktopModeOrShowAppHandle = this.desktopState.canEnterDesktopModeOrShowAppHandle();
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(getDisplay());
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder2 = this.viewHolder;
        HandleMenu handleMenuCreate$default = HandleMenu.HandleMenuFactory.create$default(handleMenuFactory, mainCoroutineDispatcher, coroutineScope, context, taskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, zSupportsMultiInstanceSplit, z2, zShouldShowChangeAspectRatioButton, zShouldShowGameControlsButton, zIsDesktopModeSupportedOnDisplay, zShouldShowRestartButton, appToWebData, desktopModeUiEventLogger, (fullscreenHeaderViewHolder2 != null ? fullscreenHeaderViewHolder2 : null).getRootView(), getCaptionLayoutResult().getCaptionWidth(), getCaptionLayoutResult().getCaptionHeight(), getCaptionLayoutResult().getCaptionX(), getCaptionLayoutResult().getCaptionTopPadding() + getCaptionLayoutResult().getCaptionY(), this.decorThemeUtilFactory, null, null, null, 469762048, null);
        FullscreenHeaderController$$ExternalSyntheticLambda1 fullscreenHeaderController$$ExternalSyntheticLambda1 = new FullscreenHeaderController$$ExternalSyntheticLambda1(2);
        fullscreenHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(6);
        fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda02 = new FullscreenHeaderController$$ExternalSyntheticLambda0(7);
        fullscreenHeaderController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda03 = new FullscreenHeaderController$$ExternalSyntheticLambda0(8);
        fullscreenHeaderController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda04 = new FullscreenHeaderController$$ExternalSyntheticLambda0(9);
        fullscreenHeaderController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        handleMenuCreate$default.show(fullscreenHeaderController$$ExternalSyntheticLambda1, fullscreenHeaderController$$ExternalSyntheticLambda0, fullscreenHeaderController$$ExternalSyntheticLambda02, fullscreenHeaderController$$ExternalSyntheticLambda03, fullscreenHeaderController$$ExternalSyntheticLambda04, false);
        this.handleMenu = handleMenuCreate$default;
        notifyCaptionStateChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$16$lambda$11(FullscreenHeaderController fullscreenHeaderController, Intent intent) {
        fullscreenHeaderController.windowDecorationActions.onOpenInBrowser(fullscreenHeaderController.getTaskInfo().taskId, intent);
        fullscreenHeaderController.appToWebRepository.onCapturedLinkUsed(fullscreenHeaderController.getTaskInfo().taskId);
        fullscreenHeaderController.windowDecorCaptionRepository.onAppToWebUsage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$16$lambda$12(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.createOpenByDefaultDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$16$lambda$13(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$16$lambda$14(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$16$lambda$15(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$9$lambda$6(FullscreenHeaderController fullscreenHeaderController, boolean z) {
        fullscreenHeaderController.isLayoutMenuHovered = z;
        fullscreenHeaderController.onLayoutButtonHoverStateChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$9$lambda$7(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$9$lambda$8(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$18(FullscreenHeaderController fullscreenHeaderController, int i) {
        fullscreenHeaderController.closeManageWindowsMenu();
        fullscreenHeaderController.windowDecorationActions.onOpenInstance(fullscreenHeaderController.getTaskInfo(), i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$19(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.closeManageWindowsMenu();
        return Unit.INSTANCE;
    }

    private final void createOpenByDefaultDialog() {
        if (isOpenByDefaultDialogActive()) {
            return;
        }
        this.openByDefaultDialog = new OpenByDefaultDialog(this.decorWindowContext, this.userContext, this.transitions, getTaskInfo(), this.taskSurface, this.displayController, this.taskResourceLoader, new FullscreenHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.mainScope, new DialogLifecycleListener() { // from class: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController.createOpenByDefaultDialog.1
            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogDismissed() {
                FullscreenHeaderController.this.openByDefaultDialog = null;
            }
        }, this.desktopModeUiEventLogger);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCaptionStateChanged() {
        if (!isCaptionVisible() || !getHasGlobalFocus()) {
            notifyNoCaption();
            return;
        }
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(0);
        fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        fullscreenHeaderViewHolder.runOnAppChipGlobalLayout(fullscreenHeaderController$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyCaptionStateChanged$lambda$3(FullscreenHeaderController fullscreenHeaderController) {
        fullscreenHeaderController.notifyFullscreenHeaderStateChanged();
        return Unit.INSTANCE;
    }

    private final void notifyFullscreenHeaderStateChanged() {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        Rect appChipLocationInWindow = fullscreenHeaderViewHolder.getAppChipLocationInWindow();
        Rect bounds = getTaskInfo().configuration.windowConfiguration.getBounds();
        Rect rect = new Rect(appChipLocationInWindow);
        rect.offset(bounds.left, bounds.top);
        this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.FullscreenHeader(getTaskInfo(), isHandleMenuActive(), rect, getHasGlobalFocus()));
    }

    private final void notifyNoCaption() {
        this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(getTaskInfo().taskId));
    }

    private final void updateViewHolder(boolean z) {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = null;
        String str = Trace.isTagEnabled(4096L) ? "FullscreenHeaderController#updateViewHolder" : null;
        boolean z2 = str != null;
        if (z2) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            if (this.displayController.getDisplayLayout(getTaskInfo().displayId) != null) {
                FullscreenHeaderViewHolder fullscreenHeaderViewHolder2 = this.viewHolder;
                if (fullscreenHeaderViewHolder2 != null) {
                    fullscreenHeaderViewHolder = fullscreenHeaderViewHolder2;
                }
                fullscreenHeaderViewHolder.bindData(new FullscreenHeaderViewHolder.HeaderData(getTaskInfo(), z, true, isCaptionVisible()));
            }
        } finally {
            if (z2) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void a11yAnnounceFocused() {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        fullscreenHeaderViewHolder.a11yAnnounceFocused();
    }

    public final void a11yFocusExitFullscreenButton() {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        fullscreenHeaderViewHolder.requestAccessibilityFocus();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public boolean close(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        Job job = this.loadAppInfoJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        closeHandleMenu();
        closeManageWindowsMenu();
        closeLayoutMenu();
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        (fullscreenHeaderViewHolder != null ? fullscreenHeaderViewHolder : null).close();
        notifyNoCaption();
        OpenByDefaultDialog openByDefaultDialog = this.openByDefaultDialog;
        if (openByDefaultDialog != null) {
            openByDefaultDialog.dismiss();
        }
        return super.close(windowContainerTransaction, transaction);
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void closeLayoutMenu() {
        LayoutMenu layoutMenu = this.layoutMenu;
        if (layoutMenu != null) {
            FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(2);
            fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            layoutMenu.close(fullscreenHeaderController$$ExternalSyntheticLambda0);
        }
        this.layoutMenu = null;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public WindowDecorationViewHolder<FullscreenHeaderViewHolder.HeaderData> createCaptionView() {
        FullscreenHeaderViewHolder.Factory factory = this.fullscreenHeaderViewHolderFactory;
        Context context = this.decorWindowContext;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        WindowDecorLinearLayout.GestureInterceptor gestureInterceptor = this.gestureInterceptor;
        View.OnLongClickListener onLongClickListener = this.onLongClickListener;
        View.OnGenericMotionListener onGenericMotionListener = this.onCaptionGenericMotionListener;
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(1);
        fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderViewHolder fullscreenHeaderViewHolderCreate = factory.create(context, windowDecorationActions, gestureInterceptor, onLongClickListener, onGenericMotionListener, fullscreenHeaderController$$ExternalSyntheticLambda0, this.desktopModeUiEventLogger, this.dimensions, this.focusTransitionObserver);
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
        this.viewHolder = fullscreenHeaderViewHolderCreate;
        return fullscreenHeaderViewHolderCreate;
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void createLayoutMenu() {
        if (isLayoutMenuActive()) {
            return;
        }
        this.desktopModeUiEventLogger.log(getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_REVEAL_MENU);
        LayoutMenuFactory layoutMenuFactory = this.layoutMenuFactory;
        SyncTransactionQueue syncTransactionQueue = this.syncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        DisplayController displayController = this.displayController;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        Context context = this.decorWindowContext;
        FullscreenHeaderController$$ExternalSyntheticLambda12 fullscreenHeaderController$$ExternalSyntheticLambda12 = new FullscreenHeaderController$$ExternalSyntheticLambda12();
        fullscreenHeaderController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        LayoutMenu layoutMenuCreate = layoutMenuFactory.create(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, taskInfo, context, fullscreenHeaderController$$ExternalSyntheticLambda12, new FullscreenHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.desktopModeUiEventLogger, this.splitScreenController);
        boolean requestingImmersive = TaskInfoKt.getRequestingImmersive(getTaskInfo());
        boolean z = getTaskInfo().isResizeable;
        FullscreenHeaderController$$ExternalSyntheticLambda1 fullscreenHeaderController$$ExternalSyntheticLambda1 = new FullscreenHeaderController$$ExternalSyntheticLambda1(1);
        fullscreenHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(3);
        fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda02 = new FullscreenHeaderController$$ExternalSyntheticLambda0(4);
        fullscreenHeaderController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        layoutMenuCreate.show(false, requestingImmersive, z, fullscreenHeaderController$$ExternalSyntheticLambda1, fullscreenHeaderController$$ExternalSyntheticLambda0, fullscreenHeaderController$$ExternalSyntheticLambda02);
        this.layoutMenu = layoutMenuCreate;
    }

    @Override // com.android.wm.shell.windowdecor.ManageWindowsMenuController
    public void createManageWindowsMenu(ArrayList<Pair<Integer, TaskSnapshot>> arrayList) {
        Rect bounds = getTaskInfo().configuration.windowConfiguration.getBounds();
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        int captionX = bounds.left + getCaptionLayoutResult().getCaptionX();
        int captionY = getCaptionLayoutResult().getCaptionY() + bounds.top + getCaptionLayoutResult().getCaptionTopPadding();
        DisplayController displayController = this.displayController;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        Context context = this.decorWindowContext;
        DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
        FullscreenHeaderController$sam$java_util_function_Supplier$0 fullscreenHeaderController$sam$java_util_function_Supplier$0 = new FullscreenHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlBuilderSupplier);
        FullscreenHeaderController$sam$java_util_function_Supplier$0 fullscreenHeaderController$sam$java_util_function_Supplier$02 = new FullscreenHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        FullscreenHeaderController$$ExternalSyntheticLambda1 fullscreenHeaderController$$ExternalSyntheticLambda1 = new FullscreenHeaderController$$ExternalSyntheticLambda1(0);
        fullscreenHeaderController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        FullscreenHeaderController$$ExternalSyntheticLambda0 fullscreenHeaderController$$ExternalSyntheticLambda0 = new FullscreenHeaderController$$ExternalSyntheticLambda0(5);
        fullscreenHeaderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageWindowsMenu = new DesktopHeaderManageWindowsMenu(taskInfo, captionX, captionY, displayController, rootTaskDisplayAreaOrganizer, context, desktopUserRepositories, fullscreenHeaderController$sam$java_util_function_Supplier$0, fullscreenHeaderController$sam$java_util_function_Supplier$02, arrayList, fullscreenHeaderController$$ExternalSyntheticLambda1, fullscreenHeaderController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionHeight() {
        return getCaptionTopPadding() + this.dimensions.getHeight();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionTopPadding() {
        InsetsState insetsState = this.displayController.getInsetsState(getTaskInfo().displayId);
        Rect bounds = getTaskInfo().configuration.windowConfiguration.getBounds();
        return insetsState.calculateInsets(bounds, bounds, WindowInsets.Type.systemBars() & (~WindowInsets.Type.captionBar()), false).top;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionType getCaptionType() {
        return this.captionType;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionWidth() {
        return getTaskInfo().getConfiguration().windowConfiguration.getBounds().width();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public List<OccludingElement> getOccludingElements() {
        return this.occludingElements;
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public boolean isHandleMenuActive() {
        return this.handleMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public boolean isLayoutMenuActive() {
        return this.layoutMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverEnter() {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        fullscreenHeaderViewHolder.onExitFullscreenWindowHoverEnter();
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverExit() {
        FullscreenHeaderViewHolder fullscreenHeaderViewHolder = this.viewHolder;
        if (fullscreenHeaderViewHolder == null) {
            fullscreenHeaderViewHolder = null;
        }
        fullscreenHeaderViewHolder.onExitFullscreenWindowHoverExit();
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverStateChanged() {
        if (this.isLayoutMenuHovered || this.isFullscreenHeaderExitFullscreenButtonHovered) {
            this.mainHandler.removeCallbacks(this.closeLayoutMenuRunnable);
        } else if (isLayoutMenuActive()) {
            this.mainHandler.postDelayed(this.closeLayoutMenuRunnable, 150L);
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionRelayoutResult relayout(WindowDecoration2.RelayoutParams relayoutParams, SurfaceControl surfaceControl, Display display, Context context, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        String str = Trace.isTagEnabled(32L) ? "FullscreenHeaderController#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            if (!(FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled() ? this.focusTransitionObserver.isFocusedOnDisplay(getTaskInfo()) : getTaskInfo().isFocused) && this.isFullscreenHeaderExitFullscreenButtonHovered) {
                setHeaderMaximizeButtonHovered(false);
                onLayoutButtonHoverExit();
            }
            CaptionController.CaptionRelayoutResult captionRelayoutResultRelayout = super.relayout(relayoutParams, surfaceControl, display, context, transaction, transaction2, windowContainerTransaction);
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.relayout(transaction, getTaskInfo().configuration, captionRelayoutResultRelayout.getCaptionX(), captionRelayoutResultRelayout.getCaptionY() + captionRelayoutResultRelayout.getCaptionTopPadding());
            }
            updateViewHolder(relayoutParams.getHasGlobalFocus());
            if (!relayoutParams.getHasGlobalFocus()) {
                closeHandleMenu();
                closeManageWindowsMenu();
                closeLayoutMenu();
            }
            notifyCaptionStateChanged();
            if (z) {
                Trace.traceEnd(32L);
            }
            return captionRelayoutResultRelayout;
        } finally {
        }
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void setHeaderMaximizeButtonHovered(boolean z) {
        this.isFullscreenHeaderExitFullscreenButtonHovered = z;
        onLayoutButtonHoverStateChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public FullscreenHeaderController getHandleMenuController() {
        return this.handleMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public FullscreenHeaderController getLayoutMenuController() {
        return this.layoutMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public FullscreenHeaderController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    public /* synthetic */ FullscreenHeaderController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier windowDecorViewHostSupplier, Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, Transitions transitions, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ShellTaskOrganizer shellTaskOrganizer, Handler handler, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver, LayoutMenuFactory layoutMenuFactory, HandleMenu.HandleMenuFactory handleMenuFactory, DecorThemeUtil.Factory factory, FullscreenHeaderViewHolder.Factory factory2, Function0 function0, Function0 function02, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function03;
        Function0 function04;
        LayoutMenuFactory layoutMenuFactory2 = (i & 536870912) != 0 ? DefaultLayoutMenuFactory.INSTANCE : layoutMenuFactory;
        HandleMenu.HandleMenuFactory handleMenuFactory2 = (i & 1073741824) != 0 ? HandleMenu.HandleMenuFactory.INSTANCE : handleMenuFactory;
        FullscreenHeaderViewHolder.Factory defaultFactory = (i2 & 1) != 0 ? new FullscreenHeaderViewHolder.DefaultFactory() : factory2;
        if ((i2 & 2) != 0) {
            final int i3 = 0;
            function03 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return FullscreenHeaderController._init_$lambda$0();
                        default:
                            return FullscreenHeaderController._init_$lambda$1();
                    }
                }
            };
        } else {
            function03 = function0;
        }
        if ((i2 & 4) != 0) {
            final int i4 = 1;
            function04 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.FullscreenHeaderController$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            return FullscreenHeaderController._init_$lambda$0();
                        default:
                            return FullscreenHeaderController._init_$lambda$1();
                    }
                }
            };
        } else {
            function04 = function02;
        }
        this(runningTaskInfo, windowDecorViewHostSupplier, context, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, transitions, surfaceControl, surfaceControl2, shellTaskOrganizer, handler, mainCoroutineDispatcher, coroutineScope, coroutineScope2, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowManagerWrapper, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopState, windowDecorationActions, context2, gestureInterceptor, onLongClickListener, onGenericMotionListener, appToWebRepository, focusTransitionObserver, layoutMenuFactory2, handleMenuFactory2, factory, defaultFactory, function03, function04);
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        Job job = this.handleMenuCreationJob;
        if (job == null || !job.isActive()) {
            this.handleMenuCreationJob = BuildersKt.launch$default(this.mainScope, null, null, new C19111(z, null), 3);
        }
    }
}
