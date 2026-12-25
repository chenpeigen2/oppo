package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.model.DataUpdateTrigger;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QSTileViewModelImpl$createTileDataFlow$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ QSTileViewModelImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ FlowCollector $$this$transformLatest;
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ QSTileViewModelImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C03741 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C03741 c03741 = new C03741(3, (Continuation) obj3);
                c03741.L$0 = obj;
                return c03741.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object obj2 = this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$createTileDataFlow$1$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ FlowCollector $$this$transformLatest;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.$$this$transformLatest.emit(obj, continuation);
                return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QSTileViewModelImpl qSTileViewModelImpl, UserHandle userHandle, FlowCollector flowCollector, Continuation continuation) {
            super(2, continuation);
            this.this$0 = qSTileViewModelImpl;
            this.$user = userHandle;
            this.$$this$transformLatest = flowCollector;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$user, this.$$this$transformLatest, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowAccess$userInputFlow = QSTileViewModelImpl.access$userInputFlow(this.this$0, this.$user);
                MutableSharedFlow mutableSharedFlow = this.this$0.forceUpdates;
                QSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1 qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1 = new QSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1();
                qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = mutableSharedFlow;
                VarHandle.storeStoreFence();
                StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.merge(flowAccess$userInputFlow, FlowKt.onEach(qSTileViewModelImpl$createTileDataFlow$1$1$invokeSuspend$$inlined$map$1, new QSTileViewModelImpl$createTileDataFlow$1$1$updateTriggers$2(this.this$0, null))), new QSTileViewModelImpl$createTileDataFlow$1$1$updateTriggers$3(this.this$0, null)), this.this$0.backgroundDispatcher), coroutineScope, SharingStarted.Companion.getEagerly(), DataUpdateTrigger.InitialRequest.INSTANCE);
                Flow flowFlowOn = FlowKt.flowOn(FlowKt.cancellable(FlowKt.flowCombine(((QSTileDataInteractor) this.this$0.tileDataInteractor.invoke()).tileData(this.$user, stateFlowStateIn), stateFlowStateIn, new C03741(3, null))), this.this$0.backgroundDispatcher);
                FlowCollector flowCollector = this.$$this$transformLatest;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$$this$transformLatest = flowCollector;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(stateFlowStateIn);
                this.label = 1;
                if (flowFlowOn.collect(anonymousClass2, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSTileViewModelImpl$createTileDataFlow$1(QSTileViewModelImpl qSTileViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = qSTileViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        QSTileViewModelImpl$createTileDataFlow$1 qSTileViewModelImpl$createTileDataFlow$1 = new QSTileViewModelImpl$createTileDataFlow$1(this.this$0, (Continuation) obj3);
        qSTileViewModelImpl$createTileDataFlow$1.L$0 = (FlowCollector) obj;
        qSTileViewModelImpl$createTileDataFlow$1.L$1 = (UserHandle) obj2;
        return qSTileViewModelImpl$createTileDataFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        UserHandle userHandle = (UserHandle) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, userHandle, flowCollector, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(userHandle);
            this.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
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
