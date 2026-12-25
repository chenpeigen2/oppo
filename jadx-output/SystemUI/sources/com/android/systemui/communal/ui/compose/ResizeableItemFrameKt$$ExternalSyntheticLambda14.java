package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ long f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.f$0;
        float f = this.f$1;
        State state = this.f$2;
        State state2 = this.f$3;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        reusableGraphicsLayerScope.setAlpha(((Number) state.getValue()).floatValue());
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(j);
        reusableGraphicsLayerScope.setScaleX(((Number) state2.getValue()).floatValue());
        reusableGraphicsLayerScope.setScaleY(((Number) state2.getValue()).floatValue() * f);
        return Unit.INSTANCE;
    }
}
