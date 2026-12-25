package com.android.systemui.kairos;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class KairosNetworkKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.KairosNetworkKt$launchKairosNetwork$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Network $network;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Network network, Continuation continuation) {
            super(2, continuation);
            this.$network = network;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$network, continuation);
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
                Network network = this.$network;
                this.label = 1;
                if (network.runInputScheduler(this) == coroutine_suspended) {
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

    public static final RootKairosNetwork KairosNetwork(CoroutineScope coroutineScope, CoalescingPolicy coalescingPolicy) {
        return launchKairosNetwork(coroutineScope, EmptyCoroutineContext.INSTANCE, coalescingPolicy);
    }

    public static final <R> Object activateSpec(KairosNetwork kairosNetwork, NameTag nameTag, Function1 function1, Function3 function3, Continuation continuation) {
        NameData nameData = TaggingKt.toNameData(nameTag, "KairosNetwork.activateSpec");
        KairosNetworkKt$$ExternalSyntheticLambda0 kairosNetworkKt$$ExternalSyntheticLambda0 = new KairosNetworkKt$$ExternalSyntheticLambda0();
        kairosNetworkKt$$ExternalSyntheticLambda0.f$0 = function1;
        kairosNetworkKt$$ExternalSyntheticLambda0.f$1 = nameData;
        kairosNetworkKt$$ExternalSyntheticLambda0.f$2 = function3;
        VarHandle.storeStoreFence();
        Object objActivateSpec = kairosNetwork.activateSpec(nameData, kairosNetworkKt$$ExternalSyntheticLambda0, continuation);
        return objActivateSpec == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objActivateSpec : Unit.INSTANCE;
    }

    public static final RootKairosNetwork launchKairosNetwork(CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoalescingPolicy coalescingPolicy) {
        CoroutineScope coroutineScopeChildScope = CoroutinesKt.childScope(coroutineScope, coroutineContext);
        Network network = new Network(coroutineScopeChildScope, coalescingPolicy);
        CoroutineTracingKt.launchTraced$default(coroutineScopeChildScope, "launchKairosNetwork scheduler", null, null, new AnonymousClass1(network, null), 6);
        return new RootKairosNetwork(network, coroutineScopeChildScope, JobKt.getJob(coroutineScopeChildScope.getCoroutineContext()));
    }
}
