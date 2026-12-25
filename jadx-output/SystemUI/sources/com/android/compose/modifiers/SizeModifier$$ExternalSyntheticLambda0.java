package com.android.compose.modifiers;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SizeModifier$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = SizeModifier.$r8$clinit;
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
