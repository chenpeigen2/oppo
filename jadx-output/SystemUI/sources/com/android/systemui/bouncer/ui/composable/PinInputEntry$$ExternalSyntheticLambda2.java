package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinInputEntry$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        float f = this.f$1;
        State state = this.f$2;
        State state2 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, placementScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(Dp.m4514constructorimpl(((Dp) state.getValue()).value - ((Dp) state2.getValue()).value) / 2.0f)), placementScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(Dp.m4514constructorimpl(f - ((Dp) state2.getValue()).value) / 2.0f)), 0.0f);
        return Unit.INSTANCE;
    }
}
