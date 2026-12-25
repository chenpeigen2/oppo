package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntRect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContent$Content$1$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ IntRect f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        IntRect intRect = this.f$2;
        Placeable placeable2 = this.f$3;
        Placeable placeable3 = this.f$4;
        long j = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, 0, i, 0.0f);
        if (intRect != null) {
            placeable2.getClass();
            placementScope.place(placeable2, intRect.getLeft(), intRect.getTop(), 0.0f);
        }
        if (placeable3 != null) {
            placementScope.place(placeable3, 0, Constraints.m4497getMaxHeightimpl(j) - placeable3.getHeight(), 0.0f);
        }
        return Unit.INSTANCE;
    }
}
