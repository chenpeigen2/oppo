package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrefetchMetrics {
    private final MutableScatterMap averagesByContentType = ScatterMapKt.mutableScatterMapOf();
    private Averages lastUsedAverage;
    private Object lastUsedContentType;

    public final Averages getAverage(Object obj) {
        Averages averages = this.lastUsedAverage;
        if (this.lastUsedContentType == obj && averages != null) {
            return averages;
        }
        MutableScatterMap mutableScatterMap = this.averagesByContentType;
        Object obj2 = mutableScatterMap.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            Averages averages2 = new Averages();
            averages2.nestedPrefetchCount = -1;
            mutableScatterMap.set(obj, averages2);
            obj3 = averages2;
        }
        Averages averages3 = (Averages) obj3;
        this.lastUsedContentType = obj;
        this.lastUsedAverage = averages3;
        return averages3;
    }
}
