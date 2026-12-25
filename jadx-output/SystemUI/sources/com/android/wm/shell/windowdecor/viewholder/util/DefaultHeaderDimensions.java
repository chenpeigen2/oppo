package com.android.wm.shell.windowdecor.viewholder.util;

import android.content.res.Resources;
import android.graphics.Rect;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultHeaderDimensions implements HeaderDimensions {
    private final Resources resources;
    private final int height = getDimensionPixelSize(SystemBarUtils.getDesktopViewAppHeaderHeightId());
    private final int buttonCornerRadius = getDimensionPixelSize(R.dimen.desktop_mode_header_buttons_ripple_radius);
    private final int appNameMaxWidth = getDimensionPixelSize(R.dimen.desktop_mode_header_app_name_max_width);
    private final int expandMenuErrorImageWidth = getDimensionPixelSize(R.dimen.desktop_mode_header_expand_menu_error_image_width);
    private final int expandMenuErrorImageMargin = getDimensionPixelSize(R.dimen.desktop_mode_header_expand_menu_error_image_margin);
    private final DrawableInsets appChipBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_app_chip_ripple_inset_vertical), 0, 2, (DefaultConstructorMarker) null);
    private final DrawableInsets minimizeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_vertical), getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_horizontal));
    private final DrawableInsets maximizeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_vertical), getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_horizontal));
    private final DrawableInsets closeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_vertical), getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_horizontal));
    private final int windowControlButtonWidth = getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_width);
    private final int windowControlButtonHeight = getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_height);
    private final Rect windowControlButtonPadding = new Rect(getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_horizontal), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_vertical), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_horizontal), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_vertical));
    private final int windowControlButtonMarginEnd = getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_end);
    private final int customizableRegionMarginStart = getDimensionPixelSize(R.dimen.desktop_mode_customizable_caption_margin_start);
    private final int customizableRegionEmptyDragSpace = getDimensionPixelSize(R.dimen.desktop_mode_customizable_caption_drag_only_width);

    public DefaultHeaderDimensions(Resources resources) {
        this.resources = resources;
    }

    private final int getDimensionPixelSize(int i) {
        return this.resources.getDimensionPixelSize(i);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public DrawableInsets getAppChipBackgroundInsets() {
        return this.appChipBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getAppNameMaxWidth() {
        return this.appNameMaxWidth;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getButtonCornerRadius() {
        return this.buttonCornerRadius;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public DrawableInsets getCloseBackgroundInsets() {
        return this.closeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionEmptyDragSpace() {
        return this.customizableRegionEmptyDragSpace;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionMarginEnd() {
        return getCustomizableRegionEmptyDragSpace() + ((getWindowControlButtonMarginEnd() + getWindowControlButtonWidth()) * 3);
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionMarginStart() {
        return this.customizableRegionMarginStart;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getExpandMenuErrorImageMargin() {
        return this.expandMenuErrorImageMargin;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getExpandMenuErrorImageWidth() {
        return this.expandMenuErrorImageWidth;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getHeight() {
        return this.height;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public DrawableInsets getMaximizeBackgroundInsets() {
        return this.maximizeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public DrawableInsets getMinimizeBackgroundInsets() {
        return this.minimizeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getWindowControlButtonHeight() {
        return this.windowControlButtonHeight;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getWindowControlButtonMarginEnd() {
        return this.windowControlButtonMarginEnd;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public Rect getWindowControlButtonPadding() {
        return this.windowControlButtonPadding;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getWindowControlButtonWidth() {
        return this.windowControlButtonWidth;
    }
}
