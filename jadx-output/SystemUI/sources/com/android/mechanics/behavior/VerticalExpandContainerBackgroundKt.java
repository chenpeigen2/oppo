package com.android.mechanics.behavior;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VerticalExpandContainerBackgroundKt {
    /* renamed from: verticalEdgeExpandContainerBackground-bw27NRU, reason: not valid java name */
    public static final Modifier m5154verticalEdgeExpandContainerBackgroundbw27NRU(Modifier modifier, long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        return modifier.then(new EdgeContainerExpansionBackgroundElement(j, verticalExpandContainerSpec));
    }

    /* renamed from: verticalExpandContainerBackground-bw27NRU, reason: not valid java name */
    public static final Modifier m5155verticalExpandContainerBackgroundbw27NRU(Modifier modifier, long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        return modifier.then(verticalExpandContainerSpec.isFloating ? m5156verticalFloatingExpandContainerBackgroundbw27NRU(Modifier.Companion, j, verticalExpandContainerSpec) : m5154verticalEdgeExpandContainerBackgroundbw27NRU(Modifier.Companion, j, verticalExpandContainerSpec));
    }

    /* renamed from: verticalFloatingExpandContainerBackground-bw27NRU, reason: not valid java name */
    public static final Modifier m5156verticalFloatingExpandContainerBackgroundbw27NRU(Modifier modifier, long j, VerticalExpandContainerSpec verticalExpandContainerSpec) {
        VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0 verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0 = new VerticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0();
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0.f$0 = verticalExpandContainerSpec;
        verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0.f$1 = j;
        VarHandle.storeStoreFence();
        return DrawModifierKt.drawWithCache(modifier, verticalExpandContainerBackgroundKt$$ExternalSyntheticLambda0);
    }
}
