package com.android.systemui.media.controls.ui.animation;

import com.android.systemui.monet.ColorScheme;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MediaColorSchemesKt {
    public static final int backgroundFromScheme(ColorScheme colorScheme) {
        return colorScheme.getMaterialScheme().getOnSurface();
    }

    public static final int onPrimaryFromScheme(ColorScheme colorScheme) {
        return colorScheme.getMaterialScheme().getOnPrimaryFixed();
    }

    public static final int outlineFromScheme(ColorScheme colorScheme) {
        return colorScheme.getMaterialScheme().getOutline();
    }

    public static final int primaryFromScheme(ColorScheme colorScheme) {
        return colorScheme.getMaterialScheme().getPrimaryFixed();
    }
}
