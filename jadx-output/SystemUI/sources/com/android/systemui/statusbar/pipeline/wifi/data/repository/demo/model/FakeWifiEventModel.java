package com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface FakeWifiEventModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CarrierMerged implements FakeWifiEventModel {
        public final int activity;
        public final boolean inflateSignalStrength;
        public final int level;
        public final int numberOfLevels;
        public final int subscriptionId;

        public CarrierMerged(int i, int i2, int i3, int i4, boolean z) {
            this.subscriptionId = i;
            this.level = i2;
            this.numberOfLevels = i3;
            this.inflateSignalStrength = z;
            this.activity = i4;
        }

        public final CarrierMerged copy(int i, int i2, int i3, boolean z, int i4) {
            return new CarrierMerged(i, i2, i3, i4, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CarrierMerged)) {
                return false;
            }
            CarrierMerged carrierMerged = (CarrierMerged) obj;
            return this.subscriptionId == carrierMerged.subscriptionId && this.level == carrierMerged.level && this.numberOfLevels == carrierMerged.numberOfLevels && this.inflateSignalStrength == carrierMerged.inflateSignalStrength && this.activity == carrierMerged.activity;
        }

        public final int getActivity() {
            return this.activity;
        }

        public final boolean getInflateSignalStrength() {
            return this.inflateSignalStrength;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int getNumberOfLevels() {
            return this.numberOfLevels;
        }

        public final int getSubscriptionId() {
            return this.subscriptionId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.activity) + ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.numberOfLevels, MonoSpline$$ExternalSyntheticOutline0.m(this.level, Integer.hashCode(this.subscriptionId) * 31, 31), 31), 31, this.inflateSignalStrength);
        }

        public String toString() {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CarrierMerged(subscriptionId=", this.subscriptionId, this.level, ", level=", ", numberOfLevels=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.numberOfLevels, ", inflateSignalStrength=", ", activity=", sbM, this.inflateSignalStrength);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.activity, ")", sbM);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Wifi implements FakeWifiEventModel {
        public final int activity;
        private final WifiNetworkModel.HotspotDeviceType hotspotDeviceType;
        private final Integer level;
        private final Boolean showExclamation;
        private final String ssid;

        public Wifi(Integer num, int i, String str, Boolean bool, WifiNetworkModel.HotspotDeviceType hotspotDeviceType) {
            this.level = num;
            this.activity = i;
            this.ssid = str;
            this.showExclamation = bool;
            this.hotspotDeviceType = hotspotDeviceType;
        }

        public final Integer component1() {
            return this.level;
        }

        public final String component3() {
            return this.ssid;
        }

        public final Boolean component4() {
            return this.showExclamation;
        }

        public final WifiNetworkModel.HotspotDeviceType component5() {
            return this.hotspotDeviceType;
        }

        public final Wifi copy(Integer num, int i, String str, Boolean bool, WifiNetworkModel.HotspotDeviceType hotspotDeviceType) {
            return new Wifi(num, i, str, bool, hotspotDeviceType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Wifi)) {
                return false;
            }
            Wifi wifi = (Wifi) obj;
            return Intrinsics.areEqual(this.level, wifi.level) && this.activity == wifi.activity && Intrinsics.areEqual(this.ssid, wifi.ssid) && Intrinsics.areEqual(this.showExclamation, wifi.showExclamation) && this.hotspotDeviceType == wifi.hotspotDeviceType;
        }

        public final int getActivity() {
            return this.activity;
        }

        public final WifiNetworkModel.HotspotDeviceType getHotspotDeviceType() {
            return this.hotspotDeviceType;
        }

        public final Integer getLevel() {
            return this.level;
        }

        public final Boolean getShowExclamation() {
            return this.showExclamation;
        }

        public final String getSsid() {
            return this.ssid;
        }

        public final int hashCode() {
            Integer num = this.level;
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.activity, (num == null ? 0 : num.hashCode()) * 31, 31);
            String str = this.ssid;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.showExclamation;
            return this.hotspotDeviceType.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
        }

        public String toString() {
            return "Wifi(level=" + this.level + ", activity=" + this.activity + ", ssid=" + this.ssid + ", showExclamation=" + this.showExclamation + ", hotspotDeviceType=" + this.hotspotDeviceType + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WifiDisabled implements FakeWifiEventModel {
        public static final WifiDisabled INSTANCE = new WifiDisabled();
    }
}
