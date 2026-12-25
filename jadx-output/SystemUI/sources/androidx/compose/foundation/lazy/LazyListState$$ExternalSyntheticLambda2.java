package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LazyListState$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ LazyListState$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(LazyListState.m554$r8$lambda$vh9A8quaGdCnS4ybZkK0MA3wQ((LazyListState) obj2, ((Float) obj).floatValue()));
            case 1:
                List list = (List) obj;
                return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), (LazyListPrefetchStrategy) obj2);
            default:
                List list2 = (List) obj;
                return new LazyListState((LazyLayoutCacheWindow) obj2, ((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
        }
    }
}
