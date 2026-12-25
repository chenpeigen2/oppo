package com.android.systemui.statusbar.pipeline.wifi.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WifiNetworkModel implements Diffable {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Active extends WifiNetworkModel {
        public static final Companion Companion = new Companion();
        private final HotspotDeviceType hotspotDeviceType;
        public final int level;
        public final boolean showExclamation;
        private final String ssid;
        public final int wifiStandard;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static /* synthetic */ void getMAX_VALID_LEVEL$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
            }

            public final WifiNetworkModel of(boolean z, int i, String str, HotspotDeviceType hotspotDeviceType, int i2) {
                return (i == -1 || i < 0 || i >= 5) ? new Inactive(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Wifi network was active but had invalid level. 0 <= wifi level <= 4 required; level was ")) : new Active(z, i, str, hotspotDeviceType, i2);
            }
        }

        public Active(boolean z, int i, String str, HotspotDeviceType hotspotDeviceType, int i2) {
            this.showExclamation = z;
            this.level = i;
            this.ssid = str;
            this.hotspotDeviceType = hotspotDeviceType;
            this.wifiStandard = i2;
            Companion.getClass();
            if (i == -1 || i < 0 || i >= 5) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) ("Wifi network was active but had invalid level. 0 <= wifi level <= 4 required; level was " + i).concat(". This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead."));
                throw null;
            }
        }

        public static final WifiNetworkModel of(boolean z, int i, String str, HotspotDeviceType hotspotDeviceType, int i2) {
            return Companion.of(z, i, str, hotspotDeviceType, i2);
        }

        public final String component3() {
            return this.ssid;
        }

        public final HotspotDeviceType component4() {
            return this.hotspotDeviceType;
        }

        public final Active copy(boolean z, int i, String str, HotspotDeviceType hotspotDeviceType, int i2) {
            return new Active(z, i, str, hotspotDeviceType, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Active)) {
                return false;
            }
            Active active = (Active) obj;
            return this.showExclamation == active.showExclamation && this.level == active.level && Intrinsics.areEqual(this.ssid, active.ssid) && this.hotspotDeviceType == active.hotspotDeviceType && this.wifiStandard == active.wifiStandard;
        }

        public final HotspotDeviceType getHotspotDeviceType() {
            return this.hotspotDeviceType;
        }

        public final int getLevel() {
            return this.level;
        }

        public final boolean getShowExclamation() {
            return this.showExclamation;
        }

        public final String getSsid() {
            return this.ssid;
        }

        public final int getWifiStandard() {
            return this.wifiStandard;
        }

        public final boolean hasValidSsid() {
            String str = this.ssid;
            return (str == null || Intrinsics.areEqual(str, "<unknown ssid>")) ? false : true;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.level, Boolean.hashCode(this.showExclamation) * 31, 31);
            String str = this.ssid;
            return Integer.hashCode(this.wifiStandard) + ((this.hotspotDeviceType.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logDiffs(WifiNetworkModel wifiNetworkModel, TableRowLogger tableRowLogger) {
            if (!(wifiNetworkModel instanceof Active)) {
                logFull(tableRowLogger);
                return;
            }
            Active active = (Active) wifiNetworkModel;
            boolean z = active.showExclamation;
            boolean z2 = this.showExclamation;
            if (z != z2) {
                tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, z2);
            }
            int i = active.level;
            int i2 = this.level;
            if (i != i2) {
                tableRowLogger.logChange("level", i2);
            }
            if (!Intrinsics.areEqual(active.ssid, this.ssid)) {
                tableRowLogger.logChange("ssid", this.ssid);
            }
            HotspotDeviceType hotspotDeviceType = active.hotspotDeviceType;
            HotspotDeviceType hotspotDeviceType2 = this.hotspotDeviceType;
            if (hotspotDeviceType != hotspotDeviceType2) {
                tableRowLogger.logChange("hotspot", hotspotDeviceType2.name());
            }
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", WifiNetworkModelKt.TYPE_ACTIVE);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, (String) null);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, this.showExclamation);
            tableRowLogger.logChange("level", this.level);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, (String) null);
            tableRowLogger.logChange("ssid", this.ssid);
            tableRowLogger.logChange("hotspot", this.hotspotDeviceType.name());
        }

        public String toString() {
            HotspotDeviceType hotspotDeviceType = this.hotspotDeviceType;
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("Active(showExclamation=", this.level, ", level=", ", ssid=***, hotspotDeviceType=", this.showExclamation);
            sbM.append(hotspotDeviceType);
            sbM.append(", wifiStandard=");
            sbM.append(this.wifiStandard);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CarrierMerged extends WifiNetworkModel {
        public static final Companion Companion = new Companion();
        private static final String INVALID_SUB_ID_ERROR_STRING = "Wifi network was carrier merged but had invalid sub ID";
        public int level;
        public int numberOfLevels;
        public int subscriptionId;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class Companion {
            public final WifiNetworkModel of(int i, int i2, int i3) {
                if (i == -1) {
                    return new Invalid(CarrierMerged.INVALID_SUB_ID_ERROR_STRING);
                }
                if (i2 == -1 || i2 < 0 || i2 > i3) {
                    return new Invalid(TextFieldBuffer$$ExternalSyntheticOutline0.m(i3, i2, "Wifi network was carrier merged but had invalid level. 0 <= wifi level <= ", " required; level was "));
                }
                CarrierMerged carrierMerged = new CarrierMerged();
                carrierMerged.subscriptionId = i;
                carrierMerged.level = i2;
                carrierMerged.numberOfLevels = i3;
                CarrierMerged.Companion.getClass();
                if (i2 != -1 && i2 >= 0 && i2 <= i3) {
                    if (i != -1) {
                        VarHandle.storeStoreFence();
                        return carrierMerged;
                    }
                    Path$$ExternalSyntheticBUOutline0.m("Wifi network was carrier merged but had invalid sub ID. This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead.");
                    return null;
                }
                Path$$ExternalSyntheticBUOutline0.m$1((Object) ("Wifi network was carrier merged but had invalid level. 0 <= wifi level <= " + i3 + " required; level was " + i2).concat(". This should only be an issue if the caller incorrectly used `copy` to get a new instance. Please use the `of` method instead."));
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CarrierMerged)) {
                return false;
            }
            CarrierMerged carrierMerged = (CarrierMerged) obj;
            return this.subscriptionId == carrierMerged.subscriptionId && this.level == carrierMerged.level && this.numberOfLevels == carrierMerged.numberOfLevels;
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
            return Integer.hashCode(this.numberOfLevels) + MonoSpline$$ExternalSyntheticOutline0.m(this.level, Integer.hashCode(this.subscriptionId) * 31, 31);
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logDiffs(WifiNetworkModel wifiNetworkModel, TableRowLogger tableRowLogger) {
            if (!(wifiNetworkModel instanceof CarrierMerged)) {
                logFull(tableRowLogger);
                return;
            }
            CarrierMerged carrierMerged = (CarrierMerged) wifiNetworkModel;
            int i = carrierMerged.subscriptionId;
            int i2 = this.subscriptionId;
            if (i != i2) {
                tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, i2);
            }
            int i3 = carrierMerged.level;
            int i4 = this.level;
            if (i3 != i4) {
                tableRowLogger.logChange("level", i4);
            }
            int i5 = carrierMerged.numberOfLevels;
            int i6 = this.numberOfLevels;
            if (i5 != i6) {
                tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, i6);
            }
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", WifiNetworkModelKt.TYPE_CARRIER_MERGED);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, this.subscriptionId);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, false);
            tableRowLogger.logChange("level", this.level);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, this.numberOfLevels);
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.numberOfLevels, ")", FloatList$$ExternalSyntheticOutline0.m("CarrierMerged(subscriptionId=", this.subscriptionId, this.level, ", level=", ", numberOfLevels="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getMIN_VALID_LEVEL$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class HotspotDeviceType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HotspotDeviceType[] $VALUES;
        public static final HotspotDeviceType AUTO;
        public static final HotspotDeviceType INVALID;
        public static final HotspotDeviceType LAPTOP;
        public static final HotspotDeviceType NONE;
        public static final HotspotDeviceType PHONE;
        public static final HotspotDeviceType TABLET;
        public static final HotspotDeviceType UNKNOWN;
        public static final HotspotDeviceType WATCH;

        static {
            HotspotDeviceType hotspotDeviceType = new HotspotDeviceType("NONE", 0);
            NONE = hotspotDeviceType;
            HotspotDeviceType hotspotDeviceType2 = new HotspotDeviceType("UNKNOWN", 1);
            UNKNOWN = hotspotDeviceType2;
            HotspotDeviceType hotspotDeviceType3 = new HotspotDeviceType("PHONE", 2);
            PHONE = hotspotDeviceType3;
            HotspotDeviceType hotspotDeviceType4 = new HotspotDeviceType("TABLET", 3);
            TABLET = hotspotDeviceType4;
            HotspotDeviceType hotspotDeviceType5 = new HotspotDeviceType("LAPTOP", 4);
            LAPTOP = hotspotDeviceType5;
            HotspotDeviceType hotspotDeviceType6 = new HotspotDeviceType("WATCH", 5);
            WATCH = hotspotDeviceType6;
            HotspotDeviceType hotspotDeviceType7 = new HotspotDeviceType("AUTO", 6);
            AUTO = hotspotDeviceType7;
            HotspotDeviceType hotspotDeviceType8 = new HotspotDeviceType("INVALID", 7);
            INVALID = hotspotDeviceType8;
            HotspotDeviceType[] hotspotDeviceTypeArr = {hotspotDeviceType, hotspotDeviceType2, hotspotDeviceType3, hotspotDeviceType4, hotspotDeviceType5, hotspotDeviceType6, hotspotDeviceType7, hotspotDeviceType8};
            $VALUES = hotspotDeviceTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hotspotDeviceTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static HotspotDeviceType valueOf(String str) {
            return (HotspotDeviceType) Enum.valueOf(HotspotDeviceType.class, str);
        }

        public static HotspotDeviceType[] values() {
            return (HotspotDeviceType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Inactive extends WifiNetworkModel {
        private final String inactiveReason;

        public Inactive(String str) {
            this.inactiveReason = str;
        }

        public final String component1() {
            return this.inactiveReason;
        }

        public final Inactive copy(String str) {
            return new Inactive(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Inactive) && Intrinsics.areEqual(this.inactiveReason, ((Inactive) obj).inactiveReason);
        }

        public final String getInactiveReason() {
            return this.inactiveReason;
        }

        public final int hashCode() {
            String str = this.inactiveReason;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logDiffs(WifiNetworkModel wifiNetworkModel, TableRowLogger tableRowLogger) {
            if (!(wifiNetworkModel instanceof Inactive)) {
                logFull(tableRowLogger);
                return;
            }
            if (Intrinsics.areEqual(this.inactiveReason, ((Inactive) wifiNetworkModel).inactiveReason)) {
                return;
            }
            tableRowLogger.logChange("type", "Inactive[reason=" + this.inactiveReason + "]");
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Inactive[reason=" + this.inactiveReason + "]");
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, WifiNetworkModelKt.getSUB_ID_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, false);
            tableRowLogger.logChange("level", WifiNetworkModelKt.getLEVEL_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, WifiNetworkModelKt.getNUM_LEVELS_DEFAULT());
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("WifiNetwork.Inactive[reason=", this.inactiveReason, "]");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Invalid extends WifiNetworkModel {
        private final String invalidReason;

        public Invalid(String str) {
            this.invalidReason = str;
        }

        public final String component1() {
            return this.invalidReason;
        }

        public final Invalid copy(String str) {
            return new Invalid(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Invalid) && Intrinsics.areEqual(this.invalidReason, ((Invalid) obj).invalidReason);
        }

        public final String getInvalidReason() {
            return this.invalidReason;
        }

        public final int hashCode() {
            return this.invalidReason.hashCode();
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logDiffs(WifiNetworkModel wifiNetworkModel, TableRowLogger tableRowLogger) {
            if (!(wifiNetworkModel instanceof Invalid)) {
                logFull(tableRowLogger);
                return;
            }
            if (Intrinsics.areEqual(this.invalidReason, ((Invalid) wifiNetworkModel).invalidReason)) {
                return;
            }
            tableRowLogger.logChange("type", "Unavailable[reason=" + this.invalidReason + "]");
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", "Unavailable[reason=" + this.invalidReason + "]");
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, WifiNetworkModelKt.getSUB_ID_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, false);
            tableRowLogger.logChange("level", WifiNetworkModelKt.getLEVEL_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, WifiNetworkModelKt.getNUM_LEVELS_DEFAULT());
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("WifiNetwork.Invalid[reason=", this.invalidReason, "]");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unavailable extends WifiNetworkModel {
        public static final Unavailable INSTANCE = new Unavailable();

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logDiffs(WifiNetworkModel wifiNetworkModel, TableRowLogger tableRowLogger) {
            if (wifiNetworkModel instanceof Unavailable) {
                return;
            }
            logFull(tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel, com.android.systemui.log.table.Diffable
        public void logFull(TableRowLogger tableRowLogger) {
            tableRowLogger.logChange("type", WifiNetworkModelKt.TYPE_UNAVAILABLE);
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SUB_ID, WifiNetworkModelKt.getSUB_ID_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_SHOW_EXCLAMATION, false);
            tableRowLogger.logChange("level", WifiNetworkModelKt.getLEVEL_DEFAULT());
            tableRowLogger.logChange(WifiNetworkModelKt.COL_NUM_LEVELS, WifiNetworkModelKt.getNUM_LEVELS_DEFAULT());
            tableRowLogger.logChange("ssid", (String) null);
            tableRowLogger.logChange("hotspot", (String) null);
        }

        public String toString() {
            return "WifiNetwork.Unavailable";
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public abstract /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger);

    @Override // com.android.systemui.log.table.Diffable
    public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
        super.logFull(tableRowLogger);
    }

    public final HotspotDeviceType toHotspotDeviceType(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? HotspotDeviceType.INVALID : HotspotDeviceType.AUTO : HotspotDeviceType.WATCH : HotspotDeviceType.LAPTOP : HotspotDeviceType.TABLET : HotspotDeviceType.PHONE : HotspotDeviceType.UNKNOWN;
    }
}
