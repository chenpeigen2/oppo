package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryBypassRepositoryImpl implements DeviceEntryBypassRepository {
    private final StateFlow isBypassEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryBypassRepositoryImpl$isBypassEnabled$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardBypassController $keyguardBypassController;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardBypassController keyguardBypassController, Continuation continuation) {
            super(2, continuation);
            this.$keyguardBypassController = keyguardBypassController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardBypassController, continuation);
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
                DeviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1 deviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1 = new DeviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1();
                deviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$keyguardBypassController.registerOnBypassStateChangedListener(deviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1);
                KeyguardBypassController keyguardBypassController = this.$keyguardBypassController;
                DeviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0 deviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0 = new DeviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0();
                deviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0.f$0 = keyguardBypassController;
                deviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0.f$1 = deviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deviceEntryBypassRepositoryImpl$isBypassEnabled$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceEntryBypassRepositoryImpl$isBypassEnabled$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public DeviceEntryBypassRepositoryImpl(CoroutineScope coroutineScope, KeyguardBypassController keyguardBypassController) {
        this.isBypassEnabled = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(keyguardBypassController, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.valueOf(keyguardBypassController.getBypassEnabled()));
    }

    @Override // com.android.systemui.deviceentry.data.repository.DeviceEntryBypassRepository
    public StateFlow isBypassEnabled() {
        return this.isBypassEnabled;
    }
}
