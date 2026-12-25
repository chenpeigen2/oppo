package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GridDragDropStateKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GridDragDropState gridDragDropState = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        State state = this.f$2;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (gridDragDropState.m5645getDraggingItemOffsetF1C5BW0() >> 32));
        if (LayoutDirection.Ltr != layoutDirection) {
            fIntBitsToFloat = -fIntBitsToFloat;
        }
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setTranslationX(fIntBitsToFloat);
        reusableGraphicsLayerScope.setTranslationY(Float.intBitsToFloat((int) (gridDragDropState.m5645getDraggingItemOffsetF1C5BW0() & 4294967295L)));
        reusableGraphicsLayerScope.setAlpha(((Number) state.getValue()).floatValue());
        return Unit.INSTANCE;
    }
}
