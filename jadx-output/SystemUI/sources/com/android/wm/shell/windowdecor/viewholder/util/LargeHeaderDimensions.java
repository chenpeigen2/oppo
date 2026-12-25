package com.android.wm.shell.windowdecor.viewholder.util;

import android.content.res.Resources;
import android.graphics.Rect;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.common.DrawableInsets;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LargeHeaderDimensions implements HeaderDimensions {
    private final DrawableInsets appChipBackgroundInsets;
    private final DrawableInsets closeBackgroundInsets;
    private final DefaultHeaderDimensions defaultHeaderDimensions;
    private final DrawableInsets maximizeBackgroundInsets;
    private final DrawableInsets minimizeBackgroundInsets;
    private final Resources resources;
    private final int windowControlButtonHeight;
    private final Rect windowControlButtonPadding;
    private final int windowControlButtonWidth;

    private LargeHeaderDimensions(Resources resources, DefaultHeaderDimensions defaultHeaderDimensions) {
        this.resources = resources;
        this.defaultHeaderDimensions = defaultHeaderDimensions;
        this.appChipBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_app_chip_ripple_inset_vertical_large), 0, 2, (DefaultConstructorMarker) null);
        this.minimizeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_minimize_ripple_inset_large));
        this.maximizeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_maximize_ripple_inset_large));
        this.closeBackgroundInsets = new DrawableInsets(getDimensionPixelSize(R.dimen.desktop_mode_header_close_ripple_inset_large));
        this.windowControlButtonWidth = getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_width_large);
        this.windowControlButtonHeight = getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_height_large);
        this.windowControlButtonPadding = new Rect(getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large), getDimensionPixelSize(R.dimen.desktop_mode_header_window_control_button_padding_large));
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
        return this.defaultHeaderDimensions.getAppNameMaxWidth();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getButtonCornerRadius() {
        return this.defaultHeaderDimensions.getButtonCornerRadius();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public DrawableInsets getCloseBackgroundInsets() {
        return this.closeBackgroundInsets;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionEmptyDragSpace() {
        return this.defaultHeaderDimensions.getCustomizableRegionEmptyDragSpace();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionMarginEnd() {
        return this.defaultHeaderDimensions.getCustomizableRegionMarginEnd();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getCustomizableRegionMarginStart() {
        return this.defaultHeaderDimensions.getCustomizableRegionMarginStart();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getExpandMenuErrorImageMargin() {
        return this.defaultHeaderDimensions.getExpandMenuErrorImageMargin();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getExpandMenuErrorImageWidth() {
        return this.defaultHeaderDimensions.getExpandMenuErrorImageWidth();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getHeight() {
        return this.defaultHeaderDimensions.getHeight();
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
        return this.defaultHeaderDimensions.getWindowControlButtonMarginEnd();
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public Rect getWindowControlButtonPadding() {
        return this.windowControlButtonPadding;
    }

    @Override // com.android.wm.shell.windowdecor.viewholder.util.HeaderDimensions
    public int getWindowControlButtonWidth() {
        return this.windowControlButtonWidth;
    }

    public LargeHeaderDimensions(Resources resources) {
        this(resources, new DefaultHeaderDimensions(resources));
    }
}
