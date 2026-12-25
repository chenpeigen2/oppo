package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda22 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ ApproachMeasureScope f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        Placeable placeable = this.f$1;
        long j = this.f$2;
        ApproachMeasureScope approachMeasureScope = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (z) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, ((int) (j >> 32)) - placeable.getWidth(), (((int) (j & 4294967295L)) - ((int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() & 4294967295L))) / 2, 0.0f, 4, null);
        } else {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, (((int) (j & 4294967295L)) - ((int) (approachMeasureScope.mo3814getLookaheadSizeYbymL2g() & 4294967295L))) / 2, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
