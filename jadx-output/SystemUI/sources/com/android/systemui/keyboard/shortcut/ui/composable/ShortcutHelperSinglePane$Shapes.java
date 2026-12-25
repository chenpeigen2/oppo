package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutHelperSinglePane$Shapes {
    public static final ShortcutHelperSinglePane$Shapes INSTANCE = new ShortcutHelperSinglePane$Shapes();
    private static final Shape singlePaneCategory;
    private static final RoundedCornerShape singlePaneFirstCategory;
    private static final RoundedCornerShape singlePaneLastCategory;
    private static final RoundedCornerShape singlePaneSingleCategory;

    static {
        ShortcutHelperSinglePane$Dimensions shortcutHelperSinglePane$Dimensions = ShortcutHelperSinglePane$Dimensions.INSTANCE;
        singlePaneFirstCategory = RoundedCornerShapeKt.m639RoundedCornerShapea9UjIt4$default(shortcutHelperSinglePane$Dimensions.m5923getSinglePaneCategoryCornerRadiusD9Ej5fM(), shortcutHelperSinglePane$Dimensions.m5923getSinglePaneCategoryCornerRadiusD9Ej5fM(), 0.0f, 0.0f, 12);
        singlePaneLastCategory = RoundedCornerShapeKt.m639RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, shortcutHelperSinglePane$Dimensions.m5923getSinglePaneCategoryCornerRadiusD9Ej5fM(), shortcutHelperSinglePane$Dimensions.m5923getSinglePaneCategoryCornerRadiusD9Ej5fM(), 3);
        singlePaneSingleCategory = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(shortcutHelperSinglePane$Dimensions.m5923getSinglePaneCategoryCornerRadiusD9Ej5fM());
        singlePaneCategory = RectangleShapeKt.getRectangleShape();
    }

    public final Shape getSinglePaneCategory() {
        return singlePaneCategory;
    }

    public final RoundedCornerShape getSinglePaneFirstCategory() {
        return singlePaneFirstCategory;
    }

    public final RoundedCornerShape getSinglePaneLastCategory() {
        return singlePaneLastCategory;
    }

    public final RoundedCornerShape getSinglePaneSingleCategory() {
        return singlePaneSingleCategory;
    }
}
