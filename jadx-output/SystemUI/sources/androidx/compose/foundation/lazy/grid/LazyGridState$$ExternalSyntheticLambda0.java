package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyGridState$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LazyGridState$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(LazyGridState.$r8$lambda$uzOt0cHOpi6lAmzBcbG91YHbHiU((LazyGridState) obj2, ((Float) obj).floatValue()));
            case 1:
                List list = (List) obj;
                return new LazyGridState((LazyLayoutCacheWindow) obj2, ((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            default:
                List list2 = (List) obj;
                return new LazyGridState(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue(), (LazyGridPrefetchStrategy) obj2);
        }
    }
}
