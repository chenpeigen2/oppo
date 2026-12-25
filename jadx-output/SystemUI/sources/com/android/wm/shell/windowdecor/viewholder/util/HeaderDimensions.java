package com.android.wm.shell.windowdecor.viewholder.util;

import android.graphics.Rect;
import com.android.wm.shell.windowdecor.common.DrawableInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface HeaderDimensions {
    DrawableInsets getAppChipBackgroundInsets();

    int getAppNameMaxWidth();

    int getButtonCornerRadius();

    DrawableInsets getCloseBackgroundInsets();

    int getCustomizableRegionEmptyDragSpace();

    int getCustomizableRegionMarginEnd();

    int getCustomizableRegionMarginStart();

    int getExpandMenuErrorImageMargin();

    int getExpandMenuErrorImageWidth();

    int getHeight();

    DrawableInsets getMaximizeBackgroundInsets();

    DrawableInsets getMinimizeBackgroundInsets();

    int getWindowControlButtonHeight();

    int getWindowControlButtonMarginEnd();

    Rect getWindowControlButtonPadding();

    int getWindowControlButtonWidth();
}
