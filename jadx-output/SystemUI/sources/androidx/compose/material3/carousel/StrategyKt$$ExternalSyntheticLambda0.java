package androidx.compose.material3.carousel;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class StrategyKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ KeylineList f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeylineList keylineList = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        KeylineListScopeImpl keylineListScopeImpl = (KeylineListScopeImpl) obj;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) keylineList);
        Keyline keyline = (Keyline) mutableList.get(i);
        mutableList.remove(i);
        mutableList.add(i2, keyline);
        int size = mutableList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Keyline keyline2 = (Keyline) mutableList.get(i3);
            keylineListScopeImpl.add(keyline2.getSize(), keyline2.isAnchor);
        }
        return Unit.INSTANCE;
    }
}
