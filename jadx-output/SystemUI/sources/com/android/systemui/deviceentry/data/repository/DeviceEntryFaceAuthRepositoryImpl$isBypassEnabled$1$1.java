package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardBypassController $it;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(KeyguardBypassController keyguardBypassController, Continuation continuation) {
        super(2, continuation);
        this.$it = keyguardBypassController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(this.$it, continuation);
        deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1.L$0 = obj;
        return deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1();
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$it.registerOnBypassStateChangedListener(deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boxing.boxBoolean(this.$it.getBypassEnabled()), DeviceEntryFaceAuthRepositoryImpl.TAG, "BypassStateChanged");
            KeyguardBypassController keyguardBypassController = this.$it;
            DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0 deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0 = new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0();
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0.f$0 = keyguardBypassController;
            deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0.f$1 = deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
