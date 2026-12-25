package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        boolean z = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            placementScope.place(placeable, z ? 0 : ((int) (coordinates.mo3828getSizeYbymL2g() >> 32)) - placeable.getMeasuredWidth(), 0, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
