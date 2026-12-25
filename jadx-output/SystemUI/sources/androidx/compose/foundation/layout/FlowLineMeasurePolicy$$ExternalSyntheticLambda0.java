package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowLineMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int[] f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Placeable[] f$4;
    public /* synthetic */ FlowLineMeasurePolicy f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ LayoutDirection f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int[] f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int[] iArr = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        Placeable[] placeableArr = this.f$4;
        FlowLineMeasurePolicy flowLineMeasurePolicy = this.f$5;
        int i4 = this.f$6;
        LayoutDirection layoutDirection = this.f$7;
        int i5 = this.f$8;
        int[] iArr2 = this.f$9;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int i6 = iArr != null ? iArr[i] : 0;
        for (int i7 = i2; i7 < i3; i7++) {
            Placeable placeable = placeableArr[i7];
            placeable.getClass();
            FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) flowLineMeasurePolicy;
            int crossAxisPosition = flowMeasurePolicy.getCrossAxisPosition(placeable, i4, layoutDirection, i5) + i6;
            if (flowMeasurePolicy.isHorizontal) {
                placementScope.place(placeable, iArr2[i7 - i2], crossAxisPosition, 0.0f);
            } else {
                placementScope.place(placeable, crossAxisPosition, iArr2[i7 - i2], 0.0f);
            }
        }
        return Unit.INSTANCE;
    }
}
