package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ResizeFrameDimensions {
    public static final ResizeFrameDimensions INSTANCE = new ResizeFrameDimensions();
    public static final float ResizeButtonContentSize = Dp.m4514constructorimpl(32.0f);
    public static final float TouchTargetSize = Dp.m4514constructorimpl(48.0f);
    public static final float BorderWidth = Dp.m4514constructorimpl(2.0f);

    /* renamed from: getBorderWidth-D9Ej5fM, reason: not valid java name */
    public final float m5651getBorderWidthD9Ej5fM() {
        return BorderWidth;
    }

    /* renamed from: getResizeButtonContentSize-D9Ej5fM, reason: not valid java name */
    public final float m5652getResizeButtonContentSizeD9Ej5fM() {
        return ResizeButtonContentSize;
    }

    /* renamed from: getTouchTargetSize-D9Ej5fM, reason: not valid java name */
    public final float m5653getTouchTargetSizeD9Ej5fM() {
        return TouchTargetSize;
    }

    public final PaddingValues resizeButtonPadding(boolean z) {
        float fM4514constructorimpl = Dp.m4514constructorimpl(11.0f);
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(5.0f);
        float fM4514constructorimpl3 = Dp.m4514constructorimpl(8.0f);
        return z ? PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl3, fM4514constructorimpl, fM4514constructorimpl3, fM4514constructorimpl2) : PaddingKt.m461PaddingValuesa9UjIt4(fM4514constructorimpl3, fM4514constructorimpl2, fM4514constructorimpl3, fM4514constructorimpl);
    }

    public final RoundedCornerShape resizeButtonShape(boolean z) {
        return z ? RoundedCornerShapeKt.RoundedCornerShape((12 & 1) != 0 ? 0 : 50, (12 & 2) != 0 ? 0 : 50, (12 & 4) != 0 ? 0 : 50, (12 & 8) != 0 ? 0 : 50) : RoundedCornerShapeKt.RoundedCornerShape((12 & 1) != 0 ? 0 : 50, (12 & 2) != 0 ? 0 : 50, (12 & 4) != 0 ? 0 : 50, (12 & 8) != 0 ? 0 : 50);
    }
}
