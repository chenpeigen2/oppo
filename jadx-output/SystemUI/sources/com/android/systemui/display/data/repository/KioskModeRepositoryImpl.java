package com.android.systemui.display.data.repository;

import android.app.ActivityManager;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KioskModeRepositoryImpl implements KioskModeRepository {
    private final ActivityManager activityManager;
    private final CoroutineContext bgContext;
    private final StateFlow isInKioskMode;
    private final CoroutineScope scope;
    private final TaskStackChangeListeners taskStackChangeListeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.data.repository.KioskModeRepositoryImpl$isInKioskMode$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = KioskModeRepositoryImpl.this.new AnonymousClass1(continuation);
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
                KioskModeRepositoryImpl$isInKioskMode$1$listener$1 kioskModeRepositoryImpl$isInKioskMode$1$listener$1 = new KioskModeRepositoryImpl$isInKioskMode$1$listener$1();
                kioskModeRepositoryImpl$isInKioskMode$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                KioskModeRepositoryImpl.this.taskStackChangeListeners.registerTaskStackListener(kioskModeRepositoryImpl$isInKioskMode$1$listener$1);
                KioskModeRepositoryImpl kioskModeRepositoryImpl = KioskModeRepositoryImpl.this;
                KioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0 kioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0 = new KioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0();
                kioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0.f$0 = kioskModeRepositoryImpl;
                kioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0.f$1 = kioskModeRepositoryImpl$isInKioskMode$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(kioskModeRepositoryImpl$isInKioskMode$1$listener$1);
                this.label = 1;
                if (BuildScopeKt.awaitClose(kioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.data.repository.KioskModeRepositoryImpl$isInKioskMode$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = KioskModeRepositoryImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(KioskModeRepositoryImpl.this.activityManager.getLockTaskModeState() == 1);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    public KioskModeRepositoryImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, ActivityManager activityManager, TaskStackChangeListeners taskStackChangeListeners) {
        this.scope = coroutineScope;
        this.bgContext = coroutineContext;
        this.activityManager = activityManager;
        this.taskStackChangeListeners = taskStackChangeListeners;
        this.isInKioskMode = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), new AnonymousClass2(null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
    }

    @Override // com.android.systemui.display.data.repository.KioskModeRepository
    public StateFlow isInKioskMode() {
        return this.isInKioskMode;
    }
}
