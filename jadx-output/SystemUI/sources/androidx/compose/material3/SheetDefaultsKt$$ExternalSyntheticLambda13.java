package androidx.compose.material3;

import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda13 implements Function1 {
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SheetState sheetState = this.f$0;
        float f = this.f$1;
        float offset = sheetState.getAnchoredDraggableState$material3().getOffset();
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() & 4294967295L));
        if (!Float.isNaN(offset) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            reusableGraphicsLayerScope.setScaleX(SheetDefaultsKt.calculateSheetPredictiveBackScaleX(reusableGraphicsLayerScope, f));
            reusableGraphicsLayerScope.setScaleY(SheetDefaultsKt.calculateSheetPredictiveBackScaleY(reusableGraphicsLayerScope, f));
            reusableGraphicsLayerScope.mo3077setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, (offset + fIntBitsToFloat) / fIntBitsToFloat));
        }
        return Unit.INSTANCE;
    }
}
