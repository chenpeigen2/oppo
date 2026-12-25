package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModelKt;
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
/* loaded from: classes7.dex */
final class MobileConnectionRepositoryImpl$networkName$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NetworkNameModel $defaultNetworkName;
    final /* synthetic */ MobileInputLogger $logger;
    final /* synthetic */ String $networkNameSeparator;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$networkName$1(MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, MobileInputLogger mobileInputLogger, String str, NetworkNameModel networkNameModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mobileConnectionRepositoryImpl;
        this.$logger = mobileInputLogger;
        this.$networkNameSeparator = str;
        this.$defaultNetworkName = networkNameModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryImpl$networkName$1 mobileConnectionRepositoryImpl$networkName$1 = new MobileConnectionRepositoryImpl$networkName$1(this.this$0, this.$logger, this.$networkNameSeparator, this.$defaultNetworkName, continuation);
        mobileConnectionRepositoryImpl$networkName$1.L$0 = obj;
        return mobileConnectionRepositoryImpl$networkName$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileConnectionRepositoryImpl$networkName$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = this.this$0;
            final MobileInputLogger mobileInputLogger = this.$logger;
            final String str = this.$networkNameSeparator;
            final NetworkNameModel networkNameModel = this.$defaultNetworkName;
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$networkName$1$receiver$1
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                    int subId = mobileConnectionRepositoryImpl.getSubId();
                    MobileInputLogger mobileInputLogger2 = mobileInputLogger;
                    if (intExtra != subId) {
                        mobileInputLogger2.logServiceProvidersUpdatedBroadcastSkipped(mobileConnectionRepositoryImpl.getSubId(), intent);
                        return;
                    }
                    mobileInputLogger2.logServiceProvidersUpdatedBroadcast(intent);
                    ProducerScope producerScope2 = producerScope;
                    NetworkNameModel networkNameModel2 = NetworkNameModelKt.toNetworkNameModel(intent, str);
                    if (networkNameModel2 == null) {
                        networkNameModel2 = networkNameModel;
                    }
                    producerScope2.mo11133trySendJP2dKIU(networkNameModel2);
                }
            };
            this.this$0.context.registerReceiver(broadcastReceiver, new IntentFilter("android.telephony.action.SERVICE_PROVIDERS_UPDATED"));
            MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl2 = this.this$0;
            MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(0);
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionRepositoryImpl2;
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$1 = broadcastReceiver;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(broadcastReceiver);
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
