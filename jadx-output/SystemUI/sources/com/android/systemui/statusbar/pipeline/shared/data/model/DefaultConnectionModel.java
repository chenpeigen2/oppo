package com.android.systemui.statusbar.pipeline.shared.data.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DefaultConnectionModel {
    private final CarrierMerged carrierMerged;
    private final CellularSubId cellularSubId;
    private final Ethernet ethernet;
    public final boolean isValidated;
    private final Mobile mobile;
    private final Wifi wifi;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CarrierMerged {
        public final boolean isDefault;

        public CarrierMerged(boolean z) {
            this.isDefault = z;
        }

        public final CarrierMerged copy(boolean z) {
            return new CarrierMerged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CarrierMerged) && this.isDefault == ((CarrierMerged) obj).isDefault;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDefault);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("CarrierMerged(isDefault=", ")", this.isDefault);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CellularSubId {
        public final int cellularSubId;

        public CellularSubId(int i) {
            this.cellularSubId = i;
        }

        public final CellularSubId copy(int i) {
            return new CellularSubId(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CellularSubId) && this.cellularSubId == ((CellularSubId) obj).cellularSubId;
        }

        public final int getCellularSubId() {
            return this.cellularSubId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.cellularSubId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.cellularSubId, "CellularSubId(cellularSubId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Ethernet {
        public final boolean disableSlot;
        public final boolean isDefault;

        public Ethernet(boolean z, boolean z2) {
            this.isDefault = z;
            this.disableSlot = z2;
        }

        public final Ethernet copy(boolean z, boolean z2) {
            return new Ethernet(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Ethernet)) {
                return false;
            }
            Ethernet ethernet = (Ethernet) obj;
            return this.isDefault == ethernet.isDefault && this.disableSlot == ethernet.disableSlot;
        }

        public final boolean getDisableSlot() {
            return this.disableSlot;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.disableSlot) + (Boolean.hashCode(this.isDefault) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("Ethernet(isDefault=", ", disableSlot=", ")", this.isDefault, this.disableSlot);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Mobile {
        public final boolean isDefault;

        public Mobile(boolean z) {
            this.isDefault = z;
        }

        public final Mobile copy(boolean z) {
            return new Mobile(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Mobile) && this.isDefault == ((Mobile) obj).isDefault;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDefault);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("Mobile(isDefault=", ")", this.isDefault);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Wifi {
        public final boolean isDefault;

        public Wifi(boolean z) {
            this.isDefault = z;
        }

        public final Wifi copy(boolean z) {
            return new Wifi(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Wifi) && this.isDefault == ((Wifi) obj).isDefault;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isDefault);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("Wifi(isDefault=", ")", this.isDefault);
        }
    }

    public /* synthetic */ DefaultConnectionModel(Wifi wifi, Mobile mobile, CarrierMerged carrierMerged, Ethernet ethernet, boolean z, int i) {
        this((i & 1) != 0 ? new Wifi(false) : wifi, (i & 2) != 0 ? new Mobile(false) : mobile, (i & 4) != 0 ? new CarrierMerged(false) : carrierMerged, (i & 8) != 0 ? new Ethernet(false, false) : ethernet, (i & 16) != 0 ? false : z, new CellularSubId(-1));
    }

    public final Wifi component1() {
        return this.wifi;
    }

    public final Mobile component2() {
        return this.mobile;
    }

    public final CarrierMerged component3() {
        return this.carrierMerged;
    }

    public final Ethernet component4() {
        return this.ethernet;
    }

    public final CellularSubId component6() {
        return this.cellularSubId;
    }

    public final DefaultConnectionModel copy(Wifi wifi, Mobile mobile, CarrierMerged carrierMerged, Ethernet ethernet, boolean z, CellularSubId cellularSubId) {
        return new DefaultConnectionModel(wifi, mobile, carrierMerged, ethernet, z, cellularSubId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultConnectionModel)) {
            return false;
        }
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) obj;
        return Intrinsics.areEqual(this.wifi, defaultConnectionModel.wifi) && Intrinsics.areEqual(this.mobile, defaultConnectionModel.mobile) && Intrinsics.areEqual(this.carrierMerged, defaultConnectionModel.carrierMerged) && Intrinsics.areEqual(this.ethernet, defaultConnectionModel.ethernet) && this.isValidated == defaultConnectionModel.isValidated && Intrinsics.areEqual(this.cellularSubId, defaultConnectionModel.cellularSubId);
    }

    public final CarrierMerged getCarrierMerged() {
        return this.carrierMerged;
    }

    public final CellularSubId getCellularSubId() {
        return this.cellularSubId;
    }

    public final Ethernet getEthernet() {
        return this.ethernet;
    }

    public final Mobile getMobile() {
        return this.mobile;
    }

    public final Wifi getWifi() {
        return this.wifi;
    }

    public final int hashCode() {
        return Integer.hashCode(this.cellularSubId.cellularSubId) + ChangeSize$$ExternalSyntheticOutline0.m((this.ethernet.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.wifi.isDefault) * 31, 31, this.mobile.isDefault), 31, this.carrierMerged.isDefault)) * 31, 31, this.isValidated);
    }

    public final void messageInitializer(LogMessage logMessage) {
        logMessage.setBool1(this.wifi.isDefault);
        logMessage.setBool2(this.mobile.isDefault);
        logMessage.setBool3(this.carrierMerged.isDefault);
        logMessage.setBool4(this.ethernet.isDefault);
        logMessage.setInt1(this.isValidated ? 1 : 0);
    }

    public final String messagePrinter(LogMessage logMessage) {
        boolean bool1 = logMessage.getBool1();
        boolean bool2 = logMessage.getBool2();
        boolean bool3 = logMessage.getBool3();
        boolean bool4 = logMessage.getBool4();
        String str = logMessage.getInt1() == 1 ? "true" : "false";
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("DefaultConnectionModel(wifi.isDefault=", ", mobile.isDefault=", ", carrierMerged.isDefault=", bool1, bool2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", ethernet.isDefault=", ", isValidated=", sbM, bool3, bool4);
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, str, ")");
    }

    public String toString() {
        return "DefaultConnectionModel(wifi=" + this.wifi + ", mobile=" + this.mobile + ", carrierMerged=" + this.carrierMerged + ", ethernet=" + this.ethernet + ", isValidated=" + this.isValidated + ", cellularSubId=" + this.cellularSubId + ")";
    }

    public DefaultConnectionModel(Wifi wifi, Mobile mobile, CarrierMerged carrierMerged, Ethernet ethernet, boolean z, CellularSubId cellularSubId) {
        this.wifi = wifi;
        this.mobile = mobile;
        this.carrierMerged = carrierMerged;
        this.ethernet = ethernet;
        this.isValidated = z;
        this.cellularSubId = cellularSubId;
    }
}
