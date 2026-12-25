package androidx.compose.foundation.style;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class StyleOuterNode$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ StyleOuterNode f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StyleOuterNode styleOuterNode = this.f$0;
        long j = this.f$1;
        Placeable placeable = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        float f3 = this.f$5;
        float f4 = this.f$6;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        ResolvedStyle resolvedStyleCurrentLayoutStyle = styleOuterNode.currentLayoutStyle();
        int iRound = (Float.isNaN(resolvedStyleCurrentLayoutStyle.getRight$foundation()) || !Float.isNaN(resolvedStyleCurrentLayoutStyle.getLeft$foundation())) ? Math.round(f2) : (Constraints.m4498getMaxWidthimpl(j) - placeable.getWidth()) - Math.round(f);
        int iRound2 = (Float.isNaN(resolvedStyleCurrentLayoutStyle.getBottom$foundation()) || !Float.isNaN(resolvedStyleCurrentLayoutStyle.getTop$foundation())) ? Math.round(f4) : (Constraints.m4497getMaxHeightimpl(j) - placeable.getHeight()) - Math.round(f3);
        if ((resolvedStyleCurrentLayoutStyle.flags & 4) != 0) {
            Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable, iRound, iRound2, styleOuterNode.getLayerBlockNonNull$foundation(), 4);
        } else {
            placementScope.place(placeable, iRound, iRound2, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
