package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VpnRepositoryImpl$internalState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VpnRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpnRepositoryImpl$internalState$1(VpnRepositoryImpl vpnRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = vpnRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VpnRepositoryImpl$internalState$1 vpnRepositoryImpl$internalState$1 = new VpnRepositoryImpl$internalState$1(this.this$0, continuation);
        vpnRepositoryImpl$internalState$1.L$0 = obj;
        return vpnRepositoryImpl$internalState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VpnRepositoryImpl$internalState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.net.ConnectivityManager$NetworkCallback, com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$internalState$1$callback$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().clearCapabilities().addTransportType(4).build();
            final VpnRepositoryImpl vpnRepositoryImpl = this.this$0;
            ?? r2 = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$internalState$1$callback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onAvailable(Network network) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                    VpnRepositoryImpl$$ExternalSyntheticLambda0 vpnRepositoryImpl$$ExternalSyntheticLambda0 = new VpnRepositoryImpl$$ExternalSyntheticLambda0(1);
                    vpnRepositoryImpl$$ExternalSyntheticLambda0.f$0 = vpnRepositoryImpl2;
                    VarHandle.storeStoreFence();
                    channelExt.trySendWithFailureLogging(producerScope2, vpnRepositoryImpl$$ExternalSyntheticLambda0, "VpnRepository", "onAvailable");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                    boolean zHasCapability = networkCapabilities.hasCapability(16);
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                    VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3();
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$0 = network;
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$1 = zHasCapability;
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$2 = vpnRepositoryImpl2;
                    VarHandle.storeStoreFence();
                    channelExt.trySendWithFailureLogging(producerScope2, vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3, "VpnRepository", "onCapabilitiesChanged");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                    String interfaceName = linkProperties.getInterfaceName();
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                    VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1();
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$0 = network;
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$1 = interfaceName;
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$2 = vpnRepositoryImpl2;
                    VarHandle.storeStoreFence();
                    channelExt.trySendWithFailureLogging(producerScope2, vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1, "VpnRepository", "onLinkPropertiesChanged");
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public final void onLost(Network network) {
                    ChannelExt channelExt = ChannelExt.INSTANCE;
                    ProducerScope producerScope2 = producerScope;
                    VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                    VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2();
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2.f$0 = network;
                    vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2.f$1 = vpnRepositoryImpl2;
                    VarHandle.storeStoreFence();
                    channelExt.trySendWithFailureLogging(producerScope2, vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2, "VpnRepository", "onLost");
                }
            };
            this.this$0.connectivityManager.registerNetworkCallback(networkRequestBuild, (ConnectivityManager.NetworkCallback) r2);
            VpnRepositoryImpl vpnRepositoryImpl2 = this.this$0;
            VpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0 vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0 = new VpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0();
            vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0.f$0 = vpnRepositoryImpl2;
            vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0.f$1 = r2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(networkRequestBuild);
            this.L$2 = SpillingKt.nullOutSpilledVariable(r2);
            this.label = 1;
            if (BuildScopeKt.awaitClose(vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
