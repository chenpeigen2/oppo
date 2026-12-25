package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.AnchoredDraggableState;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ AnchoredDraggableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        float f = this.f$1;
        AnchoredDraggableState anchoredDraggableState = this.f$2;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        float density = ((reusableGraphicsLayerScope.getDensity() * f) + (Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() & 4294967295L)) / 2.0f)) * i;
        float offset = anchoredDraggableState.getOffset();
        Float fValueOf = Float.valueOf(offset);
        if ((Float.floatToRawIntBits(offset) & Integer.MAX_VALUE) >= 2139095040) {
            fValueOf = null;
        }
        reusableGraphicsLayerScope.setTranslationY(density + (fValueOf != null ? fValueOf.floatValue() : 0.0f));
        return Unit.INSTANCE;
    }
}
