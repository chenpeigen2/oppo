package com.android.wm.shell.windowdecor.caption;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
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
import com.android.wm.shell.desktopmode.DesktopModeUtils;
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
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.LargeHeaderDimensions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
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
public final class AppHeaderController extends CaptionController<WindowDecorLinearLayout> implements LayoutMenuController, HandleMenuController, ManageWindowsMenuController {
    private static final long CLOSE_LAYOUT_MENU_DELAY_MS = 150;
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "AppHeaderController";
    private final AppHeaderViewHolder.Factory appHeaderViewHolderFactory;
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
    private final WindowDecorLinearLayout.GestureInterceptor gestureInterceptor;
    private HandleMenu handleMenu;
    private final AppHeaderController handleMenuController;
    private Job handleMenuCreationJob;
    private final HandleMenu.HandleMenuFactory handleMenuFactory;
    private boolean isAppHeaderMaximizeButtonHovered;
    private boolean isLayoutMenuHovered;
    private LayoutMenu layoutMenu;
    private final AppHeaderController layoutMenuController;
    private final LayoutMenuFactory layoutMenuFactory;
    private Job loadAppInfoJob;
    private final MainCoroutineDispatcher mainDispatcher;
    private final Handler mainHandler;
    private final CoroutineScope mainScope;
    private DesktopHeaderManageWindowsMenu manageWindowsMenu;
    private final AppHeaderController manageWindowsMenuController;
    private final MultiInstanceHelper multiInstanceHelper;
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
    private AppHeaderViewHolder viewHolder;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final WindowDecorationActions windowDecorationActions;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.AppHeaderController$createCaptionView$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHeaderController.this.new AnonymousClass1(continuation);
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
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = AppHeaderController.this.taskResourceLoader;
                ActivityManager.RunningTaskInfo taskInfo = AppHeaderController.this.getTaskInfo();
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
            AppHeaderViewHolder appHeaderViewHolder = AppHeaderController.this.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            appHeaderViewHolder.setAppName(charSequence);
            AppHeaderViewHolder appHeaderViewHolder2 = AppHeaderController.this.viewHolder;
            (appHeaderViewHolder2 != null ? appHeaderViewHolder2 : null).setAppIcon(bitmap);
            AppHeaderController.this.notifyCaptionStateChanged();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.caption.AppHeaderController$createHandleMenu$1, reason: invalid class name and case insensitive filesystem */
    final class C19091 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $minimumInstancesFound;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19091(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$minimumInstancesFound = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppHeaderController.this.new C19091(this.$minimumInstancesFound, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Intent intent;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsBrowserApp = AppHeaderController.this.isBrowserApp();
                if (!AppToWebUtils.canShowAppLinks(AppHeaderController.this.getDisplay(), AppHeaderController.this.desktopState)) {
                    z = zIsBrowserApp;
                    intent = null;
                    AppHeaderController.this.createHandleMenu(new HandleMenu.AppToWebData(z, intent), this.$minimumInstancesFound);
                    return Unit.INSTANCE;
                }
                AppToWebRepository appToWebRepository = AppHeaderController.this.appToWebRepository;
                ActivityManager.RunningTaskInfo taskInfo = AppHeaderController.this.getTaskInfo();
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
            AppHeaderController.this.createHandleMenu(new HandleMenu.AppToWebData(z, intent), this.$minimumInstancesFound);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ AppHeaderController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier windowDecorViewHostSupplier, Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, Transitions transitions, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ShellTaskOrganizer shellTaskOrganizer, Handler handler, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver, LayoutMenuFactory layoutMenuFactory, HandleMenu.HandleMenuFactory handleMenuFactory, AppHeaderViewHolder.Factory factory, Function0 function0, Function0 function02, DecorThemeUtil.Factory factory2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function03;
        Function0 function04;
        LayoutMenuFactory layoutMenuFactory2 = (i & 536870912) != 0 ? DefaultLayoutMenuFactory.INSTANCE : layoutMenuFactory;
        HandleMenu.HandleMenuFactory handleMenuFactory2 = (i & 1073741824) != 0 ? HandleMenu.HandleMenuFactory.INSTANCE : handleMenuFactory;
        AppHeaderViewHolder.Factory defaultFactory = (i & Integer.MIN_VALUE) != 0 ? new AppHeaderViewHolder.DefaultFactory() : factory;
        if ((i2 & 1) != 0) {
            final int i3 = 0;
            function03 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return AppHeaderController._init_$lambda$0();
                        default:
                            return AppHeaderController._init_$lambda$1();
                    }
                }
            };
        } else {
            function03 = function0;
        }
        if ((i2 & 2) != 0) {
            final int i4 = 1;
            function04 = new Function0() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            return AppHeaderController._init_$lambda$0();
                        default:
                            return AppHeaderController._init_$lambda$1();
                    }
                }
            };
        } else {
            function04 = function02;
        }
        this(runningTaskInfo, windowDecorViewHostSupplier, context, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, transitions, surfaceControl, surfaceControl2, shellTaskOrganizer, handler, mainCoroutineDispatcher, coroutineScope, coroutineScope2, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowManagerWrapper, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopState, windowDecorationActions, context2, gestureInterceptor, onLongClickListener, onGenericMotionListener, appToWebRepository, focusTransitionObserver, layoutMenuFactory2, handleMenuFactory2, defaultFactory, function03, function04, factory2);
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
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        int i3 = getTaskPositionInParent().x + appHeaderViewHolder.getMaximizeButtonPosition()[0];
        AppHeaderViewHolder appHeaderViewHolder2 = this.viewHolder;
        int maximizeButtonWidth = i3 - ((i - (appHeaderViewHolder2 != null ? appHeaderViewHolder2 : null).getMaximizeButtonWidth()) / 2);
        int i4 = getTaskPositionInParent().y + captionHeight;
        int i5 = i4 + i2;
        int i6 = maximizeButtonWidth >= 0 ? maximizeButtonWidth + i > iWidth ? iWidth - i : maximizeButtonWidth : 0;
        if (i5 > iHeight) {
            i4 = iHeight - i2;
        }
        return new Point(i6, i4);
    }

    private final boolean canOpenLayoutMenu(boolean z) {
        return (z || (getInFullImmersive() && TaskInfoKt.getRequestingImmersive(getTaskInfo()))) ? false : true;
    }

    private final void closeHandleMenu() {
        if (isHandleMenuActive()) {
            AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
            if (appHeaderViewHolder == null) {
                appHeaderViewHolder = null;
            }
            appHeaderViewHolder.onHandleMenuClosed();
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.close();
            }
            this.handleMenu = null;
            notifyCaptionStateChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit closeLayoutMenu$lambda$9(AppHeaderController appHeaderController) {
        appHeaderController.a11yFocusMaximizeButton();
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
    public static final Unit createCaptionView$lambda$20(AppHeaderController appHeaderController) {
        appHeaderController.createLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createHandleMenu(HandleMenu.AppToWebData appToWebData, boolean z) {
        boolean zSupportsMultiInstanceSplit = this.multiInstanceHelper.supportsMultiInstanceSplit(getTaskInfo().baseActivity, getTaskInfo().userId);
        int i = 0;
        boolean z2 = zSupportsMultiInstanceSplit && z;
        HandleMenu.Companion companion = HandleMenu.Companion;
        boolean zShouldShowChangeAspectRatioButton = companion.shouldShowChangeAspectRatioButton(getTaskInfo());
        boolean zShouldShowGameControlsButton = companion.shouldShowGameControlsButton(this.decorWindowContext, getTaskInfo());
        boolean zShouldShowRestartButton = companion.shouldShowRestartButton(getTaskInfo());
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.onHandleMenuOpened();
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
        int i2 = R.layout.desktop_mode_app_header;
        SplitScreenController splitScreenController = this.splitScreenController;
        boolean zCanEnterDesktopModeOrShowAppHandle = this.desktopState.canEnterDesktopModeOrShowAppHandle();
        boolean zIsDesktopModeSupportedOnDisplay = this.desktopState.isDesktopModeSupportedOnDisplay(getDisplay());
        DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
        AppHeaderViewHolder appHeaderViewHolder2 = this.viewHolder;
        if (appHeaderViewHolder2 == null) {
            appHeaderViewHolder2 = null;
        }
        HandleMenu handleMenuCreate$default = HandleMenu.HandleMenuFactory.create$default(handleMenuFactory, mainCoroutineDispatcher, coroutineScope, context, taskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i2, splitScreenController, zCanEnterDesktopModeOrShowAppHandle, zSupportsMultiInstanceSplit, z2, zShouldShowChangeAspectRatioButton, zShouldShowGameControlsButton, zIsDesktopModeSupportedOnDisplay, zShouldShowRestartButton, appToWebData, desktopModeUiEventLogger, appHeaderViewHolder2.getRootView(), getCaptionLayoutResult().getCaptionWidth(), getCaptionLayoutResult().getCaptionHeight(), getCaptionLayoutResult().getCaptionX(), getCaptionLayoutResult().getCaptionTopPadding() + getCaptionLayoutResult().getCaptionY(), this.decorThemeUtilFactory, null, null, null, 469762048, null);
        AppHeaderController$$ExternalSyntheticLambda3 appHeaderController$$ExternalSyntheticLambda3 = new AppHeaderController$$ExternalSyntheticLambda3(i);
        appHeaderController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(6);
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda22 = new AppHeaderController$$ExternalSyntheticLambda2(7);
        appHeaderController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda23 = new AppHeaderController$$ExternalSyntheticLambda2(8);
        appHeaderController$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda24 = new AppHeaderController$$ExternalSyntheticLambda2(9);
        appHeaderController$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        handleMenuCreate$default.show(appHeaderController$$ExternalSyntheticLambda3, appHeaderController$$ExternalSyntheticLambda2, appHeaderController$$ExternalSyntheticLambda22, appHeaderController$$ExternalSyntheticLambda23, appHeaderController$$ExternalSyntheticLambda24, getInFullImmersive());
        this.handleMenu = handleMenuCreate$default;
        notifyCaptionStateChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$15$lambda$10(AppHeaderController appHeaderController, Intent intent) {
        appHeaderController.windowDecorationActions.onOpenInBrowser(appHeaderController.getTaskInfo().taskId, intent);
        appHeaderController.appToWebRepository.onCapturedLinkUsed(appHeaderController.getTaskInfo().taskId);
        appHeaderController.windowDecorCaptionRepository.onAppToWebUsage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$15$lambda$11(AppHeaderController appHeaderController) {
        appHeaderController.createOpenByDefaultDialog();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$15$lambda$12(AppHeaderController appHeaderController) {
        appHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$15$lambda$13(AppHeaderController appHeaderController) {
        appHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$15$lambda$14(AppHeaderController appHeaderController) {
        appHeaderController.closeHandleMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$8$lambda$5(AppHeaderController appHeaderController, boolean z) {
        appHeaderController.isLayoutMenuHovered = z;
        appHeaderController.onLayoutButtonHoverStateChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$8$lambda$6(AppHeaderController appHeaderController) {
        appHeaderController.closeLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createLayoutMenu$lambda$8$lambda$7(AppHeaderController appHeaderController) {
        appHeaderController.closeLayoutMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$17(AppHeaderController appHeaderController, int i) {
        appHeaderController.closeManageWindowsMenu();
        appHeaderController.windowDecorationActions.onOpenInstance(appHeaderController.getTaskInfo(), i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createManageWindowsMenu$lambda$18(AppHeaderController appHeaderController) {
        appHeaderController.closeManageWindowsMenu();
        return Unit.INSTANCE;
    }

    private final void createOpenByDefaultDialog() {
        if (isOpenByDefaultDialogActive()) {
            return;
        }
        this.openByDefaultDialog = new OpenByDefaultDialog(this.decorWindowContext, this.userContext, this.transitions, getTaskInfo(), this.taskSurface, this.displayController, this.taskResourceLoader, new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.mainScope, new DialogLifecycleListener() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController.createOpenByDefaultDialog.1
            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogDismissed() {
                AppHeaderController.this.openByDefaultDialog = null;
            }
        }, this.desktopModeUiEventLogger);
    }

    private final int determineMaxX(int i, int i2, int i3, int i4, int i5) {
        return (i2 + i) + i3 > i4 ? i5 - i4 : (i5 - i3) - i;
    }

    private final int determineMaxY(int i, Rect rect) {
        return rect.bottom - i;
    }

    private final int determineMinX(int i, int i2, int i3, int i4) {
        if (i + i2 + i3 > i4) {
            return 0;
        }
        return (-i4) + i3 + i2;
    }

    private final boolean getInFullImmersive() {
        return this.desktopUserRepositories.getProfile(getTaskInfo().userId).isTaskInFullImmersiveState(getTaskInfo().taskId);
    }

    private final Point getTaskPositionInParent() {
        return getTaskInfo().positionInParent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBrowserApp() {
        ComponentName component = getTaskInfo().baseIntent.getComponent();
        if (component != null) {
            return AppToWebUtils.isBrowserApp(this.userContext, component.getPackageName(), this.userContext.getUserId());
        }
        return false;
    }

    private final boolean isOpenByDefaultDialogActive() {
        return this.openByDefaultDialog != null;
    }

    private final void notifyAppHeaderStateChanged() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        Rect appChipLocationInWindow = appHeaderViewHolder.getAppChipLocationInWindow();
        Rect bounds = getTaskInfo().configuration.windowConfiguration.getBounds();
        int i = bounds.left;
        int i2 = appChipLocationInWindow.left + i;
        int i3 = bounds.top;
        this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.AppHeader(getTaskInfo(), isHandleMenuActive(), new Rect(i2, appChipLocationInWindow.top + i3, i + appChipLocationInWindow.right, i3 + appChipLocationInWindow.bottom), getHasGlobalFocus()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCaptionStateChanged() {
        if (!isCaptionVisible() || !getHasGlobalFocus()) {
            notifyNoCaption();
            return;
        }
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(5);
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        appHeaderViewHolder.runOnAppChipGlobalLayout(appHeaderController$$ExternalSyntheticLambda2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit notifyCaptionStateChanged$lambda$3(AppHeaderController appHeaderController) {
        appHeaderController.notifyAppHeaderStateChanged();
        return Unit.INSTANCE;
    }

    private final void notifyNoCaption() {
        this.windowDecorCaptionRepository.notifyCaptionChanged(new CaptionState.NoCaption(getTaskInfo().taskId));
    }

    private final void updateLayoutMenu(SurfaceControl.Transaction transaction) {
        if (TaskInfoKt.isDragResizable(getTaskInfo(), getInFullImmersive()) && isLayoutMenuActive()) {
            if (!getTaskInfo().isVisible()) {
                closeLayoutMenu();
                return;
            }
            LayoutMenu layoutMenu = this.layoutMenu;
            if (layoutMenu != null) {
                layoutMenu.positionMenu(transaction);
            }
        }
    }

    private final void updateViewHolder(boolean z, boolean z2) {
        AppHeaderViewHolder appHeaderViewHolder = null;
        String str = Trace.isTagEnabled(4096L) ? "AppHeaderController#updateViewHolder" : null;
        boolean z3 = str != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(getTaskInfo().displayId);
            if (displayLayout != null) {
                AppHeaderViewHolder appHeaderViewHolder2 = this.viewHolder;
                if (appHeaderViewHolder2 != null) {
                    appHeaderViewHolder = appHeaderViewHolder2;
                }
                appHeaderViewHolder.bindData(new AppHeaderViewHolder.HeaderData(getTaskInfo(), DesktopModeUtils.isTaskMaximized(getTaskInfo(), displayLayout), getInFullImmersive(), z, canOpenLayoutMenu(z2), isCaptionVisible()));
            }
            if (z3) {
                Trace.traceEnd(4096L);
            }
        } finally {
        }
    }

    public static /* synthetic */ void updateViewHolder$default(AppHeaderController appHeaderController, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        appHeaderController.updateViewHolder(z, z2);
    }

    public final void a11yFocusMaximizeButton() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.requestAccessibilityFocus();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public Rect calculateValidDragArea() throws Resources.NotFoundException {
        Resources resources = this.decorWindowContext.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.desktop_mode_app_details_width_minus_text);
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        int appNameTextWidth = appHeaderViewHolder.getAppNameTextWidth() + dimensionPixelSize;
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.freeform_required_visible_empty_space_in_header);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.desktop_mode_right_edge_buttons_width);
        int iWidth = getTaskInfo().configuration.windowConfiguration.getBounds().width();
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(getTaskInfo().displayId);
        if (displayLayout == null) {
            return new Rect();
        }
        int iWidth2 = displayLayout.width();
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        return new Rect(determineMinX(appNameTextWidth, dimensionPixelSize3, dimensionPixelSize2, iWidth), rect.top, determineMaxX(appNameTextWidth, dimensionPixelSize3, dimensionPixelSize2, iWidth, iWidth2), determineMaxY(dimensionPixelSize2, rect));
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
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        (appHeaderViewHolder != null ? appHeaderViewHolder : null).close();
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
            AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(0);
            appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            layoutMenu.close(appHeaderController$$ExternalSyntheticLambda2);
        }
        this.layoutMenu = null;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public WindowDecorationViewHolder<AppHeaderViewHolder.HeaderData> createCaptionView() {
        AppHeaderViewHolder.Factory factory = this.appHeaderViewHolderFactory;
        Context context = this.decorWindowContext;
        WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
        WindowDecorLinearLayout.GestureInterceptor gestureInterceptor = this.gestureInterceptor;
        View.OnLongClickListener onLongClickListener = this.onLongClickListener;
        View.OnGenericMotionListener onGenericMotionListener = this.onCaptionGenericMotionListener;
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(3);
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderViewHolder appHeaderViewHolderCreate = factory.create(null, context, windowDecorationActions, gestureInterceptor, onLongClickListener, onGenericMotionListener, appHeaderController$$ExternalSyntheticLambda2, this.desktopModeUiEventLogger, this.dimensions, this.focusTransitionObserver, this.decorThemeUtilFactory);
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
        this.viewHolder = appHeaderViewHolderCreate;
        return appHeaderViewHolderCreate;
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
        AppHeaderController$$ExternalSyntheticLambda8 appHeaderController$$ExternalSyntheticLambda8 = new AppHeaderController$$ExternalSyntheticLambda8();
        appHeaderController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        LayoutMenu layoutMenuCreate = layoutMenuFactory.create(syncTransactionQueue, rootTaskDisplayAreaOrganizer, displayController, windowDecorationActions, taskInfo, context, appHeaderController$$ExternalSyntheticLambda8, new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.desktopModeUiEventLogger, this.splitScreenController);
        boolean inFullImmersive = getInFullImmersive();
        boolean requestingImmersive = TaskInfoKt.getRequestingImmersive(getTaskInfo());
        boolean z = getTaskInfo().isResizeable;
        int i = 2;
        AppHeaderController$$ExternalSyntheticLambda3 appHeaderController$$ExternalSyntheticLambda3 = new AppHeaderController$$ExternalSyntheticLambda3(i);
        appHeaderController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(1);
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda22 = new AppHeaderController$$ExternalSyntheticLambda2(i);
        appHeaderController$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        layoutMenuCreate.show(inFullImmersive, requestingImmersive, z, appHeaderController$$ExternalSyntheticLambda3, appHeaderController$$ExternalSyntheticLambda2, appHeaderController$$ExternalSyntheticLambda22);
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
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$0 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlBuilderSupplier);
        AppHeaderController$sam$java_util_function_Supplier$0 appHeaderController$sam$java_util_function_Supplier$02 = new AppHeaderController$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        AppHeaderController$$ExternalSyntheticLambda3 appHeaderController$$ExternalSyntheticLambda3 = new AppHeaderController$$ExternalSyntheticLambda3(1);
        appHeaderController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        AppHeaderController$$ExternalSyntheticLambda2 appHeaderController$$ExternalSyntheticLambda2 = new AppHeaderController$$ExternalSyntheticLambda2(4);
        appHeaderController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.manageWindowsMenu = new DesktopHeaderManageWindowsMenu(taskInfo, captionX, captionY, displayController, rootTaskDisplayAreaOrganizer, context, desktopUserRepositories, appHeaderController$sam$java_util_function_Supplier$0, appHeaderController$sam$java_util_function_Supplier$02, arrayList, appHeaderController$$ExternalSyntheticLambda3, appHeaderController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionHeight() {
        return getCaptionTopPadding() + this.dimensions.getHeight();
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public int getCaptionTopPadding() {
        if (!getInFullImmersive()) {
            return 0;
        }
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
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        return appHeaderViewHolder.getOccludingElements();
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public boolean isHandleMenuActive() {
        return this.handleMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public boolean isLayoutMenuActive() {
        return this.layoutMenu != null;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public void onAnimatingTaskRepositioningOrResize(boolean z) {
        updateViewHolder(getHasGlobalFocus(), z);
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverEnter() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.onMaximizeWindowHoverEnter();
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverExit() {
        AppHeaderViewHolder appHeaderViewHolder = this.viewHolder;
        if (appHeaderViewHolder == null) {
            appHeaderViewHolder = null;
        }
        appHeaderViewHolder.onMaximizeWindowHoverExit();
    }

    @Override // com.android.wm.shell.windowdecor.LayoutMenuController
    public void onLayoutButtonHoverStateChanged() {
        if (this.isLayoutMenuHovered || this.isAppHeaderMaximizeButtonHovered) {
            this.mainHandler.removeCallbacks(this.closeLayoutMenuRunnable);
        } else if (isLayoutMenuActive()) {
            this.mainHandler.postDelayed(this.closeLayoutMenuRunnable, 150L);
        }
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public CaptionController.CaptionRelayoutResult relayout(WindowDecoration2.RelayoutParams relayoutParams, SurfaceControl surfaceControl, Display display, Context context, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, WindowContainerTransaction windowContainerTransaction) {
        String str = Trace.isTagEnabled(32L) ? "AppHeaderController#relayout" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            if (!(FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled() ? this.focusTransitionObserver.isFocusedOnDisplay(getTaskInfo()) : getTaskInfo().isFocused) && this.isAppHeaderMaximizeButtonHovered) {
                setHeaderMaximizeButtonHovered(false);
                onLayoutButtonHoverExit();
            }
            if (getHasGlobalFocus() && !relayoutParams.getHasGlobalFocus()) {
                closeHandleMenu();
                closeManageWindowsMenu();
                closeLayoutMenu();
            }
            CaptionController.CaptionRelayoutResult captionRelayoutResultRelayout = super.relayout(relayoutParams, surfaceControl, display, context, transaction, transaction2, windowContainerTransaction);
            HandleMenu handleMenu = this.handleMenu;
            if (handleMenu != null) {
                handleMenu.relayout(transaction, getTaskInfo().configuration, captionRelayoutResultRelayout.getCaptionX(), captionRelayoutResultRelayout.getCaptionY() + captionRelayoutResultRelayout.getCaptionTopPadding());
            }
            updateLayoutMenu(transaction);
            updateViewHolder$default(this, relayoutParams.getHasGlobalFocus(), false, 2, null);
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
        this.isAppHeaderMaximizeButtonHovered = z;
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
    public AppHeaderController getHandleMenuController() {
        return this.handleMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public AppHeaderController getLayoutMenuController() {
        return this.layoutMenuController;
    }

    @Override // com.android.wm.shell.windowdecor.caption.CaptionController
    public AppHeaderController getManageWindowsMenuController() {
        return this.manageWindowsMenuController;
    }

    public AppHeaderController(ActivityManager.RunningTaskInfo runningTaskInfo, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, Transitions transitions, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellBackgroundThread CoroutineScope coroutineScope2, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowManagerWrapper windowManagerWrapper, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState, WindowDecorationActions windowDecorationActions, Context context2, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver, LayoutMenuFactory layoutMenuFactory, HandleMenu.HandleMenuFactory handleMenuFactory, AppHeaderViewHolder.Factory factory, Function0 function0, Function0 function02, DecorThemeUtil.Factory factory2) {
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
        this.appHeaderViewHolderFactory = factory;
        this.surfaceControlBuilderSupplier = function0;
        this.surfaceControlTransactionSupplier = function02;
        this.decorThemeUtilFactory = factory2;
        this.captionType = CaptionController.CaptionType.APP_HEADER;
        this.layoutMenuController = this;
        this.handleMenuController = this;
        this.manageWindowsMenuController = this;
        this.closeLayoutMenuRunnable = new Runnable() { // from class: com.android.wm.shell.windowdecor.caption.AppHeaderController$closeLayoutMenuRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.closeLayoutMenu();
            }
        };
        this.dimensions = new LargeHeaderDimensions(context2.getResources());
    }

    @Override // com.android.wm.shell.windowdecor.HandleMenuController
    public void createHandleMenu(boolean z) {
        if (isHandleMenuActive()) {
            return;
        }
        Job job = this.handleMenuCreationJob;
        if (job == null || !job.isActive()) {
            this.handleMenuCreationJob = BuildersKt.launch$default(this.mainScope, null, null, new C19091(z, null), 3);
        }
    }
}
