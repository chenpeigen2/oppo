package com.android.app.tracing.coroutines;

import android.os.Trace;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CoroutineTracingKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$coroutineScopeTraced$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        final /* synthetic */ Function0 $spanName;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function0 function0, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$spanName = function0;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$spanName, this.$block, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function0 function0 = this.$spanName;
            Function2 function2 = this.$block;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$2 = SpillingKt.nullOutSpilledVariable(function0);
            this.L$3 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 1;
            Object objInvoke = function2.invoke(coroutineScope, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$launchInTraced$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_launchInTraced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$this_launchInTraced = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_launchInTraced, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$this_launchInTraced;
                this.label = 1;
                if (FlowKt.collect(flow, this) == coroutine_suspended) {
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
    /* renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$launchInTraced$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $this_launchInTraced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Flow flow, Continuation continuation) {
            super(2, continuation);
            this.$this_launchInTraced = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$this_launchInTraced, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$this_launchInTraced;
                this.label = 1;
                if (FlowKt.collect(flow, this) == coroutine_suspended) {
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
    /* renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11431<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CoroutineTracingKt.withContextTraced((Function0) null, (CoroutineContext) null, (Function2) null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes5.dex */
    final class C11443<T> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CoroutineTracingKt.withContextTraced((String) null, (CoroutineContext) null, (Function2) null, this);
        }
    }

    public static final CoroutineContext addName(Function0 function0, CoroutineContext coroutineContext) {
        return coroutineContext;
    }

    public static final <T> Deferred asyncTraced(CoroutineScope coroutineScope, Function0 function0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static /* synthetic */ Deferred asyncTraced$default(CoroutineScope coroutineScope, String str, CoroutineDispatcher coroutineDispatcher, Function2 function2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        CoroutineContext coroutineContext = coroutineDispatcher;
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return asyncTraced(coroutineScope, str, coroutineContext, CoroutineStart.DEFAULT, function2);
    }

    public static final <R> Object coroutineScopeTraced(Function0 function0, Function2 function2, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(function0, function2, null), continuation);
    }

    public static final <T> Job launchInTraced(Flow flow, Function0 function0, CoroutineScope coroutineScope) {
        return BuildersKt.launch(coroutineScope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new AnonymousClass1(flow, null));
    }

    public static final Job launchTraced(CoroutineScope coroutineScope, Function0 function0, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static /* synthetic */ Job launchTraced$default(CoroutineScope coroutineScope, String str, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return launchTraced(coroutineScope, str, coroutineContext, coroutineStart, function2);
    }

    public static final <T> T runBlockingTraced(String str, CoroutineContext coroutineContext, Function2 function2) {
        String str2;
        if (Trace.isTagEnabled(4096L)) {
            if (str == null) {
                String name = function2.getClass().getName();
                str = StringsKt__StringsKt.substringAfterLast(name, ".", name);
            }
            str2 = "runBlocking:" + ((Object) str);
        } else {
            str2 = null;
        }
        boolean z = str2 != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str2);
        }
        try {
            return (T) BuildersKt.runBlocking(coroutineContext, function2);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static /* synthetic */ Object runBlockingTraced$default(CoroutineContext coroutineContext, Function2 function2, int i) {
        if ((i & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return runBlockingTraced((String) null, coroutineContext, function2);
    }

    public static final <T, R> T traceCoroutine(R r, Function0 function0, Function1 function1) {
        return (T) function1.invoke(r);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object withContextTraced(java.lang.String r4, kotlin.coroutines.CoroutineContext r5, kotlin.jvm.functions.Function2 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.app.tracing.coroutines.CoroutineTracingKt.C11443
            if (r0 == 0) goto L13
            r0 = r7
            com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$3 r0 = (com.android.app.tracing.coroutines.CoroutineTracingKt.C11443) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$3 r0 = new com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$3
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3d
            java.lang.Object r4 = r0.L$4
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r4 = r0.L$3
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            java.lang.Object r4 = r0.L$2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r4 = r0.L$1
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            java.lang.Object r4 = r0.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L77
        L3d:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L44:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$3 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$4 = r4
            r4 = 0
            r0.I$0 = r4
            r0.I$1 = r4
            r0.I$2 = r4
            r0.I$3 = r4
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r7 != r1) goto L77
            return r1
        L77:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.CoroutineTracingKt.withContextTraced(java.lang.String, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> Deferred asyncTraced(CoroutineScope coroutineScope, String str, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt.async(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final Job launchTraced(CoroutineScope coroutineScope, String str, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2) {
        return BuildersKt.launch(coroutineScope, coroutineContext, coroutineStart, function2);
    }

    public static final <T> T traceCoroutine(Function0 function0, Function0 function02) {
        return (T) function02.invoke();
    }

    public static final <T, R> T traceCoroutine(R r, String str, Function1 function1) {
        return (T) function1.invoke(r);
    }

    public static final <T> T traceCoroutine(String str, Function0 function0) {
        return (T) function0.invoke();
    }

    public static final <R> Object coroutineScopeTraced(String str, Function2 function2, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new CoroutineTracingKt$coroutineScopeTraced$$inlined$coroutineScopeTraced$1(str, function2, null), continuation);
    }

    public static final <T> Job launchInTraced(Flow flow, String str, CoroutineScope coroutineScope) {
        return BuildersKt.launch(coroutineScope, EmptyCoroutineContext.INSTANCE, CoroutineStart.DEFAULT, new AnonymousClass3(flow, null));
    }

    public static final <T> T runBlockingTraced(Function0 function0, CoroutineContext coroutineContext, Function2 function2) {
        String strM = Trace.isTagEnabled(4096L) ? OpaqueKey$$ExternalSyntheticOutline0.m(function0.invoke(), "runBlocking:") : null;
        boolean z = strM != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, strM);
        }
        try {
            return (T) BuildersKt.runBlocking(coroutineContext, function2);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object withContextTraced(kotlin.jvm.functions.Function0 r4, kotlin.coroutines.CoroutineContext r5, kotlin.jvm.functions.Function2 r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof com.android.app.tracing.coroutines.CoroutineTracingKt.C11431
            if (r0 == 0) goto L13
            r0 = r7
            com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$1 r0 = (com.android.app.tracing.coroutines.CoroutineTracingKt.C11431) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$1 r0 = new com.android.app.tracing.coroutines.CoroutineTracingKt$withContextTraced$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            java.lang.Object r4 = r0.L$2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            java.lang.Object r4 = r0.L$1
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L35:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r0.L$0 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r4
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$2 = r4
            r4 = 0
            r0.I$0 = r4
            r0.I$1 = r4
            r0.I$2 = r4
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0)
            if (r7 != r1) goto L61
            return r1
        L61:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.CoroutineTracingKt.withContextTraced(kotlin.jvm.functions.Function0, kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
