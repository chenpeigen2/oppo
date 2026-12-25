package com.android.mechanics.behavior;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.mechanics.spec.Mapping;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerticalExpandContainerSpec$createWidthSpec$1$1 implements Mapping {
    public /* synthetic */ float $intrinsicWidth;
    public /* synthetic */ Density $this_with;
    public /* synthetic */ VerticalExpandContainerSpec this$0;

    @Override // com.android.mechanics.spec.Mapping
    public final float map(float f) {
        Density density = this.$this_with;
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.this$0;
        float fMo239toPx0680j_4 = f / density.mo239toPx0680j_4(verticalExpandContainerSpec.m5159getDetachHeightD9Ej5fM());
        if (fMo239toPx0680j_4 < 0.0f) {
            fMo239toPx0680j_4 = 0.0f;
        }
        if (fMo239toPx0680j_4 > 1.0f) {
            fMo239toPx0680j_4 = 1.0f;
        }
        return this.$intrinsicWidth - MathHelpersKt.lerp(density.mo239toPx0680j_4(verticalExpandContainerSpec.m5165getWidthOffsetD9Ej5fM()), 0.0f, fMo239toPx0680j_4);
    }
}
