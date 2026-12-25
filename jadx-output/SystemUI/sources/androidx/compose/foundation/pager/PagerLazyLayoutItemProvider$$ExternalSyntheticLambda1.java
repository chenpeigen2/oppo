package androidx.compose.foundation.pager;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerLazyLayoutItemProvider$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ PagerLazyLayoutItemProvider f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider = this.f$0;
        int i = this.f$1;
        Object obj3 = this.f$2;
        int i2 = this.f$3;
        ((Integer) obj2).getClass();
        pagerLazyLayoutItemProvider.Item(i, obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
