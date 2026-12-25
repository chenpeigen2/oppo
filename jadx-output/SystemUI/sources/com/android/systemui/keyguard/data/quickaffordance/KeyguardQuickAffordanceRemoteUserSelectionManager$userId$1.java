package com.android.systemui.keyguard.data.quickaffordance;

import com.android.app.tracing.FlowTracing;
import com.android.systemui.common.coroutine.ChannelExt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardQuickAffordanceRemoteUserSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(this.this$0, continuation);
        keyguardQuickAffordanceRemoteUserSelectionManager$userId$1.L$0 = obj;
        return keyguardQuickAffordanceRemoteUserSelectionManager$userId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1();
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1.$$this$tracedConflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.userTracker.addCallback(keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1, AnonymousClass1.INSTANCE);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxInt(this.this$0.userTracker.getUserId()), "KeyguardQuickAffordanceMultiUserSelectionManager", "updated state");
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager = this.this$0;
            KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0();
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0.f$0 = keyguardQuickAffordanceRemoteUserSelectionManager;
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0.f$1 = keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1);
            this.label = 1;
            if (flowTracing.tracedAwaitClose(producerScope, "userId", keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
