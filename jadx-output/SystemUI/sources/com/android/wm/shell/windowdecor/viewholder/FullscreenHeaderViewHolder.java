package com.android.wm.shell.windowdecor.viewholder;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.DesktopModeFlags;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.MaximizeButtonView;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.android.wm.shell.windowdecor.extension.AnyKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.extension.ViewKt;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FullscreenHeaderViewHolder extends WindowDecorationViewHolder<HeaderData> {
    private static final long CLICK_DELAY = 500;
    public static final Companion Companion = new Companion(null);
    private final String a11yAnnounceTextClosing;
    private final String a11yAnnounceTextExitFullscreen;
    private String a11yAnnounceTextFocused;
    private final String a11yAnnounceTextMinimizing;
    private final ImageView appIconImageView;
    private final TextView appNameTextView;
    private final ImageButton closeWindowButton;
    private final Context context;
    private ActivityManager.RunningTaskInfo currentTaskInfo;
    private final ColorScheme darkColors;
    private final DecorThemeUtil decorThemeUtil;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final HeaderDimensions dimensions;
    private final MaximizeButtonView exitFullscreenButtonView;
    private final ImageButton exitFullscreenWindowButton;
    private final ImageButton expandMenuButton;
    private final ImageView expandMenuErrorImageView;
    private final FocusTransitionObserver focusTransitionObserver;
    private final ColorScheme lightColors;
    private final ImageButton minimizeWindowButton;
    private final View.OnLongClickListener onLongClickListener;
    private final View openMenuButton;
    private final WindowDecorLinearLayout rootView;
    private final WindowDecorLinearLayout captionView = (WindowDecorLinearLayout) getRootView().requireViewById(R.id.desktop_mode_caption);
    private final View captionHandle = getRootView().requireViewById(R.id.caption_handle);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultFactory implements Factory {
        @Override // com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.Factory
        public FullscreenHeaderViewHolder create(Context context, WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver) {
            return new FullscreenHeaderViewHolder(context, windowDecorationActions, gestureInterceptor, onLongClickListener, onGenericMotionListener, function0, desktopModeUiEventLogger, headerDimensions, focusTransitionObserver);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        FullscreenHeaderViewHolder create(Context context, WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Header {
        private final Theme appTheme;
        private final boolean isAppearanceCaptionLight;
        private final boolean isFocused;

        public Header(Theme theme, boolean z, boolean z2) {
            this.appTheme = theme;
            this.isFocused = z;
            this.isAppearanceCaptionLight = z2;
        }

        public static /* synthetic */ Header copy$default(Header header, Theme theme, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                theme = header.appTheme;
            }
            if ((i & 2) != 0) {
                z = header.isFocused;
            }
            if ((i & 4) != 0) {
                z2 = header.isAppearanceCaptionLight;
            }
            return header.copy(theme, z, z2);
        }

        public final Theme component1() {
            return this.appTheme;
        }

        public final boolean component2() {
            return this.isFocused;
        }

        public final boolean component3() {
            return this.isAppearanceCaptionLight;
        }

        public final Header copy(Theme theme, boolean z, boolean z2) {
            return new Header(theme, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return this.appTheme == header.appTheme && this.isFocused == header.isFocused && this.isAppearanceCaptionLight == header.isAppearanceCaptionLight;
        }

        public final Theme getAppTheme() {
            return this.appTheme;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAppearanceCaptionLight) + ChangeSize$$ExternalSyntheticOutline0.m(this.appTheme.hashCode() * 31, 31, this.isFocused);
        }

        public final boolean isAppearanceCaptionLight() {
            return this.isAppearanceCaptionLight;
        }

        public final boolean isFocused() {
            return this.isFocused;
        }

        public String toString() {
            Theme theme = this.appTheme;
            boolean z = this.isFocused;
            boolean z2 = this.isAppearanceCaptionLight;
            StringBuilder sb = new StringBuilder("Header(appTheme=");
            sb.append(theme);
            sb.append(", isFocused=");
            sb.append(z);
            sb.append(", isAppearanceCaptionLight=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderData extends WindowDecorationViewHolder.Data {
        private final boolean enableMaximizeLongClick;
        private final boolean hasGlobalFocus;
        private final boolean isCaptionVisible;
        private final ActivityManager.RunningTaskInfo taskInfo;

        public HeaderData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
            this.taskInfo = runningTaskInfo;
            this.hasGlobalFocus = z;
            this.enableMaximizeLongClick = z2;
            this.isCaptionVisible = z3;
        }

        public static /* synthetic */ HeaderData copy$default(HeaderData headerData, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = headerData.taskInfo;
            }
            if ((i & 2) != 0) {
                z = headerData.hasGlobalFocus;
            }
            if ((i & 4) != 0) {
                z2 = headerData.enableMaximizeLongClick;
            }
            if ((i & 8) != 0) {
                z3 = headerData.isCaptionVisible;
            }
            return headerData.copy(runningTaskInfo, z, z2, z3);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.taskInfo;
        }

        public final boolean component2() {
            return this.hasGlobalFocus;
        }

        public final boolean component3() {
            return this.enableMaximizeLongClick;
        }

        public final boolean component4() {
            return this.isCaptionVisible;
        }

        public final HeaderData copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
            return new HeaderData(runningTaskInfo, z, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HeaderData)) {
                return false;
            }
            HeaderData headerData = (HeaderData) obj;
            return Intrinsics.areEqual(this.taskInfo, headerData.taskInfo) && this.hasGlobalFocus == headerData.hasGlobalFocus && this.enableMaximizeLongClick == headerData.enableMaximizeLongClick && this.isCaptionVisible == headerData.isCaptionVisible;
        }

        public final boolean getEnableMaximizeLongClick() {
            return this.enableMaximizeLongClick;
        }

        public final boolean getHasGlobalFocus() {
            return this.hasGlobalFocus;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCaptionVisible) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.taskInfo.hashCode() * 31, 31, this.hasGlobalFocus), 31, this.enableMaximizeLongClick);
        }

        public final boolean isCaptionVisible() {
            return this.isCaptionVisible;
        }

        public String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            boolean z = this.hasGlobalFocus;
            boolean z2 = this.enableMaximizeLongClick;
            boolean z3 = this.isCaptionVisible;
            StringBuilder sb = new StringBuilder("HeaderData(taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", hasGlobalFocus=");
            sb.append(z);
            sb.append(", enableMaximizeLongClick=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isCaptionVisible=", ")", sb, z2, z3);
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

    public FullscreenHeaderViewHolder(Context context, final WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver) {
        this.context = context;
        this.onLongClickListener = onLongClickListener;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.dimensions = headerDimensions;
        this.focusTransitionObserver = focusTransitionObserver;
        this.decorThemeUtil = new DecorThemeUtil(context);
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
        this.rootView = (WindowDecorLinearLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_fullscreen_header, (ViewGroup) null);
        View viewRequireViewById = getRootView().requireViewById(R.id.open_menu_button);
        this.openMenuButton = viewRequireViewById;
        ImageButton imageButton = (ImageButton) getRootView().requireViewById(R.id.close_window);
        this.closeWindowButton = imageButton;
        this.expandMenuButton = (ImageButton) getRootView().requireViewById(R.id.expand_menu_button);
        MaximizeButtonView maximizeButtonView = (MaximizeButtonView) getRootView().requireViewById(R.id.exit_fullscreen_button_view);
        this.exitFullscreenButtonView = maximizeButtonView;
        ImageButton imageButton2 = (ImageButton) maximizeButtonView.requireViewById(R.id.maximize_window);
        this.exitFullscreenWindowButton = imageButton2;
        ImageButton imageButton3 = (ImageButton) getRootView().requireViewById(R.id.minimize_window);
        this.minimizeWindowButton = imageButton3;
        this.appNameTextView = (TextView) getRootView().requireViewById(R.id.application_name);
        this.appIconImageView = (ImageView) getRootView().requireViewById(R.id.application_icon);
        this.expandMenuErrorImageView = (ImageView) getRootView().requireViewById(R.id.expand_menu_error);
        this.a11yAnnounceTextExitFullscreen = context.getString(R.string.fullscreen_header_talkback_action_exit_fullscreen_button_text);
        this.a11yAnnounceTextMinimizing = context.getString(R.string.desktop_mode_talkback_state_minimizing);
        this.a11yAnnounceTextClosing = context.getString(R.string.desktop_mode_talkback_state_closing);
        FullscreenHeaderViewHolder$$ExternalSyntheticLambda0 fullscreenHeaderViewHolder$$ExternalSyntheticLambda0 = new FullscreenHeaderViewHolder$$ExternalSyntheticLambda0(0);
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda0.f$0 = windowDecorationActions;
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton, 500L, fullscreenHeaderViewHolder$$ExternalSyntheticLambda0);
        FullscreenHeaderViewHolder$$ExternalSyntheticLambda0 fullscreenHeaderViewHolder$$ExternalSyntheticLambda02 = new FullscreenHeaderViewHolder$$ExternalSyntheticLambda0(1);
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda02.f$0 = windowDecorationActions;
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton2, 500L, fullscreenHeaderViewHolder$$ExternalSyntheticLambda02);
        FullscreenHeaderViewHolder$$ExternalSyntheticLambda0 fullscreenHeaderViewHolder$$ExternalSyntheticLambda03 = new FullscreenHeaderViewHolder$$ExternalSyntheticLambda0(2);
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda03.f$0 = windowDecorationActions;
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda03.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton3, 500L, fullscreenHeaderViewHolder$$ExternalSyntheticLambda03);
        FullscreenHeaderViewHolder$$ExternalSyntheticLambda0 fullscreenHeaderViewHolder$$ExternalSyntheticLambda04 = new FullscreenHeaderViewHolder$$ExternalSyntheticLambda0(3);
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda04.f$0 = windowDecorationActions;
        fullscreenHeaderViewHolder$$ExternalSyntheticLambda04.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(viewRequireViewById, 500L, fullscreenHeaderViewHolder$$ExternalSyntheticLambda04);
        imageButton2.setOnGenericMotionListener(onGenericMotionListener);
        imageButton2.setOnLongClickListener(onLongClickListener);
        maximizeButtonView.setOnHoverAnimationFinishedListener(function0);
        ViewGroup.LayoutParams layoutParams = viewRequireViewById.getLayoutParams();
        layoutParams.height = headerDimensions.getWindowControlButtonHeight();
        viewRequireViewById.setLayoutParams(layoutParams);
        for (ImageButton imageButton4 : CollectionsKt__CollectionsKt.listOf((Object[]) new ImageButton[]{imageButton3, imageButton})) {
            ViewGroup.LayoutParams layoutParams2 = imageButton4.getLayoutParams();
            layoutParams2.width = this.dimensions.getWindowControlButtonWidth();
            layoutParams2.height = this.dimensions.getWindowControlButtonHeight();
            imageButton4.setLayoutParams(layoutParams2);
            imageButton4.setPadding(this.dimensions.getWindowControlButtonPadding().left, this.dimensions.getWindowControlButtonPadding().top, this.dimensions.getWindowControlButtonPadding().right, this.dimensions.getWindowControlButtonPadding().bottom);
        }
        this.exitFullscreenButtonView.setDimensions(this.dimensions.getWindowControlButtonWidth(), this.dimensions.getWindowControlButtonHeight(), new Rect(this.dimensions.getWindowControlButtonPadding().left, this.dimensions.getWindowControlButtonPadding().top, this.dimensions.getWindowControlButtonPadding().right, this.dimensions.getWindowControlButtonPadding().bottom));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_left, this.context.getString(R.string.desktop_mode_a11y_action_snap_left));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_right, this.context.getString(R.string.desktop_mode_a11y_action_snap_right));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_exit_fullscreen, this.context.getString(R.string.desktop_mode_a11y_action_exit_fullscreen));
        this.captionHandle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.7
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(accessibilityAction);
                accessibilityNodeInfo.addAction(accessibilityAction2);
                accessibilityNodeInfo.addAction(accessibilityAction3);
                accessibilityNodeInfo.setLiveRegion(1);
                accessibilityNodeInfo.setScreenReaderFocusable(false);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == R.id.action_snap_left) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                    WindowDecorationActions windowDecorationActions2 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
                    windowDecorationActions2.onLeftSnap((runningTaskInfo2 != null ? runningTaskInfo2 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                } else if (i == R.id.action_snap_right) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger3 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo3 = this.currentTaskInfo;
                    if (runningTaskInfo3 == null) {
                        runningTaskInfo3 = null;
                    }
                    desktopModeUiEventLogger3.log(runningTaskInfo3, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                    WindowDecorationActions windowDecorationActions3 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo4 = this.currentTaskInfo;
                    windowDecorationActions3.onRightSnap((runningTaskInfo4 != null ? runningTaskInfo4 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                } else if (i == R.id.action_exit_fullscreen) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger4 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo5 = this.currentTaskInfo;
                    if (runningTaskInfo5 == null) {
                        runningTaskInfo5 = null;
                    }
                    desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_EXIT_FULLSCREEN);
                    WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo6 = this.currentTaskInfo;
                    windowDecorationActions4.onToDesktop((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        this.exitFullscreenWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.8
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                accessibilityNodeInfo.addAction(accessibilityAction);
                accessibilityNodeInfo.addAction(accessibilityAction2);
                accessibilityNodeInfo.addAction(accessibilityAction3);
                view.setClickable(true);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    view.clearFocus();
                    view.clearAccessibilityFocus();
                    view.requestFocus();
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
                    desktopModeUiEventLogger2.log(runningTaskInfo != null ? runningTaskInfo : null, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_EXIT_FULLSCREEN);
                    this.captionHandle.setStateDescription(this.a11yAnnounceTextExitFullscreen);
                } else if (i == R.id.action_snap_left) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger3 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
                    if (runningTaskInfo2 == null) {
                        runningTaskInfo2 = null;
                    }
                    desktopModeUiEventLogger3.log(runningTaskInfo2, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_LEFT);
                    WindowDecorationActions windowDecorationActions2 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo3 = this.currentTaskInfo;
                    windowDecorationActions2.onLeftSnap((runningTaskInfo3 != null ? runningTaskInfo3 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                } else if (i == R.id.action_snap_right) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger4 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo4 = this.currentTaskInfo;
                    if (runningTaskInfo4 == null) {
                        runningTaskInfo4 = null;
                    }
                    desktopModeUiEventLogger4.log(runningTaskInfo4, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_RESIZE_RIGHT);
                    WindowDecorationActions windowDecorationActions3 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo5 = this.currentTaskInfo;
                    windowDecorationActions3.onRightSnap((runningTaskInfo5 != null ? runningTaskInfo5 : null).taskId, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                } else if (i == R.id.action_exit_fullscreen) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger5 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo6 = this.currentTaskInfo;
                    if (runningTaskInfo6 == null) {
                        runningTaskInfo6 = null;
                    }
                    desktopModeUiEventLogger5.log(runningTaskInfo6, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_EXIT_FULLSCREEN);
                    WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo7 = this.currentTaskInfo;
                    windowDecorationActions4.onToDesktop((runningTaskInfo7 != null ? runningTaskInfo7 : null).taskId, DesktopModeTransitionSource.FULLSCREEN_HEADER);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        this.closeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.9
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    FullscreenHeaderViewHolder.this.captionHandle.setStateDescription(FullscreenHeaderViewHolder.this.a11yAnnounceTextClosing);
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = FullscreenHeaderViewHolder.this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = FullscreenHeaderViewHolder.this.currentTaskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_CLOSE_BUTTON);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        this.minimizeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.10
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    FullscreenHeaderViewHolder.this.captionHandle.setStateDescription(FullscreenHeaderViewHolder.this.a11yAnnounceTextMinimizing);
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = FullscreenHeaderViewHolder.this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = FullscreenHeaderViewHolder.this.currentTaskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MINIMIZE_BUTTON);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        View view = this.openMenuButton;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        ViewCompat.replaceAccessibilityAction(view, accessibilityActionCompat, this.context.getString(R.string.app_handle_chip_accessibility_announce), null);
        ViewCompat.replaceAccessibilityAction(this.minimizeWindowButton, accessibilityActionCompat, this.context.getString(R.string.app_header_talkback_action_minimize_button_text), null);
        ViewCompat.replaceAccessibilityAction(this.closeWindowButton, accessibilityActionCompat, this.context.getString(R.string.app_header_talkback_action_close_button_text), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(WindowDecorationActions windowDecorationActions, FullscreenHeaderViewHolder fullscreenHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onClose(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(WindowDecorationActions windowDecorationActions, FullscreenHeaderViewHolder fullscreenHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onToDesktop(runningTaskInfo.taskId, DesktopModeTransitionSource.FULLSCREEN_HEADER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(WindowDecorationActions windowDecorationActions, FullscreenHeaderViewHolder fullscreenHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onMinimize(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(WindowDecorationActions windowDecorationActions, FullscreenHeaderViewHolder fullscreenHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = fullscreenHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onOpenHandleMenu(runningTaskInfo.taskId);
        return Unit.INSTANCE;
    }

    private final void bindData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        this.currentTaskInfo = runningTaskInfo;
        Header headerFillHeaderInfo = fillHeaderInfo(runningTaskInfo, z);
        HeaderStyle headerStyle = getHeaderStyle(headerFillHeaderInfo);
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
            setCaptionVisibility(z2);
        }
        HeaderStyle.Background background = headerStyle.getBackground();
        if (background instanceof HeaderStyle.Background.Opaque) {
            this.captionView.setBackgroundColor(((HeaderStyle.Background.Opaque) headerStyle.getBackground()).getColor());
        } else {
            if (!Intrinsics.areEqual(background, HeaderStyle.Background.Transparent.INSTANCE)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            this.captionView.setBackgroundColor(0);
        }
        int color = headerStyle.getForeground().getColor();
        int opacity = headerStyle.getForeground().getOpacity();
        ColorStateList colorStateListWithAlpha = ColorStateList.valueOf(color).withAlpha(opacity);
        View view = this.openMenuButton;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
        if (runningTaskInfo2 == null) {
            runningTaskInfo2 = null;
        }
        boolean zIsRestartMenuEnabledForDisplayMove = runningTaskInfo2.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        view.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getAppChipBackgroundInsets()));
        this.expandMenuButton.setImageTintList(colorStateListWithAlpha);
        this.expandMenuErrorImageView.setVisibility(zIsRestartMenuEnabledForDisplayMove ? 0 : 8);
        TextView textView = this.appNameTextView;
        textView.setVisibility(0);
        textView.setTextColor(colorStateListWithAlpha);
        HeaderDimensions headerDimensions = this.dimensions;
        textView.setMaxWidth(zIsRestartMenuEnabledForDisplayMove ? (headerDimensions.getAppNameMaxWidth() - this.dimensions.getExpandMenuErrorImageWidth()) - this.dimensions.getExpandMenuErrorImageMargin() : headerDimensions.getAppNameMaxWidth());
        this.appIconImageView.setImageAlpha(opacity);
        view.setDefaultFocusHighlightEnabled(false);
        ImageButton imageButton = this.minimizeWindowButton;
        imageButton.setImageTintList(colorStateListWithAlpha);
        imageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getMinimizeBackgroundInsets()));
        this.exitFullscreenButtonView.setAnimationTints(headerFillHeaderInfo.getAppTheme() == Theme.DARK, colorStateListWithAlpha, Integer.valueOf(color), ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getMaximizeBackgroundInsets()));
        ImageButton imageButton2 = this.closeWindowButton;
        imageButton2.setImageTintList(colorStateListWithAlpha);
        imageButton2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getCloseBackgroundInsets()));
        this.exitFullscreenButtonView.setHoverDisabled(false);
        this.exitFullscreenWindowButton.setOnLongClickListener(this.onLongClickListener);
    }

    private final Header fillHeaderInfo(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        return new Header(this.decorThemeUtil.getAppTheme(runningTaskInfo), z, TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo));
    }

    private final HeaderStyle.Background getHeaderBackground(Header header) {
        int i = WhenMappings.$EnumSwitchMapping$0[header.getAppTheme().ordinal()];
        if (i == 1) {
            boolean zIsFocused = header.isFocused();
            ColorScheme colorScheme = this.lightColors;
            return zIsFocused ? new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme.m1186getSecondaryContainer0d7_KjU())) : new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme.m1194getSurfaceContainerLow0d7_KjU()));
        }
        if (i != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        boolean zIsFocused2 = header.isFocused();
        ColorScheme colorScheme2 = this.darkColors;
        return zIsFocused2 ? new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme2.m1192getSurfaceContainerHigh0d7_KjU())) : new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme2.m1196getSurfaceDim0d7_KjU()));
    }

    private final HeaderStyle.Foreground getHeaderForeground(Header header) {
        int i = WhenMappings.$EnumSwitchMapping$0[header.getAppTheme().ordinal()];
        if (i == 1) {
            boolean zIsFocused = header.isFocused();
            ColorScheme colorScheme = this.lightColors;
            return zIsFocused ? new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme.m1169getOnSecondaryContainer0d7_KjU()), 255) : new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme.m1169getOnSecondaryContainer0d7_KjU()), ThemeUtilsKt.OPACITY_65);
        }
        if (i != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        boolean zIsFocused2 = header.isFocused();
        ColorScheme colorScheme2 = this.darkColors;
        return zIsFocused2 ? new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme2.m1172getOnSurface0d7_KjU()), 255) : new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme2.m1172getOnSurface0d7_KjU()), ThemeUtilsKt.OPACITY_55);
    }

    private final HeaderStyle getHeaderStyle(Header header) {
        return new HeaderStyle(getHeaderBackground(header), getHeaderForeground(header));
    }

    private final void populateA11yStrings(CharSequence charSequence) {
        this.openMenuButton.setContentDescription(this.context.getString(R.string.desktop_mode_header_chip_text, charSequence));
        this.closeWindowButton.setContentDescription(this.context.getString(R.string.close_button_text, charSequence));
        this.minimizeWindowButton.setContentDescription(this.context.getString(R.string.minimize_button_text, charSequence));
        this.exitFullscreenWindowButton.setContentDescription(this.context.getString(R.string.exit_fullscreen_button_text, charSequence));
        this.a11yAnnounceTextFocused = this.context.getString(R.string.desktop_mode_talkback_state_focused, charSequence);
    }

    private final void setCaptionVisibility(boolean z) {
        this.captionView.setVisibility(z ? 0 : 8);
    }

    public final void a11yAnnounceFocused() {
        View view = this.captionHandle;
        String str = this.a11yAnnounceTextFocused;
        if (str == null) {
            str = null;
        }
        view.setStateDescription(str);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder, java.lang.AutoCloseable
    public void close() {
        this.exitFullscreenWindowButton.cancelLongPress();
    }

    public final Rect getAppChipLocationInWindow() {
        int[] iArr = new int[2];
        this.openMenuButton.getLocationInWindow(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.openMenuButton.getWidth() + i, this.openMenuButton.getHeight() + iArr[1]);
    }

    public final int[] getExitFullscreenButtonPosition() {
        int[] iArr = new int[2];
        this.exitFullscreenWindowButton.getLocationInWindow(iArr);
        return iArr;
    }

    public final int getExitFullscreenButtonWidth() {
        return this.exitFullscreenButtonView.getWidth();
    }

    public final void onExitFullscreenWindowHoverEnter() {
        if (FocusTransitionListener.isDisplayLocalIsFocusedMigrationEnabled()) {
            FocusTransitionObserver focusTransitionObserver = this.focusTransitionObserver;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
            if (!focusTransitionObserver.isFocusedOnDisplay(runningTaskInfo != null ? runningTaskInfo : null)) {
                return;
            }
        } else {
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
            if (!(runningTaskInfo2 != null ? runningTaskInfo2 : null).isFocused) {
                return;
            }
        }
        this.exitFullscreenButtonView.startHoverAnimation();
    }

    public final void onExitFullscreenWindowHoverExit() {
        this.exitFullscreenButtonView.cancelHoverAnimation();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuClosed() {
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuOpened() {
    }

    public final void requestAccessibilityFocus() {
        this.exitFullscreenWindowButton.postDelayed(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder$requestAccessibilityFocus$$inlined$postDelayed$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.exitFullscreenWindowButton.sendAccessibilityEvent(8);
            }
        }, 250L);
    }

    public final void runOnAppChipGlobalLayout(final Function0 function0) {
        this.openMenuButton.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.FullscreenHeaderViewHolder.runOnAppChipGlobalLayout.1
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
    }

    public final void setAppIcon(Bitmap bitmap) {
        this.appIconImageView.setImageBitmap(bitmap);
    }

    public final void setAppName(CharSequence charSequence) {
        this.appNameTextView.setText(charSequence);
        populateA11yStrings(charSequence);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void setTaskFocusState(boolean z) {
        getRootView().setTaskFocusState(z);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("FullscreenHeaderViewHolder(rootView=", HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(getRootView()), HexFormat.Companion.getDefault()), ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class HeaderStyle {
        private final Background background;
        private final Foreground foreground;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Foreground {
            private final int color;
            private final int opacity;

            public Foreground(int i, int i2) {
                this.color = i;
                this.opacity = i2;
            }

            public static /* synthetic */ Foreground copy$default(Foreground foreground, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = foreground.color;
                }
                if ((i3 & 2) != 0) {
                    i2 = foreground.opacity;
                }
                return foreground.copy(i, i2);
            }

            public final int component1() {
                return this.color;
            }

            public final int component2() {
                return this.opacity;
            }

            public final Foreground copy(int i, int i2) {
                return new Foreground(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Foreground)) {
                    return false;
                }
                Foreground foreground = (Foreground) obj;
                return this.color == foreground.color && this.opacity == foreground.opacity;
            }

            public final int getColor() {
                return this.color;
            }

            public final int getOpacity() {
                return this.opacity;
            }

            public int hashCode() {
                return Integer.hashCode(this.opacity) + (Integer.hashCode(this.color) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Foreground(color=", this.color, this.opacity, ", opacity=", ")");
            }
        }

        public HeaderStyle(Background background, Foreground foreground) {
            this.background = background;
            this.foreground = foreground;
        }

        public static /* synthetic */ HeaderStyle copy$default(HeaderStyle headerStyle, Background background, Foreground foreground, int i, Object obj) {
            if ((i & 1) != 0) {
                background = headerStyle.background;
            }
            if ((i & 2) != 0) {
                foreground = headerStyle.foreground;
            }
            return headerStyle.copy(background, foreground);
        }

        public final Background component1() {
            return this.background;
        }

        public final Foreground component2() {
            return this.foreground;
        }

        public final HeaderStyle copy(Background background, Foreground foreground) {
            return new HeaderStyle(background, foreground);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HeaderStyle)) {
                return false;
            }
            HeaderStyle headerStyle = (HeaderStyle) obj;
            return Intrinsics.areEqual(this.background, headerStyle.background) && Intrinsics.areEqual(this.foreground, headerStyle.foreground);
        }

        public final Background getBackground() {
            return this.background;
        }

        public final Foreground getForeground() {
            return this.foreground;
        }

        public int hashCode() {
            return this.foreground.hashCode() + (this.background.hashCode() * 31);
        }

        public String toString() {
            return "HeaderStyle(background=" + this.background + ", foreground=" + this.foreground + ")";
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public abstract class Background {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Opaque extends Background {
                private final int color;

                public Opaque(int i) {
                    super(null);
                    this.color = i;
                }

                public static /* synthetic */ Opaque copy$default(Opaque opaque, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = opaque.color;
                    }
                    return opaque.copy(i);
                }

                public final int component1() {
                    return this.color;
                }

                public final Opaque copy(int i) {
                    return new Opaque(i);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Opaque) && this.color == ((Opaque) obj).color;
                }

                public final int getColor() {
                    return this.color;
                }

                public int hashCode() {
                    return Integer.hashCode(this.color);
                }

                public String toString() {
                    return ActionsConstraints$$ExternalSyntheticOutline0.m(this.color, "Opaque(color=", ")");
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Transparent extends Background {
                public static final Transparent INSTANCE = new Transparent();

                private Transparent() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Transparent);
                }

                public int hashCode() {
                    return -1606130025;
                }

                public String toString() {
                    return "Transparent";
                }
            }

            public /* synthetic */ Background(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Background() {
            }
        }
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
    public WindowDecorLinearLayout getRootView() {
        return this.rootView;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void bindData(HeaderData headerData) {
        bindData(headerData.getTaskInfo(), headerData.getHasGlobalFocus(), headerData.isCaptionVisible());
    }
}
