package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CacheWindowLogic$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CacheWindowLogic f$0;
    public /* synthetic */ CacheWindowScope f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onItemPrefetched(this.f$1, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                break;
            default:
                this.f$0.onItemPrefetched(this.f$1, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
