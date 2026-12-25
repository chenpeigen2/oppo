package com.android.systemui.qs.ui.composable;

import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShade$systemGestureExclusionInShade$1$1 implements Function1 {
    public /* synthetic */ Density $density;
    public /* synthetic */ float $padding;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(-r7) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        float fMo239toPx0680j_4 = (2.0f * this.$density.mo239toPx0680j_4(this.$padding)) + ((int) (r8.mo3828getSizeYbymL2g() >> 32));
        float fMo3828getSizeYbymL2g = (int) (((LayoutCoordinates) obj).mo3828getSizeYbymL2g() & 4294967295L);
        return RectKt.m2861Recttz77jQw(jFloatToRawIntBits, (Float.floatToRawIntBits(fMo3828getSizeYbymL2g) & 4294967295L) | (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32));
    }
}
