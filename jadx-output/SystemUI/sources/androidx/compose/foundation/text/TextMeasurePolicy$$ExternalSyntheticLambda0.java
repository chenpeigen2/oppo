package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ List f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        List list2 = this.f$1;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Pair pair = (Pair) list.get(i);
                placementScope.m3854place70tqf50((Placeable) pair.component1(), ((IntOffset) pair.component2()).packedValue, 0.0f);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Pair pair2 = (Pair) ((ArrayList) list2).get(i2);
                Placeable placeable = (Placeable) pair2.component1();
                Function0 function0 = (Function0) pair2.component2();
                placementScope.m3854place70tqf50(placeable, function0 != null ? ((IntOffset) function0.invoke()).packedValue : IntOffset.Companion.m4554getZeronOccac(), 0.0f);
            }
        }
        return Unit.INSTANCE;
    }
}
