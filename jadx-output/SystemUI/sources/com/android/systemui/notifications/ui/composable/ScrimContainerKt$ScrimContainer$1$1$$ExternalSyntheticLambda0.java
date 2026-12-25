package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrimContainerKt$ScrimContainer$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Placeable placeable2 = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        IntOffset.Companion companion = IntOffset.Companion;
        placementScope.m3854place70tqf50(placeable, companion.m4554getZeronOccac(), 0.0f);
        placementScope.m3854place70tqf50(placeable2, companion.m4554getZeronOccac(), 0.0f);
        return Unit.INSTANCE;
    }
}
