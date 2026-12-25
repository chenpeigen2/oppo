package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.DataSaverController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DataSaverStatusInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final DataSaverController controller;
    private final StateFlow isEnabled;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.DataSaverStatusInteractor$isEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DataSaverStatusInteractor.this.new AnonymousClass1(continuation);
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
                DataSaverStatusInteractor$isEnabled$1$callback$1 dataSaverStatusInteractor$isEnabled$1$callback$1 = new DataSaverStatusInteractor$isEnabled$1$callback$1();
                dataSaverStatusInteractor$isEnabled$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ((DataSaverControllerImpl) DataSaverStatusInteractor.this.controller).addCallback(dataSaverStatusInteractor$isEnabled$1$callback$1);
                DataSaverStatusInteractor dataSaverStatusInteractor = DataSaverStatusInteractor.this;
                DataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0 dataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0 = new DataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0();
                dataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0.f$0 = dataSaverStatusInteractor;
                dataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0.f$1 = dataSaverStatusInteractor$isEnabled$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(dataSaverStatusInteractor$isEnabled$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, dataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public DataSaverStatusInteractor(DataSaverController dataSaverController, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.controller = dataSaverController;
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.isEnabled = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.valueOf(((DataSaverControllerImpl) dataSaverController).mPolicyManager.getRestrictBackground()));
    }

    public final StateFlow isEnabled() {
        return this.isEnabled;
    }
}
