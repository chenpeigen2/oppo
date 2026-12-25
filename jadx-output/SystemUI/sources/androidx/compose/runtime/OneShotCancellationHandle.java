package androidx.compose.runtime;

import androidx.compose.runtime.internal.AtomicBoolean;
import androidx.compose.runtime.internal.AtomicInt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OneShotCancellationHandle implements CancellationHandle {
    private final Function0 action;
    private final AtomicInt didFireCancellation = AtomicBoolean.m2689constructorimpl(false);

    public OneShotCancellationHandle(Function0 function0) {
        this.action = function0;
    }

    @Override // androidx.compose.runtime.CancellationHandle
    public final void cancel() {
        if (this.didFireCancellation.compareAndSet(1, 1)) {
            return;
        }
        this.action.invoke();
    }
}
