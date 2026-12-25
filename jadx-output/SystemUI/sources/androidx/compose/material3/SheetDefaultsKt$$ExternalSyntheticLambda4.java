package androidx.compose.material3;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SheetDefaultsKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SheetDefaultsKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        float fIntBitsToFloat = 1.0f;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SheetState sheetState = (SheetState) obj2;
                GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
                float offset = sheetState.getAnchoredDraggableState$material3().getOffset();
                float fMinPosition = ((DefaultDraggableAnchors) sheetState.getAnchoredDraggableState$material3().getAnchors()).minPosition();
                float f = offset < fMinPosition ? fMinPosition - offset : 0.0f;
                if (f > 0.0f) {
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
                    fIntBitsToFloat = (Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() & 4294967295L)) + f) / Float.intBitsToFloat((int) (4294967295L & reusableGraphicsLayerScope.mo3070getSizeNHjbRc()));
                }
                ReusableGraphicsLayerScope reusableGraphicsLayerScope2 = (ReusableGraphicsLayerScope) graphicsLayerScope;
                reusableGraphicsLayerScope2.setScaleY(fIntBitsToFloat);
                reusableGraphicsLayerScope2.mo3077setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
                return Unit.INSTANCE;
            case 1:
                SheetState sheetState2 = (SheetState) obj2;
                GraphicsLayerScope graphicsLayerScope2 = (GraphicsLayerScope) obj;
                float offset2 = sheetState2.getAnchoredDraggableState$material3().getOffset();
                float fMinPosition2 = ((DefaultDraggableAnchors) sheetState2.getAnchoredDraggableState$material3().getAnchors()).minPosition();
                float f2 = offset2 < fMinPosition2 ? fMinPosition2 - offset2 : 0.0f;
                if (f2 > 0.0f) {
                    ReusableGraphicsLayerScope reusableGraphicsLayerScope3 = (ReusableGraphicsLayerScope) graphicsLayerScope2;
                    fIntBitsToFloat = 1.0f / ((Float.intBitsToFloat((int) (reusableGraphicsLayerScope3.mo3070getSizeNHjbRc() & 4294967295L)) + f2) / Float.intBitsToFloat((int) (4294967295L & reusableGraphicsLayerScope3.mo3070getSizeNHjbRc())));
                }
                ReusableGraphicsLayerScope reusableGraphicsLayerScope4 = (ReusableGraphicsLayerScope) graphicsLayerScope2;
                reusableGraphicsLayerScope4.setScaleY(fIntBitsToFloat);
                reusableGraphicsLayerScope4.mo3077setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, 0.0f));
                return Unit.INSTANCE;
            case 2:
                ((Float) obj).getClass();
                return Float.valueOf(((Number) ((SheetState) obj2).getPositionalThreshold$material3().invoke()).floatValue());
            default:
                SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
                SemanticsPropertiesKt.setPaneTitle(semanticsPropertyReceiver, (String) obj2);
                SemanticsPropertiesKt.setTraversalIndex(semanticsPropertyReceiver, 0.0f);
                return Unit.INSTANCE;
        }
    }
}
