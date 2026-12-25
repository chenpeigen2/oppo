package com.android.app.tracing.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class FlowExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.flow.FlowExtKt$onEachTraced$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $action;
        final /* synthetic */ String $name;
        final /* synthetic */ Flow $this_onEachTraced;
        int I$0;
        int I$1;
        int I$2;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, String str, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_onEachTraced = flow;
            this.$name = str;
            this.$action = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_onEachTraced, this.$name, this.$action, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object obj2 = this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$this_onEachTraced;
                String str = this.$name;
                Function2 function2 = this.$action;
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(flow);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.L$3 = SpillingKt.nullOutSpilledVariable(flow);
                this.L$4 = SpillingKt.nullOutSpilledVariable(flow);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 1;
                if (function2.invoke(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.flow.FlowExtKt$stateInTraced$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11451<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowExtKt.stateInTraced(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.flow.FlowExtKt$unsafeFlow$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    public final class C11461 implements Flow {
        public /* synthetic */ Function2 $block;

        @Override // kotlinx.coroutines.flow.Flow
        public final Object collect(FlowCollector flowCollector, Continuation continuation) {
            Object objInvoke = this.$block.invoke(flowCollector, continuation);
            return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }
    }

    public static final <T> SharedFlow asSharedFlowTraced(MutableSharedFlow mutableSharedFlow, String str) {
        return traceAs(FlowKt.asSharedFlow(mutableSharedFlow), str);
    }

    public static final <T> StateFlow asStateFlowTraced(MutableStateFlow mutableStateFlow, String str) {
        return traceAs(FlowKt.asStateFlow(mutableStateFlow), str);
    }

    public static final <T> Object collectLatestTraced(Flow flow, String str, Function2 function2, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(flow, function2, continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final <T> Object collectTraced(Flow flow, String str, FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = flow.collect(flowCollector, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final <T> Flow filterTraced(Flow flow, String str, Function2 function2) {
        FlowExtKt$mapTraced$$inlined$map$1 flowExtKt$mapTraced$$inlined$map$1 = new FlowExtKt$mapTraced$$inlined$map$1(1);
        flowExtKt$mapTraced$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowExtKt$mapTraced$$inlined$map$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowExtKt$mapTraced$$inlined$map$1;
    }

    public static final <T> Flow flowName(Flow flow, String str) {
        return traceAs(flow, str);
    }

    public static final <T, R> Flow mapLatestTraced(Flow flow, String str, Function2 function2) {
        return FlowKt.mapLatest(flow, function2);
    }

    public static final <T, R> Flow mapTraced(Flow flow, String str, Function2 function2) {
        FlowExtKt$mapTraced$$inlined$map$1 flowExtKt$mapTraced$$inlined$map$1 = new FlowExtKt$mapTraced$$inlined$map$1(0);
        flowExtKt$mapTraced$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowExtKt$mapTraced$$inlined$map$1.$transform$inlined$1 = function2;
        VarHandle.storeStoreFence();
        return flowExtKt$mapTraced$$inlined$map$1;
    }

    public static final <T> Flow onEachTraced(Flow flow, String str, Function2 function2) {
        return FlowKt.onEach(flow, new AnonymousClass1(flow, str, function2, null));
    }

    public static final <T> SharedFlow shareInTraced(Flow flow, String str, CoroutineScope coroutineScope, SharingStarted sharingStarted, int i) {
        return traceAs(FlowKt.shareIn(flow, coroutineScope, sharingStarted, i), str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object stateInTraced(kotlinx.coroutines.flow.Flow r4, java.lang.String r5, kotlinx.coroutines.CoroutineScope r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.app.tracing.coroutines.flow.FlowExtKt.C11451
            if (r0 == 0) goto L13
            r0 = r7
            com.android.app.tracing.coroutines.flow.FlowExtKt$stateInTraced$1 r0 = (com.android.app.tracing.coroutines.flow.FlowExtKt.C11451) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.flow.FlowExtKt$stateInTraced$1 r0 = new com.android.app.tracing.coroutines.flow.FlowExtKt$stateInTraced$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            java.lang.Object r4 = r0.L$2
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            java.lang.Object r4 = r0.L$1
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.Flow r4 = (kotlinx.coroutines.flow.Flow) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L36:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r7
            r0.L$1 = r5
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.stateIn(r4, r6, r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            kotlinx.coroutines.flow.StateFlow r7 = (kotlinx.coroutines.flow.StateFlow) r7
            kotlinx.coroutines.flow.StateFlow r4 = traceAs(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.FlowExtKt.stateInTraced(kotlinx.coroutines.flow.Flow, java.lang.String, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> Flow traceAs(Flow flow, String str) {
        return flow;
    }

    public static final <T> MutableSharedFlow traceAs(MutableSharedFlow mutableSharedFlow, String str) {
        return mutableSharedFlow;
    }

    public static final <T, R> Flow transformTraced(Flow flow, String str, Function3 function3) {
        return FlowKt.flow(new FlowExtKt$transformTraced$$inlined$transform$1(flow, function3, null));
    }

    public static final <T> Flow unsafeFlow(Function2 function2) {
        C11461 c11461 = new C11461();
        c11461.$block = function2;
        VarHandle.storeStoreFence();
        return c11461;
    }

    public static final <T, R> Flow unsafeTransform(Flow flow, Function3 function3) {
        FlowExtKt$mapTraced$$inlined$map$1 flowExtKt$mapTraced$$inlined$map$1 = new FlowExtKt$mapTraced$$inlined$map$1(2);
        flowExtKt$mapTraced$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        flowExtKt$mapTraced$$inlined$map$1.$transform$inlined$1 = function3;
        VarHandle.storeStoreFence();
        return flowExtKt$mapTraced$$inlined$map$1;
    }

    public static final String valStr(Function0 function0) {
        return "";
    }

    public static final <T> MutableStateFlow traceAs(MutableStateFlow mutableStateFlow, String str) {
        return mutableStateFlow;
    }

    public static final <T> SharedFlow traceAs(SharedFlow sharedFlow, String str) {
        return sharedFlow;
    }

    public static final <T> StateFlow traceAs(StateFlow stateFlow, String str) {
        return stateFlow;
    }

    public static final <T, R> Flow mapLatestTraced(Flow flow, Function2 function2) {
        return mapLatestTraced(flow, function2);
    }

    public static final <T> Object collectLatestTraced(Flow flow, Function2 function2, Continuation continuation) {
        Object objCollectLatest = FlowKt.collectLatest(flow, function2, continuation);
        return objCollectLatest == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollectLatest : Unit.INSTANCE;
    }

    public static final <T> Object collectTraced(Flow flow, String str, Continuation continuation) {
        Object objCollect = FlowKt.collect(flow, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final <T> Object collectTraced(Flow flow, FlowCollector flowCollector, Continuation continuation) {
        Object objCollect = flow.collect(flowCollector, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public static final <T> StateFlow stateInTraced(Flow flow, String str, CoroutineScope coroutineScope, SharingStarted sharingStarted, T t) {
        return traceAs(FlowKt.stateIn(flow, coroutineScope, sharingStarted, t), str);
    }
}
