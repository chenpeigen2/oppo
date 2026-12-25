package com.android.systemui.statusbar.pipeline.shared.data.repository;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityInputLogger;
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
final class ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectivityInputLogger $logger;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ConnectivityRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1(ConnectivityRepositoryImpl connectivityRepositoryImpl, ConnectivityInputLogger connectivityInputLogger, Continuation continuation) {
        super(2, continuation);
        this.this$0 = connectivityRepositoryImpl;
        this.$logger = connectivityInputLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1 connectivityRepositoryImpl$constrainedNetworkCapabilities$1 = new ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1(this.this$0, this.$logger, continuation);
        connectivityRepositoryImpl$constrainedNetworkCapabilities$1.L$0 = obj;
        return connectivityRepositoryImpl$constrainedNetworkCapabilities$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).removeCapability(13).removeCapability(37).build();
            final ConnectivityInputLogger connectivityInputLogger = this.$logger;
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    connectivityInputLogger.logOnCapabilitiesChanged(network, networkCapabilities);
                    producerScope.mo11133trySendJP2dKIU(networkCapabilities);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    connectivityInputLogger.logOnLost(network);
                    producerScope.mo11133trySendJP2dKIU(null);
                }
            };
            this.this$0.connectivityManager.registerBestMatchingNetworkCallback(networkRequestBuild, networkCallback, this.this$0.bgHandler);
            ConnectivityRepositoryImpl connectivityRepositoryImpl = this.this$0;
            ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0 connectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0 = new ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0(i2);
            connectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0.f$0 = connectivityRepositoryImpl;
            connectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0.f$1 = networkCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(networkRequestBuild);
            this.L$2 = SpillingKt.nullOutSpilledVariable(networkCallback);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, connectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
