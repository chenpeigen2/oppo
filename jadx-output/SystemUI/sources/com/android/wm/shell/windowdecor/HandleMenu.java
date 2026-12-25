package com.android.wm.shell.windowdecor;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.InputTransferToken;
import android.window.SurfaceSyncGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.gamecontrols.GameControlsHelper;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.windowdecor.WindowDecoration2;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewHostViewContainer;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DesktopMenuPositionUtilityKt;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HandleMenu {
    public static final Companion Companion = new Companion(null);
    private static final boolean SHOULD_SHOW_SCREENSHOT_BUTTON = false;
    private static final String TAG = "HandleMenu";
    private final AppToWebData appToWebData;
    private final int captionHeight;
    private final View captionView;
    private final int captionWidth;
    private final Context context;
    private final DecorThemeUtil.Factory decorThemeUtilFactory;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final Display display;
    private final Point globalMenuPosition;
    private final PointF handleMenuPosition;
    private HandleMenuView handleMenuView;
    private AdditionalViewContainer handleMenuViewContainer;
    private final int layoutResId;
    private Job loadAppInfoJob;
    private final CoroutineDispatcher mainDispatcher;
    private final CoroutineScope mainScope;
    private final int marginMenuPadding;
    private final int marginMenuTop;
    private final int menuHeight;
    private final int menuWidth;
    private final DesktopModeWindowDecoration parentDecor;
    private final SurfaceControl parentSurface;
    private final int pillTopMargin;
    private final boolean shouldShowChangeAspectRatioButton;
    private final boolean shouldShowDesktopModeButton;
    private final boolean shouldShowGameControlsButton;
    private final boolean shouldShowManageWindowsButton;
    private final boolean shouldShowNewWindowButton;
    private final boolean shouldShowRestartButton;
    private final boolean shouldShowWindowingPill;
    private final SplitScreenController splitScreenController;
    private final Function0 surfaceControlBuilderSupplier;
    private final Function0 surfaceControlTransactionSupplier;
    private final WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory;
    private final ActivityManager.RunningTaskInfo taskInfo;
    private final WindowDecorTaskResourceLoader taskResourceLoader;
    private final WindowDecorationActions windowDecorationActions;
    private final WindowManagerWrapper windowManagerWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppToWebData {
        private final boolean isBrowserApp;
        private final Intent openInAppOrBrowserIntent;

        public AppToWebData(boolean z, Intent intent) {
            this.isBrowserApp = z;
            this.openInAppOrBrowserIntent = intent;
        }

        public static /* synthetic */ AppToWebData copy$default(AppToWebData appToWebData, boolean z, Intent intent, int i, Object obj) {
            if ((i & 1) != 0) {
                z = appToWebData.isBrowserApp;
            }
            if ((i & 2) != 0) {
                intent = appToWebData.openInAppOrBrowserIntent;
            }
            return appToWebData.copy(z, intent);
        }

        public final boolean component1() {
            return this.isBrowserApp;
        }

        public final Intent component2() {
            return this.openInAppOrBrowserIntent;
        }

        public final AppToWebData copy(boolean z, Intent intent) {
            return new AppToWebData(z, intent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppToWebData)) {
                return false;
            }
            AppToWebData appToWebData = (AppToWebData) obj;
            return this.isBrowserApp == appToWebData.isBrowserApp && Intrinsics.areEqual(this.openInAppOrBrowserIntent, appToWebData.openInAppOrBrowserIntent);
        }

        public final Intent getOpenInAppOrBrowserIntent() {
            return this.openInAppOrBrowserIntent;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.isBrowserApp) * 31;
            Intent intent = this.openInAppOrBrowserIntent;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public final boolean isBrowserApp() {
            return this.isBrowserApp;
        }

        public String toString() {
            return "AppToWebData(isBrowserApp=" + this.isBrowserApp + ", openInAppOrBrowserIntent=" + this.openInAppOrBrowserIntent + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @SuppressLint({"ClickableViewAccessibility"})
    public final class HandleMenuView implements View.OnClickListener {
        private final HandleMenuAnimator animator;
        private final ImageView appIconView;
        private final View appInfoPill;
        private final MarqueedTextView appNameView;
        private final AppToWebData appToWebData;
        private final View captionView;
        private final HandleMenuActionButton changeAspectRatioBtn;
        private final HandleMenuImageButton collapseMenuButton;
        private final Context context;
        private final DecorThemeUtil decorThemeUtil;
        private final DecorThemeUtil.Factory decorThemeUtilFactory;
        private final DesktopModeUiEventLogger desktopModeUiEventLogger;
        private final HandleMenuActionButton gameControlsBtn;
        private final int handleMenuCornerRadius;
        private final DrawableInsets iconButtonDrawableInsetsBase;
        private final DrawableInsets iconButtonDrawableInsetsLeft;
        private final DrawableInsets iconButtonDrawableInsetsRight;
        private final int iconButtonRippleRadius;
        private final int iconButtondrawableBaseInset;
        private final int iconButtondrawableShiftInset;
        private final HandleMenuActionButton manageWindowBtn;
        private final List<View> menuButtons;
        private final View moreActionsPill;
        private final HandleMenuActionButton newWindowBtn;
        private Function0 onCloseMenuClickListener;
        private Function0 onHandleMenuClicked;
        private Function0 onOpenByDefaultClickListener;
        private Function0 onOpenInAppOrBrowserClickListener;
        private Function0 onOutsideTouchListener;
        private final ImageButton openByDefaultBtn;
        private final HandleMenuActionButton openInAppOrBrowserBtn;
        private final View openInAppOrBrowserPill;
        private final HandleMenuActionButton restartBtn;
        private final View restartPill;
        private final ViewGroup rootView;
        private final HandleMenuActionButton screenshotBtn;
        private final boolean shouldShowBrowserPill;
        private final boolean shouldShowChangeAspectRatioButton;
        private final boolean shouldShowDesktopModeButton;
        private final boolean shouldShowGameControlsButton;
        private final boolean shouldShowManageWindowsButton;
        private final boolean shouldShowNewWindowButton;
        private final boolean shouldShowRestartButton;
        private final boolean shouldShowWindowingPill;
        private final SplitScreenController splitScreenController;
        private MenuStyle style;
        private ActivityManager.RunningTaskInfo taskInfo;
        private final WindowDecorationActions windowDecorationActions;
        private final WindowingPillView windowingPillView;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class MenuStyle {
            private final int backgroundColor;
            private final int textColor;

            public MenuStyle(int i, int i2) {
                this.backgroundColor = i;
                this.textColor = i2;
            }

            public static /* synthetic */ MenuStyle copy$default(MenuStyle menuStyle, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = menuStyle.backgroundColor;
                }
                if ((i3 & 2) != 0) {
                    i2 = menuStyle.textColor;
                }
                return menuStyle.copy(i, i2);
            }

            public final int component1() {
                return this.backgroundColor;
            }

            public final int component2() {
                return this.textColor;
            }

            public final MenuStyle copy(int i, int i2) {
                return new MenuStyle(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MenuStyle)) {
                    return false;
                }
                MenuStyle menuStyle = (MenuStyle) obj;
                return this.backgroundColor == menuStyle.backgroundColor && this.textColor == menuStyle.textColor;
            }

            public final int getBackgroundColor() {
                return this.backgroundColor;
            }

            public final int getTextColor() {
                return this.textColor;
            }

            public int hashCode() {
                return Integer.hashCode(this.textColor) + (Integer.hashCode(this.backgroundColor) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("MenuStyle(backgroundColor=", this.backgroundColor, this.textColor, ", textColor=", ")");
            }
        }

        public HandleMenuView(ActivityManager.RunningTaskInfo runningTaskInfo, Context context, WindowDecorationActions windowDecorationActions, DesktopModeUiEventLogger desktopModeUiEventLogger, int i, View view, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, AppToWebData appToWebData, SplitScreenController splitScreenController, DecorThemeUtil.Factory factory) throws Resources.NotFoundException {
            this.taskInfo = runningTaskInfo;
            this.context = context;
            this.windowDecorationActions = windowDecorationActions;
            this.desktopModeUiEventLogger = desktopModeUiEventLogger;
            this.captionView = view;
            this.shouldShowWindowingPill = z;
            this.shouldShowBrowserPill = z2;
            this.shouldShowNewWindowButton = z3;
            this.shouldShowManageWindowsButton = z4;
            this.shouldShowChangeAspectRatioButton = z5;
            this.shouldShowGameControlsButton = z6;
            this.shouldShowDesktopModeButton = z7;
            this.shouldShowRestartButton = z8;
            this.appToWebData = appToWebData;
            this.splitScreenController = splitScreenController;
            this.decorThemeUtilFactory = factory;
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_handle_menu, (ViewGroup) null);
            this.rootView = viewGroup;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_shift);
            this.iconButtondrawableShiftInset = dimensionPixelSize;
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_base);
            this.iconButtondrawableBaseInset = dimensionPixelSize2;
            this.iconButtonRippleRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_radius);
            this.handleMenuCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_corner_radius);
            this.iconButtonDrawableInsetsBase = new DrawableInsets(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            this.iconButtonDrawableInsetsLeft = new DrawableInsets(dimensionPixelSize, dimensionPixelSize2, 0, dimensionPixelSize2);
            this.iconButtonDrawableInsetsRight = new DrawableInsets(0, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
            View viewRequireViewById = viewGroup.requireViewById(R.id.app_info_pill);
            this.appInfoPill = viewRequireViewById;
            HandleMenuImageButton handleMenuImageButton = (HandleMenuImageButton) viewRequireViewById.requireViewById(R.id.collapse_menu_button);
            this.collapseMenuButton = handleMenuImageButton;
            this.appIconView = (ImageView) viewRequireViewById.requireViewById(R.id.application_icon);
            this.appNameView = (MarqueedTextView) viewRequireViewById.requireViewById(R.id.application_name);
            WindowingPillView windowingPillView = (WindowingPillView) viewGroup.requireViewById(R.id.windowing_pill);
            this.windowingPillView = windowingPillView;
            View viewRequireViewById2 = viewGroup.requireViewById(R.id.more_actions_pill);
            this.moreActionsPill = viewRequireViewById2;
            this.screenshotBtn = (HandleMenuActionButton) viewRequireViewById2.requireViewById(R.id.screenshot_button);
            HandleMenuActionButton handleMenuActionButton = (HandleMenuActionButton) viewRequireViewById2.requireViewById(R.id.new_window_button);
            this.newWindowBtn = handleMenuActionButton;
            HandleMenuActionButton handleMenuActionButton2 = (HandleMenuActionButton) viewRequireViewById2.requireViewById(R.id.manage_windows_button);
            this.manageWindowBtn = handleMenuActionButton2;
            HandleMenuActionButton handleMenuActionButton3 = (HandleMenuActionButton) viewRequireViewById2.requireViewById(R.id.change_aspect_ratio_button);
            this.changeAspectRatioBtn = handleMenuActionButton3;
            HandleMenuActionButton handleMenuActionButton4 = (HandleMenuActionButton) viewRequireViewById2.requireViewById(R.id.game_controls_button);
            this.gameControlsBtn = handleMenuActionButton4;
            View viewRequireViewById3 = viewGroup.requireViewById(R.id.handle_menu_restart_pill);
            this.restartPill = viewRequireViewById3;
            HandleMenuActionButton handleMenuActionButton5 = (HandleMenuActionButton) viewRequireViewById3.requireViewById(R.id.handle_menu_restart_button);
            this.restartBtn = handleMenuActionButton5;
            View viewRequireViewById4 = viewGroup.requireViewById(R.id.open_in_app_or_browser_pill);
            this.openInAppOrBrowserPill = viewRequireViewById4;
            HandleMenuActionButton handleMenuActionButton6 = (HandleMenuActionButton) viewRequireViewById4.requireViewById(R.id.open_in_app_or_browser_button);
            this.openInAppOrBrowserBtn = handleMenuActionButton6;
            ImageButton imageButton = (ImageButton) viewRequireViewById4.requireViewById(R.id.open_by_default_button);
            this.openByDefaultBtn = imageButton;
            List<View> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{handleMenuActionButton, handleMenuActionButton3, handleMenuActionButton4, handleMenuActionButton5, handleMenuActionButton2, handleMenuImageButton, imageButton, handleMenuActionButton6});
            this.menuButtons = listListOf;
            this.decorThemeUtil = factory.create(context);
            this.animator = new HandleMenuAnimator(context, viewGroup, i, i2);
            HandleMenu$$ExternalSyntheticLambda1 handleMenu$$ExternalSyntheticLambda1 = new HandleMenu$$ExternalSyntheticLambda1(1);
            handleMenu$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            windowingPillView.initialize(windowDecorationActions, desktopModeUiEventLogger, z7, handleMenu$$ExternalSyntheticLambda1);
            Iterator<T> it = listListOf.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(this);
            }
            this.rootView.setOnTouchListener(new View.OnTouchListener() { // from class: com.android.wm.shell.windowdecor.HandleMenu.HandleMenuView.3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() != 4) {
                        return true;
                    }
                    Function0 onOutsideTouchListener = HandleMenuView.this.getOnOutsideTouchListener();
                    if (onOutsideTouchListener == null) {
                        return false;
                    }
                    onOutsideTouchListener.invoke();
                    return false;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(HandleMenuView handleMenuView) {
            Function0 function0 = handleMenuView.onHandleMenuClicked;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        private final void bindAppInfoPill(MenuStyle menuStyle) {
            this.appInfoPill.getBackground().setTint(menuStyle.getBackgroundColor());
            HandleMenuImageButton handleMenuImageButton = this.collapseMenuButton;
            handleMenuImageButton.setImageTintList(ColorStateList.valueOf(menuStyle.getTextColor()));
            handleMenuImageButton.setTaskInfo(this.taskInfo);
            handleMenuImageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle.getTextColor(), this.iconButtonRippleRadius, this.iconButtonDrawableInsetsBase));
            this.appNameView.setTextColor(menuStyle.getTextColor());
            this.appNameView.startMarquee();
        }

        private final void bindMoreActionsPill(MenuStyle menuStyle) {
            DefaultConstructorMarker defaultConstructorMarker;
            Pair pair;
            Pair pair2;
            this.moreActionsPill.getBackground().setTint(menuStyle.getBackgroundColor());
            Pair[] pairArr = {TuplesKt.to(this.screenshotBtn, Boolean.FALSE), TuplesKt.to(this.newWindowBtn, Boolean.valueOf(this.shouldShowNewWindowButton)), TuplesKt.to(this.manageWindowBtn, Boolean.valueOf(this.shouldShowManageWindowsButton)), TuplesKt.to(this.changeAspectRatioBtn, Boolean.valueOf(this.shouldShowChangeAspectRatioButton)), TuplesKt.to(this.gameControlsBtn, Boolean.valueOf(this.shouldShowGameControlsButton)), TuplesKt.to(this.restartBtn, Boolean.valueOf(this.shouldShowRestartButton))};
            int i = 0;
            while (true) {
                defaultConstructorMarker = null;
                if (i >= 6) {
                    pair = null;
                    break;
                }
                pair = pairArr[i];
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    break;
                } else {
                    i++;
                }
            }
            HandleMenuActionButton handleMenuActionButton = pair != null ? (HandleMenuActionButton) pair.getFirst() : null;
            int i2 = 5;
            while (true) {
                int i3 = i2 - 1;
                pair2 = pairArr[i2];
                if (((Boolean) pair2.getSecond()).booleanValue()) {
                    break;
                }
                if (i3 < 0) {
                    pair2 = null;
                    break;
                }
                i2 = i3;
            }
            HandleMenuActionButton handleMenuActionButton2 = pair2 != null ? (HandleMenuActionButton) pair2.getFirst() : null;
            for (int i4 = 0; i4 < 6; i4++) {
                Pair pair3 = pairArr[i4];
                HandleMenuActionButton handleMenuActionButton3 = (HandleMenuActionButton) pair3.component1();
                boolean zBooleanValue = ((Boolean) pair3.component2()).booleanValue();
                float f = Intrinsics.areEqual(handleMenuActionButton3, handleMenuActionButton) ? this.handleMenuCornerRadius : 0.0f;
                float f2 = Intrinsics.areEqual(handleMenuActionButton3, handleMenuActionButton2) ? this.handleMenuCornerRadius : 0.0f;
                handleMenuActionButton3.setVisibility(!zBooleanValue ? 8 : 0);
                MarqueedTextView textView = handleMenuActionButton3.getTextView();
                textView.setTextColor(menuStyle.getTextColor());
                textView.startMarquee();
                handleMenuActionButton3.getIconView().setImageTintList(ColorStateList.valueOf(menuStyle.getTextColor()));
                handleMenuActionButton3.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle.getTextColor(), new float[]{f, f, f, f, f2, f2, f2, f2}, new DrawableInsets(i, i, 3, defaultConstructorMarker)));
            }
            this.restartPill.setVisibility(this.shouldShowRestartButton ? 0 : 8);
        }

        private final void bindOpenInAppOrBrowserPill(MenuStyle menuStyle) {
            View view = this.openInAppOrBrowserPill;
            int i = 0;
            view.setVisibility(!this.shouldShowBrowserPill ? 8 : 0);
            view.getBackground().setTint(menuStyle.getBackgroundColor());
            AppToWebData appToWebData = this.appToWebData;
            boolean z = true;
            String string = (appToWebData == null || !appToWebData.isBrowserApp()) ? getString(R.string.open_in_browser_text) : getString(R.string.open_in_app_text);
            HandleMenuActionButton handleMenuActionButton = this.openInAppOrBrowserBtn;
            handleMenuActionButton.setContentDescription(string);
            handleMenuActionButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle.getTextColor(), this.handleMenuCornerRadius, new DrawableInsets(i, i, 3, (DefaultConstructorMarker) null)));
            MarqueedTextView textView = handleMenuActionButton.getTextView();
            textView.setText(string);
            textView.setTextColor(menuStyle.getTextColor());
            textView.startMarquee();
            handleMenuActionButton.getIconView().setImageTintList(ColorStateList.valueOf(menuStyle.getTextColor()));
            ImageButton imageButton = this.openByDefaultBtn;
            AppToWebData appToWebData2 = this.appToWebData;
            if ((appToWebData2 == null || !appToWebData2.isBrowserApp()) && this.taskInfo.baseActivity != null) {
                z = false;
            }
            imageButton.setVisibility(z ? 8 : 0);
            imageButton.setImageTintList(ColorStateList.valueOf(menuStyle.getTextColor()));
            imageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle.getTextColor(), this.iconButtonRippleRadius, getIconButtonDrawableInsetEnd()));
        }

        private final MenuStyle calculateMenuStyle(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ColorScheme colorScheme = this.decorThemeUtil.getColorScheme(runningTaskInfo);
            return new MenuStyle(ColorKt.m3041toArgb8_81llA(colorScheme.m1190getSurfaceBright0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU()));
        }

        public static /* synthetic */ void getAppIconView$annotations() {
        }

        public static /* synthetic */ void getAppNameView$annotations() {
        }

        private final DrawableInsets getIconButtonDrawableInsetEnd() {
            return ContextUtils.isRtl(this.context) ? this.iconButtonDrawableInsetsLeft : this.iconButtonDrawableInsetsRight;
        }

        private final DrawableInsets getIconButtonDrawableInsetStart() {
            return ContextUtils.isRtl(this.context) ? this.iconButtonDrawableInsetsRight : this.iconButtonDrawableInsetsLeft;
        }

        private final String getString(int i) {
            return this.context.getResources().getString(i);
        }

        public static /* synthetic */ void getWindowingPillView$annotations() {
        }

        private final boolean pointInView(View view, float f, float f2) {
            return view != null && ((float) view.getLeft()) <= f && ((float) view.getRight()) >= f && ((float) view.getTop()) <= f2 && ((float) view.getBottom()) >= f2;
        }

        public final void animateCloseMenu(Function0 function0) {
            if (TaskInfoKt.isFullscreen(this.taskInfo) || TaskInfoKt.isMultiWindow(this.taskInfo)) {
                this.animator.animateCollapseIntoHandleClose(this.captionView, function0);
            } else {
                this.animator.animateCollapseIntoHeaderClose(this.captionView, function0);
            }
        }

        public final void animateOpenMenu() {
            if (TaskInfoKt.isFullscreen(this.taskInfo) || TaskInfoKt.isMultiWindow(this.taskInfo)) {
                this.animator.animateCaptionHandleExpandToOpen(this.captionView);
            } else {
                this.animator.animateCaptionHeaderExpandToOpen(this.captionView);
            }
        }

        public final void bind(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
            this.taskInfo = runningTaskInfo;
            MenuStyle menuStyleCalculateMenuStyle = calculateMenuStyle(runningTaskInfo);
            this.style = menuStyleCalculateMenuStyle;
            if (menuStyleCalculateMenuStyle == null) {
                menuStyleCalculateMenuStyle = null;
            }
            bindAppInfoPill(menuStyleCalculateMenuStyle);
            this.windowingPillView.setVisibility(!this.shouldShowWindowingPill ? 8 : 0);
            if (this.shouldShowWindowingPill) {
                this.windowingPillView.bind(runningTaskInfo, this.splitScreenController.isTaskInSplitScreen(runningTaskInfo.taskId));
            }
            this.moreActionsPill.setVisibility(z ? 0 : 8);
            if (z) {
                MenuStyle menuStyle = this.style;
                if (menuStyle == null) {
                    menuStyle = null;
                }
                bindMoreActionsPill(menuStyle);
            }
            MenuStyle menuStyle2 = this.style;
            bindOpenInAppOrBrowserPill(menuStyle2 != null ? menuStyle2 : null);
        }

        public final void checkMotionEvent(MotionEvent motionEvent, PointF pointF) {
            boolean zPointInView = pointInView(this.collapseMenuButton, pointF.x, pointF.y);
            int actionMasked = motionEvent.getActionMasked();
            boolean z = false;
            this.collapseMenuButton.setHovered(zPointInView && actionMasked != 1);
            HandleMenuImageButton handleMenuImageButton = this.collapseMenuButton;
            if (zPointInView && actionMasked == 0) {
                z = true;
            }
            handleMenuImageButton.setPressed(z);
            if (actionMasked == 1 && zPointInView) {
                this.collapseMenuButton.performClick();
            }
        }

        public final ImageView getAppIconView() {
            return this.appIconView;
        }

        public final MarqueedTextView getAppNameView() {
            return this.appNameView;
        }

        public final int getIconButtondrawableBaseInset() {
            return this.iconButtondrawableBaseInset;
        }

        public final int getIconButtondrawableShiftInset() {
            return this.iconButtondrawableShiftInset;
        }

        public final Function0 getOnCloseMenuClickListener() {
            return this.onCloseMenuClickListener;
        }

        public final Function0 getOnHandleMenuClicked() {
            return this.onHandleMenuClicked;
        }

        public final Function0 getOnOpenByDefaultClickListener() {
            return this.onOpenByDefaultClickListener;
        }

        public final Function0 getOnOpenInAppOrBrowserClickListener() {
            return this.onOpenInAppOrBrowserClickListener;
        }

        public final Function0 getOnOutsideTouchListener() {
            return this.onOutsideTouchListener;
        }

        public final ViewGroup getRootView() {
            return this.rootView;
        }

        public final WindowingPillView getWindowingPillView() {
            return this.windowingPillView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Function0 function0;
            int id = view.getId();
            if (id == R.id.new_window_button) {
                this.windowDecorationActions.onNewWindow(this.taskInfo.taskId);
            } else if (id == R.id.change_aspect_ratio_button) {
                this.windowDecorationActions.onChangeAspectRatio(this.taskInfo);
            } else if (id == R.id.game_controls_button) {
                this.windowDecorationActions.onLaunchGameControls(this.taskInfo);
            } else if (id == R.id.handle_menu_restart_button) {
                this.windowDecorationActions.onRestart(this.taskInfo.taskId);
            } else if (id == R.id.manage_windows_button) {
                this.windowDecorationActions.onManageWindows(this.taskInfo.taskId);
            } else if (id == R.id.collapse_menu_button) {
                Function0 function02 = this.onCloseMenuClickListener;
                if (function02 != null) {
                    function02.invoke();
                }
            } else if (id == R.id.open_by_default_button) {
                Function0 function03 = this.onOpenByDefaultClickListener;
                if (function03 != null) {
                    function03.invoke();
                }
            } else if (id == R.id.open_in_app_or_browser_button && (function0 = this.onOpenInAppOrBrowserClickListener) != null) {
                function0.invoke();
            }
            Function0 function04 = this.onHandleMenuClicked;
            if (function04 != null) {
                function04.invoke();
            }
        }

        public final void setAppIcon(Bitmap bitmap) {
            this.appIconView.setImageBitmap(bitmap);
        }

        public final void setAppName(CharSequence charSequence) {
            this.appNameView.setText(charSequence);
        }

        public final void setOnCloseMenuClickListener(Function0 function0) {
            this.onCloseMenuClickListener = function0;
        }

        public final void setOnHandleMenuClicked(Function0 function0) {
            this.onHandleMenuClicked = function0;
        }

        public final void setOnOpenByDefaultClickListener(Function0 function0) {
            this.onOpenByDefaultClickListener = function0;
        }

        public final void setOnOpenInAppOrBrowserClickListener(Function0 function0) {
            this.onOpenInAppOrBrowserClickListener = function0;
        }

        public final void setOnOutsideTouchListener(Function0 function0) {
            this.onOutsideTouchListener = function0;
        }

        public final void updateSplitScreenButtonOrientation(Configuration configuration) {
            if (this.shouldShowWindowingPill) {
                this.windowingPillView.updateSplitScreenButtonOrientation(configuration);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.HandleMenu$createHandleMenu$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ HandleMenuView $handleMenuView;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HandleMenuView handleMenuView, Continuation continuation) {
            super(2, continuation);
            this.$handleMenuView = handleMenuView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = HandleMenu.this.new AnonymousClass1(this.$handleMenuView, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = HandleMenu.this.taskResourceLoader;
                ActivityManager.RunningTaskInfo runningTaskInfo = HandleMenu.this.taskInfo;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                obj = windowDecorTaskResourceLoader.getNameAndHeaderIcon(runningTaskInfo, (Continuation) this);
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
            this.$handleMenuView.setAppName(charSequence);
            this.$handleMenuView.setAppIcon(bitmap);
            return Unit.INSTANCE;
        }
    }

    private HandleMenu(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory, DecorThemeUtil.Factory factory) {
        this.mainDispatcher = coroutineDispatcher;
        this.mainScope = coroutineScope;
        this.context = context;
        this.taskInfo = runningTaskInfo;
        this.parentSurface = surfaceControl;
        this.display = display;
        this.parentDecor = desktopModeWindowDecoration;
        this.windowManagerWrapper = windowManagerWrapper;
        this.windowDecorationActions = windowDecorationActions;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.layoutResId = i;
        this.splitScreenController = splitScreenController;
        this.shouldShowWindowingPill = z;
        this.shouldShowNewWindowButton = z2;
        this.shouldShowManageWindowsButton = z3;
        this.shouldShowChangeAspectRatioButton = z4;
        this.shouldShowGameControlsButton = z5;
        this.shouldShowDesktopModeButton = z6;
        this.shouldShowRestartButton = z7;
        this.appToWebData = appToWebData;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.captionView = view;
        this.captionWidth = i2;
        this.captionHeight = i3;
        this.surfaceControlBuilderSupplier = function0;
        this.surfaceControlTransactionSupplier = function02;
        this.surfaceControlViewHostFactory = surfaceControlViewHostFactory;
        this.decorThemeUtilFactory = factory;
        this.pillTopMargin = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_pill_spacing_margin);
        this.menuWidth = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_width);
        this.menuHeight = getHandleMenuHeight();
        this.marginMenuTop = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_margin_top);
        this.marginMenuPadding = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_padding_left_bottom_right);
        this.handleMenuPosition = new PointF();
        this.globalMenuPosition = new Point();
        updateHandleMenuPillPositions(i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit close$lambda$8(HandleMenu handleMenu) {
        AdditionalViewContainer additionalViewContainer = handleMenu.handleMenuViewContainer;
        if (additionalViewContainer != null) {
            additionalViewContainer.releaseView();
        }
        handleMenu.handleMenuViewContainer = null;
        return Unit.INSTANCE;
    }

    private final AdditionalViewHostViewContainer createAdditionalViewHostViewContainer(View view, SurfaceControl.Transaction transaction, int i, int i2, int i3, int i4, int i5) {
        SurfaceControl surfaceControlBuild = ((SurfaceControl.Builder) this.surfaceControlBuilderSupplier.invoke()).setName("Handle menu of Task=" + this.taskInfo.taskId).setContainerLayer().setParent(this.parentSurface).setCallsite("HandleMenu.createAdditionalViewHostViewContainer").build();
        transaction.setPosition(surfaceControlBuild, (float) i, (float) i2).setWindowCrop(surfaceControlBuild, i3, i4).show(surfaceControlBuild);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i3, i4, 2, i5, -2);
        layoutParams.setTitle("Handle menu of task=" + this.taskInfo.taskId);
        layoutParams.setTrustedOverlay();
        SurfaceControlViewHost surfaceControlViewHostCreate$default = WindowDecoration2.SurfaceControlViewHostFactory.create$default(this.surfaceControlViewHostFactory, this.context, this.display, new WindowlessWindowManager(this.taskInfo.configuration, surfaceControlBuild, (InputTransferToken) null), null, 8, null);
        surfaceControlViewHostCreate$default.setView(view, layoutParams);
        final Function0 function0 = this.surfaceControlTransactionSupplier;
        return new AdditionalViewHostViewContainer(surfaceControlBuild, surfaceControlViewHostCreate$default, new Supplier() { // from class: com.android.wm.shell.windowdecor.HandleMenu$sam$java_util_function_Supplier$0
            @Override // java.util.function.Supplier
            public final /* synthetic */ Object get() {
                return function0.invoke();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createHandleMenu(SurfaceControl.Transaction transaction, SurfaceSyncGroup surfaceSyncGroup, WindowDecorationActions windowDecorationActions, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z) {
        AdditionalViewContainer additionalViewContainerAddWindow;
        HandleMenuView handleMenuView = new HandleMenuView(this.taskInfo, this.context, windowDecorationActions, this.desktopModeUiEventLogger, this.menuWidth, this.captionView, this.captionHeight, this.shouldShowWindowingPill, getShouldShowBrowserPill(), this.shouldShowNewWindowButton, this.shouldShowManageWindowsButton, this.shouldShowChangeAspectRatioButton, this.shouldShowGameControlsButton, this.shouldShowDesktopModeButton, this.shouldShowRestartButton, this.appToWebData, this.splitScreenController, this.decorThemeUtilFactory);
        handleMenuView.bind(this.taskInfo, getShouldShowMoreActionsPill());
        HandleMenu$$ExternalSyntheticLambda0 handleMenu$$ExternalSyntheticLambda0 = new HandleMenu$$ExternalSyntheticLambda0();
        handleMenu$$ExternalSyntheticLambda0.f$0 = this;
        handleMenu$$ExternalSyntheticLambda0.f$1 = function1;
        handleMenu$$ExternalSyntheticLambda0.f$2 = function04;
        VarHandle.storeStoreFence();
        handleMenuView.setOnOpenInAppOrBrowserClickListener(handleMenu$$ExternalSyntheticLambda0);
        handleMenuView.setOnOpenByDefaultClickListener(function0);
        handleMenuView.setOnCloseMenuClickListener(function02);
        handleMenuView.setOnOutsideTouchListener(function03);
        handleMenuView.setOnHandleMenuClicked(function04);
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(handleMenuView, null), 3);
        PointF pointF = this.handleMenuPosition;
        int i = (int) pointF.x;
        int i2 = (int) pointF.y;
        if ((!this.taskInfo.isFreeform() && DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) || z) {
            WindowManagerWrapper windowManagerWrapper = this.windowManagerWrapper;
            int i3 = this.taskInfo.taskId;
            int i4 = this.menuWidth;
            int i5 = this.marginMenuPadding;
            additionalViewContainerAddWindow = new AdditionalSystemViewContainer(windowManagerWrapper, i3, i, i2, (i5 * 2) + i4, this.menuHeight + i5, 262152, z ? WindowInsets.Type.systemBars() : 0, BubbleFlagHelper.enableBubbleToFullscreen(), handleMenuView.getRootView());
        } else if (DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
            ViewGroup rootView = handleMenuView.getRootView();
            int i6 = this.menuWidth;
            int i7 = this.marginMenuPadding;
            additionalViewContainerAddWindow = createAdditionalViewHostViewContainer(rootView, transaction, i, i2, (i7 * 2) + i6, this.menuHeight + i7, 262152);
        } else {
            DesktopModeWindowDecoration desktopModeWindowDecoration = this.parentDecor;
            if (desktopModeWindowDecoration == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null parent decoration");
                return;
            }
            ViewGroup rootView2 = handleMenuView.getRootView();
            int i8 = this.menuWidth;
            int i9 = this.marginMenuPadding;
            additionalViewContainerAddWindow = desktopModeWindowDecoration.addWindow(rootView2, "Handle Menu", transaction, surfaceSyncGroup, i, i2, (i9 * 2) + i8, this.menuHeight + i9);
        }
        this.handleMenuViewContainer = additionalViewContainerAddWindow;
        this.handleMenuView = handleMenuView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createHandleMenu$lambda$3$lambda$2(HandleMenu handleMenu, Function1 function1, Function0 function0) {
        AppToWebData appToWebData = handleMenu.appToWebData;
        if (appToWebData == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null App-to-Web data");
            return null;
        }
        Intent openInAppOrBrowserIntent = appToWebData.getOpenInAppOrBrowserIntent();
        if (openInAppOrBrowserIntent == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null app to web intent");
            return null;
        }
        function1.invoke(openInAppOrBrowserIntent);
        handleMenu.desktopModeUiEventLogger.log(handleMenu.taskInfo, appToWebData.isBrowserApp() ? DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_APP : DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOWING_APP_TO_WEB_OPEN_IN_BROWSER);
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final int getHandleMenuHeight() {
        int iLoadDimensionPixelSize = loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_height);
        if (!this.shouldShowWindowingPill) {
            iLoadDimensionPixelSize = (iLoadDimensionPixelSize - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_windowing_pill_height)) - this.pillTopMargin;
        }
        int iLoadDimensionPixelSize2 = iLoadDimensionPixelSize - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_screenshot_height);
        if (!this.shouldShowNewWindowButton) {
            iLoadDimensionPixelSize2 -= loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_new_window_height);
        }
        if (!this.shouldShowManageWindowsButton) {
            iLoadDimensionPixelSize2 -= loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_manage_windows_height);
        }
        if (!this.shouldShowChangeAspectRatioButton) {
            iLoadDimensionPixelSize2 -= loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_change_aspect_ratio_height);
        }
        if (!this.shouldShowGameControlsButton) {
            iLoadDimensionPixelSize2 -= loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_game_controls_height);
        }
        if (!this.shouldShowRestartButton) {
            iLoadDimensionPixelSize2 -= loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_restart_button_height);
        }
        if (!getShouldShowMoreActionsPill()) {
            iLoadDimensionPixelSize2 -= this.pillTopMargin;
        }
        return !getShouldShowBrowserPill() ? (iLoadDimensionPixelSize2 - loadDimensionPixelSize(R.dimen.desktop_mode_handle_menu_open_in_browser_pill_height)) - this.pillTopMargin : iLoadDimensionPixelSize2;
    }

    public static /* synthetic */ void getHandleMenuPosition$annotations() {
    }

    public static /* synthetic */ void getHandleMenuView$annotations() {
    }

    public static /* synthetic */ void getHandleMenuViewContainer$annotations() {
    }

    private final boolean getShouldShowBrowserPill() {
        AppToWebData appToWebData = this.appToWebData;
        return (appToWebData != null ? appToWebData.getOpenInAppOrBrowserIntent() : null) != null;
    }

    private final boolean getShouldShowMoreActionsPill() {
        return this.shouldShowNewWindowButton || this.shouldShowManageWindowsButton || this.shouldShowChangeAspectRatioButton || this.shouldShowGameControlsButton || this.shouldShowRestartButton;
    }

    private final boolean isRtl(Context context) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(context) == 1;
    }

    private final boolean isViewAboveStatusBar() {
        return DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue() && !this.taskInfo.isFreeform();
    }

    private final int loadDimensionPixelSize(int i) {
        if (i == 0) {
            return 0;
        }
        return this.context.getResources().getDimensionPixelSize(i);
    }

    private final boolean pointInView(View view, float f, float f2) {
        return view != null && ((float) view.getLeft()) <= f && ((float) view.getRight()) >= f && ((float) view.getTop()) <= f2 && ((float) view.getBottom()) >= f2;
    }

    public static /* synthetic */ void show$default(HandleMenu handleMenu, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        handleMenu.show(function1, function0, function02, function03, function04, z);
    }

    private final PointF translateInputToLocalSpace(MotionEvent motionEvent) {
        return new PointF(motionEvent.getX() - this.handleMenuPosition.x, motionEvent.getY() - this.handleMenuPosition.y);
    }

    private final void updateHandleMenuPillPositions(int i, int i2) {
        int iWidth;
        int i3;
        int i4;
        Rect bounds = this.taskInfo.getConfiguration().windowConfiguration.getBounds();
        this.globalMenuPosition.set(DesktopMenuPositionUtilityKt.calculateMenuPosition(this.splitScreenController, this.taskInfo, this.marginMenuTop, i, i2, this.captionWidth, this.menuWidth, isRtl(this.context)));
        if (this.layoutResId == R.layout.desktop_mode_app_header) {
            iWidth = isRtl(this.context) ? bounds.width() - this.menuWidth : 0;
            i3 = this.marginMenuTop;
        } else {
            if (DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
                Point point = this.globalMenuPosition;
                int i5 = point.x;
                i4 = point.y;
                iWidth = i5;
                this.handleMenuPosition.set(iWidth, i4);
            }
            iWidth = (bounds.width() / 2) - (this.menuWidth / 2);
            i3 = this.marginMenuTop;
        }
        i4 = i3 + i2;
        this.handleMenuPosition.set(iWidth, i4);
    }

    private final boolean viewsLaidOut() {
        View view;
        AdditionalViewContainer additionalViewContainer = this.handleMenuViewContainer;
        if (additionalViewContainer == null || (view = additionalViewContainer.getView()) == null) {
            return false;
        }
        return view.isLaidOut();
    }

    public final void checkMotionEvent(MotionEvent motionEvent) {
        if (isViewAboveStatusBar()) {
            return;
        }
        PointF pointFTranslateInputToLocalSpace = translateInputToLocalSpace(motionEvent);
        HandleMenuView handleMenuView = this.handleMenuView;
        if (handleMenuView != null) {
            handleMenuView.checkMotionEvent(motionEvent, pointFTranslateInputToLocalSpace);
        }
    }

    public final void close() {
        Job job = this.loadAppInfoJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        HandleMenuView handleMenuView = this.handleMenuView;
        if (handleMenuView != null) {
            HandleMenu$$ExternalSyntheticLambda1 handleMenu$$ExternalSyntheticLambda1 = new HandleMenu$$ExternalSyntheticLambda1(0);
            handleMenu$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handleMenuView.animateCloseMenu(handleMenu$$ExternalSyntheticLambda1);
        }
    }

    public final PointF getHandleMenuPosition() {
        return this.handleMenuPosition;
    }

    public final HandleMenuView getHandleMenuView() {
        return this.handleMenuView;
    }

    public final AdditionalViewContainer getHandleMenuViewContainer() {
        return this.handleMenuViewContainer;
    }

    public final boolean isValidMenuInput(PointF pointF) {
        if (!viewsLaidOut()) {
            return true;
        }
        if (!isViewAboveStatusBar()) {
            AdditionalViewContainer additionalViewContainer = this.handleMenuViewContainer;
            View view = additionalViewContainer != null ? additionalViewContainer.getView() : null;
            float f = pointF.x;
            PointF pointF2 = this.handleMenuPosition;
            return pointInView(view, f - pointF2.x, pointF.y - pointF2.y);
        }
        float f2 = pointF.x;
        Point point = this.globalMenuPosition;
        PointF pointF3 = new PointF(f2 - point.x, pointF.y - point.y);
        if (this.splitScreenController.getSplitPosition(this.taskInfo.taskId) == 1) {
            this.splitScreenController.getStageBounds(new Rect(), new Rect());
            pointF3.x += r7.width();
        }
        AdditionalViewContainer additionalViewContainer2 = this.handleMenuViewContainer;
        return pointInView(additionalViewContainer2 != null ? additionalViewContainer2.getView() : null, pointF3.x, pointF3.y);
    }

    public final void relayout(SurfaceControl.Transaction transaction, Configuration configuration, int i, int i2) {
        AdditionalViewContainer additionalViewContainer = this.handleMenuViewContainer;
        if (additionalViewContainer != null) {
            updateHandleMenuPillPositions(i, i2);
            PointF pointF = this.handleMenuPosition;
            additionalViewContainer.setPosition(transaction, pointF.x, pointF.y);
            HandleMenuView handleMenuView = this.handleMenuView;
            if (handleMenuView != null) {
                handleMenuView.updateSplitScreenButtonOrientation(configuration);
            }
        }
    }

    public final void setHandleMenuView(HandleMenuView handleMenuView) {
        this.handleMenuView = handleMenuView;
    }

    public final void setHandleMenuViewContainer(AdditionalViewContainer additionalViewContainer) {
        this.handleMenuViewContainer = additionalViewContainer;
    }

    public final void show(Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, boolean z) {
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup(TAG);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        createHandleMenu(transaction, surfaceSyncGroup, this.windowDecorationActions, function1, function0, function02, function03, function04, z);
        surfaceSyncGroup.addTransaction(transaction);
        surfaceSyncGroup.markSyncReady();
        HandleMenuView handleMenuView = this.handleMenuView;
        if (handleMenuView != null) {
            handleMenuView.animateOpenMenu();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean shouldShowChangeAspectRatioButton(ActivityManager.RunningTaskInfo runningTaskInfo) {
            return runningTaskInfo.appCompatTaskInfo.eligibleForUserAspectRatioButton() && runningTaskInfo.getWindowingMode() == 1;
        }

        public final boolean shouldShowGameControlsButton(Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
            return GameControlsHelper.shouldShowGameControlsButton(context, runningTaskInfo);
        }

        public final boolean shouldShowRestartButton(ActivityManager.RunningTaskInfo runningTaskInfo) {
            return runningTaskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HandleMenuFactory {
        public static final HandleMenuFactory INSTANCE = new HandleMenuFactory();

        private HandleMenuFactory() {
        }

        public static /* synthetic */ HandleMenu create$default(HandleMenuFactory handleMenuFactory, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory, int i6, Object obj) {
            return handleMenuFactory.create(coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, (i6 & 67108864) != 0 ? new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(0) : function0, (i6 & 134217728) != 0 ? new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(1) : function02, (i6 & 268435456) != 0 ? new WindowDecoration2.SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.windowdecor.HandleMenu$HandleMenuFactory$create$3
            } : surfaceControlViewHostFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SurfaceControl.Builder create$lambda$0() {
            return new SurfaceControl.Builder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SurfaceControl.Transaction create$lambda$1() {
            return new SurfaceControl.Transaction();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SurfaceControl.Builder create$lambda$2() {
            return new SurfaceControl.Builder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final SurfaceControl.Transaction create$lambda$3() {
            return new SurfaceControl.Transaction();
        }

        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory) {
            return create$default(this, coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, null, null, null, 469762048, null);
        }

        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0) {
            return create$default(this, coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, function0, null, null, 402653184, null);
        }

        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02) {
            return create$default(this, coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, function0, function02, null, 268435456, null);
        }

        @Deprecated
        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory) {
            return create$default(this, coroutineDispatcher, coroutineScope, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, null, null, null, 58720256, null);
        }

        @Deprecated
        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0) {
            return create$default(this, coroutineDispatcher, coroutineScope, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, function0, null, null, 50331648, null);
        }

        @Deprecated
        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02) {
            return create$default(this, coroutineDispatcher, coroutineScope, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, function0, function02, null, 33554432, null);
        }

        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory) {
            return new HandleMenu(coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, null, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, function0, function02, surfaceControlViewHostFactory, factory, null);
        }

        @Deprecated
        public final HandleMenu create(@ShellMainThread CoroutineDispatcher coroutineDispatcher, @ShellMainThread CoroutineScope coroutineScope, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory) {
            return new HandleMenu(coroutineDispatcher, coroutineScope, desktopModeWindowDecoration.mDecorWindowContext, desktopModeWindowDecoration.mTaskInfo, desktopModeWindowDecoration.mDecorationContainerSurface, desktopModeWindowDecoration.mDisplay, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, function0, function02, surfaceControlViewHostFactory, factory, null);
        }

        public static /* synthetic */ HandleMenu create$default(HandleMenuFactory handleMenuFactory, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, DecorThemeUtil.Factory factory, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory, int i6, Object obj) {
            return handleMenuFactory.create(coroutineDispatcher, coroutineScope, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, factory, (i6 & 8388608) != 0 ? new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(2) : function0, (i6 & 16777216) != 0 ? new HandleMenu$HandleMenuFactory$$ExternalSyntheticLambda0(3) : function02, (i6 & 33554432) != 0 ? new WindowDecoration2.SurfaceControlViewHostFactory() { // from class: com.android.wm.shell.windowdecor.HandleMenu$HandleMenuFactory$create$6
            } : surfaceControlViewHostFactory);
        }
    }

    public /* synthetic */ HandleMenu(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Display display, DesktopModeWindowDecoration desktopModeWindowDecoration, WindowManagerWrapper windowManagerWrapper, WindowDecorationActions windowDecorationActions, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, int i, SplitScreenController splitScreenController, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, AppToWebData appToWebData, DesktopModeUiEventLogger desktopModeUiEventLogger, View view, int i2, int i3, int i4, int i5, Function0 function0, Function0 function02, WindowDecoration2.SurfaceControlViewHostFactory surfaceControlViewHostFactory, DecorThemeUtil.Factory factory, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineDispatcher, coroutineScope, context, runningTaskInfo, surfaceControl, display, desktopModeWindowDecoration, windowManagerWrapper, windowDecorationActions, windowDecorTaskResourceLoader, i, splitScreenController, z, z2, z3, z4, z5, z6, z7, appToWebData, desktopModeUiEventLogger, view, i2, i3, i4, i5, function0, function02, surfaceControlViewHostFactory, factory);
    }
}
