package androidx.compose.foundation.lazy;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface LazyListScope {
    static /* synthetic */ void item$default(LazyListScope lazyListScope, Object obj, Function3 function3, int i) {
        if ((i & 1) != 0) {
            obj = null;
        }
        lazyListScope.item(obj, null, function3);
    }

    default void item(Object obj, Object obj2, Function3 function3) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void items(int i, Function1 function1, Function1 function12, Function4 function4) {
        throw new IllegalStateException("The method is not implemented");
    }

    default void stickyHeader(Object obj, Object obj2, Function4 function4) {
        LazyListScope$$ExternalSyntheticLambda0 lazyListScope$$ExternalSyntheticLambda0 = new LazyListScope$$ExternalSyntheticLambda0();
        lazyListScope$$ExternalSyntheticLambda0.f$0 = function4;
        VarHandle.storeStoreFence();
        item(obj, obj2, ComposableLambdaKt.composableLambdaInstance(1691919627, true, lazyListScope$$ExternalSyntheticLambda0));
    }
}
