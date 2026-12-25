package com.android.systemui.keyevent.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyEventRepositoryImpl implements KeyEventRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyEventRepositoryImpl";
    private final CommandQueue commandQueue;
    private final Flow isPowerButtonDown = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyevent.data.repository.KeyEventRepositoryImpl$isPowerButtonDown$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = KeyEventRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyEventRepositoryImpl$isPowerButtonDown$1$callback$1 keyEventRepositoryImpl$isPowerButtonDown$1$callback$1 = new KeyEventRepositoryImpl$isPowerButtonDown$1$callback$1();
                keyEventRepositoryImpl$isPowerButtonDown$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(false), KeyEventRepositoryImpl.TAG, "init isPowerButtonDown");
                KeyEventRepositoryImpl.this.commandQueue.addCallback((CommandQueue.Callbacks) keyEventRepositoryImpl$isPowerButtonDown$1$callback$1);
                KeyEventRepositoryImpl keyEventRepositoryImpl = KeyEventRepositoryImpl.this;
                KeyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0 keyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0 = new KeyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0();
                keyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0.f$0 = keyEventRepositoryImpl;
                keyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0.f$1 = keyEventRepositoryImpl$isPowerButtonDown$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(keyEventRepositoryImpl$isPowerButtonDown$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, keyEventRepositoryImpl$isPowerButtonDown$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public KeyEventRepositoryImpl(CommandQueue commandQueue) {
        this.commandQueue = commandQueue;
    }

    @Override // com.android.systemui.keyevent.data.repository.KeyEventRepository
    public Flow isPowerButtonDown() {
        return this.isPowerButtonDown;
    }
}
