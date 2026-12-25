package com.android.systemui.flags;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConditionalRestarter implements Restarter {
    public static final Companion Companion = new Companion();
    public static final String RESTART_DELAY = "restarter_restart_delay";
    public boolean androidRestartRequested;
    private final CoroutineScope applicationScope;
    private final CoroutineContext backgroundDispatcher;
    private final Set<Condition> conditions;
    private String pendingReason = "";
    public final long restartDelaySec;
    private final SystemExitRestarter systemExitRestarter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Condition {
        Flow getCanRestartNow();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flags.ConditionalRestarter$scheduleRestart$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.flags.ConditionalRestarter$scheduleRestart$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function3 {
            private /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ ConditionalRestarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ConditionalRestarter conditionalRestarter, Continuation continuation) {
                super(3, continuation);
                this.this$0 = conditionalRestarter;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, (Continuation) obj3);
                anonymousClass3.L$0 = (FlowCollector) obj;
                anonymousClass3.Z$0 = zBooleanValue;
                return anonymousClass3.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
            
                if (r0.emit(r9, r8) != r2) goto L18;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = r8.L$0
                    kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                    boolean r1 = r8.Z$0
                    java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r3 = r8.label
                    r4 = 2
                    r5 = 1
                    if (r3 == 0) goto L23
                    if (r3 == r5) goto L1f
                    if (r3 != r4) goto L18
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L52
                L18:
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
                    r8 = 0
                    return r8
                L1f:
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L3f
                L23:
                    kotlin.ResultKt.throwOnFailure(r9)
                    if (r1 == 0) goto L52
                    com.android.systemui.flags.ConditionalRestarter r9 = r8.this$0
                    long r6 = r9.restartDelaySec
                    java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.SECONDS
                    long r6 = r9.toMillis(r6)
                    r8.L$0 = r0
                    r8.Z$0 = r1
                    r8.label = r5
                    java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r6, r8)
                    if (r9 != r2) goto L3f
                    goto L51
                L3f:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                    r8.L$0 = r3
                    r8.Z$0 = r1
                    r8.label = r4
                    java.lang.Object r8 = r0.emit(r9, r8)
                    if (r8 != r2) goto L52
                L51:
                    return r2
                L52:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flags.ConditionalRestarter.AnonymousClass1.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ConditionalRestarter.this.new AnonymousClass1(continuation);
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
                Set set = ConditionalRestarter.this.conditions;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Condition) it.next()).getCanRestartNow());
                }
                Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
                ConditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1 conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1 = new ConditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1();
                conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1.$flowArray$inlined = flowArr;
                VarHandle.storeStoreFence();
                Flow flowTransformLatest = FlowKt.transformLatest(conditionalRestarter$scheduleRestart$1$invokeSuspend$$inlined$combine$1, new AnonymousClass3(ConditionalRestarter.this, null));
                this.label = 1;
                if (FlowKt.first(flowTransformLatest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            ConditionalRestarter.access$restartNow(ConditionalRestarter.this);
            return Unit.INSTANCE;
        }
    }

    public ConditionalRestarter(SystemExitRestarter systemExitRestarter, Set<Condition> set, long j, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        this.systemExitRestarter = systemExitRestarter;
        this.conditions = set;
        this.restartDelaySec = j;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineContext;
    }

    public static final void access$restartNow(ConditionalRestarter conditionalRestarter) {
        boolean z = conditionalRestarter.androidRestartRequested;
        SystemExitRestarter systemExitRestarter = conditionalRestarter.systemExitRestarter;
        String str = conditionalRestarter.pendingReason;
        if (z) {
            systemExitRestarter.restartAndroid(str);
        } else {
            systemExitRestarter.restartSystemUI(str);
        }
    }

    @Override // com.android.systemui.flags.Restarter
    public void restartAndroid(String str) {
        Log.d("SysUIFlags", "Android Restart requested. Restarting when idle.");
        this.androidRestartRequested = true;
        scheduleRestart(str);
    }

    @Override // com.android.systemui.flags.Restarter
    public void restartSystemUI(String str) {
        Log.d("SysUIFlags", "SystemUI Restart requested. Restarting when idle.");
        scheduleRestart(str);
    }

    public final void scheduleRestart(String str) {
        if (str.length() == 0) {
            str = this.pendingReason;
        }
        this.pendingReason = str;
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }
}
