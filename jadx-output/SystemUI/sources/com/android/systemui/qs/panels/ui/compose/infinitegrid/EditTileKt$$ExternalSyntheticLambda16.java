package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, this.f$0, MathKt.roundToInt(this.f$1), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
