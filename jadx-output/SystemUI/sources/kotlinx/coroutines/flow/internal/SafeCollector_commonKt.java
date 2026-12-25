package kotlinx.coroutines.flow.internal;

import com.android.compose.animation.scene.ElementKt$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ScopeCoroutine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SafeCollector_commonKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$unsafeFlow$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Flow {
        public /* synthetic */ Function2 $block;

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objInvoke = this.$block.invoke(flowCollector, continuation);
            return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
    }

    public static final void checkContext(SafeCollector<?> safeCollector, CoroutineContext coroutineContext) {
        SafeCollector_commonKt$$ExternalSyntheticLambda0 safeCollector_commonKt$$ExternalSyntheticLambda0 = new SafeCollector_commonKt$$ExternalSyntheticLambda0();
        safeCollector_commonKt$$ExternalSyntheticLambda0.f$0 = safeCollector;
        VarHandle.storeStoreFence();
        if (((Number) coroutineContext.fold(0, safeCollector_commonKt$$ExternalSyntheticLambda0)).intValue() == safeCollector.collectContextSize) {
            return;
        }
        ElementKt$$ExternalSyntheticBUOutline0.m("Flow invariant is violated:\n\t\tFlow was collected in ", safeCollector.collectContext, ",\n\t\tbut emission happened in ", coroutineContext, ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
    }

    public static final Job transitiveCoroutineParent(Job job, Job job2) {
        while (job != null) {
            if (job == job2 || !(job instanceof ScopeCoroutine)) {
                return job;
            }
            job = ((ScopeCoroutine) job).getParent();
        }
        return null;
    }

    public static final <T> Flow unsafeFlow(Function2 function2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$block = function2;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
