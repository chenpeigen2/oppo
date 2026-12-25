package androidx.compose.material3;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BottomAppBarState$Companion$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BottomAppBarStateImpl bottomAppBarStateImpl = (BottomAppBarStateImpl) ((BottomAppBarState) obj2);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(bottomAppBarStateImpl.getHeightOffsetLimit()), Float.valueOf(bottomAppBarStateImpl.getHeightOffset()), Float.valueOf(bottomAppBarStateImpl.getContentOffset())});
    }
}
