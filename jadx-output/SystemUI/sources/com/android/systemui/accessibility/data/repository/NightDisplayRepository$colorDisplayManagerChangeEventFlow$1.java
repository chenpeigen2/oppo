package com.android.systemui.accessibility.data.repository;

import android.hardware.display.NightDisplayListener;
import android.os.UserHandle;
import com.android.systemui.dagger.NightDisplayListenerModule$Builder;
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
final class NightDisplayRepository$colorDisplayManagerChangeEventFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ UserHandle $user;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ NightDisplayRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(NightDisplayRepository nightDisplayRepository, UserHandle userHandle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nightDisplayRepository;
        this.$user = userHandle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        NightDisplayRepository$colorDisplayManagerChangeEventFlow$1 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1(this.this$0, this.$user, continuation);
        nightDisplayRepository$colorDisplayManagerChangeEventFlow$1.L$0 = obj;
        return nightDisplayRepository$colorDisplayManagerChangeEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NightDisplayRepository$colorDisplayManagerChangeEventFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NightDisplayListenerModule$Builder user = this.this$0.nightDisplayListenerBuilder.setUser(this.$user.getIdentifier());
            user.getClass();
            NightDisplayListener nightDisplayListener = new NightDisplayListener(user.mContext, user.mUserId, user.mBgHandler);
            NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1();
            nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            nightDisplayListener.setCallback(nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1);
            NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0 nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0 = new NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0();
            nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0.f$0 = nightDisplayListener;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(nightDisplayListener);
            this.L$2 = SpillingKt.nullOutSpilledVariable(nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, nightDisplayRepository$colorDisplayManagerChangeEventFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
