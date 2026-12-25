package com.android.wm.shell.windowdecor.viewholder;

import android.app.ActivityManager;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageButton;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.ui.graphics.ColorKt;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.common.ButtonBackgroundDrawableUtilsKt;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import com.android.wm.shell.windowdecor.common.Theme;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AppPinnedViewHolder extends WindowDecorationViewHolder<AppPinnedData> {
    private final View captionHandle;
    private final View captionView;
    private final ImageButton closeButton;
    private final ColorScheme darkColors;
    private final DecorThemeUtil decorThemeUtil;
    private final ColorScheme lightColors;
    private final View rootView;
    private final ImageButton settingsButton;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppPinnedData extends WindowDecorationViewHolder.Data {
        private final boolean hasGlobalFocus;
        private final ActivityManager.RunningTaskInfo taskInfo;

        public AppPinnedData(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
            this.taskInfo = runningTaskInfo;
            this.hasGlobalFocus = z;
        }

        public static /* synthetic */ AppPinnedData copy$default(AppPinnedData appPinnedData, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = appPinnedData.taskInfo;
            }
            if ((i & 2) != 0) {
                z = appPinnedData.hasGlobalFocus;
            }
            return appPinnedData.copy(runningTaskInfo, z);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.taskInfo;
        }

        public final boolean component2() {
            return this.hasGlobalFocus;
        }

        public final AppPinnedData copy(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
            return new AppPinnedData(runningTaskInfo, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppPinnedData)) {
                return false;
            }
            AppPinnedData appPinnedData = (AppPinnedData) obj;
            return Intrinsics.areEqual(this.taskInfo, appPinnedData.taskInfo) && this.hasGlobalFocus == appPinnedData.hasGlobalFocus;
        }

        public final boolean getHasGlobalFocus() {
            return this.hasGlobalFocus;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasGlobalFocus) + (this.taskInfo.hashCode() * 31);
        }

        public String toString() {
            return "AppPinnedData(taskInfo=" + this.taskInfo + ", hasGlobalFocus=" + this.hasGlobalFocus + ")";
        }
    }

    public AppPinnedViewHolder(View view, View.OnTouchListener onTouchListener, View.OnGenericMotionListener onGenericMotionListener, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        this.rootView = view;
        View viewRequireViewById = getRootView().requireViewById(R.id.pinned_caption);
        this.captionView = viewRequireViewById;
        View viewRequireViewById2 = getRootView().requireViewById(R.id.caption_handle);
        this.captionHandle = viewRequireViewById2;
        ImageButton imageButton = (ImageButton) getRootView().requireViewById(R.id.settings_button);
        this.settingsButton = imageButton;
        ImageButton imageButton2 = (ImageButton) getRootView().requireViewById(R.id.close_window);
        this.closeButton = imageButton2;
        this.decorThemeUtil = new DecorThemeUtil(getRootView().getContext());
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(getRootView().getContext());
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(getRootView().getContext());
        viewRequireViewById.setOnTouchListener(onTouchListener);
        viewRequireViewById.setOnGenericMotionListener(onGenericMotionListener);
        viewRequireViewById2.setOnTouchListener(onTouchListener);
        imageButton.setOnClickListener(onClickListener);
        imageButton2.setOnClickListener(onClickListener2);
    }

    private final int getDimensionPixelSize(int i) {
        return getRootView().getContext().getResources().getDimensionPixelSize(i);
    }

    private final DrawableInsets getDrawableInsets(int i) {
        return new DrawableInsets(getDimensionPixelSize(i), getDimensionPixelSize(i));
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void bindData(AppPinnedData appPinnedData) {
        boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(appPinnedData.getTaskInfo());
        boolean z = (zIsTransparentCaptionBarAppearance ? this.decorThemeUtil.getAppTheme(appPinnedData.getTaskInfo()) : Theme.DARK) == Theme.DARK;
        ColorScheme colorScheme = this.decorThemeUtil.getColorScheme(z);
        this.captionView.setBackgroundColor(zIsTransparentCaptionBarAppearance ? 0 : ColorKt.m3041toArgb8_81llA(colorScheme.m1192getSurfaceContainerHigh0d7_KjU()));
        int iM3041toArgb8_81llA = ColorKt.m3041toArgb8_81llA(colorScheme.m1172getOnSurface0d7_KjU());
        ColorStateList colorStateListWithAlpha = ColorStateList.valueOf(iM3041toArgb8_81llA).withAlpha((!z || appPinnedData.getHasGlobalFocus()) ? (z || appPinnedData.getHasGlobalFocus()) ? 255 : ThemeUtilsKt.OPACITY_65 : ThemeUtilsKt.OPACITY_55);
        ImageButton imageButton = this.closeButton;
        imageButton.setImageTintList(colorStateListWithAlpha);
        imageButton.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(iM3041toArgb8_81llA, getDimensionPixelSize(R.dimen.desktop_mode_pinned_header_button_corner_radius), getDrawableInsets(R.dimen.desktop_mode_pinned_header_button_inset)));
        ImageButton imageButton2 = this.settingsButton;
        imageButton2.setImageTintList(colorStateListWithAlpha);
        imageButton2.setBackground(ButtonBackgroundDrawableUtilsKt.createBackgroundDrawable(iM3041toArgb8_81llA, getDimensionPixelSize(R.dimen.desktop_mode_pinned_header_button_corner_radius), getDrawableInsets(R.dimen.desktop_mode_pinned_header_button_inset)));
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public View getRootView() {
        return this.rootView;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuClosed() {
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void onHandleMenuOpened() {
    }

    public final void setAppName(CharSequence charSequence) {
        this.closeButton.setContentDescription(getRootView().getContext().getString(R.string.close_button_text, charSequence));
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.WindowDecorationViewHolder
    public void setTaskFocusState(boolean z) {
        ((WindowDecorLinearLayout) this.captionView).setTaskFocusState(z);
    }
}
