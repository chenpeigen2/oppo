package com.android.systemui.uimode.data.repository;

import android.app.UiModeManager;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ForceInvertRepositoryImpl implements ForceInvertRepository {
    private final CoroutineDispatcher bgDispatcher;
    private final Flow isForceInvertDark;
    private final UiModeManager uiModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.uimode.data.repository.ForceInvertRepositoryImpl$isForceInvertDark$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ForceInvertRepositoryImpl.this.new AnonymousClass1(continuation);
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
                ForceInvertRepositoryImpl$isForceInvertDark$1$listener$1 forceInvertRepositoryImpl$isForceInvertDark$1$listener$1 = new ForceInvertRepositoryImpl$isForceInvertDark$1$listener$1();
                forceInvertRepositoryImpl$isForceInvertDark$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                ForceInvertRepositoryImpl.this.uiModeManager.addForceInvertStateChangeListener(ExecutorsKt.asExecutor(ForceInvertRepositoryImpl.this.bgDispatcher), forceInvertRepositoryImpl$isForceInvertDark$1$listener$1);
                ForceInvertRepositoryImpl forceInvertRepositoryImpl = ForceInvertRepositoryImpl.this;
                ForceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0 forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0 = new ForceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0();
                forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0.f$0 = forceInvertRepositoryImpl;
                forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0.f$1 = forceInvertRepositoryImpl$isForceInvertDark$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(forceInvertRepositoryImpl$isForceInvertDark$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, forceInvertRepositoryImpl$isForceInvertDark$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.uimode.data.repository.ForceInvertRepositoryImpl$isForceInvertDark$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ForceInvertRepositoryImpl.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean((ForceInvertRepositoryImpl.this.uiModeManager.getForceInvertState() & 1) == 1);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public ForceInvertRepositoryImpl(UiModeManager uiModeManager, CoroutineDispatcher coroutineDispatcher) {
        this.uiModeManager = uiModeManager;
        this.bgDispatcher = coroutineDispatcher;
        Flow flowOnStart = FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), new ForceInvertRepositoryImpl$special$$inlined$emitOnStart$1(2, null));
        ForceInvertRepositoryImpl$special$$inlined$map$1 forceInvertRepositoryImpl$special$$inlined$map$1 = new ForceInvertRepositoryImpl$special$$inlined$map$1();
        forceInvertRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        forceInvertRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isForceInvertDark = FlowKt.flowOn(FlowKt.distinctUntilChanged(forceInvertRepositoryImpl$special$$inlined$map$1), coroutineDispatcher);
    }

    @Override // com.android.systemui.uimode.data.repository.ForceInvertRepository
    public Flow isForceInvertDark() {
        return this.isForceInvertDark;
    }
}
