package com.android.wm.shell.windowdecor.viewholder;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.input.InputManager;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.InsetsFlags;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLog;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.HandleMenuController;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.WindowManagerWrapper;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.extension.AnyKt;
import com.android.wm.shell.windowdecor.extension.ViewKt;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppHandleViewHolder extends WindowDecorationViewHolder<HandleData> {
    private static final long CLICK_DELAY = 500;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AppHandleViewHolder";
    private final AppHandleAnimator animator;
    private final ImageButton captionHandle;
    private final WindowDecorLinearLayout captionView;
    private final Context context;
    private final DecorThemeUtil decorThemeUtil;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final DesktopTasksController desktopTasksController;
    private final FocusTransitionObserver focusTransitionObserver;
    private final HandleMenuController handleMenuController;
    private final Handler handler;
    private final InputManager inputManager;
    private final PinnedLayerController pinnedLayerController;
    private final View rootView;
    private final boolean shouldAddStatusBarInputLayer;
    private AdditionalSystemViewContainer statusBarInputLayer;
    private boolean statusBarInputLayerExists;
    private ActivityManager.RunningTaskInfo taskInfo;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public final AppHandleViewHolder create(View view, Context context, WindowDecorationActions windowDecorationActions, View.OnTouchListener onTouchListener, WindowManagerWrapper windowManagerWrapper, Handler handler, DesktopModeUiEventLogger desktopModeUiEventLogger, HandleMenuController handleMenuController, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController) {
            return new AppHandleViewHolder(view, context, windowDecorationActions, onTouchListener, windowManagerWrapper, handler, desktopModeUiEventLogger, handleMenuController, focusTransitionObserver, pinnedLayerController, desktopTasksController);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HandleData extends WindowDecorationViewHolder.Data {
        private final int height;
        private final boolean isCaptionVisible;
        private final Point position;
        private final boolean showInputLayer;
        private final ActivityManager.RunningTaskInfo taskInfo;
        private final int width;

        public HandleData(ActivityManager.RunningTaskInfo runningTaskInfo, Point point, int i, int i2, boolean z, boolean z2) {
            this.taskInfo = runningTaskInfo;
            this.position = point;
            this.width = i;
            this.height = i2;
            this.showInputLayer = z;
            this.isCaptionVisible = z2;
        }

        public static /* synthetic */ HandleData copy$default(HandleData handleData, ActivityManager.RunningTaskInfo runningTaskInfo, Point point, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                runningTaskInfo = handleData.taskInfo;
            }
            if ((i3 & 2) != 0) {
                point = handleData.position;
            }
            if ((i3 & 4) != 0) {
                i = handleData.width;
            }
            if ((i3 & 8) != 0) {
                i2 = handleData.height;
            }
            if ((i3 & 16) != 0) {
                z = handleData.showInputLayer;
            }
            if ((i3 & 32) != 0) {
                z2 = handleData.isCaptionVisible;
            }
            boolean z3 = z;
            boolean z4 = z2;
            return handleData.copy(runningTaskInfo, point, i, i2, z3, z4);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.taskInfo;
        }

        public final Point component2() {
            return this.position;
        }

        public final int component3() {
            return this.width;
        }

        public final int component4() {
            return this.height;
        }

        public final boolean component5() {
            return this.showInputLayer;
        }

        public final boolean component6() {
            return this.isCaptionVisible;
        }

        public final HandleData copy(ActivityManager.RunningTaskInfo runningTaskInfo, Point point, int i, int i2, boolean z, boolean z2) {
            return new HandleData(runningTaskInfo, point, i, i2, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HandleData)) {
                return false;
            }
            HandleData handleData = (HandleData) obj;
            return Intrinsics.areEqual(this.taskInfo, handleData.taskInfo) && Intrinsics.areEqual(this.position, handleData.position) && this.width == handleData.width && this.height == handleData.height && this.showInputLayer == handleData.showInputLayer && this.isCaptionVisible == handleData.isCaptionVisible;
        }

        public final int getHeight() {
            return this.height;
        }

        public final Point getPosition() {
            return this.position;
        }

        public final boolean getShowInputLayer() {
            return this.showInputLayer;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final int getWidth() {
            return this.width;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCaptionVisible) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.height, MonoSpline$$ExternalSyntheticOutline0.m(this.width, (this.position.hashCode() + (this.taskInfo.hashCode() * 31)) * 31, 31), 31), 31, this.showInputLayer);
        }

        public final boolean isCaptionVisible() {
            return this.isCaptionVisible;
        }

        public String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            Point point = this.position;
            int i = this.width;
            int i2 = this.height;
            boolean z = this.showInputLayer;
            boolean z2 = this.isCaptionVisible;
            StringBuilder sb = new StringBuilder("HandleData(taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", position=");
            sb.append(point);
            sb.append(", width=");
            RectList$$ExternalSyntheticOutline0.m(i, i2, ", height=", ", showInputLayer=", sb);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isCaptionVisible=", ")", sb, z, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AppHandleViewHolder(View view, Context context, WindowDecorationActions windowDecorationActions, View.OnTouchListener onTouchListener, WindowManagerWrapper windowManagerWrapper, Handler handler, DesktopModeUiEventLogger desktopModeUiEventLogger, HandleMenuController handleMenuController, FocusTransitionObserver focusTransitionObserver, PinnedLayerController pinnedLayerController, DesktopTasksController desktopTasksController) throws Resources.NotFoundException {
        this.context = context;
        this.windowManagerWrapper = windowManagerWrapper;
        this.handler = handler;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.handleMenuController = handleMenuController;
        this.focusTransitionObserver = focusTransitionObserver;
        this.pinnedLayerController = pinnedLayerController;
        this.desktopTasksController = desktopTasksController;
        if (view == null) {
            if (!DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
                Path$$ExternalSyntheticBUOutline0.m$1("App Handle root view should not be null");
                throw null;
            }
            view = (WindowDecorLinearLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_app_handle, (ViewGroup) null);
        }
        this.rootView = view;
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) getRootView().requireViewById(R.id.desktop_mode_caption);
        this.captionView = windowDecorLinearLayout;
        ImageButton imageButton = (ImageButton) getRootView().requireViewById(R.id.caption_handle);
        this.captionHandle = imageButton;
        this.inputManager = (InputManager) context.getSystemService(InputManager.class);
        this.decorThemeUtil = new DecorThemeUtil(context);
        this.animator = new AppHandleAnimator(getRootView(), imageButton);
        boolean z = context.getResources().getBoolean(R.bool.config_removeStatusBarInputLayer);
        this.shouldAddStatusBarInputLayer = !z;
        windowDecorLinearLayout.setOnTouchListener(onTouchListener);
        AppHandleViewHolder$$ExternalSyntheticLambda0 appHandleViewHolder$$ExternalSyntheticLambda0 = new AppHandleViewHolder$$ExternalSyntheticLambda0();
        appHandleViewHolder$$ExternalSyntheticLambda0.f$0 = this;
        appHandleViewHolder$$ExternalSyntheticLambda0.f$1 = windowDecorationActions;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton, 500L, appHandleViewHolder$$ExternalSyntheticLambda0);
        imageButton.setOnTouchListener(onTouchListener);
        if (z) {
            ViewCompat.replaceAccessibilityAction(imageButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, context.getString(R.string.app_handle_chip_accessibility_announce), null);
        } else {
            imageButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.2
                @Override // android.view.View.AccessibilityDelegate
                public void sendAccessibilityEvent(View view2, int i) {
                    AdditionalSystemViewContainer additionalSystemViewContainer;
                    View view3;
                    if ((i != 128 && i != 256) || (additionalSystemViewContainer = AppHandleViewHolder.this.statusBarInputLayer) == null || (view3 = additionalSystemViewContainer.getView()) == null) {
                        return;
                    }
                    view3.sendAccessibilityEvent(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(AppHandleViewHolder appHandleViewHolder, WindowDecorationActions windowDecorationActions, View view) {
        DesktopModeUiEventLogger desktopModeUiEventLogger = appHandleViewHolder.desktopModeUiEventLogger;
        ActivityManager.RunningTaskInfo runningTaskInfo = appHandleViewHolder.taskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_TAP);
        ActivityManager.RunningTaskInfo runningTaskInfo2 = appHandleViewHolder.taskInfo;
        windowDecorationActions.onOpenHandleMenu((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId);
        return Unit.INSTANCE;
    }

    private final void bindData(ActivityManager.RunningTaskInfo runningTaskInfo, final Point point, final int i, final int i2, boolean z, boolean z2) {
        setVisibility(z2);
        if (DesktopExperienceFlags.ENABLE_REENABLE_APP_HANDLE_COLOR_ANIMATIONS.isTrue()) {
            this.animator.animateColorChange(getCaptionHandleBarColor(runningTaskInfo));
        } else {
            this.captionHandle.setImageTintList(ColorStateList.valueOf(getCaptionHandleBarColor(runningTaskInfo)));
        }
        this.taskInfo = runningTaskInfo;
        if (this.shouldAddStatusBarInputLayer) {
            if (point.y >= SystemBarUtils.getStatusBarHeight(this.context) || !z) {
                disposeStatusBarInputLayer();
            } else if (this.statusBarInputLayerExists) {
                this.handler.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.bindData.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppHandleViewHolder.this.updateStatusBarInputLayer(point);
                    }
                });
            } else {
                this.statusBarInputLayerExists = true;
                this.handler.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.bindData.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppHandleViewHolder.this.createStatusBarInputLayer(point, i, i2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createStatusBarInputLayer(Point point, int i, int i2) {
        WindowManager.LayoutParams lp;
        if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            boolean zEnableBubbleToFullscreen = BubbleFlagHelper.enableBubbleToFullscreen();
            Context context = this.context;
            WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            if (runningTaskInfo == null) {
                runningTaskInfo = null;
            }
            AdditionalSystemViewContainer additionalSystemViewContainer = new AdditionalSystemViewContainer(context, windowManagerWrapper, runningTaskInfo.taskId, point.x, point.y, i, i2, 8, zEnableBubbleToFullscreen);
            this.statusBarInputLayer = additionalSystemViewContainer;
            View view = additionalSystemViewContainer.getView();
            if (view == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unable to find statusBarInputLayer View");
                return;
            }
            AdditionalSystemViewContainer additionalSystemViewContainer2 = this.statusBarInputLayer;
            if (additionalSystemViewContainer2 == null || (lp = additionalSystemViewContainer2.getLp()) == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Unable to find statusBarInputLayer LayoutParams");
                return;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
            lp.setTitle("Handle Input Layer of task " + (runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId);
            lp.setTrustedOverlay();
            lp.inputFeatures = 4;
            view.setOnHoverListener(new View.OnHoverListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.createStatusBarInputLayer.1
                @Override // android.view.View.OnHoverListener
                public final boolean onHover(View view2, MotionEvent motionEvent) {
                    return AppHandleViewHolder.this.getCaptionHandle().onHoverEvent(motionEvent);
                }
            });
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.createStatusBarInputLayer.2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() == 0) {
                        AppHandleViewHolder.this.inputManager.pilferPointers(view2.getViewRootImpl().getInputToken());
                    }
                    AppHandleViewHolder.this.getCaptionHandle().dispatchTouchEvent(motionEvent);
                    return true;
                }
            });
            setupAppHandleA11y(view);
            this.windowManagerWrapper.updateViewLayout(view, lp);
        }
    }

    private final int getCaptionHandleBarColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zShouldUseLightCaptionColors = shouldUseLightCaptionColors(runningTaskInfo);
        Context context = this.context;
        return zShouldUseLightCaptionColors ? context.getColor(R.color.desktop_mode_caption_handle_bar_light) : context.getColor(R.color.desktop_mode_caption_handle_bar_dark);
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void setVisibility(boolean z) {
        this.animator.animateVisibilityChange(z);
    }

    private final void setupAppHandleA11y(View view) {
        view.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.setupAppHandleA11y.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                view2.setClickable(true);
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view2, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view2, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 32768) {
                    accessibilityEvent.getText().add(AppHandleViewHolder.this.getCaptionHandle().getContentDescription());
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger = AppHandleViewHolder.this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = AppHandleViewHolder.this.taskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_OPENED);
                    AppHandleViewHolder.this.getCaptionHandle().performClick();
                }
                return super.performAccessibilityAction(view2, i, bundle);
            }
        });
        ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, this.context.getString(R.string.app_handle_chip_accessibility_announce), null);
    }

    private final boolean shouldUseLightCaptionColors(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription == null) {
            logD("color calculation: using light color, reason: null description", new Object[0]);
            return false;
        }
        if (taskDescription.getSystemBarsAppearance() != 0) {
            boolean z = (taskDescription.getSystemBarsAppearance() & 8) == 0;
            logD("color calculation: using %s color, reason: systemBarsAppearance=%s", z ? "light" : "dark", ViewDebug.flagsToString(InsetsFlags.class, "appearance", taskDescription.getSystemBarsAppearance()));
            return z;
        }
        int backgroundColor = taskDescription.getBackgroundColor();
        int i = WhenMappings.$EnumSwitchMapping$0[this.decorThemeUtil.getAppTheme(taskDescription).ordinal()];
        if (i == 1) {
            logD("color calculation: using light color, reason: light app theme (bgColor=%d)", Integer.valueOf(backgroundColor));
            return false;
        }
        if (i == 2) {
            logD("color calculation: using dark color, reason: dark app theme (bgColor=%d)", Integer.valueOf(backgroundColor));
            return true;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatusBarInputLayer(Point point) {
        AdditionalSystemViewContainer additionalSystemViewContainer = this.statusBarInputLayer;
        if (additionalSystemViewContainer != null) {
            additionalSystemViewContainer.setPosition(new SurfaceControl.Transaction(), point.x, point.y);
        }
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder, java.lang.AutoCloseable
    public void close() {
        this.animator.cancel();
    }

    public final void disposeStatusBarInputLayer() {
        View view;
        if (this.statusBarInputLayerExists && this.shouldAddStatusBarInputLayer) {
            this.statusBarInputLayerExists = false;
            AdditionalSystemViewContainer additionalSystemViewContainer = this.statusBarInputLayer;
            if (additionalSystemViewContainer != null && (view = additionalSystemViewContainer.getView()) != null) {
                view.setOnTouchListener(null);
            }
            this.handler.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder.disposeStatusBarInputLayer.1
                @Override // java.lang.Runnable
                public final void run() {
                    AdditionalSystemViewContainer additionalSystemViewContainer2 = AppHandleViewHolder.this.statusBarInputLayer;
                    if (additionalSystemViewContainer2 != null) {
                        additionalSystemViewContainer2.releaseView();
                    }
                    AppHandleViewHolder.this.statusBarInputLayer = null;
                }
            });
        }
    }

    @VisibleForTesting
    public final ValueAnimator getAnimator() {
        return this.animator.getAnimator();
    }

    public final ImageButton getCaptionHandle() {
        return this.captionHandle;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public View getRootView() {
        return this.rootView;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuClosed() {
        this.animator.animateCaptionHandleAlpha(0.0f, 1.0f);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuOpened() {
        this.animator.animateCaptionHandleAlpha(1.0f, 0.0f);
    }

    public final void setHandleHovered(boolean z) {
        this.captionHandle.setHovered(z);
    }

    public final void setHandlePressed(boolean z) {
        this.captionHandle.setPressed(z);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void setTaskFocusState(boolean z) {
        ((WindowDecorLinearLayout) getRootView()).setTaskFocusState(z);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("AppHandleViewHolder(rootView=", HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(getRootView()), HexFormat.Companion.getDefault()), ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void bindData(HandleData handleData) {
        bindData(handleData.getTaskInfo(), handleData.getPosition(), handleData.getWidth(), handleData.getHeight(), handleData.getShowInputLayer(), handleData.isCaptionVisible());
    }
}
