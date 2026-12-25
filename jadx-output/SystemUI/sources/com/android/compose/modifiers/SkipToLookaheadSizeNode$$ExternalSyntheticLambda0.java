package com.android.compose.modifiers;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SkipToLookaheadSizeNode$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;

    public /* synthetic */ SkipToLookaheadSizeNode$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Placeable placeable = this.f$0;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        switch (i) {
            case 0:
                placementScope.m3854place70tqf50(placeable, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
                break;
            default:
                placementScope.m3854place70tqf50(placeable, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
                break;
        }
        return Unit.INSTANCE;
    }
}
