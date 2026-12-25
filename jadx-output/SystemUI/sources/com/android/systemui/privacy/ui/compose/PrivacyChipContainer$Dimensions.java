package com.android.systemui.privacy.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyChipContainer$Dimensions {
    public static final PrivacyChipContainer$Dimensions INSTANCE = new PrivacyChipContainer$Dimensions();
    public static final float privacyTextExtraPadding = Dp.m4514constructorimpl(4.0f);
    public static final float interItemSpacing = Dp.m4514constructorimpl(2.0f);
    private static final PaddingValues compressedPadding = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(2.0f), Dp.m4514constructorimpl(2.0f), Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(2.0f));
    private static final PaddingValues regularPadding = PaddingKt.m461PaddingValuesa9UjIt4(Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(4.0f), Dp.m4514constructorimpl(6.0f), Dp.m4514constructorimpl(4.0f));
    public static final float iconSize = Dp.m4514constructorimpl(16.0f);

    public final PaddingValues getCompressedPadding() {
        return compressedPadding;
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m6386getIconSizeD9Ej5fM() {
        return iconSize;
    }

    /* renamed from: getInterItemSpacing-D9Ej5fM, reason: not valid java name */
    public final float m6387getInterItemSpacingD9Ej5fM() {
        return interItemSpacing;
    }

    /* renamed from: getPrivacyTextExtraPadding-D9Ej5fM, reason: not valid java name */
    public final float m6388getPrivacyTextExtraPaddingD9Ej5fM() {
        return privacyTextExtraPadding;
    }

    public final PaddingValues getRegularPadding() {
        return regularPadding;
    }
}
