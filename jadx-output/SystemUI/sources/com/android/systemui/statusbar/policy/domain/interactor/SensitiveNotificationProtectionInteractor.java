package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SensitiveNotificationProtectionInteractor {
    private final SensitiveNotificationProtectionController controller;
    private final Flow isSensitiveStateActive = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.domain.interactor.SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SensitiveNotificationProtectionInteractor.this.new AnonymousClass1(continuation);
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
                SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor = SensitiveNotificationProtectionInteractor.this;
                SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 = new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1();
                sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1.this$0 = sensitiveNotificationProtectionInteractor;
                VarHandle.storeStoreFence();
                ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionInteractor.controller).registerSensitiveStateListener(sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(((SensitiveNotificationProtectionControllerImpl) SensitiveNotificationProtectionInteractor.this.controller).isSensitiveStateActive()));
                SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor2 = SensitiveNotificationProtectionInteractor.this;
                SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 = new SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0();
                sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0.f$0 = sensitiveNotificationProtectionInteractor2;
                sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0.f$1 = sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, sensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public SensitiveNotificationProtectionInteractor(SensitiveNotificationProtectionController sensitiveNotificationProtectionController) {
        this.controller = sensitiveNotificationProtectionController;
    }

    public final Flow isSensitiveStateActive() {
        return this.isSensitiveStateActive;
    }
}
