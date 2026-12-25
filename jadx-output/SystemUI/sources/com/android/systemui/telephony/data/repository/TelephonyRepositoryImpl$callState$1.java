package com.android.systemui.telephony.data.repository;

import com.android.systemui.telephony.TelephonyListenerManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class TelephonyRepositoryImpl$callState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TelephonyRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TelephonyRepositoryImpl$callState$1(TelephonyRepositoryImpl telephonyRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = telephonyRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TelephonyRepositoryImpl$callState$1 telephonyRepositoryImpl$callState$1 = new TelephonyRepositoryImpl$callState$1(this.this$0, continuation);
        telephonyRepositoryImpl$callState$1.L$0 = obj;
        return telephonyRepositoryImpl$callState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TelephonyRepositoryImpl$callState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TelephonyRepositoryImpl$callState$1$listener$1 telephonyRepositoryImpl$callState$1$listener$1 = new TelephonyRepositoryImpl$callState$1$listener$1(1, producerScope, ProducerScope.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 8);
            TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0 = new TelephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0();
            telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0.function = telephonyRepositoryImpl$callState$1$listener$1;
            VarHandle.storeStoreFence();
            TelephonyListenerManager telephonyListenerManager = this.this$0.manager;
            telephonyListenerManager.mTelephonyCallback.mCallStateListeners.add(telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0);
            telephonyListenerManager.updateListening();
            TelephonyRepositoryImpl telephonyRepositoryImpl = this.this$0;
            TelephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0 telephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0 = new TelephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0();
            telephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0.f$0 = telephonyRepositoryImpl;
            telephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0.f$1 = telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(telephonyRepositoryImpl$sam$android_telephony_TelephonyCallback_CallStateListener$0);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, telephonyRepositoryImpl$callState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
