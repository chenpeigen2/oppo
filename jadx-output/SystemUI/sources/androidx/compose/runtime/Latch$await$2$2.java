package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Latch$await$2$2 implements Function1 {
    public /* synthetic */ CancellableContinuationImpl $co;
    public /* synthetic */ Latch this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = this.this$0.lock;
        Latch latch = this.this$0;
        CancellableContinuationImpl cancellableContinuationImpl = this.$co;
        synchronized (obj2) {
            latch.awaiters.remove(cancellableContinuationImpl);
        }
        return Unit.INSTANCE;
    }
}
