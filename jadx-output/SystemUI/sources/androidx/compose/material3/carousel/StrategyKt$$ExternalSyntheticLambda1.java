package androidx.compose.material3.carousel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class StrategyKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ KeylineList f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeylineList keylineList = this.f$0;
        float f = this.f$1;
        KeylineListScopeImpl keylineListScopeImpl = (KeylineListScopeImpl) obj;
        int size = keylineList.size();
        for (int i = 0; i < size; i++) {
            Keyline keyline = (Keyline) keylineList.get(i);
            keylineListScopeImpl.add(keyline.getSize() - Math.abs(f), keyline.isAnchor);
        }
        return Unit.INSTANCE;
    }
}
