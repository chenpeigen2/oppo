package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        List list2 = this.f$1;
        int i = this.f$2;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            placementScope.place((Placeable) ((ArrayList) list).get(i2), 0, 0, 0.0f);
        }
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            placementScope.place((Placeable) ((ArrayList) list2).get(i3), 0, i, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
