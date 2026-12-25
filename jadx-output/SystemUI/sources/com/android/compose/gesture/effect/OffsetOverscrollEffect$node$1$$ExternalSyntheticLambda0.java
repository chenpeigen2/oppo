package com.android.compose.gesture.effect;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OffsetOverscrollEffect$node$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MeasureScope f$0;
    public /* synthetic */ OffsetOverscrollEffect f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MeasureScope measureScope = this.f$0;
        OffsetOverscrollEffect offsetOverscrollEffect = this.f$1;
        float f = this.f$2;
        Placeable placeable = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int iM4955computeOffsetwH6b6FI = OffsetOverscrollEffect.Companion.m4955computeOffsetwH6b6FI(measureScope, offsetOverscrollEffect.getOverscrollDistance(), f);
        if (iM4955computeOffsetwH6b6FI != 0) {
            Placeable.PlacementScope.m3853placeWithLayeraW9wM$default(placementScope, placeable, offsetOverscrollEffect.requireConverter().mo4868toIntOffsetBjo55l4(iM4955computeOffsetwH6b6FI), null, 6);
        } else {
            placementScope.place(placeable, 0, 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
