package androidx.window.layout.util;

import androidx.core.util.Consumer;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class CallbackWrapper<T> {
    private final Consumer callback;
    private final Executor executor;
    private T lastVal;

    public CallbackWrapper(Executor executor, Consumer consumer) {
        this.executor = executor;
        this.callback = consumer;
    }

    public final void accept(T t) {
        if (Intrinsics.areEqual(this.lastVal, t)) {
            return;
        }
        this.lastVal = t;
        Executor executor = this.executor;
        CallbackWrapper$$ExternalSyntheticLambda0 callbackWrapper$$ExternalSyntheticLambda0 = new CallbackWrapper$$ExternalSyntheticLambda0();
        callbackWrapper$$ExternalSyntheticLambda0.f$0 = this;
        callbackWrapper$$ExternalSyntheticLambda0.f$1 = t;
        VarHandle.storeStoreFence();
        executor.execute(callbackWrapper$$ExternalSyntheticLambda0);
    }

    public final T getLastVal() {
        return this.lastVal;
    }

    public final void setLastVal(T t) {
        this.lastVal = t;
    }
}
