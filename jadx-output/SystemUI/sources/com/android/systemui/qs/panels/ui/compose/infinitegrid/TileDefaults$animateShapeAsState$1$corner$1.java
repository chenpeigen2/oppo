package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileDefaults$animateShapeAsState$1$corner$1 implements CornerSize {
    public /* synthetic */ State $animatedCornerRadius$delegate;

    @Override // androidx.compose.foundation.shape.CornerSize
    /* renamed from: toPx-TmRCtEA */
    public final float mo633toPxTmRCtEA(long j, Density density) {
        return density.mo239toPx0680j_4(((Dp) this.$animatedCornerRadius$delegate.getValue()).value);
    }
}
