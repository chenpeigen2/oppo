package com.android.systemui.compose;

import androidx.compose.runtime.RecomposerInfo;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.tooling.CompositionObserverHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RecompositionCauseTracing {
    private final CoroutineScope coroutineScope;
    private ObserverHandle observeSnapshotHandle;
    private Job recompositionTracingJob;
    private final Map<RecomposerInfo, CompositionObserverHandle> observers = new LinkedHashMap();
    private final RecompositionStateTracingObserver observer = new RecompositionStateTracingObserver(PerfettoSdkTracer.INSTANCE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.compose.RecompositionCauseTracing$enable$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RecompositionCauseTracing.this.new AnonymousClass1(continuation);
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
                RecompositionCauseTracing recompositionCauseTracing = RecompositionCauseTracing.this;
                this.label = 1;
                if (RecompositionCauseTracing.access$runRecomposerObserver(recompositionCauseTracing, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.compose.RecompositionCauseTracing$enable$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((RecompositionStateTracingObserver) this.receiver).onStateWrite(obj);
            return Unit.INSTANCE;
        }
    }

    public RecompositionCauseTracing(CoroutineScope coroutineScope) {
        this.coroutineScope = coroutineScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$runRecomposerObserver(com.android.systemui.compose.RecompositionCauseTracing r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$1 r0 = (com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$1 r0 = new com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.runtime.Recomposer$Companion r6 = androidx.compose.runtime.Recomposer.Companion
            kotlinx.coroutines.flow.StateFlow r6 = r6.getRunningRecomposers()
            com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$2 r2 = new com.android.systemui.compose.RecompositionCauseTracing$runRecomposerObserver$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4f
            return r1
        L4f:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.compose.RecompositionCauseTracing.access$runRecomposerObserver(com.android.systemui.compose.RecompositionCauseTracing, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private static /* synthetic */ void getObservers$annotations() {
    }

    public final void disable() {
        Job job = this.recompositionTracingJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Iterator<Map.Entry<RecomposerInfo, CompositionObserverHandle>> it = this.observers.entrySet().iterator();
        while (it.hasNext()) {
            CompositionObserverHandle value = it.next().getValue();
            if (value != null) {
                value.dispose();
            }
        }
        this.observers.clear();
        this.recompositionTracingJob = null;
        ObserverHandle observerHandle = this.observeSnapshotHandle;
        if (observerHandle != null) {
            observerHandle.dispose();
        }
        this.observeSnapshotHandle = null;
    }

    public final void enable() {
        disable();
        PerfettoSdkTracer.INSTANCE.getClass();
        PerfettoSdkTracerKt.RECOMPOSITION_CATEGORY.register();
        this.recompositionTracingJob = BuildersKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3);
        this.observeSnapshotHandle = Snapshot.Companion.registerGlobalWriteObserver(new AnonymousClass2(1, this.observer, RecompositionStateTracingObserver.class, "onStateWrite", "onStateWrite(Ljava/lang/Object;)V", 0));
    }
}
