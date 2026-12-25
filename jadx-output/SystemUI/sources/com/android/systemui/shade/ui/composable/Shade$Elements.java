package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.LowestZIndexContentPicker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Shade$Elements {
    public static final Shade$Elements INSTANCE = new Shade$Elements();
    private static final ElementKey ShadeHeader = new ElementKey("ShadeHeader", null, null, false, 14, null);
    private static final ElementKey BackgroundScrim = new ElementKey("ShadeBackgroundScrim", null, LowestZIndexContentPicker.INSTANCE, false, 10, null);

    public final ElementKey getBackgroundScrim() {
        return BackgroundScrim;
    }

    public final ElementKey getShadeHeader() {
        return ShadeHeader;
    }
}
