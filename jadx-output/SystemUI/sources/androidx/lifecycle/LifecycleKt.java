package androidx.lifecycle;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class LifecycleKt {
    public static final LifecycleObserver addObserver(Lifecycle lifecycle, Function3 function3) {
        LifecycleKt$addObserver$observer$1 lifecycleKt$addObserver$observer$1 = new LifecycleKt$addObserver$observer$1(0);
        lifecycleKt$addObserver$observer$1.$action = function3;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(lifecycleKt$addObserver$observer$1);
        return lifecycleKt$addObserver$observer$1;
    }

    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, SupervisorKt.SupervisorJob(null).plus(Dispatchers.getMain().getImmediate()));
        } while (!lifecycle.getInternalScopeRef().compareAndSet(lifecycleCoroutineScopeImpl));
        BuildersKt.launch$default(lifecycleCoroutineScopeImpl, Dispatchers.getMain().getImmediate(), null, new LifecycleCoroutineScopeImpl$register$1(lifecycleCoroutineScopeImpl, null), 2);
        return lifecycleCoroutineScopeImpl;
    }

    public static final Flow getEventFlow(Lifecycle lifecycle) {
        return FlowKt.flowOn(FlowKt.callbackFlow(new LifecycleKt$eventFlow$1(lifecycle, null)), Dispatchers.getMain().getImmediate());
    }
}
