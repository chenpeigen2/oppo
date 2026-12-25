package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1 extends TelephonyCallback implements TelephonyCallback.ActiveDataSubscriptionIdListener, TelephonyCallback.EmergencyCallbackModeListener {
    public final /* synthetic */ ProducerScope $$this$callbackFlow;

    public MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1(ProducerScope producerScope) {
        this.$$this$callbackFlow = producerScope;
    }

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        if (i == -1) {
            producerScope.mo11133trySendJP2dKIU(new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda3());
            return;
        }
        MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(2);
        mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
    }

    public final void onCallbackModeRestarted(int i, Duration duration, int i2) {
    }

    public final void onCallbackModeStarted(int i, Duration duration, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(1);
        mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
    }

    public final void onCallbackModeStopped(int i, int i2, int i3) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(0);
        mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
    }
}
