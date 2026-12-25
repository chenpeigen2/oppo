package androidx.compose.foundation.pager;

import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerMeasureKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((MeasuredPage) ((ArrayList) list).get(i)).place(placementScope);
        }
        return Unit.INSTANCE;
    }
}
