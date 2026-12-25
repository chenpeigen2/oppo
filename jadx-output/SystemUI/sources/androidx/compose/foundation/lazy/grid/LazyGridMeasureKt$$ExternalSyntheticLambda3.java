package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridMeasureKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        List list2 = this.f$1;
        boolean z = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((LazyGridMeasuredItem) ((ArrayList) list).get(i)).place(placementScope, z);
        }
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((LazyGridMeasuredItem) list2.get(i2)).place(placementScope, z);
        }
        return Unit.INSTANCE;
    }
}
