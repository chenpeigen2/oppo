package com.android.wm.shell.windowdecor.viewholder;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.internal.util.FrameworkStatsLog;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.MaximizeButtonView;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.WindowDecorationActions;
import com.android.wm.shell.windowdecor.caption.OccludingElement;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.extension.AnyKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.extension.ViewKt;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlinx.coroutines.JobSupport$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppHeaderViewHolder extends WindowDecorationViewHolder<HeaderData> {
    private static final long CLICK_DELAY = 500;
    public static final Companion Companion = new Companion(null);
    private static final int DARK_THEME_UNFOCUSED_OPACITY = 140;
    private static final int FOCUSED_OPACITY = 255;
    private static final int LIGHT_THEME_UNFOCUSED_OPACITY = 166;
    private static final int WINDOW_CONTROLS_BUTTONS_COUNT = 3;
    private final String a11yAnnounceTextClosing;
    private String a11yAnnounceTextFocused;
    private final String a11yAnnounceTextMaximize;
    private final String a11yAnnounceTextMinimizing;
    private String a11yAnnounceTextNotFocused;
    private final String a11yAnnounceTextRestore;
    private String a11yTextMaximize;
    private String a11yTextRestore;
    private final ImageView appIconImageView;
    private final TextView appNameTextView;
    private final View captionHandle;
    private final WindowDecorLinearLayout captionView;
    private final ImageButton closeWindowButton;
    private final Context context;
    private ActivityManager.RunningTaskInfo currentTaskInfo;
    private final ColorScheme darkColors;
    private final DecorThemeUtil decorThemeUtil;
    private final DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final HeaderDimensions dimensions;
    private final ImageButton expandMenuButton;
    private final ImageView expandMenuErrorImageView;
    private final FocusTransitionObserver focusTransitionObserver;
    private boolean isTaskInFullImmersiveState;
    private final ColorScheme lightColors;
    private final MaximizeButtonView maximizeButtonView;
    private final ImageButton maximizeWindowButton;
    private final ImageButton minimizeWindowButton;
    private final View.OnLongClickListener onLongClickListener;
    private final View openMenuButton;
    private final View rootView;
    private SizeToggleDirection sizeToggleDirection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultFactory implements Factory {
        @Override // com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.Factory
        public AppHeaderViewHolder create(View view, Context context, WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver, DecorThemeUtil.Factory factory) {
            return new AppHeaderViewHolder(view, context, windowDecorationActions, gestureInterceptor, onLongClickListener, onGenericMotionListener, function0, desktopModeUiEventLogger, headerDimensions, focusTransitionObserver, factory);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        AppHeaderViewHolder create(View view, Context context, WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver, DecorThemeUtil.Factory factory);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Header {
        private final Theme appTheme;
        private final boolean isAppearanceCaptionLight;
        private final boolean isFocused;
        private final Type type;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type DEFAULT = new Type("DEFAULT", 0);
            public static final Type CUSTOM = new Type("CUSTOM", 1);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{DEFAULT, CUSTOM};
            }

            static {
                Type[] typeArr$values = $values();
                $VALUES = typeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
            }

            private Type(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }
        }

        public Header(Type type, Theme theme, boolean z, boolean z2) {
            this.type = type;
            this.appTheme = theme;
            this.isFocused = z;
            this.isAppearanceCaptionLight = z2;
        }

        public static /* synthetic */ Header copy$default(Header header, Type type, Theme theme, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                type = header.type;
            }
            if ((i & 2) != 0) {
                theme = header.appTheme;
            }
            if ((i & 4) != 0) {
                z = header.isFocused;
            }
            if ((i & 8) != 0) {
                z2 = header.isAppearanceCaptionLight;
            }
            return header.copy(type, theme, z, z2);
        }

        public final Type component1() {
            return this.type;
        }

        public final Theme component2() {
            return this.appTheme;
        }

        public final boolean component3() {
            return this.isFocused;
        }

        public final boolean component4() {
            return this.isAppearanceCaptionLight;
        }

        public final Header copy(Type type, Theme theme, boolean z, boolean z2) {
            return new Header(type, theme, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return this.type == header.type && this.appTheme == header.appTheme && this.isFocused == header.isFocused && this.isAppearanceCaptionLight == header.isAppearanceCaptionLight;
        }

        public final Theme getAppTheme() {
            return this.appTheme;
        }

        public final Type getType() {
            return this.type;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isAppearanceCaptionLight) + ChangeSize$$ExternalSyntheticOutline0.m((this.appTheme.hashCode() + (this.type.hashCode() * 31)) * 31, 31, this.isFocused);
        }

        public final boolean isAppearanceCaptionLight() {
            return this.isAppearanceCaptionLight;
        }

        public final boolean isFocused() {
            return this.isFocused;
        }

        public String toString() {
            Type type = this.type;
            Theme theme = this.appTheme;
            boolean z = this.isFocused;
            boolean z2 = this.isAppearanceCaptionLight;
            StringBuilder sb = new StringBuilder("Header(type=");
            sb.append(type);
            sb.append(", appTheme=");
            sb.append(theme);
            sb.append(", isFocused=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isAppearanceCaptionLight=", ")", sb, z, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HeaderData extends WindowDecorationViewHolder.Data {
        private final boolean enableMaximizeLongClick;
        private final boolean hasGlobalFocus;
        private final boolean inFullImmersiveState;
        private final boolean isCaptionVisible;
        private final boolean isTaskMaximized;
        private final ActivityManager.RunningTaskInfo taskInfo;

        public HeaderData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            this.taskInfo = runningTaskInfo;
            this.isTaskMaximized = z;
            this.inFullImmersiveState = z2;
            this.hasGlobalFocus = z3;
            this.enableMaximizeLongClick = z4;
            this.isCaptionVisible = z5;
        }

        public static /* synthetic */ HeaderData copy$default(HeaderData headerData, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = headerData.taskInfo;
            }
            if ((i & 2) != 0) {
                z = headerData.isTaskMaximized;
            }
            if ((i & 4) != 0) {
                z2 = headerData.inFullImmersiveState;
            }
            if ((i & 8) != 0) {
                z3 = headerData.hasGlobalFocus;
            }
            if ((i & 16) != 0) {
                z4 = headerData.enableMaximizeLongClick;
            }
            if ((i & 32) != 0) {
                z5 = headerData.isCaptionVisible;
            }
            boolean z6 = z4;
            boolean z7 = z5;
            return headerData.copy(runningTaskInfo, z, z2, z3, z6, z7);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.taskInfo;
        }

        public final boolean component2() {
            return this.isTaskMaximized;
        }

        public final boolean component3() {
            return this.inFullImmersiveState;
        }

        public final boolean component4() {
            return this.hasGlobalFocus;
        }

        public final boolean component5() {
            return this.enableMaximizeLongClick;
        }

        public final boolean component6() {
            return this.isCaptionVisible;
        }

        public final HeaderData copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
            return new HeaderData(runningTaskInfo, z, z2, z3, z4, z5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HeaderData)) {
                return false;
            }
            HeaderData headerData = (HeaderData) obj;
            return Intrinsics.areEqual(this.taskInfo, headerData.taskInfo) && this.isTaskMaximized == headerData.isTaskMaximized && this.inFullImmersiveState == headerData.inFullImmersiveState && this.hasGlobalFocus == headerData.hasGlobalFocus && this.enableMaximizeLongClick == headerData.enableMaximizeLongClick && this.isCaptionVisible == headerData.isCaptionVisible;
        }

        public final boolean getEnableMaximizeLongClick() {
            return this.enableMaximizeLongClick;
        }

        public final boolean getHasGlobalFocus() {
            return this.hasGlobalFocus;
        }

        public final boolean getInFullImmersiveState() {
            return this.inFullImmersiveState;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isCaptionVisible) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.taskInfo.hashCode() * 31, 31, this.isTaskMaximized), 31, this.inFullImmersiveState), 31, this.hasGlobalFocus), 31, this.enableMaximizeLongClick);
        }

        public final boolean isCaptionVisible() {
            return this.isCaptionVisible;
        }

        public final boolean isTaskMaximized() {
            return this.isTaskMaximized;
        }

        public String toString() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            boolean z = this.isTaskMaximized;
            boolean z2 = this.inFullImmersiveState;
            boolean z3 = this.hasGlobalFocus;
            boolean z4 = this.enableMaximizeLongClick;
            boolean z5 = this.isCaptionVisible;
            StringBuilder sb = new StringBuilder("HeaderData(taskInfo=");
            sb.append(runningTaskInfo);
            sb.append(", isTaskMaximized=");
            sb.append(z);
            sb.append(", inFullImmersiveState=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", hasGlobalFocus=", ", enableMaximizeLongClick=", sb, z2, z3);
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isCaptionVisible=", ")", sb, z4, z5);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SizeToggleDirection {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SizeToggleDirection[] $VALUES;
        public static final SizeToggleDirection MAXIMIZE = new SizeToggleDirection("MAXIMIZE", 0);
        public static final SizeToggleDirection RESTORE = new SizeToggleDirection("RESTORE", 1);

        private static final /* synthetic */ SizeToggleDirection[] $values() {
            return new SizeToggleDirection[]{MAXIMIZE, RESTORE};
        }

        static {
            SizeToggleDirection[] sizeToggleDirectionArr$values = $values();
            $VALUES = sizeToggleDirectionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeToggleDirectionArr$values);
        }

        private SizeToggleDirection(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SizeToggleDirection valueOf(String str) {
            return (SizeToggleDirection) Enum.valueOf(SizeToggleDirection.class, str);
        }

        public static SizeToggleDirection[] values() {
            return (SizeToggleDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SizeToggleDirection.values().length];
            try {
                iArr[SizeToggleDirection.MAXIMIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SizeToggleDirection.RESTORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Theme.values().length];
            try {
                iArr2[Theme.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Theme.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Header.Type.values().length];
            try {
                iArr3[Header.Type.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Header.Type.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public AppHeaderViewHolder(View view, Context context, final WindowDecorationActions windowDecorationActions, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener, Function0 function0, DesktopModeUiEventLogger desktopModeUiEventLogger, HeaderDimensions headerDimensions, FocusTransitionObserver focusTransitionObserver, DecorThemeUtil.Factory factory) {
        View view2;
        this.context = context;
        this.onLongClickListener = onLongClickListener;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.dimensions = headerDimensions;
        this.focusTransitionObserver = focusTransitionObserver;
        this.decorThemeUtil = factory.create(context);
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
        if (view != null) {
            view2 = view;
        } else {
            if (!DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
                Path$$ExternalSyntheticBUOutline0.m$1("App Header root view should not be null");
                throw null;
            }
            view2 = (WindowDecorLinearLayout) LayoutInflater.from(context).inflate(R.layout.desktop_mode_app_header, (ViewGroup) null);
        }
        this.rootView = view2;
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) getRootView().requireViewById(R.id.desktop_mode_caption);
        this.captionView = windowDecorLinearLayout;
        this.captionHandle = getRootView().requireViewById(R.id.caption_handle);
        View viewRequireViewById = getRootView().requireViewById(R.id.open_menu_button);
        this.openMenuButton = viewRequireViewById;
        ImageButton imageButton = (ImageButton) getRootView().requireViewById(R.id.close_window);
        this.closeWindowButton = imageButton;
        this.expandMenuButton = (ImageButton) getRootView().requireViewById(R.id.expand_menu_button);
        MaximizeButtonView maximizeButtonView = (MaximizeButtonView) getRootView().requireViewById(R.id.maximize_button_view);
        this.maximizeButtonView = maximizeButtonView;
        ImageButton imageButton2 = (ImageButton) getRootView().requireViewById(R.id.maximize_window);
        this.maximizeWindowButton = imageButton2;
        ImageButton imageButton3 = (ImageButton) getRootView().requireViewById(R.id.minimize_window);
        this.minimizeWindowButton = imageButton3;
        this.appNameTextView = (TextView) getRootView().requireViewById(R.id.application_name);
        this.appIconImageView = (ImageView) getRootView().requireViewById(R.id.application_icon);
        this.expandMenuErrorImageView = (ImageView) getRootView().requireViewById(R.id.expand_menu_error);
        this.a11yAnnounceTextMaximize = context.getString(R.string.app_header_talkback_action_maximize_button_text);
        this.a11yAnnounceTextRestore = context.getString(R.string.app_header_talkback_action_restore_button_text);
        this.a11yAnnounceTextMinimizing = context.getString(R.string.desktop_mode_talkback_state_minimizing);
        this.a11yAnnounceTextClosing = context.getString(R.string.desktop_mode_talkback_state_closing);
        windowDecorLinearLayout.setGestureInterceptor(gestureInterceptor);
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$onTouch$1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    return false;
                }
                WindowDecorationActions windowDecorationActions2 = windowDecorationActions;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
                if (runningTaskInfo == null) {
                    runningTaskInfo = null;
                }
                windowDecorationActions2.onCaptionViewReceivedInteraction(runningTaskInfo);
                return false;
            }
        };
        imageButton.setOnTouchListener(onTouchListener);
        imageButton2.setOnTouchListener(onTouchListener);
        imageButton3.setOnTouchListener(onTouchListener);
        viewRequireViewById.setOnTouchListener(onTouchListener);
        AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda0 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(0);
        appHeaderViewHolder$$ExternalSyntheticLambda0.f$0 = windowDecorationActions;
        appHeaderViewHolder$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton, 500L, appHeaderViewHolder$$ExternalSyntheticLambda0);
        AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda02 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(1);
        appHeaderViewHolder$$ExternalSyntheticLambda02.f$1 = this;
        appHeaderViewHolder$$ExternalSyntheticLambda02.f$0 = windowDecorationActions;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton2, 500L, appHeaderViewHolder$$ExternalSyntheticLambda02);
        AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda03 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(2);
        appHeaderViewHolder$$ExternalSyntheticLambda03.f$0 = windowDecorationActions;
        appHeaderViewHolder$$ExternalSyntheticLambda03.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(imageButton3, 500L, appHeaderViewHolder$$ExternalSyntheticLambda03);
        AppHeaderViewHolder$$ExternalSyntheticLambda0 appHeaderViewHolder$$ExternalSyntheticLambda04 = new AppHeaderViewHolder$$ExternalSyntheticLambda0(3);
        appHeaderViewHolder$$ExternalSyntheticLambda04.f$0 = windowDecorationActions;
        appHeaderViewHolder$$ExternalSyntheticLambda04.f$1 = this;
        VarHandle.storeStoreFence();
        ViewKt.throttleFirstClicks(viewRequireViewById, 500L, appHeaderViewHolder$$ExternalSyntheticLambda04);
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
        this.maximizeButtonView.setDimensions(this.dimensions.getWindowControlButtonWidth(), this.dimensions.getWindowControlButtonHeight(), new Rect(this.dimensions.getWindowControlButtonPadding().left, this.dimensions.getWindowControlButtonPadding().top, this.dimensions.getWindowControlButtonPadding().right, this.dimensions.getWindowControlButtonPadding().bottom));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_left, this.context.getString(R.string.desktop_mode_a11y_action_snap_left));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_snap_right, this.context.getString(R.string.desktop_mode_a11y_action_snap_right));
        final AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = new AccessibilityNodeInfo.AccessibilityAction(R.id.action_maximize_restore, this.context.getString(R.string.desktop_mode_a11y_action_maximize_restore));
        this.captionHandle.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.7
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(accessibilityAction);
                accessibilityNodeInfo.addAction(accessibilityAction2);
                accessibilityNodeInfo.addAction(accessibilityAction3);
                accessibilityNodeInfo.setLiveRegion(1);
                accessibilityNodeInfo.setScreenReaderFocusable(false);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view3, int i, Bundle bundle) {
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
                } else if (i == R.id.action_maximize_restore) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger4 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo5 = this.currentTaskInfo;
                    if (runningTaskInfo5 == null) {
                        runningTaskInfo5 = null;
                    }
                    desktopModeUiEventLogger4.log(runningTaskInfo5, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                    WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo6 = this.currentTaskInfo;
                    windowDecorationActions4.onMaximizeOrRestore((runningTaskInfo6 != null ? runningTaskInfo6 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                }
                return super.performAccessibilityAction(view3, i, bundle);
            }
        });
        this.maximizeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.8
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
                accessibilityNodeInfo.addAction(accessibilityAction);
                accessibilityNodeInfo.addAction(accessibilityAction2);
                accessibilityNodeInfo.addAction(accessibilityAction3);
                view3.setClickable(true);
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view3, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    view3.clearFocus();
                    view3.clearAccessibilityFocus();
                    view3.requestFocus();
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.currentTaskInfo;
                    desktopModeUiEventLogger2.log(runningTaskInfo != null ? runningTaskInfo : null, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MAXIMIZE_RESTORE_BUTTON);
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
                } else if (i == R.id.action_maximize_restore) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger5 = this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo6 = this.currentTaskInfo;
                    if (runningTaskInfo6 == null) {
                        runningTaskInfo6 = null;
                    }
                    desktopModeUiEventLogger5.log(runningTaskInfo6, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_ACTION_MAXIMIZE_RESTORE);
                    WindowDecorationActions windowDecorationActions4 = windowDecorationActions;
                    ActivityManager.RunningTaskInfo runningTaskInfo7 = this.currentTaskInfo;
                    windowDecorationActions4.onMaximizeOrRestore((runningTaskInfo7 != null ? runningTaskInfo7 : null).taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger.Companion.InputMethod.ACCESSIBILITY);
                }
                return super.performAccessibilityAction(view3, i, bundle);
            }
        });
        this.closeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.9
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view3, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    AppHeaderViewHolder.this.captionHandle.setStateDescription(AppHeaderViewHolder.this.a11yAnnounceTextClosing);
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = AppHeaderViewHolder.this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = AppHeaderViewHolder.this.currentTaskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_CLOSE_BUTTON);
                }
                return super.performAccessibilityAction(view3, i, bundle);
            }
        });
        this.minimizeWindowButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.10
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view3, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    AppHeaderViewHolder.this.captionHandle.setStateDescription(AppHeaderViewHolder.this.a11yAnnounceTextMinimizing);
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = AppHeaderViewHolder.this.desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = AppHeaderViewHolder.this.currentTaskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_WINDOW_MINIMIZE_BUTTON);
                }
                return super.performAccessibilityAction(view3, i, bundle);
            }
        });
        View view3 = this.openMenuButton;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        ViewCompat.replaceAccessibilityAction(view3, accessibilityActionCompat, this.context.getString(R.string.app_handle_chip_accessibility_announce), null);
        ViewCompat.replaceAccessibilityAction(this.minimizeWindowButton, accessibilityActionCompat, this.context.getString(R.string.app_header_talkback_action_minimize_button_text), null);
        ViewCompat.replaceAccessibilityAction(this.closeWindowButton, accessibilityActionCompat, this.context.getString(R.string.app_header_talkback_action_close_button_text), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(WindowDecorationActions windowDecorationActions, AppHeaderViewHolder appHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onClose(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(AppHeaderViewHolder appHeaderViewHolder, WindowDecorationActions windowDecorationActions, View view) {
        boolean z = appHeaderViewHolder.isTaskInFullImmersiveState;
        ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder.currentTaskInfo;
        if (z) {
            if (runningTaskInfo == null) {
                runningTaskInfo = null;
            }
            windowDecorationActions.onImmersiveOrRestore(runningTaskInfo);
        } else {
            if (runningTaskInfo == null) {
                runningTaskInfo = null;
            }
            windowDecorationActions.onMaximizeOrRestore(runningTaskInfo.taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, DesktopModeEventLogger.Companion.InputMethod.MOUSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(WindowDecorationActions windowDecorationActions, AppHeaderViewHolder appHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onMinimize(runningTaskInfo);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(WindowDecorationActions windowDecorationActions, AppHeaderViewHolder appHeaderViewHolder, View view) {
        ActivityManager.RunningTaskInfo runningTaskInfo = appHeaderViewHolder.currentTaskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        windowDecorationActions.onOpenHandleMenu(runningTaskInfo.taskId);
        return Unit.INSTANCE;
    }

    private final void bindDataWithThemedHeaders(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Header headerFillHeaderInfo = fillHeaderInfo(runningTaskInfo, z3);
        HeaderStyle headerStyle = getHeaderStyle(headerFillHeaderInfo);
        if (DesktopModeFlags.ENABLE_DESKTOP_APP_HANDLE_ANIMATION.isTrue()) {
            setCaptionVisibility(z5);
        }
        updateA11yFocus(z3);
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
        textView.setTextColor(colorStateListWithAlpha);
        HeaderDimensions headerDimensions = this.dimensions;
        textView.setMaxWidth(zIsRestartMenuEnabledForDisplayMove ? (headerDimensions.getAppNameMaxWidth() - this.dimensions.getExpandMenuErrorImageWidth()) - this.dimensions.getExpandMenuErrorImageMargin() : headerDimensions.getAppNameMaxWidth());
        textView.setVisibility(shouldAddAppName(headerFillHeaderInfo.getType()) ? 0 : 8);
        this.appIconImageView.setImageAlpha(opacity);
        view.setDefaultFocusHighlightEnabled(false);
        ImageButton imageButton = this.minimizeWindowButton;
        imageButton.setImageTintList(colorStateListWithAlpha);
        imageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getMinimizeBackgroundInsets()));
        MaximizeButtonView maximizeButtonView = this.maximizeButtonView;
        maximizeButtonView.setAnimationTints(headerFillHeaderInfo.getAppTheme() == Theme.DARK, colorStateListWithAlpha, Integer.valueOf(color), ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getMaximizeBackgroundInsets()));
        int maximizeButtonIcon = getMaximizeButtonIcon(z, z2);
        maximizeButtonView.setIcon(maximizeButtonIcon);
        if (maximizeButtonIcon == R.drawable.decor_desktop_mode_immersive_or_maximize_exit_button_dark) {
            this.sizeToggleDirection = SizeToggleDirection.RESTORE;
            ViewCompat.replaceAccessibilityAction(this.maximizeWindowButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, this.a11yAnnounceTextRestore, null);
        } else if (maximizeButtonIcon == R.drawable.decor_desktop_mode_maximize_button_dark) {
            this.sizeToggleDirection = SizeToggleDirection.MAXIMIZE;
            ViewCompat.replaceAccessibilityAction(this.maximizeWindowButton, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, this.a11yAnnounceTextMaximize, null);
        }
        updateMaximizeButtonContentDescription();
        ImageButton imageButton2 = this.closeWindowButton;
        imageButton2.setImageTintList(colorStateListWithAlpha);
        imageButton2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(color, this.dimensions.getButtonCornerRadius(), this.dimensions.getCloseBackgroundInsets()));
        if (!z4) {
            this.maximizeButtonView.cancelHoverAnimation();
        }
        this.maximizeButtonView.setHoverDisabled(!z4);
        this.maximizeWindowButton.setOnLongClickListener(z4 ? this.onLongClickListener : null);
    }

    private final Header fillHeaderInfo(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        return new Header(TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo) ? Header.Type.CUSTOM : Header.Type.DEFAULT, this.decorThemeUtil.getAppTheme(runningTaskInfo), z, TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo));
    }

    private final int getAppNameAndButtonColor(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        Context context = this.context;
        boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo);
        int i = android.R.color.primary_text_disable_only_material_light;
        if ((!zIsTransparentCaptionBarAppearance || !TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo)) && ((TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo) && !TaskInfoKt.isLightCaptionBarAppearance(runningTaskInfo)) || isDarkMode())) {
            i = 17171145;
        }
        int color = context.getColor(i);
        int i2 = (!isDarkMode() || z) ? (isDarkMode() || z) ? 255 : 166 : 140;
        return i2 == 255 ? color : Color.argb(i2, Color.red(color), Color.green(color), Color.blue(color));
    }

    private final int getCaptionBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            return 0;
        }
        return this.context.obtainStyledAttributes(null, new int[]{isDarkMode() ? !z ? android.R.color.safe_mode_text : android.R.color.search_url_text_material_light : !z ? android.R.color.search_url_text_holo : android.R.color.red}, 0, 0).getColor(0, 0);
    }

    private final HeaderStyle.Background getHeaderBackground(Header header) {
        int i = WhenMappings.$EnumSwitchMapping$2[header.getType().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return HeaderStyle.Background.Transparent.INSTANCE;
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$1[header.getAppTheme().ordinal()];
        if (i2 == 1) {
            boolean zIsFocused = header.isFocused();
            ColorScheme colorScheme = this.lightColors;
            return zIsFocused ? new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme.m1186getSecondaryContainer0d7_KjU())) : new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme.m1194getSurfaceContainerLow0d7_KjU()));
        }
        if (i2 != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        boolean zIsFocused2 = header.isFocused();
        ColorScheme colorScheme2 = this.darkColors;
        return zIsFocused2 ? new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme2.m1192getSurfaceContainerHigh0d7_KjU())) : new HeaderStyle.Background.Opaque(ColorKt.m3041toArgb8_81llA(colorScheme2.m1196getSurfaceDim0d7_KjU()));
    }

    private final HeaderStyle.Foreground getHeaderForeground(Header header) {
        int i = WhenMappings.$EnumSwitchMapping$2[header.getType().ordinal()];
        if (i == 1) {
            int i2 = WhenMappings.$EnumSwitchMapping$1[header.getAppTheme().ordinal()];
            if (i2 == 1) {
                boolean zIsFocused = header.isFocused();
                ColorScheme colorScheme = this.lightColors;
                return zIsFocused ? new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme.m1169getOnSecondaryContainer0d7_KjU()), 255) : new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme.m1169getOnSecondaryContainer0d7_KjU()), 166);
            }
            if (i2 != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            boolean zIsFocused2 = header.isFocused();
            ColorScheme colorScheme2 = this.darkColors;
            return zIsFocused2 ? new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme2.m1172getOnSurface0d7_KjU()), 255) : new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(colorScheme2.m1172getOnSurface0d7_KjU()), 140);
        }
        if (i != 2) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        if (header.isAppearanceCaptionLight() && header.isFocused()) {
            return new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(this.lightColors.m1169getOnSecondaryContainer0d7_KjU()), 255);
        }
        if (header.isAppearanceCaptionLight() && !header.isFocused()) {
            return new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(this.lightColors.m1169getOnSecondaryContainer0d7_KjU()), 166);
        }
        if (!header.isAppearanceCaptionLight() && header.isFocused()) {
            return new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(this.darkColors.m1172getOnSurface0d7_KjU()), 255);
        }
        if (!header.isAppearanceCaptionLight() && !header.isFocused()) {
            return new HeaderStyle.Foreground(ColorKt.m3041toArgb8_81llA(this.darkColors.m1172getOnSurface0d7_KjU()), 140);
        }
        JobSupport$$ExternalSyntheticBUOutline0.m(header, "No other combination expected header=");
        return null;
    }

    private final HeaderStyle getHeaderStyle(Header header) {
        return new HeaderStyle(getHeaderBackground(header), getHeaderForeground(header));
    }

    private final int getMaximizeButtonIcon(boolean z, boolean z2) {
        return shouldShowExitFullImmersiveOrMaximizeIcon(z, z2) ? R.drawable.decor_desktop_mode_immersive_or_maximize_exit_button_dark : R.drawable.decor_desktop_mode_maximize_button_dark;
    }

    private final boolean isDarkMode() {
        return (this.context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private final void populateA11yStrings(CharSequence charSequence) {
        this.openMenuButton.setContentDescription(this.context.getString(R.string.desktop_mode_header_chip_text, charSequence));
        this.closeWindowButton.setContentDescription(this.context.getString(R.string.close_button_text, charSequence));
        this.minimizeWindowButton.setContentDescription(this.context.getString(R.string.minimize_button_text, charSequence));
        this.a11yTextMaximize = this.context.getString(R.string.maximize_button_text, charSequence);
        this.a11yTextRestore = this.context.getString(R.string.restore_button_text, charSequence);
        this.a11yAnnounceTextFocused = this.context.getString(R.string.desktop_mode_talkback_state_focused, charSequence);
        this.a11yAnnounceTextNotFocused = this.context.getString(R.string.desktop_mode_talkback_state_not_focused, charSequence);
    }

    private final void setCaptionVisibility(boolean z) {
        this.captionView.setVisibility(z ? 0 : 8);
    }

    private final boolean shouldAddAppName(Header.Type type) {
        int marginStart;
        if (type != Header.Type.DEFAULT) {
            return false;
        }
        int visibility = this.appNameTextView.getVisibility();
        View view = this.openMenuButton;
        if (visibility == 0) {
            marginStart = view.getWidth();
        } else {
            int maxWidth = this.appNameTextView.getMaxWidth() + view.getWidth();
            ViewGroup.LayoutParams layoutParams = this.appNameTextView.getLayoutParams();
            marginStart = (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0) + maxWidth;
        }
        return ((this.dimensions.getWindowControlButtonMarginEnd() + this.dimensions.getWindowControlButtonWidth()) * 3) + marginStart <= this.captionView.getWidth();
    }

    private final boolean shouldShowExitFullImmersiveOrMaximizeIcon(boolean z, boolean z2) {
        return z2 || z;
    }

    private final void updateA11yFocus(boolean z) {
        this.captionHandle.setStateDescription(z ? this.a11yAnnounceTextFocused : this.a11yAnnounceTextNotFocused);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[PHI: r4
  0x0025: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v3 java.lang.String) binds: [B:22:0x002d, B:16:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateMaximizeButtonContentDescription() {
        /*
            r4 = this;
            java.lang.String r0 = r4.a11yTextRestore
            if (r0 == 0) goto L32
            java.lang.String r0 = r4.a11yTextMaximize
            if (r0 == 0) goto L32
            com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$SizeToggleDirection r0 = r4.sizeToggleDirection
            if (r0 == 0) goto L32
            android.widget.ImageButton r1 = r4.maximizeWindowButton
            r2 = 0
            if (r0 != 0) goto L12
            r0 = r2
        L12:
            int[] r3 = com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r3 = 1
            if (r0 == r3) goto L2b
            r3 = 2
            if (r0 != r3) goto L27
            java.lang.String r4 = r4.a11yTextRestore
            if (r4 != 0) goto L25
            goto L2f
        L25:
            r2 = r4
            goto L2f
        L27:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        L2b:
            java.lang.String r4 = r4.a11yTextMaximize
            if (r4 != 0) goto L25
        L2f:
            r1.setContentDescription(r2)
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.updateMaximizeButtonContentDescription():void");
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void bindData(HeaderData headerData) {
        bindData(headerData.getTaskInfo(), headerData.isTaskMaximized(), headerData.getInFullImmersiveState(), headerData.getHasGlobalFocus(), headerData.getEnableMaximizeLongClick(), headerData.isCaptionVisible());
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder, java.lang.AutoCloseable
    public void close() {
        this.maximizeWindowButton.cancelLongPress();
    }

    public final Rect getAppChipLocationInWindow() {
        int[] iArr = new int[2];
        this.openMenuButton.getLocationInWindow(iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.openMenuButton.getWidth() + i, this.openMenuButton.getHeight() + iArr[1]);
    }

    public final int getAppNameTextWidth() {
        return this.appNameTextView.getWidth();
    }

    public final int[] getMaximizeButtonPosition() {
        int[] iArr = new int[2];
        this.maximizeWindowButton.getLocationInWindow(iArr);
        return iArr;
    }

    public final int getMaximizeButtonWidth() {
        return this.maximizeButtonView.getWidth();
    }

    public final List<OccludingElement> getOccludingElements() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new OccludingElement[]{new OccludingElement(this.dimensions.getCustomizableRegionMarginStart(), OccludingElement.Alignment.START), new OccludingElement(this.dimensions.getCustomizableRegionMarginEnd(), OccludingElement.Alignment.END)});
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public View getRootView() {
        return this.rootView;
    }

    public final void logDisplayCompatRestartButtonEventReported(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsRestartMenuEnabledForDisplayMove;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.currentTaskInfo;
        if (runningTaskInfo2 != null) {
            if (runningTaskInfo2 == null) {
                runningTaskInfo2 = null;
            }
            zIsRestartMenuEnabledForDisplayMove = runningTaskInfo2.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove();
        } else {
            zIsRestartMenuEnabledForDisplayMove = false;
        }
        if (!zIsRestartMenuEnabledForDisplayMove && runningTaskInfo.appCompatTaskInfo.isRestartMenuEnabledForDisplayMove() && runningTaskInfo.isFreeform()) {
            FrameworkStatsLog.write(1134, runningTaskInfo.effectiveUid, 1);
        }
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuClosed() {
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuOpened() {
    }

    public final void onMaximizeWindowHoverEnter() {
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
        this.maximizeButtonView.startHoverAnimation();
    }

    public final void onMaximizeWindowHoverExit() {
        this.maximizeButtonView.cancelHoverAnimation();
    }

    public final void requestAccessibilityFocus() {
        this.maximizeWindowButton.postDelayed(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$requestAccessibilityFocus$$inlined$postDelayed$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.maximizeWindowButton.sendAccessibilityEvent(8);
            }
        }, 250L);
    }

    public final void runOnAppChipGlobalLayout(final Function0 function0) {
        this.openMenuButton.post(new Runnable() { // from class: com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder.runOnAppChipGlobalLayout.1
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
        updateMaximizeButtonContentDescription();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void setTaskFocusState(boolean z) {
        ((WindowDecorLinearLayout) getRootView()).setTaskFocusState(z);
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("AppHeaderViewHolder(rootView=", HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(getRootView()), HexFormat.Companion.getDefault()), ")");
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
                    return -653789275;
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

    private final void bindData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        logDisplayCompatRestartButtonEventReported(runningTaskInfo);
        this.currentTaskInfo = runningTaskInfo;
        this.isTaskInFullImmersiveState = z2;
        bindDataWithThemedHeaders(runningTaskInfo, z, z2, z3, z4, z5);
    }
}
