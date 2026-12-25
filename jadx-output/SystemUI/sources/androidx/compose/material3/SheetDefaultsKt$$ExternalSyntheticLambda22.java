package androidx.compose.material3;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda22 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        float fCalculateSheetPredictiveBackScaleX = SheetDefaultsKt.calculateSheetPredictiveBackScaleX(graphicsLayerScope, f);
        float fCalculateSheetPredictiveBackScaleY = SheetDefaultsKt.calculateSheetPredictiveBackScaleY(graphicsLayerScope, f);
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setScaleY(fCalculateSheetPredictiveBackScaleY == 0.0f ? 1.0f : fCalculateSheetPredictiveBackScaleX / fCalculateSheetPredictiveBackScaleY);
        reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(SheetDefaultsKt.PredictiveBackChildTransformOrigin);
        return Unit.INSTANCE;
    }
}
