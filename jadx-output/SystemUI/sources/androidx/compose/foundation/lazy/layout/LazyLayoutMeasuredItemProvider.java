package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutMeasuredItemProvider {
    private final MutableIntObjectMap placeablesCache = IntObjectMapKt.mutableIntObjectMapOf();

    /* renamed from: getAndMeasure--hBUhpc */
    public abstract LazyLayoutMeasuredItem mo551getAndMeasurehBUhpc(int i, int i2, int i3, long j);

    /* renamed from: getPlaceables-3p2s80s, reason: not valid java name */
    public final List<Placeable> m591getPlaceables3p2s80s(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j) {
        List<Placeable> list = (List) this.placeablesCache.get(i);
        if (list != null) {
            return list;
        }
        List<Measurable> listCompose = lazyLayoutMeasureScope.compose(i);
        int size = listCompose.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(listCompose.get(i2).mo3825measureBRTryo0(j));
        }
        this.placeablesCache.set(i, arrayList);
        return arrayList;
    }
}
