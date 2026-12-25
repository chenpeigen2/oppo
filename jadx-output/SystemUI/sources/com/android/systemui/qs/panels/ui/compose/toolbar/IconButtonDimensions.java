package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconButtonDimensions {
    public static final IconButtonDimensions INSTANCE = new IconButtonDimensions();

    public final float getColoredBackgroundSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(386408119, i, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.IconButtonDimensions.<get-ColoredBackgroundSize> (Toolbar.kt:356)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.toolbar_button_colored_background_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getIconSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2109488637, i, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.IconButtonDimensions.<get-IconSize> (Toolbar.kt:361)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.toolbar_button_icon_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }

    public final float getMinimumSize(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1998467721, i, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.IconButtonDimensions.<get-MinimumSize> (Toolbar.kt:364)");
        }
        float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.toolbar_button_size, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return fDimensionResource;
    }
}
