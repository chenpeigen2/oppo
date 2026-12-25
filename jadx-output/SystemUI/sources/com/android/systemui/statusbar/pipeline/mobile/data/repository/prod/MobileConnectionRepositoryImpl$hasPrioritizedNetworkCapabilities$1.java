package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import android.net.Network;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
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
final class MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectivityManager $connectivityManager;
    final /* synthetic */ MobileInputLogger $logger;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MobileConnectionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1(ConnectivityManager connectivityManager, MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, MobileInputLogger mobileInputLogger, Continuation continuation) {
        super(2, continuation);
        this.$connectivityManager = connectivityManager;
        this.this$0 = mobileConnectionRepositoryImpl;
        this.$logger = mobileInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1 = new MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1(this.$connectivityManager, this.this$0, this.$logger, continuation);
        mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1.L$0 = obj;
        return mobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final MobileInputLogger mobileInputLogger = this.$logger;
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    mobileInputLogger.logPrioritizedNetworkAvailable(network.getNetId());
                    producerScope.mo11133trySendJP2dKIU(Boolean.TRUE);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    mobileInputLogger.logPrioritizedNetworkLost(network.getNetId());
                    producerScope.mo11133trySendJP2dKIU(Boolean.FALSE);
                }
            };
            this.$connectivityManager.registerNetworkCallback(this.this$0.networkSliceRequest, networkCallback);
            ConnectivityManager connectivityManager = this.$connectivityManager;
            MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0(2);
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$0 = connectivityManager;
            mobileConnectionRepositoryImpl$networkName$1$$ExternalSyntheticLambda0.f$1 = networkCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(networkCallback);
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
