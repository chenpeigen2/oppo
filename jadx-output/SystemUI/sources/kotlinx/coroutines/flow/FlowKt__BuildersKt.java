package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.channels.BufferOverflow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class FlowKt__BuildersKt {
    public static final <T> Flow asFlow(Function0 function0) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1(0);
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1.$this_asFlow$inlined = function0;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow callbackFlow(Function2 function2) {
        return new CallbackFlowBuilder(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final <T> Flow channelFlow(Function2 function2) {
        return new ChannelFlowBuilder(function2, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND);
    }

    public static final <T> Flow emptyFlow() {
        return EmptyFlow.INSTANCE;
    }

    public static final <T> Flow flow(Function2 function2) {
        return new SafeFlow(function2);
    }

    public static final <T> Flow flowOf(T t) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1(1);
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1.$this_asFlow$inlined = t;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow asFlow(Function1 function1) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2.$this_asFlow$inlined = function1;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$2;
    }

    public static final <T> Flow flowOf(T... tArr) {
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1();
        flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.$elements$inlined = tArr;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
    }

    public static final <T> Flow asFlow(Iterable<? extends T> iterable) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3.$this_asFlow$inlined = iterable;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3;
    }

    public static final <T> Flow asFlow(Iterator<? extends T> it) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4.$this_asFlow$inlined = it;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$4;
    }

    public static final <T> Flow asFlow(Sequence sequence) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5.$this_asFlow$inlined = sequence;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$5;
    }

    public static final <T> Flow asFlow(T[] tArr) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6.$this_asFlow$inlined = tArr;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$6;
    }

    public static final Flow asFlow(int[] iArr) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7.$this_asFlow$inlined = iArr;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7;
    }

    public static final Flow asFlow(long[] jArr) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.$this_asFlow$inlined = jArr;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8;
    }

    public static final Flow asFlow(IntRange intRange) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9.$this_asFlow$inlined = intRange;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$9;
    }

    public static final Flow asFlow(LongRange longRange) {
        FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 = new FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10();
        flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10.$this_asFlow$inlined = longRange;
        VarHandle.storeStoreFence();
        return flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10;
    }
}
