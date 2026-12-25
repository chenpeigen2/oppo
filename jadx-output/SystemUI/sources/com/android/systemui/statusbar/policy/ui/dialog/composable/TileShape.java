package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TileShape {
    public static final TileShape INSTANCE = new TileShape();

    public final RoundedCornerShape getTileShape(ModeTileType modeTileType) {
        int iOrdinal = modeTileType.ordinal();
        if (iOrdinal == 0) {
            return RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f));
        }
        if (iOrdinal == 1) {
            return RoundedCornerShapeKt.m639RoundedCornerShapea9UjIt4$default(Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(28.0f), 0.0f, 0.0f, 12);
        }
        if (iOrdinal == 2) {
            return RoundedCornerShapeKt.RoundedCornerShape(0);
        }
        if (iOrdinal == 3) {
            return RoundedCornerShapeKt.m639RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, Dp.m4514constructorimpl(28.0f), Dp.m4514constructorimpl(28.0f), 3);
        }
        if (iOrdinal == 4) {
            return RoundedCornerShapeKt.RoundedCornerShape(28);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
