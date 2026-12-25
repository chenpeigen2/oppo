package com.android.mechanics.compose.modifier;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ VerticalTactileSurfaceRevealNode f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode = this.f$1;
        long j = this.f$2;
        long jM4554getZeronOccac = IntOffset.Companion.m4554getZeronOccac();
        VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3 verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3 = new VerticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3();
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3.f$0 = verticalTactileSurfaceRevealNode;
        verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3.f$1 = j;
        VarHandle.storeStoreFence();
        Placeable.PlacementScope.m3853placeWithLayeraW9wM$default((Placeable.PlacementScope) obj, placeable, jM4554getZeronOccac, verticalTactileSurfaceRevealNode$$ExternalSyntheticLambda3, 2);
        return Unit.INSTANCE;
    }
}
