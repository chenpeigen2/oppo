package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.app.compat.CompatChanges;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Size;
import android.view.Choreographer;
import android.view.Display;
import android.view.IWindowSession;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.DialogLifecycleListener;
import com.android.wm.shell.apptoweb.OpenByDefaultFirstRunPrompt;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstUtilsKt;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.recents.PerDisplayRecentsTransitionStateListener;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.caption.AppHandleController;
import com.android.wm.shell.windowdecor.caption.AppHeaderController;
import com.android.wm.shell.windowdecor.caption.AppPinnedController;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.caption.FullscreenHeaderController;
import com.android.wm.shell.windowdecor.common.CaptionVisibilityHelper;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.ExclusionRegionListener;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.ResourcesKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultWindowDecoration extends WindowDecoration2<WindowDecorLinearLayout> {
    private final AppHeaderViewHolder.Factory appHeaderViewHolderFactory;
    private final Function1 appTheme;
    private final AppToWebRepository appToWebRepository;
    private final ShellExecutor bgExecutor;
    private final CoroutineScope bgScope;
    private final CaptionVisibilityHelper captionVisibilityHelper;
    private final Choreographer choreographer;
    private final DecorThemeUtil.Factory decorThemeUtilFactory;
    private final DesktopConfig desktopConfig;
    private final DesktopModeCompatPolicy desktopModeCompatPolicy;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopState desktopState;
    private final DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private DragResizeWindowGeometry.DisabledEdge disabledResizingEdge;
    private final DisplayController displayController;
    private DragPositioningCallback dragPositioningCallback;
    private DragResizeInputListener dragResizeListener;
    private ExclusionRegionListener exclusionRegionListener;
    private final FocusTransitionObserver focusTransitionObserver;
    private final FullscreenHeaderViewHolder.Factory fullscreenHeaderViewHolderFactory;
    private WindowDecorLinearLayout.GestureInterceptor gestureInterceptor;
    private final Handler handler;
    private boolean isDragging;
    private final LockTaskChangeListener lockTaskChangeListener;
    private final MainCoroutineDispatcher mainDispatcher;
    private final ShellExecutor mainExecutor;
    private final CoroutineScope mainImmediateScope;
    private final CoroutineScope mainScope;
    private final MultiInstanceHelper multiInstanceHelper;
    private View.OnGenericMotionListener onGenericMotionListener;
    private View.OnLongClickListener onLongClickListener;
    private OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt;
    private final PinnedLayerController pinnedLayerController;
    private final PerDisplayRecentsTransitionStateListener recentsTransitionStateListener;
    private ResizeVeil resizeVeil;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final SplitScreenController splitScreenController;
    private final Function0 surfaceControlBuilderSupplier;
    private final Function0 surfaceControlTransactionSupplier;
    private final SyncTransactionQueue syncQueue;
    private final ShellTaskOrganizer taskOrganizer;
    private final Point taskPositionInParent;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final Transitions transitions;
    private final Context userContext;
    private final Function0 windowContainerTransactionSupplier;
    private final WindowDecorCaptionRepository windowDecorCaptionRepository;
    private final WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier;
    private final WindowDecorationActions windowDecorationActions;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CaptionController.CaptionType.values().length];
            try {
                iArr[CaptionController.CaptionType.APP_HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CaptionController.CaptionType.APP_PINNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CaptionController.CaptionType.APP_HANDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CaptionController.CaptionType.FULLSCREEN_HEADER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CaptionController.CaptionType.NO_CAPTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, Function0 function03, Function0 function04, LockTaskChangeListener lockTaskChangeListener, AppHeaderViewHolder.Factory factory, FullscreenHeaderViewHolder.Factory factory2, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory3) {
        super(runningTaskInfo, context, displayController, surfaceControl, function04, shellTaskOrganizer, handler, coroutineScope, transitions, null, null, null, 3584, null);
        this.userContext = context2;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.splitScreenController = splitScreenController;
        this.desktopUserRepositories = desktopUserRepositories;
        this.taskOrganizer = shellTaskOrganizer;
        this.handler = handler;
        this.mainExecutor = shellExecutor;
        this.mainDispatcher = mainCoroutineDispatcher;
        this.mainScope = coroutineScope;
        this.mainImmediateScope = coroutineScope2;
        this.bgExecutor = shellExecutor2;
        this.bgScope = coroutineScope3;
        this.transitions = transitions;
        this.choreographer = choreographer;
        this.syncQueue = syncTransactionQueue;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.windowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.multiInstanceHelper = multiInstanceHelper;
        this.windowDecorCaptionRepository = windowDecorCaptionRepository;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.desktopModeCompatPolicy = desktopModeCompatPolicy;
        this.desktopState = desktopState;
        this.desktopConfig = desktopConfig;
        this.windowDecorationActions = windowDecorationActions;
        this.appToWebRepository = appToWebRepository;
        this.captionVisibilityHelper = captionVisibilityHelper;
        this.focusTransitionObserver = focusTransitionObserver;
        this.recentsTransitionStateListener = perDisplayRecentsTransitionStateListener;
        this.windowManagerWrapper = windowManagerWrapper;
        this.surfaceControlBuilderSupplier = function0;
        this.surfaceControlTransactionSupplier = function02;
        this.windowContainerTransactionSupplier = function03;
        this.lockTaskChangeListener = lockTaskChangeListener;
        this.appHeaderViewHolderFactory = factory;
        this.fullscreenHeaderViewHolderFactory = factory2;
        this.pinnedLayerController = pinnedLayerController;
        this.desktopTasksController = desktopTasksController;
        this.decorThemeUtilFactory = factory3;
        this.disabledResizingEdge = DragResizeWindowGeometry.DisabledEdge.NONE;
        this.taskPositionInParent = new Point();
        DefaultWindowDecoration$$ExternalSyntheticLambda0 defaultWindowDecoration$$ExternalSyntheticLambda0 = new DefaultWindowDecoration$$ExternalSyntheticLambda0();
        defaultWindowDecoration$$ExternalSyntheticLambda0.f$0 = this;
        defaultWindowDecoration$$ExternalSyntheticLambda0.f$1 = context;
        VarHandle.storeStoreFence();
        this.appTheme = defaultWindowDecoration$$ExternalSyntheticLambda0;
        windowDecorTaskResourceLoader.onWindowDecorCreated(runningTaskInfo);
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
    public static final WindowContainerTransaction _init_$lambda$2() {
        return new WindowContainerTransaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl _init_$lambda$3() {
        return new SurfaceControl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Theme appTheme$lambda$4(DefaultWindowDecoration defaultWindowDecoration, Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return defaultWindowDecoration.decorThemeUtilFactory.create(context).getAppTheme(runningTaskInfo);
    }

    private final void closeDragResizeListener() {
        DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener != null) {
            dragResizeInputListener.close();
        }
        this.dragResizeListener = null;
    }

    private final void createOpenByDefaultFirstRunPrompt() {
        if (isOpenByDefaultFirstRunPromptActive()) {
            return;
        }
        Context decorWindowContext = getDecorWindowContext();
        Context context = this.userContext;
        Transitions transitions = this.transitions;
        ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
        SurfaceControl taskSurface = getTaskSurface();
        DisplayController displayController = this.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
        DefaultWindowDecoration$sam$java_util_function_Supplier$0 defaultWindowDecoration$sam$java_util_function_Supplier$0 = new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier);
        CoroutineScope coroutineScope = this.mainScope;
        DialogLifecycleListener dialogLifecycleListener = new DialogLifecycleListener() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration.createOpenByDefaultFirstRunPrompt.1
            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogCreated() {
                DefaultWindowDecoration.this.appToWebRepository.onFirstRunPromptShown(DefaultWindowDecoration.this.getTaskInfo());
            }

            @Override // com.android.wm.shell.apptoweb.DialogLifecycleListener
            public void onDialogDismissed() {
                DefaultWindowDecoration.this.openByDefaultFirstRunPrompt = null;
            }
        };
        DefaultWindowDecoration$$ExternalSyntheticLambda5 defaultWindowDecoration$$ExternalSyntheticLambda5 = new DefaultWindowDecoration$$ExternalSyntheticLambda5(0);
        defaultWindowDecoration$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        DefaultWindowDecoration$$ExternalSyntheticLambda5 defaultWindowDecoration$$ExternalSyntheticLambda52 = new DefaultWindowDecoration$$ExternalSyntheticLambda5(1);
        defaultWindowDecoration$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        this.openByDefaultFirstRunPrompt = new OpenByDefaultFirstRunPrompt(decorWindowContext, context, transitions, taskInfo, taskSurface, displayController, windowDecorTaskResourceLoader, defaultWindowDecoration$sam$java_util_function_Supplier$0, coroutineScope, dialogLifecycleListener, defaultWindowDecoration$$ExternalSyntheticLambda5, defaultWindowDecoration$$ExternalSyntheticLambda52);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createOpenByDefaultFirstRunPrompt$lambda$16(DefaultWindowDecoration defaultWindowDecoration) {
        defaultWindowDecoration.appToWebRepository.onFirstRunPromptAcked(defaultWindowDecoration.getTaskInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createOpenByDefaultFirstRunPrompt$lambda$17(DefaultWindowDecoration defaultWindowDecoration) {
        BuildersKt.launch$default(defaultWindowDecoration.mainScope, null, null, new DefaultWindowDecoration$createOpenByDefaultFirstRunPrompt$3$1(defaultWindowDecoration, null), 3);
        return Unit.INSTANCE;
    }

    private final void disposeResizeVeil() {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil != null) {
            resizeVeil.dispose();
        }
        this.resizeVeil = null;
    }

    private final int getBorderSettingsId(CaptionController.CaptionType captionType, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (DesktopExperienceFlags.ENABLE_FREEFORM_BOX_SHADOWS_V2.isTrue() && shouldDecorateBorders(captionType) && this.desktopConfig.useWindowShadow(z)) {
            return this.appTheme.invoke(runningTaskInfo) == Theme.DARK ? z ? R.style.BorderSettingsFocusedDark : R.style.BorderSettingsUnfocusedDark : z ? R.style.BorderSettingsFocusedLight : R.style.BorderSettingsUnfocusedLight;
        }
        return 0;
    }

    private final CaptionController.CaptionType getCaptionType() {
        CaptionController.CaptionType captionType;
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        return (captionController == null || (captionType = captionController.getCaptionType()) == null) ? CaptionController.CaptionType.NO_CAPTION : captionType;
    }

    private final int getCornerRadius() {
        return ResourcesKt.getDimensionPixelSize(getDecorWindowContext().getResources(), getCornerRadiusId(getCaptionType(), isRecentsTransitionRunning()), 0);
    }

    private final int getCornerRadiusId(CaptionController.CaptionType captionType, boolean z) {
        if (shouldDecorateBorders(captionType) && this.desktopConfig.useRoundedCorners() && !z) {
            return com.android.wm.shell.shared.R.dimen.desktop_windowing_freeform_rounded_corner_radius;
        }
        return 0;
    }

    private final Region getGlobalExclusionRegion() {
        Region region;
        DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener == null || (region = dragResizeInputListener.getCornersRegion()) == null) {
            region = new Region();
        }
        if (getInFullImmersive()) {
            return region;
        }
        int taskWidth = getTaskWidth();
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        region.union(new Rect(0, 0, taskWidth, captionController != null ? captionController.getCaptionHeight() : 0));
        region.translate(getPositionInParent().x, getPositionInParent().y);
        return region;
    }

    private final boolean getInFullImmersive() {
        return this.desktopUserRepositories.getCurrent().isTaskInFullImmersiveState(getTaskInfo().taskId);
    }

    private final ResizeVeil getOrCreateResizeVeil() {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil == null) {
            resizeVeil = new ResizeVeil(getDecorWindowContext(), this.displayController, this.taskResourceLoader, this.mainDispatcher, this.mainImmediateScope, getTaskSurface(), new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), null, null, getTaskInfo(), 384, null);
        }
        this.resizeVeil = resizeVeil;
        return resizeVeil;
    }

    private final Point getPositionInParent() {
        return getTaskInfo().positionInParent;
    }

    private final int getShadowRadiusId(CaptionController.CaptionType captionType, boolean z) {
        if (!DesktopExperienceFlags.ENABLE_FREEFORM_BOX_SHADOWS_V2.isTrue() && shouldDecorateBorders(captionType) && this.desktopConfig.useWindowShadow(z)) {
            return z ? R.dimen.freeform_decor_shadow_focused_thickness : R.dimen.freeform_decor_shadow_unfocused_thickness;
        }
        return 0;
    }

    private final int[] getShadowSettingsIds(CaptionController.CaptionType captionType, boolean z) {
        if (DesktopExperienceFlags.ENABLE_FREEFORM_BOX_SHADOWS_V2.isTrue() && shouldDecorateBorders(captionType) && this.desktopConfig.useWindowShadow(z)) {
            return z ? new int[]{R.style.BoxShadowParamsKeyFocused, R.style.BoxShadowParamsAmbientFocused} : new int[]{R.style.BoxShadowParamsKeyUnfocused, R.style.BoxShadowParamsAmbientUnfocused};
        }
        return null;
    }

    private final Rect getTaskBounds() {
        return getTaskInfo().getConfiguration().windowConfiguration.getBounds();
    }

    private final int getTaskHeight() {
        return getTaskBounds().height();
    }

    private final int getTaskWidth() {
        return getTaskBounds().width();
    }

    private final boolean isFluidResizingApp() {
        if (!this.desktopConfig.isVeiledResizeEnabled()) {
            return true;
        }
        ComponentName componentName = getTaskInfo().baseActivity;
        if (componentName == null) {
            return false;
        }
        return CompatChanges.isChangeEnabled(460405642L, componentName.getPackageName(), this.userContext.getUser());
    }

    private final boolean isFullscreenDesktop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return DesktopExperienceFlags.ENABLE_FULLSCREEN_WINDOW_CONTROLS.isTrue() && runningTaskInfo.configuration.windowConfiguration.getWindowingMode() == 1 && DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, runningTaskInfo.displayId);
    }

    private final boolean isOpenByDefaultFirstRunPromptActive() {
        return this.openByDefaultFirstRunPrompt != null;
    }

    private final boolean isRecentsTransitionRunning() {
        Display display = getDisplay();
        if (display != null) {
            return this.recentsTransitionStateListener.isRecentsAnimationActive(display.getDisplayId());
        }
        return false;
    }

    private final boolean shouldDecorateBorders(CaptionController.CaptionType captionType) {
        int i = WhenMappings.$EnumSwitchMapping$0[captionType.ordinal()];
        return i == 1 || i == 2;
    }

    @Deprecated
    private final boolean shouldShowCaption(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (this.isDragging) {
            return true;
        }
        if (getInFullImmersive()) {
            boolean z2 = isStatusBarVisible() && !isKeyguardVisibleAndOccluded();
            return !runningTaskInfo.isFreeform() ? z2 && !z : z2;
        }
        boolean z3 = runningTaskInfo.isFreeform() || (isStatusBarVisible() && !isKeyguardVisibleAndOccluded());
        return !runningTaskInfo.isFreeform() ? z3 && !z : z3;
    }

    private final void updateDragResizeListener(SurfaceControl surfaceControl, final Function1 function1) {
        if (!Intrinsics.areEqual(surfaceControl, getDecorationContainerSurface())) {
            closeDragResizeListener();
        }
        final DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener == null) {
            Context decorWindowContext = getDecorWindowContext();
            IWindowSession windowSession = WindowManagerGlobal.getWindowSession();
            ShellExecutor shellExecutor = this.mainExecutor;
            ShellExecutor shellExecutor2 = this.bgExecutor;
            ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
            Handler handler = this.handler;
            Choreographer choreographer = this.choreographer;
            Display display = getDisplay();
            Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
            if (numValueOf == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("expected non-null display");
                return;
            }
            int iIntValue = numValueOf.intValue();
            SurfaceControl decorationContainerSurface = getDecorationContainerSurface();
            if (decorationContainerSurface == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null decoration container surface");
                return;
            } else {
                DragPositioningCallback dragPositioningCallback = this.dragPositioningCallback;
                dragResizeInputListener = new DragResizeInputListener(decorWindowContext, windowSession, shellExecutor, shellExecutor2, taskInfo, handler, choreographer, iIntValue, decorationContainerSurface, dragPositioningCallback == null ? null : dragPositioningCallback, new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlBuilderSupplier), new DefaultWindowDecoration$sam$java_util_function_Supplier$0(this.surfaceControlTransactionSupplier), this.displayController, new Consumer() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$updateDragResizeListener$listener$3
                    @Override // java.util.function.Consumer
                    public final void accept(MotionEvent motionEvent) {
                        CaptionController<WindowDecorLinearLayout> captionController = this.this$0.getCaptionController();
                        if (captionController != null) {
                            motionEvent.getClass();
                            captionController.injectMotionEvent(motionEvent);
                        }
                    }
                });
            }
        }
        final int scaledTouchSlop = ViewConfiguration.get(getDecorWindowContext()).getScaledTouchSlop();
        Resources resources = getDecorWindowContext().getResources();
        final DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(getCornerRadius(), new Size(getTaskWidth(), getTaskHeight()), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), DragResizeWindowGeometry.getResizeHandleEdgeInset(resources), DragResizeWindowGeometry.getFineResizeCornerSize(resources), DragResizeWindowGeometry.getLargeResizeCornerSize(resources), this.disabledResizingEdge);
        dragResizeInputListener.addInitializedCallback(new Runnable() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration.updateDragResizeListener.1
            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(Boolean.valueOf(dragResizeInputListener.setGeometry(dragResizeWindowGeometry, scaledTouchSlop)));
            }
        });
        this.dragResizeListener = dragResizeInputListener;
    }

    private final void updateDragResizeListenerIfNeeded(SurfaceControl surfaceControl) {
        boolean zEquals = getTaskInfo().positionInParent.equals(this.taskPositionInParent);
        boolean z = !zEquals;
        if (!TaskInfoKt.isDragResizable(getTaskInfo(), getInFullImmersive())) {
            closeDragResizeListener();
            if (zEquals) {
                return;
            }
            updateExclusionRegion();
            return;
        }
        DefaultWindowDecoration$$ExternalSyntheticLambda7 defaultWindowDecoration$$ExternalSyntheticLambda7 = new DefaultWindowDecoration$$ExternalSyntheticLambda7();
        defaultWindowDecoration$$ExternalSyntheticLambda7.f$0 = z;
        defaultWindowDecoration$$ExternalSyntheticLambda7.f$1 = this;
        VarHandle.storeStoreFence();
        updateDragResizeListener(surfaceControl, defaultWindowDecoration$$ExternalSyntheticLambda7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateDragResizeListenerIfNeeded$lambda$13(boolean z, DefaultWindowDecoration defaultWindowDecoration, boolean z2) {
        if (z2 || z) {
            defaultWindowDecoration.updateExclusionRegion();
        }
        return Unit.INSTANCE;
    }

    private final void updateExclusionRegion() {
        ExclusionRegionListener exclusionRegionListener = this.exclusionRegionListener;
        if (exclusionRegionListener == null) {
            exclusionRegionListener = null;
        }
        exclusionRegionListener.onExclusionRegionChanged(getTaskInfo().taskId, getGlobalExclusionRegion());
    }

    private final void updateOpenByDefaultFirstRunPromptIfNeeded(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (z && isOpenByDefaultFirstRunPromptActive()) {
            OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt = this.openByDefaultFirstRunPrompt;
            if (openByDefaultFirstRunPrompt != null) {
                openByDefaultFirstRunPrompt.dismiss();
            }
            createOpenByDefaultFirstRunPrompt();
        } else {
            OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt2 = this.openByDefaultFirstRunPrompt;
            if (openByDefaultFirstRunPrompt2 != null) {
                openByDefaultFirstRunPrompt2.relayout(runningTaskInfo);
            }
        }
        if (this.appToWebRepository.shouldShowFirstRunPrompt(runningTaskInfo)) {
            createOpenByDefaultFirstRunPrompt();
        }
    }

    public final void a11yFocusMaximizeButton() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController instanceof AppHeaderController) {
            ((AppHeaderController) getCaptionController()).a11yFocusMaximizeButton();
        } else if (captionController instanceof FullscreenHeaderController) {
            ((FullscreenHeaderController) getCaptionController()).a11yFocusExitFullscreenButton();
        }
    }

    public final void addCaptionInset(WindowContainerTransaction windowContainerTransaction) {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            captionController.addCaptionInset(windowContainerTransaction);
        }
    }

    public final void addDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        TaskDragResizer taskDragResizer = getTaskDragResizer();
        if (taskDragResizer != null) {
            taskDragResizer.addDragEventListener(dragEventListener);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration2
    public Rect calculateValidDragArea() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            return captionController.calculateValidDragArea();
        }
        return null;
    }

    public final boolean checkTouchEventInCaption(MotionEvent motionEvent) {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        AppHandleController appHandleController = captionController instanceof AppHandleController ? (AppHandleController) captionController : null;
        if (appHandleController != null) {
            return appHandleController.checkTouchEventInCaption(motionEvent);
        }
        return false;
    }

    public final boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            return captionController.checkTouchEventInCustomizableRegion(motionEvent);
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration2, java.lang.AutoCloseable
    public void close() {
        OpenByDefaultFirstRunPrompt openByDefaultFirstRunPrompt = this.openByDefaultFirstRunPrompt;
        if (openByDefaultFirstRunPrompt != null) {
            openByDefaultFirstRunPrompt.dismiss();
        }
        this.taskResourceLoader.onWindowDecorClosed(getTaskInfo());
        closeDragResizeListener();
        disposeResizeVeil();
        ExclusionRegionListener exclusionRegionListener = this.exclusionRegionListener;
        if (exclusionRegionListener == null) {
            exclusionRegionListener = null;
        }
        exclusionRegionListener.onExclusionRegionDismissed(getTaskInfo().taskId);
        super.close();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration2
    public CaptionController<WindowDecorLinearLayout> createCaptionController(CaptionController.CaptionType captionType) {
        int i = WhenMappings.$EnumSwitchMapping$0[captionType.ordinal()];
        if (i == 1) {
            ActivityManager.RunningTaskInfo taskInfo = getTaskInfo();
            WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier = this.windowDecorViewHostSupplier;
            Context context = this.userContext;
            DisplayController displayController = this.displayController;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = this.taskResourceLoader;
            SplitScreenController splitScreenController = this.splitScreenController;
            DesktopUserRepositories desktopUserRepositories = this.desktopUserRepositories;
            Transitions transitions = this.transitions;
            SurfaceControl taskSurface = getTaskSurface();
            SurfaceControl decorationContainerSurface = getDecorationContainerSurface();
            if (decorationContainerSurface == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null decoration container surface");
                return null;
            }
            ShellTaskOrganizer shellTaskOrganizer = this.taskOrganizer;
            Handler handler = this.handler;
            MainCoroutineDispatcher mainCoroutineDispatcher = this.mainDispatcher;
            CoroutineScope coroutineScope = this.mainScope;
            CoroutineScope coroutineScope2 = this.bgScope;
            SyncTransactionQueue syncTransactionQueue = this.syncQueue;
            RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
            WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
            MultiInstanceHelper multiInstanceHelper = this.multiInstanceHelper;
            WindowDecorCaptionRepository windowDecorCaptionRepository = this.windowDecorCaptionRepository;
            DesktopModeUiEventLogger desktopModeUiEventLogger = this.desktopModeUiEventLogger;
            DesktopState desktopState = this.desktopState;
            WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
            Context decorWindowContext = getDecorWindowContext();
            WindowDecorLinearLayout.GestureInterceptor gestureInterceptor = this.gestureInterceptor;
            WindowDecorLinearLayout.GestureInterceptor gestureInterceptor2 = gestureInterceptor == null ? null : gestureInterceptor;
            View.OnLongClickListener onLongClickListener = this.onLongClickListener;
            View.OnLongClickListener onLongClickListener2 = onLongClickListener == null ? null : onLongClickListener;
            View.OnGenericMotionListener onGenericMotionListener = this.onGenericMotionListener;
            return new AppHeaderController(taskInfo, windowDecorViewHostSupplier, context, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, transitions, taskSurface, decorationContainerSurface, shellTaskOrganizer, handler, mainCoroutineDispatcher, coroutineScope, coroutineScope2, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowManagerWrapper, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopState, windowDecorationActions, decorWindowContext, gestureInterceptor2, onLongClickListener2, onGenericMotionListener == null ? null : onGenericMotionListener, this.appToWebRepository, this.focusTransitionObserver, null, null, this.appHeaderViewHolderFactory, null, null, this.decorThemeUtilFactory, 1610612736, 3, null);
        }
        if (i == 2) {
            ActivityManager.RunningTaskInfo taskInfo2 = getTaskInfo();
            WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier2 = this.windowDecorViewHostSupplier;
            Context decorWindowContext2 = getDecorWindowContext();
            DisplayController displayController2 = this.displayController;
            WindowDecorLinearLayout.GestureInterceptor gestureInterceptor3 = this.gestureInterceptor;
            WindowDecorLinearLayout.GestureInterceptor gestureInterceptor4 = gestureInterceptor3 == null ? null : gestureInterceptor3;
            View.OnGenericMotionListener onGenericMotionListener2 = this.onGenericMotionListener;
            return new AppPinnedController(taskInfo2, windowDecorViewHostSupplier2, decorWindowContext2, displayController2, gestureInterceptor4, onGenericMotionListener2 == null ? null : onGenericMotionListener2, this.windowDecorationActions, this.taskResourceLoader, this.taskOrganizer, this.bgScope);
        }
        if (i == 3) {
            ActivityManager.RunningTaskInfo taskInfo3 = getTaskInfo();
            WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier3 = this.windowDecorViewHostSupplier;
            Context context2 = this.userContext;
            Transitions transitions2 = this.transitions;
            DisplayController displayController3 = this.displayController;
            WindowDecorTaskResourceLoader windowDecorTaskResourceLoader2 = this.taskResourceLoader;
            SplitScreenController splitScreenController2 = this.splitScreenController;
            DesktopUserRepositories desktopUserRepositories2 = this.desktopUserRepositories;
            ShellTaskOrganizer shellTaskOrganizer2 = this.taskOrganizer;
            SurfaceControl taskSurface2 = getTaskSurface();
            SurfaceControl decorationContainerSurface2 = getDecorationContainerSurface();
            if (decorationContainerSurface2 == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null decoration container surface");
                return null;
            }
            Handler handler2 = this.handler;
            MainCoroutineDispatcher mainCoroutineDispatcher2 = this.mainDispatcher;
            CoroutineScope coroutineScope3 = this.mainScope;
            CoroutineScope coroutineScope4 = this.bgScope;
            WindowManagerWrapper windowManagerWrapper2 = this.windowManagerWrapper;
            MultiInstanceHelper multiInstanceHelper2 = this.multiInstanceHelper;
            WindowDecorCaptionRepository windowDecorCaptionRepository2 = this.windowDecorCaptionRepository;
            DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
            DesktopState desktopState2 = this.desktopState;
            WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
            Context decorWindowContext3 = getDecorWindowContext();
            WindowDecorLinearLayout.GestureInterceptor gestureInterceptor5 = this.gestureInterceptor;
            return new AppHandleController(taskInfo3, windowDecorViewHostSupplier3, context2, transitions2, displayController3, windowDecorTaskResourceLoader2, splitScreenController2, desktopUserRepositories2, shellTaskOrganizer2, taskSurface2, decorationContainerSurface2, handler2, mainCoroutineDispatcher2, coroutineScope3, coroutineScope4, windowManagerWrapper2, multiInstanceHelper2, windowDecorCaptionRepository2, desktopModeUiEventLogger2, desktopState2, windowDecorationActions2, decorWindowContext3, gestureInterceptor5 == null ? null : gestureInterceptor5, this.appToWebRepository, this.recentsTransitionStateListener, this.focusTransitionObserver, this.pinnedLayerController, this.desktopTasksController, this.decorThemeUtilFactory, null, null, null, -536870912, null);
        }
        if (i != 4) {
            if (i == 5) {
                return null;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        ActivityManager.RunningTaskInfo taskInfo4 = getTaskInfo();
        WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier4 = this.windowDecorViewHostSupplier;
        Context context3 = this.userContext;
        DisplayController displayController4 = this.displayController;
        WindowDecorTaskResourceLoader windowDecorTaskResourceLoader3 = this.taskResourceLoader;
        SplitScreenController splitScreenController3 = this.splitScreenController;
        DesktopUserRepositories desktopUserRepositories3 = this.desktopUserRepositories;
        Transitions transitions3 = this.transitions;
        SurfaceControl taskSurface3 = getTaskSurface();
        SurfaceControl decorationContainerSurface3 = getDecorationContainerSurface();
        if (decorationContainerSurface3 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null decoration container surface");
            return null;
        }
        ShellTaskOrganizer shellTaskOrganizer3 = this.taskOrganizer;
        Handler handler3 = this.handler;
        MainCoroutineDispatcher mainCoroutineDispatcher3 = this.mainDispatcher;
        CoroutineScope coroutineScope5 = this.mainScope;
        CoroutineScope coroutineScope6 = this.bgScope;
        SyncTransactionQueue syncTransactionQueue2 = this.syncQueue;
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer2 = this.rootTaskDisplayAreaOrganizer;
        WindowManagerWrapper windowManagerWrapper3 = this.windowManagerWrapper;
        MultiInstanceHelper multiInstanceHelper3 = this.multiInstanceHelper;
        WindowDecorCaptionRepository windowDecorCaptionRepository3 = this.windowDecorCaptionRepository;
        DesktopModeUiEventLogger desktopModeUiEventLogger3 = this.desktopModeUiEventLogger;
        DesktopState desktopState3 = this.desktopState;
        WindowDecorationActions windowDecorationActions3 = this.windowDecorationActions;
        Context decorWindowContext4 = getDecorWindowContext();
        WindowDecorLinearLayout.GestureInterceptor gestureInterceptor6 = this.gestureInterceptor;
        WindowDecorLinearLayout.GestureInterceptor gestureInterceptor7 = gestureInterceptor6 == null ? null : gestureInterceptor6;
        View.OnLongClickListener onLongClickListener3 = this.onLongClickListener;
        View.OnLongClickListener onLongClickListener4 = onLongClickListener3 == null ? null : onLongClickListener3;
        View.OnGenericMotionListener onGenericMotionListener3 = this.onGenericMotionListener;
        return new FullscreenHeaderController(taskInfo4, windowDecorViewHostSupplier4, context3, displayController4, windowDecorTaskResourceLoader3, splitScreenController3, desktopUserRepositories3, transitions3, taskSurface3, decorationContainerSurface3, shellTaskOrganizer3, handler3, mainCoroutineDispatcher3, coroutineScope5, coroutineScope6, syncTransactionQueue2, rootTaskDisplayAreaOrganizer2, windowManagerWrapper3, multiInstanceHelper3, windowDecorCaptionRepository3, desktopModeUiEventLogger3, desktopState3, windowDecorationActions3, decorWindowContext4, gestureInterceptor7, onLongClickListener4, onGenericMotionListener3 == null ? null : onGenericMotionListener3, this.appToWebRepository, this.focusTransitionObserver, null, null, this.decorThemeUtilFactory, this.fullscreenHeaderViewHolderFactory, null, null, 1610612736, 6, null);
    }

    public final HandleMenuController getHandleMenuController() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            return captionController.getHandleMenuController();
        }
        return null;
    }

    public final LayoutMenuController getLayoutMenuController() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            return captionController.getLayoutMenuController();
        }
        return null;
    }

    public final ManageWindowsMenuController getManageWindowsMenuController() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            return captionController.getManageWindowsMenuController();
        }
        return null;
    }

    public final PinnedLayerController getPinnedLayerController() {
        return this.pinnedLayerController;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.wm.shell.windowdecor.WindowDecoration2.RelayoutParams getRelayoutParams(android.app.ActivityManager.RunningTaskInfo r23, com.android.wm.shell.splitscreen.SplitScreenController r24, boolean r25, boolean r26, boolean r27, android.graphics.Region r28, boolean r29, boolean r30, com.android.wm.shell.shared.desktopmode.DesktopConfig r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DefaultWindowDecoration.getRelayoutParams(android.app.ActivityManager$RunningTaskInfo, com.android.wm.shell.splitscreen.SplitScreenController, boolean, boolean, boolean, android.graphics.Region, boolean, boolean, com.android.wm.shell.shared.desktopmode.DesktopConfig, boolean):com.android.wm.shell.windowdecor.WindowDecoration2$RelayoutParams");
    }

    public final UserHandle getUser() {
        return this.userContext.getUser();
    }

    public final void handleDragInterrupted() {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        AppHandleController appHandleController = captionController instanceof AppHandleController ? (AppHandleController) captionController : null;
        if (appHandleController != null) {
            appHandleController.handleDragInterrupted();
        }
    }

    public final void hideResizeVeil() {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil != null) {
            resizeVeil.hideVeil();
        }
    }

    public final boolean isDragging() {
        return this.isDragging;
    }

    public final boolean isHandlingDragResize() {
        DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener != null) {
            return dragResizeInputListener.isHandlingDragResize();
        }
        return false;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration2
    public void onExclusionRegionChanged(Region region) {
        if (getCaptionType() == CaptionController.CaptionType.APP_HANDLE) {
            return;
        }
        relayout(getTaskInfo(), getHasGlobalFocus(), region);
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, Region region, boolean z4, SurfaceControl surfaceControl) {
        String str;
        boolean z5;
        Context displayContext;
        String str2 = Trace.isTagEnabled(4096L) ? "DefaultWindowDecoration#relayout" : null;
        boolean z6 = str2 != null;
        if (z6) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            Uri uri = runningTaskInfo.capturedLink;
            if (uri != null) {
                this.appToWebRepository.setCapturedLink(runningTaskInfo.taskId, uri, runningTaskInfo.capturedLinkTimestamp);
            }
            if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue() && (displayContext = this.displayController.getDisplayContext(runningTaskInfo.displayId)) != null) {
                this.windowManagerWrapper.updateWindowManager((WindowManager) displayContext.getSystemService(WindowManager.class));
            }
            WindowDecoration2.RelayoutParams relayoutParams = getRelayoutParams(runningTaskInfo, this.splitScreenController, z, z2, z3, region, isRecentsTransitionRunning(), this.desktopModeCompatPolicy.shouldExcludeCaptionFromAppBounds(runningTaskInfo), this.desktopConfig, z4);
            final WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) this.windowContainerTransactionSupplier.invoke();
            SurfaceControl decorationContainerSurface = getDecorationContainerSurface();
            boolean z7 = (relayoutParams.getRunningTaskInfo().configuration.diff(getTaskInfo().configuration) & 1073742340) != 0;
            relayout(relayoutParams, transaction, transaction2, windowContainerTransaction, surfaceControl);
            if (!windowContainerTransaction.isEmpty()) {
                if (relayoutParams.getShouldSetAppBounds()) {
                    str = Trace.isTagEnabled(4096L) ? "DesktopModeWindowDecoration#relayout-startTransition" : null;
                    z5 = str != null;
                    if (z5) {
                        TraceUtilsKt.beginSlice(4096L, str);
                    }
                    try {
                        this.handler.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$relayout$1$3$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.this$0.transitions.startTransition(6, windowContainerTransaction, null);
                            }
                        });
                        if (z5) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                    }
                } else {
                    str = Trace.isTagEnabled(4096L) ? "DesktopModeWindowDecoration#relayout-applyWCT" : null;
                    z5 = str != null;
                    if (z5) {
                        TraceUtilsKt.beginSlice(4096L, str);
                    }
                    try {
                        this.bgExecutor.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$relayout$1$4$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.this$0.taskOrganizer.applyTransaction(windowContainerTransaction);
                            }
                        });
                        if (z5) {
                            Trace.traceEnd(4096L);
                        }
                    } finally {
                    }
                }
                Trace.endSection();
            }
            if (DesktopExperienceFlags.ENABLE_ADD_WINDOW_DECORATION_TO_ALL_TASKS.isTrue() || getDecorationContainerSurface() != null) {
                updateDragResizeListenerIfNeeded(decorationContainerSurface);
            }
            updateOpenByDefaultFirstRunPromptIfNeeded(z7, runningTaskInfo);
            if (z6) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (z6) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final void removeDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        TaskDragResizer taskDragResizer = getTaskDragResizer();
        if (taskDragResizer != null) {
            taskDragResizer.removeDragEventListener(dragEventListener);
        }
    }

    public final void setAnimatingTaskResizeOrReposition(boolean z) {
        CaptionController<WindowDecorLinearLayout> captionController = getCaptionController();
        if (captionController != null) {
            captionController.onAnimatingTaskRepositioningOrResize(z);
        }
    }

    public final void setDragPositioningCallback(DragPositioningCallback dragPositioningCallback) {
        this.dragPositioningCallback = dragPositioningCallback;
    }

    public final void setDragging(boolean z) {
        LayoutMenuController layoutMenuController;
        this.isDragging = z;
        if (!z || (layoutMenuController = getLayoutMenuController()) == null) {
            return;
        }
        layoutMenuController.closeLayoutMenu();
    }

    public final void setExclusionRegionListener(ExclusionRegionListener exclusionRegionListener) {
        this.exclusionRegionListener = exclusionRegionListener;
    }

    public final void setListeners(WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener) {
        this.gestureInterceptor = gestureInterceptor;
        this.onLongClickListener = onLongClickListener;
        this.onGenericMotionListener = onGenericMotionListener;
    }

    public final boolean shouldResizeListenerHandleEvent(MotionEvent motionEvent, Point point) {
        DragResizeInputListener dragResizeInputListener = this.dragResizeListener;
        if (dragResizeInputListener != null) {
            return dragResizeInputListener.shouldHandleEvent(motionEvent, point);
        }
        return false;
    }

    public final void showResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        getOrCreateResizeVeil().showVeil(transaction, getTaskSurface(), rect, getTaskInfo(), false);
    }

    public final void updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge disabledEdge, boolean z) {
        SurfaceControl decorationContainerSurface;
        this.disabledResizingEdge = disabledEdge;
        if (z || (decorationContainerSurface = getDecorationContainerSurface()) == null) {
            return;
        }
        updateDragResizeListenerIfNeeded(decorationContainerSurface);
    }

    public final void updateResizeVeil(Rect rect) {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil != null) {
            resizeVeil.updateResizeVeil(rect);
        }
    }

    public final void updateResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        ResizeVeil resizeVeil = this.resizeVeil;
        if (resizeVeil != null) {
            resizeVeil.updateResizeVeil(transaction, rect);
        }
    }

    public final void showResizeVeil(Rect rect) {
        getOrCreateResizeVeil().showVeil(getTaskSurface(), rect, getTaskInfo());
    }

    private final boolean shouldShowCaption(ActivityManager.RunningTaskInfo runningTaskInfo, CaptionController.CaptionType captionType) {
        if (captionType == CaptionController.CaptionType.NO_CAPTION) {
            return false;
        }
        if (this.isDragging || isStatusBarVisible()) {
            return true;
        }
        if (getInFullImmersive() || TaskInfoKt.isFullscreen(runningTaskInfo)) {
            return false;
        }
        runningTaskInfo.isFreeform();
        return true;
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, null, null, null, null, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 222, null);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, function0, null, null, null, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 220, null);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, function0, function02, null, null, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 216, null);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, Function0 function03, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, function0, function02, function03, null, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 208, null);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, Function0 function03, Function0 function04, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, function0, function02, function03, function04, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 192, null);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, Function0 function03, Function0 function04, LockTaskChangeListener lockTaskChangeListener, AppHeaderViewHolder.Factory factory, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory2) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper, function0, function02, function03, function04, lockTaskChangeListener, factory, null, pinnedLayerController, desktopTasksController, factory2, 0, 128, null);
    }

    public /* synthetic */ DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, Handler handler, ShellExecutor shellExecutor, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, ShellExecutor shellExecutor2, CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, WindowManagerWrapper windowManagerWrapper, Function0 function0, Function0 function02, Function0 function03, Function0 function04, LockTaskChangeListener lockTaskChangeListener, AppHeaderViewHolder.Factory factory, FullscreenHeaderViewHolder.Factory factory2, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Context context3;
        WindowManagerWrapper windowManagerWrapper2;
        Function0 function05;
        Function0 function06;
        Function0 function07;
        Function0 function08;
        if ((i2 & 1) != 0) {
            context3 = context;
            windowManagerWrapper2 = new WindowManagerWrapper((WindowManager) context3.getSystemService(WindowManager.class));
        } else {
            context3 = context;
            windowManagerWrapper2 = windowManagerWrapper;
        }
        if ((i2 & 2) != 0) {
            final int i3 = 0;
            function05 = new Function0() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            return DefaultWindowDecoration._init_$lambda$0();
                        case 1:
                            return DefaultWindowDecoration._init_$lambda$1();
                        case 2:
                            return DefaultWindowDecoration._init_$lambda$2();
                        default:
                            return DefaultWindowDecoration._init_$lambda$3();
                    }
                }
            };
        } else {
            function05 = function0;
        }
        if ((i2 & 4) != 0) {
            final int i4 = 1;
            function06 = new Function0() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            return DefaultWindowDecoration._init_$lambda$0();
                        case 1:
                            return DefaultWindowDecoration._init_$lambda$1();
                        case 2:
                            return DefaultWindowDecoration._init_$lambda$2();
                        default:
                            return DefaultWindowDecoration._init_$lambda$3();
                    }
                }
            };
        } else {
            function06 = function02;
        }
        if ((i2 & 8) != 0) {
            final int i5 = 2;
            function07 = new Function0() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i5) {
                        case 0:
                            return DefaultWindowDecoration._init_$lambda$0();
                        case 1:
                            return DefaultWindowDecoration._init_$lambda$1();
                        case 2:
                            return DefaultWindowDecoration._init_$lambda$2();
                        default:
                            return DefaultWindowDecoration._init_$lambda$3();
                    }
                }
            };
        } else {
            function07 = function03;
        }
        if ((i2 & 16) != 0) {
            final int i6 = 3;
            function08 = new Function0() { // from class: com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i6) {
                        case 0:
                            return DefaultWindowDecoration._init_$lambda$0();
                        case 1:
                            return DefaultWindowDecoration._init_$lambda$1();
                        case 2:
                            return DefaultWindowDecoration._init_$lambda$2();
                        default:
                            return DefaultWindowDecoration._init_$lambda$3();
                    }
                }
            };
        } else {
            function08 = function04;
        }
        this(runningTaskInfo, surfaceControl, context3, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, windowManagerWrapper2, function05, function06, function07, function08, lockTaskChangeListener, (i2 & 64) != 0 ? new AppHeaderViewHolder.DefaultFactory() : factory, (i2 & 128) != 0 ? new FullscreenHeaderViewHolder.DefaultFactory() : factory2, pinnedLayerController, desktopTasksController, factory3);
    }

    public DefaultWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Context context, Context context2, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, SplitScreenController splitScreenController, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, @ShellMainThread Handler handler, @ShellMainThread ShellExecutor shellExecutor, @ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, @ShellMainThreadImmediate CoroutineScope coroutineScope2, @ShellBackgroundThread ShellExecutor shellExecutor2, @ShellBackgroundThread CoroutineScope coroutineScope3, Transitions transitions, Choreographer choreographer, SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, DesktopConfig desktopConfig, WindowDecorationActions windowDecorationActions, AppToWebRepository appToWebRepository, CaptionVisibilityHelper captionVisibilityHelper, FocusTransitionObserver focusTransitionObserver, PerDisplayRecentsTransitionStateListener perDisplayRecentsTransitionStateListener, LockTaskChangeListener lockTaskChangeListener, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController, DecorThemeUtil.Factory factory) {
        this(runningTaskInfo, surfaceControl, context, context2, displayController, windowDecorTaskResourceLoader, splitScreenController, desktopUserRepositories, shellTaskOrganizer, handler, shellExecutor, mainCoroutineDispatcher, coroutineScope, coroutineScope2, shellExecutor2, coroutineScope3, transitions, choreographer, syncTransactionQueue, rootTaskDisplayAreaOrganizer, windowDecorViewHostSupplier, multiInstanceHelper, windowDecorCaptionRepository, desktopModeUiEventLogger, desktopModeCompatPolicy, desktopState, desktopConfig, windowDecorationActions, appToWebRepository, captionVisibilityHelper, focusTransitionObserver, perDisplayRecentsTransitionStateListener, null, null, null, null, null, lockTaskChangeListener, null, null, pinnedLayerController, desktopTasksController, factory, 0, 223, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // com.android.wm.shell.windowdecor.WindowDecoration2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void relayout(android.app.ActivityManager.RunningTaskInfo r12, boolean r13, android.graphics.Region r14) {
        /*
            r11 = this;
            kotlin.jvm.functions.Function0 r0 = r11.surfaceControlTransactionSupplier
            java.lang.Object r0 = r0.invoke()
            r3 = r0
            android.view.SurfaceControl$Transaction r3 = (android.view.SurfaceControl.Transaction) r3
            boolean r0 = r11.isFluidResizingApp()
            if (r0 == 0) goto L1e
            com.android.wm.shell.windowdecor.TaskDragResizer r0 = r11.getTaskDragResizer()
            if (r0 == 0) goto L1e
            boolean r0 = r0.isResizingOrAnimating()
            r1 = 1
            if (r0 != r1) goto L1e
        L1c:
            r6 = r1
            goto L20
        L1e:
            r1 = 0
            goto L1c
        L20:
            boolean r5 = r12.isFreeform()
            r9 = 0
            android.view.SurfaceControl r10 = r11.getTaskSurface()
            r4 = r3
            r1 = r11
            r2 = r12
            r7 = r13
            r8 = r14
            r1.relayout(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r5 != 0) goto L36
            r3.apply()
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DefaultWindowDecoration.relayout(android.app.ActivityManager$RunningTaskInfo, boolean, android.graphics.Region):void");
    }
}
