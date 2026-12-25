package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageButton;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.ui.graphics.ColorKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import com.android.wm.shell.windowdecor.extension.ContextKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowingPillView extends ConstraintLayout implements View.OnClickListener {
    private final Context context;
    private final DecorThemeUtil decorThemeUtil;
    private final ImageButton desktopBtn;
    private DesktopModeUiEventLogger desktopModeUiEventLogger;
    private final ImageButton floatingBtn;
    private final ImageButton fullscreenBtn;
    private final DrawableInsets iconButtonDrawableInsetsBase;
    private final DrawableInsets iconButtonDrawableInsetsLeft;
    private final DrawableInsets iconButtonDrawableInsetsRight;
    private final int iconButtonRippleRadius;
    private final int iconButtondrawableBaseInset;
    private final int iconButtondrawableShiftInset;
    private Function0 onPillItemClicked;
    private boolean shouldShowDesktopModeButton;
    private final ImageButton splitscreenBtn;
    private MenuStyle style;
    private ActivityManager.RunningTaskInfo taskInfo;
    private WindowDecorationActions windowDecorationActions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class MenuStyle {
        private final int backgroundColor;
        private final ColorStateList buttonColor;
        private final int textColor;

        public MenuStyle(int i, int i2, ColorStateList colorStateList) {
            this.backgroundColor = i;
            this.textColor = i2;
            this.buttonColor = colorStateList;
        }

        public static /* synthetic */ MenuStyle copy$default(MenuStyle menuStyle, int i, int i2, ColorStateList colorStateList, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = menuStyle.backgroundColor;
            }
            if ((i3 & 2) != 0) {
                i2 = menuStyle.textColor;
            }
            if ((i3 & 4) != 0) {
                colorStateList = menuStyle.buttonColor;
            }
            return menuStyle.copy(i, i2, colorStateList);
        }

        public final int component1() {
            return this.backgroundColor;
        }

        public final int component2() {
            return this.textColor;
        }

        public final ColorStateList component3() {
            return this.buttonColor;
        }

        public final MenuStyle copy(int i, int i2, ColorStateList colorStateList) {
            return new MenuStyle(i, i2, colorStateList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MenuStyle)) {
                return false;
            }
            MenuStyle menuStyle = (MenuStyle) obj;
            return this.backgroundColor == menuStyle.backgroundColor && this.textColor == menuStyle.textColor && Intrinsics.areEqual(this.buttonColor, menuStyle.buttonColor);
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final ColorStateList getButtonColor() {
            return this.buttonColor;
        }

        public final int getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            return this.buttonColor.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.textColor, Integer.hashCode(this.backgroundColor) * 31, 31);
        }

        public String toString() {
            int i = this.backgroundColor;
            int i2 = this.textColor;
            ColorStateList colorStateList = this.buttonColor;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("MenuStyle(backgroundColor=", i, i2, ", textColor=", ", buttonColor=");
            sbM.append(colorStateList);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public WindowingPillView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.context = context;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_shift);
        this.iconButtondrawableShiftInset = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_inset_base);
        this.iconButtondrawableBaseInset = dimensionPixelSize2;
        this.iconButtonRippleRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_handle_menu_icon_button_ripple_radius);
        this.iconButtonDrawableInsetsBase = new DrawableInsets(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        this.iconButtonDrawableInsetsLeft = new DrawableInsets(dimensionPixelSize, dimensionPixelSize2, 0, dimensionPixelSize2);
        this.iconButtonDrawableInsetsRight = new DrawableInsets(0, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        this.decorThemeUtil = new DecorThemeUtil(context);
        LayoutInflater.from(context).inflate(R.layout.desktop_mode_window_decor_windowing_pill, (ViewGroup) this, true);
        this.fullscreenBtn = (ImageButton) requireViewById(R.id.fullscreen_button);
        this.splitscreenBtn = (ImageButton) requireViewById(R.id.split_screen_button);
        this.floatingBtn = (ImageButton) requireViewById(R.id.floating_button);
        this.desktopBtn = (ImageButton) requireViewById(R.id.desktop_button);
    }

    private final MenuStyle calculateMenuStyle(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ColorScheme colorScheme = this.decorThemeUtil.getColorScheme(runningTaskInfo);
        return new MenuStyle(ColorKt.m3041toArgb8_81llA(colorScheme.m1190getSurfaceBright0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU()), new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1180getPrimary0d7_KjU()), ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU())}));
    }

    private final DrawableInsets getIconButtonDrawableInsetEnd() {
        return ContextKt.isRtl(this.context) ? this.iconButtonDrawableInsetsLeft : this.iconButtonDrawableInsetsRight;
    }

    private final DrawableInsets getIconButtonDrawableInsetStart() {
        return ContextKt.isRtl(this.context) ? this.iconButtonDrawableInsetsRight : this.iconButtonDrawableInsetsLeft;
    }

    public final void bind(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        this.taskInfo = runningTaskInfo;
        this.style = calculateMenuStyle(runningTaskInfo);
        Drawable background = getBackground();
        MenuStyle menuStyle = this.style;
        if (menuStyle == null) {
            menuStyle = null;
        }
        background.setTint(menuStyle.getBackgroundColor());
        if (!BubbleFlagHelper.enableBubbleToFullscreen() || runningTaskInfo.isFreeform()) {
            this.floatingBtn.setVisibility(8);
        }
        this.fullscreenBtn.setSelected(TaskInfoKt.isFullscreen(runningTaskInfo) && !z);
        this.fullscreenBtn.setEnabled(!TaskInfoKt.isFullscreen(runningTaskInfo) || z);
        ImageButton imageButton = this.fullscreenBtn;
        MenuStyle menuStyle2 = this.style;
        if (menuStyle2 == null) {
            menuStyle2 = null;
        }
        imageButton.setImageTintList(menuStyle2.getButtonColor());
        this.splitscreenBtn.setSelected(z);
        this.splitscreenBtn.setEnabled(!z);
        ImageButton imageButton2 = this.splitscreenBtn;
        MenuStyle menuStyle3 = this.style;
        if (menuStyle3 == null) {
            menuStyle3 = null;
        }
        imageButton2.setImageTintList(menuStyle3.getButtonColor());
        this.floatingBtn.setSelected(TaskInfoKt.isPinned(runningTaskInfo));
        this.floatingBtn.setEnabled(!TaskInfoKt.isPinned(runningTaskInfo));
        ImageButton imageButton3 = this.floatingBtn;
        MenuStyle menuStyle4 = this.style;
        if (menuStyle4 == null) {
            menuStyle4 = null;
        }
        imageButton3.setImageTintList(menuStyle4.getButtonColor());
        this.desktopBtn.setVisibility(this.shouldShowDesktopModeButton ? 0 : 8);
        this.desktopBtn.setSelected(runningTaskInfo.isFreeform());
        this.desktopBtn.setEnabled(!runningTaskInfo.isFreeform());
        ImageButton imageButton4 = this.desktopBtn;
        MenuStyle menuStyle5 = this.style;
        if (menuStyle5 == null) {
            menuStyle5 = null;
        }
        imageButton4.setImageTintList(menuStyle5.getButtonColor());
        ImageButton imageButton5 = this.fullscreenBtn;
        MenuStyle menuStyle6 = this.style;
        if (menuStyle6 == null) {
            menuStyle6 = null;
        }
        imageButton5.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle6.getTextColor(), this.iconButtonRippleRadius, getIconButtonDrawableInsetStart()));
        ImageButton imageButton6 = this.splitscreenBtn;
        MenuStyle menuStyle7 = this.style;
        if (menuStyle7 == null) {
            menuStyle7 = null;
        }
        imageButton6.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle7.getTextColor(), this.iconButtonRippleRadius, this.iconButtonDrawableInsetsBase));
        updateSplitScreenButtonOrientation(runningTaskInfo.configuration);
        ImageButton imageButton7 = this.floatingBtn;
        MenuStyle menuStyle8 = this.style;
        if (menuStyle8 == null) {
            menuStyle8 = null;
        }
        imageButton7.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(menuStyle8.getTextColor(), this.iconButtonRippleRadius, this.iconButtonDrawableInsetsBase));
        ImageButton imageButton8 = this.desktopBtn;
        MenuStyle menuStyle9 = this.style;
        imageButton8.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable((menuStyle9 != null ? menuStyle9 : null).getTextColor(), this.iconButtonRippleRadius, getIconButtonDrawableInsetEnd()));
    }

    public final void initialize(WindowDecorationActions windowDecorationActions, final DesktopModeUiEventLogger desktopModeUiEventLogger, boolean z, Function0 function0) {
        this.windowDecorationActions = windowDecorationActions;
        this.desktopModeUiEventLogger = desktopModeUiEventLogger;
        this.shouldShowDesktopModeButton = z;
        this.onPillItemClicked = function0;
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new ImageButton[]{this.fullscreenBtn, this.splitscreenBtn, this.desktopBtn, this.floatingBtn}).iterator();
        while (it.hasNext()) {
            ((ImageButton) it.next()).setOnClickListener(this);
        }
        this.desktopBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.WindowingPillView.initialize.2
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_DESKTOP_VIEW);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        this.fullscreenBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.WindowingPillView.initialize.3
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_FULLSCREEN);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        this.splitscreenBtn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.windowdecor.WindowingPillView.initialize.4
            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (i == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    DesktopModeUiEventLogger desktopModeUiEventLogger2 = desktopModeUiEventLogger;
                    ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
                    if (runningTaskInfo == null) {
                        runningTaskInfo = null;
                    }
                    desktopModeUiEventLogger2.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.A11Y_APP_HANDLE_MENU_SPLIT_SCREEN);
                }
                return super.performAccessibilityAction(view, i, bundle);
            }
        });
        Context context = this.context;
        ImageButton imageButton = this.fullscreenBtn;
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
        ViewCompat.replaceAccessibilityAction(imageButton, accessibilityActionCompat, context.getString(R.string.app_handle_menu_accessibility_announce, context.getString(R.string.fullscreen_text)), null);
        ViewCompat.replaceAccessibilityAction(this.desktopBtn, accessibilityActionCompat, context.getString(R.string.app_handle_menu_accessibility_announce, context.getString(R.string.desktop_text)), null);
        ViewCompat.replaceAccessibilityAction(this.splitscreenBtn, accessibilityActionCompat, context.getString(R.string.app_handle_menu_accessibility_announce, context.getString(R.string.split_screen_text)), null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.fullscreen_button) {
            WindowDecorationActions windowDecorationActions = this.windowDecorationActions;
            if (windowDecorationActions == null) {
                windowDecorationActions = null;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            if (runningTaskInfo == null) {
                runningTaskInfo = null;
            }
            windowDecorationActions.onToFullscreen(runningTaskInfo.taskId);
        } else if (id == R.id.split_screen_button) {
            WindowDecorationActions windowDecorationActions2 = this.windowDecorationActions;
            if (windowDecorationActions2 == null) {
                windowDecorationActions2 = null;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
            if (runningTaskInfo2 == null) {
                runningTaskInfo2 = null;
            }
            windowDecorationActions2.onToSplitScreen(runningTaskInfo2.taskId);
        } else if (id == R.id.desktop_button) {
            WindowDecorationActions windowDecorationActions3 = this.windowDecorationActions;
            if (windowDecorationActions3 == null) {
                windowDecorationActions3 = null;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo3 = this.taskInfo;
            if (runningTaskInfo3 == null) {
                runningTaskInfo3 = null;
            }
            windowDecorationActions3.onToDesktop(runningTaskInfo3.taskId, DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON);
        } else if (id == R.id.floating_button) {
            WindowDecorationActions windowDecorationActions4 = this.windowDecorationActions;
            if (windowDecorationActions4 == null) {
                windowDecorationActions4 = null;
            }
            ActivityManager.RunningTaskInfo runningTaskInfo4 = this.taskInfo;
            if (runningTaskInfo4 == null) {
                runningTaskInfo4 = null;
            }
            windowDecorationActions4.onToFloat(runningTaskInfo4.taskId);
        }
        Function0 function0 = this.onPillItemClicked;
        (function0 != null ? function0 : null).invoke();
    }

    public final void updateSplitScreenButtonOrientation(Configuration configuration) {
        ImageButton imageButton = this.splitscreenBtn;
        boolean zAllowLeftRightSplitInPortrait = SplitScreenUtils.allowLeftRightSplitInPortrait(this.context.getResources());
        ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
        if (runningTaskInfo == null) {
            runningTaskInfo = null;
        }
        imageButton.setRotation(SplitScreenUtils.isLeftRightSplit(zAllowLeftRightSplitInPortrait, configuration, runningTaskInfo.displayId) ? 0.0f : 90.0f);
    }
}
