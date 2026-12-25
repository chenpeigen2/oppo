package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class FlowKt__DelayKt$debounceInternal$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Flow $this_debounceInternal;
    final /* synthetic */ Function1 $timeoutMillisSelector;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__DelayKt$debounceInternal$1(Function1 function1, Flow flow, Continuation continuation) {
        super(3, continuation);
        this.$timeoutMillisSelector = function1;
        this.$this_debounceInternal = flow;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FlowKt__DelayKt$debounceInternal$1 flowKt__DelayKt$debounceInternal$1 = new FlowKt__DelayKt$debounceInternal$1(this.$timeoutMillisSelector, this.$this_debounceInternal, (Continuation) obj3);
        flowKt__DelayKt$debounceInternal$1.L$0 = (CoroutineScope) obj;
        flowKt__DelayKt$debounceInternal$1.L$1 = (FlowCollector) obj2;
        return flowKt__DelayKt$debounceInternal$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (r2.emit(r11, r17) == r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f6, code lost:
    
        if (r11.doSelect(r17) != r3) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[PHI: r4 r9 r10
  0x00a5: PHI (r4v3 kotlin.jvm.internal.Ref$LongRef) = (r4v5 kotlin.jvm.internal.Ref$LongRef), (r4v7 kotlin.jvm.internal.Ref$LongRef), (r4v7 kotlin.jvm.internal.Ref$LongRef) binds: [B:28:0x00a3, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r9v3 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r9v8 kotlin.jvm.internal.Ref$ObjectRef)
  (r9v9 kotlin.jvm.internal.Ref$ObjectRef)
  (r9v9 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:28:0x00a3, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]
  0x00a5: PHI (r10v1 kotlinx.coroutines.channels.ReceiveChannel) = 
  (r10v2 kotlinx.coroutines.channels.ReceiveChannel)
  (r10v3 kotlinx.coroutines.channels.ReceiveChannel)
  (r10v3 kotlinx.coroutines.channels.ReceiveChannel)
 binds: [B:28:0x00a3, B:15:0x0068, B:21:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00f6 -> B:7:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
