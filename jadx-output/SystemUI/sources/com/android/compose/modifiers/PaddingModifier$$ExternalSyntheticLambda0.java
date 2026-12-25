package com.android.compose.modifiers;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PaddingModifier$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PaddingModifier f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaddingModifier paddingModifier = this.f$0;
        Placeable placeable = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (paddingModifier.rtlAware) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i, i2, 0.0f, 4, null);
        } else {
            placementScope.place(placeable, i, i2, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
