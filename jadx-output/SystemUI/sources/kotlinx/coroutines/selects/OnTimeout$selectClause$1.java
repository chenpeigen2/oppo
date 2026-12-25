package kotlinx.coroutines.selects;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements Function3 {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OnTimeout onTimeout = (OnTimeout) obj;
        SelectInstance selectInstance = (SelectInstance) obj2;
        long j = onTimeout.timeMillis;
        if (j <= 0) {
            selectInstance.selectInRegistrationPhase(Unit.INSTANCE);
        } else {
            OnTimeout$register$action$1 onTimeout$register$action$1 = new OnTimeout$register$action$1();
            onTimeout$register$action$1.$select = selectInstance;
            onTimeout$register$action$1.this$0 = onTimeout;
            VarHandle.storeStoreFence();
            SelectImplementation selectImplementation = (SelectImplementation) selectInstance;
            CoroutineContext context = selectImplementation.getContext();
            selectImplementation.disposeOnCompletion(DelayKt.getDelay(context).invokeOnTimeout(j, onTimeout$register$action$1, context));
        }
        return Unit.INSTANCE;
    }
}
