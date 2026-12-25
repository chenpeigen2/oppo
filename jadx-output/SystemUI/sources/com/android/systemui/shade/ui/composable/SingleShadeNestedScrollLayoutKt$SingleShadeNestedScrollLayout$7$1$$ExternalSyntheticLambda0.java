package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$7$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ Placeable f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        Placeable placeable2 = this.f$3;
        Placeable placeable3 = this.f$4;
        int i3 = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        placementScope.place(placeable, i, i2, 0.0f);
        placementScope.place(placeable2, i, placeable.getHeight() + i2, 0.0f);
        Placeable.PlacementScope.placeWithLayer$default(placementScope, placeable3, 0, i3, null, 12);
        return Unit.INSTANCE;
    }
}
