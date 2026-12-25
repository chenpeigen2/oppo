package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface FakeNetworkEventModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Mobile implements FakeNetworkEventModel {
        private final Integer activity;
        private final Integer carrierId;
        public final boolean carrierNetworkChange;
        private final SignalIcon$MobileIconGroup dataType;
        public final boolean inflateStrength;
        private final Integer level;
        private final String name;
        public final boolean ntn;
        public final boolean roaming;
        public final boolean slice;
        private final Integer subId;

        public Mobile(Integer num, SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, Integer num2, Integer num3, boolean z, Integer num4, boolean z2, boolean z3, String str, boolean z4, boolean z5) {
            this.level = num;
            this.dataType = signalIcon$MobileIconGroup;
            this.subId = num2;
            this.carrierId = num3;
            this.inflateStrength = z;
            this.activity = num4;
            this.carrierNetworkChange = z2;
            this.roaming = z3;
            this.name = str;
            this.slice = z4;
            this.ntn = z5;
        }

        public final Integer component1() {
            return this.level;
        }

        public final SignalIcon$MobileIconGroup component2() {
            return this.dataType;
        }

        public final Integer component3() {
            return this.subId;
        }

        public final Integer component4() {
            return this.carrierId;
        }

        public final Integer component6() {
            return this.activity;
        }

        public final String component9() {
            return this.name;
        }

        public final Mobile copy(Integer num, SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, Integer num2, Integer num3, boolean z, Integer num4, boolean z2, boolean z3, String str, boolean z4, boolean z5) {
            return new Mobile(num, signalIcon$MobileIconGroup, num2, num3, z, num4, z2, z3, str, z4, z5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Mobile)) {
                return false;
            }
            Mobile mobile = (Mobile) obj;
            return Intrinsics.areEqual(this.level, mobile.level) && Intrinsics.areEqual(this.dataType, mobile.dataType) && Intrinsics.areEqual(this.subId, mobile.subId) && Intrinsics.areEqual(this.carrierId, mobile.carrierId) && this.inflateStrength == mobile.inflateStrength && Intrinsics.areEqual(this.activity, mobile.activity) && this.carrierNetworkChange == mobile.carrierNetworkChange && this.roaming == mobile.roaming && Intrinsics.areEqual(this.name, mobile.name) && this.slice == mobile.slice && this.ntn == mobile.ntn;
        }

        public final Integer getActivity() {
            return this.activity;
        }

        public final Integer getCarrierId() {
            return this.carrierId;
        }

        public final boolean getCarrierNetworkChange() {
            return this.carrierNetworkChange;
        }

        public final SignalIcon$MobileIconGroup getDataType() {
            return this.dataType;
        }

        public final boolean getInflateStrength() {
            return this.inflateStrength;
        }

        public final Integer getLevel() {
            return this.level;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getNtn() {
            return this.ntn;
        }

        public final boolean getRoaming() {
            return this.roaming;
        }

        public final boolean getSlice() {
            return this.slice;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel
        public Integer getSubId() {
            return this.subId;
        }

        public final int hashCode() {
            Integer num = this.level;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = this.dataType;
            int iHashCode2 = (iHashCode + (signalIcon$MobileIconGroup == null ? 0 : signalIcon$MobileIconGroup.hashCode())) * 31;
            Integer num2 = this.subId;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Integer num3 = this.carrierId;
            int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.inflateStrength);
            Integer num4 = this.activity;
            return Boolean.hashCode(this.ntn) + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iM + (num4 != null ? num4.hashCode() : 0)) * 31, 31, this.carrierNetworkChange), 31, this.roaming), 31, this.name), 31, this.slice);
        }

        public String toString() {
            Integer num = this.level;
            SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = this.dataType;
            Integer num2 = this.subId;
            Integer num3 = this.carrierId;
            Integer num4 = this.activity;
            String str = this.name;
            StringBuilder sb = new StringBuilder("Mobile(level=");
            sb.append(num);
            sb.append(", dataType=");
            sb.append(signalIcon$MobileIconGroup);
            sb.append(", subId=");
            sb.append(num2);
            sb.append(", carrierId=");
            sb.append(num3);
            sb.append(", inflateStrength=");
            sb.append(this.inflateStrength);
            sb.append(", activity=");
            sb.append(num4);
            sb.append(", carrierNetworkChange=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", roaming=", ", name=", sb, this.carrierNetworkChange, this.roaming);
            DeviceSettingItem$$ExternalSyntheticOutline0.m(str, ", slice=", ", ntn=", sb, this.slice);
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.ntn);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MobileDisabled implements FakeNetworkEventModel {
        private final Integer subId;

        public MobileDisabled(Integer num) {
            this.subId = num;
        }

        public final Integer component1() {
            return this.subId;
        }

        public final MobileDisabled copy(Integer num) {
            return new MobileDisabled(num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MobileDisabled) && Intrinsics.areEqual(this.subId, ((MobileDisabled) obj).subId);
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel
        public Integer getSubId() {
            return this.subId;
        }

        public final int hashCode() {
            Integer num = this.subId;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "MobileDisabled(subId=" + this.subId + ")";
        }
    }

    Integer getSubId();
}
