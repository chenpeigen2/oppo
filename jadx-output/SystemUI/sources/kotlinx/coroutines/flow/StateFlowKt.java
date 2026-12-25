package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StateFlowKt {
    private static final Symbol NONE = new Symbol("NONE");
    private static final Symbol PENDING = new Symbol("PENDING");

    public static final <T> MutableStateFlow MutableStateFlow(T t) {
        if (t == null) {
            t = (T) NullSurrogateKt.NULL;
        }
        return new StateFlowImpl(t);
    }

    public static final <T> Flow fuseStateFlow(StateFlow stateFlow, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? SharedFlowKt.fuseSharedFlow(stateFlow, coroutineContext, i, bufferOverflow) : stateFlow;
    }

    public static final <T> T getAndUpdate(MutableStateFlow mutableStateFlow, Function1 function1) {
        T t;
        do {
            t = (T) mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(t, function1.invoke(t)));
        return t;
    }

    public static final <T> void update(MutableStateFlow mutableStateFlow, Function1 function1) {
        Object value;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, function1.invoke(value)));
    }

    public static final <T> T updateAndGet(MutableStateFlow mutableStateFlow, Function1 function1) {
        Object value;
        T t;
        do {
            value = mutableStateFlow.getValue();
            t = (T) function1.invoke(value);
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, t));
        return t;
    }
}
