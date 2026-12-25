package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MobileConnectionRepositoryImpl$callbackEvents$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MobileInputLogger $logger;
    final /* synthetic */ MobileConnectionRepositoryImpl $this_run;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$callbackEvents$1$1(MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, MobileInputLogger mobileInputLogger, Continuation continuation) {
        super(2, continuation);
        this.$this_run = mobileConnectionRepositoryImpl;
        this.$logger = mobileInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryImpl$callbackEvents$1$1 mobileConnectionRepositoryImpl$callbackEvents$1$1 = new MobileConnectionRepositoryImpl$callbackEvents$1$1(this.$this_run, this.$logger, continuation);
        mobileConnectionRepositoryImpl$callbackEvents$1$1.L$0 = obj;
        return mobileConnectionRepositoryImpl$callbackEvents$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileConnectionRepositoryImpl$callbackEvents$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1 mobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1 = new MobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1(this.$logger, this.$this_run, producerScope);
            MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = this.$this_run;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(mobileConnectionRepositoryImpl.getSubId(), "registerTelephonyCallback subId:", " ", "MobileConnectionRepositoryImpl-->", "SystemUi--Statusbar");
            }
            this.$this_run.telephonyManager.registerTelephonyCallback(ExecutorsKt.asExecutor(this.$this_run.bgDispatcher), mobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1);
            MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl2 = this.$this_run;
            MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(1);
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryImpl2;
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$1 = mobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(mobileConnectionRepositoryImpl$callbackEvents$1$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
