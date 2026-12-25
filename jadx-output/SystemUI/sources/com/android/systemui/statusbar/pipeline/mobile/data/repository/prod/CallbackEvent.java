package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.satellite.NtnSignalStrength;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface CallbackEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCallBackModeStarted implements CallbackEvent {
        public final int type;

        public OnCallBackModeStarted(int i) {
            this.type = i;
        }

        public final OnCallBackModeStarted copy(int i) {
            return new OnCallBackModeStarted(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCallBackModeStarted) && this.type == ((OnCallBackModeStarted) obj).type;
        }

        public final int getType() {
            return this.type;
        }

        public final int hashCode() {
            return Integer.hashCode(this.type);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.type, "OnCallBackModeStarted(type=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCallBackModeStopped implements CallbackEvent {
        public final int type;

        public OnCallBackModeStopped(int i) {
            this.type = i;
        }

        public final OnCallBackModeStopped copy(int i) {
            return new OnCallBackModeStopped(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCallBackModeStopped) && this.type == ((OnCallBackModeStopped) obj).type;
        }

        public final int getType() {
            return this.type;
        }

        public final int hashCode() {
            return Integer.hashCode(this.type);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.type, "OnCallBackModeStopped(type=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCarrierNetworkChange implements CallbackEvent {
        public final boolean active;

        public OnCarrierNetworkChange(boolean z) {
            this.active = z;
        }

        public final OnCarrierNetworkChange copy(boolean z) {
            return new OnCarrierNetworkChange(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCarrierNetworkChange) && this.active == ((OnCarrierNetworkChange) obj).active;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.active);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnCarrierNetworkChange(active=", ")", this.active);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCarrierRoamingNtnModeChanged implements CallbackEvent {
        public final boolean active;

        public OnCarrierRoamingNtnModeChanged(boolean z) {
            this.active = z;
        }

        public final OnCarrierRoamingNtnModeChanged copy(boolean z) {
            return new OnCarrierRoamingNtnModeChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCarrierRoamingNtnModeChanged) && this.active == ((OnCarrierRoamingNtnModeChanged) obj).active;
        }

        public final boolean getActive() {
            return this.active;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.active);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnCarrierRoamingNtnModeChanged(active=", ")", this.active);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCarrierRoamingNtnSignalStrengthChanged implements CallbackEvent {
        private final NtnSignalStrength signalStrength;

        public OnCarrierRoamingNtnSignalStrengthChanged(NtnSignalStrength ntnSignalStrength) {
            this.signalStrength = ntnSignalStrength;
        }

        public final NtnSignalStrength component1() {
            return this.signalStrength;
        }

        public final OnCarrierRoamingNtnSignalStrengthChanged copy(NtnSignalStrength ntnSignalStrength) {
            return new OnCarrierRoamingNtnSignalStrengthChanged(ntnSignalStrength);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCarrierRoamingNtnSignalStrengthChanged) && Intrinsics.areEqual(this.signalStrength, ((OnCarrierRoamingNtnSignalStrengthChanged) obj).signalStrength);
        }

        public final NtnSignalStrength getSignalStrength() {
            return this.signalStrength;
        }

        public final int hashCode() {
            return this.signalStrength.hashCode();
        }

        public String toString() {
            return "OnCarrierRoamingNtnSignalStrengthChanged(signalStrength=" + this.signalStrength + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnDataActivity implements CallbackEvent {
        public final int direction;

        public OnDataActivity(int i) {
            this.direction = i;
        }

        public final OnDataActivity copy(int i) {
            return new OnDataActivity(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDataActivity) && this.direction == ((OnDataActivity) obj).direction;
        }

        public final int getDirection() {
            return this.direction;
        }

        public final int hashCode() {
            return Integer.hashCode(this.direction);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.direction, "OnDataActivity(direction=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnDataConnectionStateChanged implements CallbackEvent {
        public final int dataState;

        public OnDataConnectionStateChanged(int i) {
            this.dataState = i;
        }

        public final OnDataConnectionStateChanged copy(int i) {
            return new OnDataConnectionStateChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDataConnectionStateChanged) && this.dataState == ((OnDataConnectionStateChanged) obj).dataState;
        }

        public final int getDataState() {
            return this.dataState;
        }

        public final int hashCode() {
            return Integer.hashCode(this.dataState);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.dataState, "OnDataConnectionStateChanged(dataState=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnDataEnabledChanged implements CallbackEvent {
        public final boolean enabled;

        public OnDataEnabledChanged(boolean z) {
            this.enabled = z;
        }

        public final OnDataEnabledChanged copy(boolean z) {
            return new OnDataEnabledChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDataEnabledChanged) && this.enabled == ((OnDataEnabledChanged) obj).enabled;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnDataEnabledChanged(enabled=", ")", this.enabled);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnDisplayInfoChanged implements CallbackEvent {
        private final TelephonyDisplayInfo telephonyDisplayInfo;

        public OnDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            this.telephonyDisplayInfo = telephonyDisplayInfo;
        }

        public final TelephonyDisplayInfo component1() {
            return this.telephonyDisplayInfo;
        }

        public final OnDisplayInfoChanged copy(TelephonyDisplayInfo telephonyDisplayInfo) {
            return new OnDisplayInfoChanged(telephonyDisplayInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnDisplayInfoChanged) && Intrinsics.areEqual(this.telephonyDisplayInfo, ((OnDisplayInfoChanged) obj).telephonyDisplayInfo);
        }

        public final TelephonyDisplayInfo getTelephonyDisplayInfo() {
            return this.telephonyDisplayInfo;
        }

        public final int hashCode() {
            return this.telephonyDisplayInfo.hashCode();
        }

        public String toString() {
            return "OnDisplayInfoChanged(telephonyDisplayInfo=" + this.telephonyDisplayInfo + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnServiceStateChanged implements CallbackEvent {
        private final ServiceState serviceState;

        public OnServiceStateChanged(ServiceState serviceState) {
            this.serviceState = serviceState;
        }

        public final ServiceState component1() {
            return this.serviceState;
        }

        public final OnServiceStateChanged copy(ServiceState serviceState) {
            return new OnServiceStateChanged(serviceState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnServiceStateChanged) && Intrinsics.areEqual(this.serviceState, ((OnServiceStateChanged) obj).serviceState);
        }

        public final ServiceState getServiceState() {
            return this.serviceState;
        }

        public final int hashCode() {
            return this.serviceState.hashCode();
        }

        public String toString() {
            return "OnServiceStateChanged(serviceState=" + this.serviceState + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnSignalStrengthChanged implements CallbackEvent {
        private final SignalStrength signalStrength;

        public OnSignalStrengthChanged(SignalStrength signalStrength) {
            this.signalStrength = signalStrength;
        }

        public final SignalStrength component1() {
            return this.signalStrength;
        }

        public final OnSignalStrengthChanged copy(SignalStrength signalStrength) {
            return new OnSignalStrengthChanged(signalStrength);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnSignalStrengthChanged) && Intrinsics.areEqual(this.signalStrength, ((OnSignalStrengthChanged) obj).signalStrength);
        }

        public final SignalStrength getSignalStrength() {
            return this.signalStrength;
        }

        public final int hashCode() {
            return this.signalStrength.hashCode();
        }

        public String toString() {
            return "OnSignalStrengthChanged(signalStrength=" + this.signalStrength + ")";
        }
    }
}
