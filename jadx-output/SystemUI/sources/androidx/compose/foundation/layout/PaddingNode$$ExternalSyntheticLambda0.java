package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PaddingNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PaddingNode f$0;
    public /* synthetic */ Placeable f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaddingNode paddingNode = this.f$0;
        Placeable placeable = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        boolean z = paddingNode.rtlAware;
        float f = paddingNode.start;
        if (z) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, placementScope.mo233roundToPx0680j_4(f), placementScope.mo233roundToPx0680j_4(paddingNode.top), 0.0f, 4, null);
        } else {
            placementScope.place(placeable, placementScope.mo233roundToPx0680j_4(f), placementScope.mo233roundToPx0680j_4(paddingNode.top), 0.0f);
        }
        return Unit.INSTANCE;
    }
}
