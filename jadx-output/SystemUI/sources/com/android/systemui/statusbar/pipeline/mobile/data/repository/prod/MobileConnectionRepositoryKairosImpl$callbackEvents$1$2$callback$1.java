package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.satellite.NtnSignalStrength;
import com.android.systemui.kairos.internal.BuildScopeImpl$coalescingEvents$1$1;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import java.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1 extends TelephonyCallback implements TelephonyCallback.CarrierNetworkListener, TelephonyCallback.CarrierRoamingNtnListener, TelephonyCallback.DataActivityListener, TelephonyCallback.DataConnectionStateListener, TelephonyCallback.DataEnabledListener, TelephonyCallback.DisplayInfoListener, TelephonyCallback.ServiceStateListener, TelephonyCallback.SignalStrengthsListener, TelephonyCallback.EmergencyCallbackModeListener {
    public final /* synthetic */ BuildScopeImpl$coalescingEvents$1$1 $$this$coalescingEvents;
    public final /* synthetic */ MobileInputLogger $logger;
    public final /* synthetic */ MobileConnectionRepositoryKairosImpl this$0;

    public MobileConnectionRepositoryKairosImpl$callbackEvents$1$2$callback$1(MobileInputLogger mobileInputLogger, MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl, BuildScopeImpl$coalescingEvents$1$1 buildScopeImpl$coalescingEvents$1$1) {
        this.$logger = mobileInputLogger;
        this.this$0 = mobileConnectionRepositoryKairosImpl;
        this.$$this$coalescingEvents = buildScopeImpl$coalescingEvents$1$1;
    }

    public final void onCallbackModeRestarted(int i, Duration duration, int i2) {
    }

    public final void onCallbackModeStarted(int i, Duration duration, int i2) {
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCallBackModeStarted(i));
    }

    public final void onCallbackModeStopped(int i, int i2, int i3) {
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCallBackModeStopped(i));
    }

    @Override // android.telephony.TelephonyCallback.CarrierNetworkListener
    public final void onCarrierNetworkChange(boolean z) {
        this.$logger.logOnCarrierNetworkChange(this.this$0.getSubId(), z);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierNetworkChange(z));
    }

    public final void onCarrierRoamingNtnModeChanged(boolean z) {
        this.$logger.logOnCarrierRoamingNtnModeChanged(this.this$0.getSubId(), z);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierRoamingNtnModeChanged(z));
    }

    public final void onCarrierRoamingNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength) {
        this.$logger.logNtnSignalStrengthChanged(ntnSignalStrength, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged(ntnSignalStrength));
    }

    @Override // android.telephony.TelephonyCallback.DataActivityListener
    public final void onDataActivity(int i) {
        this.$logger.logOnDataActivity(i, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataActivity(i));
    }

    @Override // android.telephony.TelephonyCallback.DataConnectionStateListener
    public final void onDataConnectionStateChanged(int i, int i2) {
        this.$logger.logOnDataConnectionStateChanged(i, i2, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataConnectionStateChanged(i));
    }

    public final void onDataEnabledChanged(boolean z, int i) {
        this.$logger.logOnDataEnabledChanged(this.this$0.getSubId(), z);
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDataEnabledChanged(z));
    }

    @Override // android.telephony.TelephonyCallback.DisplayInfoListener
    public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        this.$logger.logOnDisplayInfoChanged(telephonyDisplayInfo, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnDisplayInfoChanged(telephonyDisplayInfo));
    }

    @Override // android.telephony.TelephonyCallback.ServiceStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        this.$logger.logOnServiceStateChanged(serviceState, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnServiceStateChanged(serviceState));
    }

    @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        this.$logger.logOnSignalStrengthsChanged(signalStrength, this.this$0.getSubId());
        this.$$this$coalescingEvents.emit(new CallbackEvent.OnSignalStrengthChanged(signalStrength));
    }
}
