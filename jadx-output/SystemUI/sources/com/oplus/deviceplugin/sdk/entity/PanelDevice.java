package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.deviceplugin.sdk.utils.PluginUtils;
import com.oplus.deviceplugin.sdk.utils.PrivacyMaskUtils;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes6.dex */
public final class PanelDevice {
    private final List<BatteryInfo> batteryList;
    private final int classicDefaultIconResId;
    private final List<ClickEvent> clickEvents;
    private final ConnectState connectState;
    private final SynergyCoordinationState coordinationType;
    private final String deviceId;
    private final DeviceItemType deviceItemType;
    private final int deviceState;
    private final DeviceStatus deviceStatus;
    private final DeviceType deviceType;
    private Map<String, ? extends Object> extraMap;
    private final String iconUri;
    private final Boolean isMultiBattery;
    private final String name;
    private final int rectangleIconInUseResId;
    private final int rectangleIconNotInUseResId;
    private final int rectangleIconResId;
    private final Integer secondaryDeviceType;
    private final int squareIconInUseResId;
    private final int squareIconNotInUseResId;
    private final int squareIconResId;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PanelDevice(java.lang.String r25, com.oplus.deviceplugin.sdk.entity.DeviceType r26, java.lang.Integer r27, java.util.List r28, java.util.Map r29, java.lang.String r30, com.oplus.deviceplugin.sdk.entity.DeviceStatus r31, java.lang.String r32, int r33, java.util.List r34, com.oplus.deviceplugin.sdk.entity.DeviceItemType r35, com.oplus.deviceplugin.sdk.entity.ConnectState r36, com.oplus.deviceplugin.sdk.entity.SynergyCoordinationState r37, int r38, int r39, int r40, int r41, int r42, int r43, int r44, java.lang.Boolean r45, int r46, kotlin.jvm.internal.DefaultConstructorMarker r47) {
        /*
            r24 = this;
            r0 = r46
            r1 = r0 & 8
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r6 = r1
            goto Le
        Lc:
            r6 = r28
        Le:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            r2 = 0
            if (r1 == 0) goto L15
            r14 = r2
            goto L17
        L15:
            r14 = r36
        L17:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L1d
            r15 = r2
            goto L1f
        L1d:
            r15 = r37
        L1f:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            r3 = 0
            if (r1 == 0) goto L27
            r16 = r3
            goto L29
        L27:
            r16 = r38
        L29:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L30
            r17 = r3
            goto L32
        L30:
            r17 = r39
        L32:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L3b
            r18 = r3
            goto L3d
        L3b:
            r18 = r40
        L3d:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L45
            r19 = r3
            goto L47
        L45:
            r19 = r41
        L47:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L4f
            r20 = r3
            goto L51
        L4f:
            r20 = r42
        L51:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L59
            r21 = r3
            goto L5b
        L59:
            r21 = r43
        L5b:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L63
            r22 = r3
            goto L65
        L63:
            r22 = r44
        L65:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L83
            r23 = r2
            r3 = r25
            r4 = r26
            r5 = r27
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r2 = r24
            goto L9b
        L83:
            r23 = r45
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
        L9b:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.entity.PanelDevice.<init>(java.lang.String, com.oplus.deviceplugin.sdk.entity.DeviceType, java.lang.Integer, java.util.List, java.util.Map, java.lang.String, com.oplus.deviceplugin.sdk.entity.DeviceStatus, java.lang.String, int, java.util.List, com.oplus.deviceplugin.sdk.entity.DeviceItemType, com.oplus.deviceplugin.sdk.entity.ConnectState, com.oplus.deviceplugin.sdk.entity.SynergyCoordinationState, int, int, int, int, int, int, int, java.lang.Boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ PanelDevice copy$default(PanelDevice panelDevice, String str, DeviceType deviceType, Integer num, List list, Map map, String str2, DeviceStatus deviceStatus, String str3, int i, List list2, DeviceItemType deviceItemType, ConnectState connectState, SynergyCoordinationState synergyCoordinationState, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Boolean bool, int i9, Object obj) {
        Boolean bool2;
        int i10;
        String str4 = (i9 & 1) != 0 ? panelDevice.deviceId : str;
        DeviceType deviceType2 = (i9 & 2) != 0 ? panelDevice.deviceType : deviceType;
        Integer num2 = (i9 & 4) != 0 ? panelDevice.secondaryDeviceType : num;
        List list3 = (i9 & 8) != 0 ? panelDevice.batteryList : list;
        Map map2 = (i9 & 16) != 0 ? panelDevice.extraMap : map;
        String str5 = (i9 & 32) != 0 ? panelDevice.name : str2;
        DeviceStatus deviceStatus2 = (i9 & 64) != 0 ? panelDevice.deviceStatus : deviceStatus;
        String str6 = (i9 & 128) != 0 ? panelDevice.iconUri : str3;
        int i11 = (i9 & 256) != 0 ? panelDevice.deviceState : i;
        List list4 = (i9 & 512) != 0 ? panelDevice.clickEvents : list2;
        DeviceItemType deviceItemType2 = (i9 & 1024) != 0 ? panelDevice.deviceItemType : deviceItemType;
        ConnectState connectState2 = (i9 & 2048) != 0 ? panelDevice.connectState : connectState;
        SynergyCoordinationState synergyCoordinationState2 = (i9 & 4096) != 0 ? panelDevice.coordinationType : synergyCoordinationState;
        int i12 = (i9 & 8192) != 0 ? panelDevice.squareIconInUseResId : i2;
        String str7 = str4;
        int i13 = (i9 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? panelDevice.squareIconNotInUseResId : i3;
        int i14 = (i9 & 32768) != 0 ? panelDevice.rectangleIconInUseResId : i4;
        int i15 = (i9 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? panelDevice.rectangleIconNotInUseResId : i5;
        int i16 = (i9 & 131072) != 0 ? panelDevice.classicDefaultIconResId : i6;
        int i17 = (i9 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? panelDevice.squareIconResId : i7;
        int i18 = (i9 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? panelDevice.rectangleIconResId : i8;
        if ((i9 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0) {
            i10 = i18;
            bool2 = panelDevice.isMultiBattery;
        } else {
            bool2 = bool;
            i10 = i18;
        }
        return panelDevice.copy(str7, deviceType2, num2, list3, map2, str5, deviceStatus2, str6, i11, list4, deviceItemType2, connectState2, synergyCoordinationState2, i12, i13, i14, i15, i16, i17, i10, bool2);
    }

    public final String component1() {
        return this.deviceId;
    }

    public final List<ClickEvent> component10() {
        return this.clickEvents;
    }

    public final DeviceItemType component11() {
        return this.deviceItemType;
    }

    public final ConnectState component12() {
        return this.connectState;
    }

    public final SynergyCoordinationState component13() {
        return this.coordinationType;
    }

    public final int component14() {
        return this.squareIconInUseResId;
    }

    public final int component15() {
        return this.squareIconNotInUseResId;
    }

    public final int component16() {
        return this.rectangleIconInUseResId;
    }

    public final int component17() {
        return this.rectangleIconNotInUseResId;
    }

    public final int component18() {
        return this.classicDefaultIconResId;
    }

    public final int component19() {
        return this.squareIconResId;
    }

    public final DeviceType component2() {
        return this.deviceType;
    }

    public final int component20() {
        return this.rectangleIconResId;
    }

    public final Boolean component21() {
        return this.isMultiBattery;
    }

    public final Integer component3() {
        return this.secondaryDeviceType;
    }

    public final List<BatteryInfo> component4() {
        return this.batteryList;
    }

    public final Map<String, Object> component5() {
        return this.extraMap;
    }

    public final String component6() {
        return this.name;
    }

    public final DeviceStatus component7() {
        return this.deviceStatus;
    }

    public final String component8() {
        return this.iconUri;
    }

    public final int component9() {
        return this.deviceState;
    }

    public final PanelDevice copy(String str, DeviceType deviceType, Integer num, List<BatteryInfo> list, Map<String, ? extends Object> map, String str2, DeviceStatus deviceStatus, String str3, int i, List<ClickEvent> list2, DeviceItemType deviceItemType, ConnectState connectState, SynergyCoordinationState synergyCoordinationState, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Boolean bool) {
        return new PanelDevice(str, deviceType, num, list, map, str2, deviceStatus, str3, i, list2, deviceItemType, connectState, synergyCoordinationState, i2, i3, i4, i5, i6, i7, i8, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PanelDevice)) {
            return false;
        }
        PanelDevice panelDevice = (PanelDevice) obj;
        return Intrinsics.areEqual(this.deviceId, panelDevice.deviceId) && this.deviceType == panelDevice.deviceType && Intrinsics.areEqual(this.secondaryDeviceType, panelDevice.secondaryDeviceType) && Intrinsics.areEqual(this.batteryList, panelDevice.batteryList) && Intrinsics.areEqual(this.extraMap, panelDevice.extraMap) && Intrinsics.areEqual(this.name, panelDevice.name) && Intrinsics.areEqual(this.deviceStatus, panelDevice.deviceStatus) && Intrinsics.areEqual(this.iconUri, panelDevice.iconUri) && this.deviceState == panelDevice.deviceState && Intrinsics.areEqual(this.clickEvents, panelDevice.clickEvents) && this.deviceItemType == panelDevice.deviceItemType && this.connectState == panelDevice.connectState && this.coordinationType == panelDevice.coordinationType && this.squareIconInUseResId == panelDevice.squareIconInUseResId && this.squareIconNotInUseResId == panelDevice.squareIconNotInUseResId && this.rectangleIconInUseResId == panelDevice.rectangleIconInUseResId && this.rectangleIconNotInUseResId == panelDevice.rectangleIconNotInUseResId && this.classicDefaultIconResId == panelDevice.classicDefaultIconResId && this.squareIconResId == panelDevice.squareIconResId && this.rectangleIconResId == panelDevice.rectangleIconResId && Intrinsics.areEqual(this.isMultiBattery, panelDevice.isMultiBattery);
    }

    public final List<BatteryInfo> getBatteryList() {
        return this.batteryList;
    }

    public final int getClassicDefaultIconResId() {
        return this.classicDefaultIconResId;
    }

    public final List<ClickEvent> getClickEvents() {
        return this.clickEvents;
    }

    public final ConnectState getConnectState() {
        return this.connectState;
    }

    public final SynergyCoordinationState getCoordinationType() {
        return this.coordinationType;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final DeviceItemType getDeviceItemType() {
        return this.deviceItemType;
    }

    public final int getDeviceState() {
        return this.deviceState;
    }

    public final DeviceStatus getDeviceStatus() {
        return this.deviceStatus;
    }

    public final DeviceType getDeviceType() {
        return this.deviceType;
    }

    public final Map<String, Object> getExtraMap() {
        return this.extraMap;
    }

    public final String getIconUri() {
        return this.iconUri;
    }

    public final String getMaskName() {
        return PluginUtils.maskName(this.name);
    }

    public final String getName() {
        return this.name;
    }

    public final int getRectangleIconInUseResId() {
        return this.rectangleIconInUseResId;
    }

    public final int getRectangleIconNotInUseResId() {
        return this.rectangleIconNotInUseResId;
    }

    public final int getRectangleIconResId() {
        return this.rectangleIconResId;
    }

    public final Integer getSecondaryDeviceType() {
        return this.secondaryDeviceType;
    }

    public final int getSquareIconInUseResId() {
        return this.squareIconInUseResId;
    }

    public final int getSquareIconNotInUseResId() {
        return this.squareIconNotInUseResId;
    }

    public final int getSquareIconResId() {
        return this.squareIconResId;
    }

    public int hashCode() {
        return Objects.hash(this.deviceId, this.deviceType, this.secondaryDeviceType, this.batteryList, this.extraMap, this.name, this.deviceStatus, this.iconUri, Integer.valueOf(this.deviceState), this.clickEvents, this.deviceItemType, this.connectState, this.coordinationType, Integer.valueOf(this.squareIconInUseResId), Integer.valueOf(this.squareIconNotInUseResId), Integer.valueOf(this.rectangleIconInUseResId), Integer.valueOf(this.rectangleIconNotInUseResId), Integer.valueOf(this.classicDefaultIconResId), Integer.valueOf(this.squareIconResId), Integer.valueOf(this.rectangleIconResId), this.isMultiBattery);
    }

    public final Boolean isMultiBattery() {
        return this.isMultiBattery;
    }

    public final boolean isPackerItem() {
        return this.deviceItemType == DeviceItemType.PACKER;
    }

    public final boolean isSingleItem() {
        return this.deviceItemType == DeviceItemType.SINGLE;
    }

    public final boolean isTestItem() {
        return this.deviceItemType == DeviceItemType.TEST;
    }

    public final void setExtraMap(Map<String, ? extends Object> map) {
        this.extraMap = map;
    }

    public String toString() {
        String strMaskName = PluginUtils.maskName(this.deviceId);
        DeviceType deviceType = this.deviceType;
        Integer num = this.secondaryDeviceType;
        List<BatteryInfo> list = this.batteryList;
        String strMaskName2 = PrivacyMaskUtils.maskName(this.name);
        DeviceStatus deviceStatus = this.deviceStatus;
        int i = this.deviceState;
        DeviceItemType deviceItemType = this.deviceItemType;
        ConnectState connectState = this.connectState;
        String str = this.iconUri;
        List<ClickEvent> list2 = this.clickEvents;
        Map<String, ? extends Object> map = this.extraMap;
        SynergyCoordinationState synergyCoordinationState = this.coordinationType;
        int i2 = this.squareIconInUseResId;
        int i3 = this.squareIconNotInUseResId;
        int i4 = this.rectangleIconInUseResId;
        int i5 = this.rectangleIconNotInUseResId;
        int i6 = this.classicDefaultIconResId;
        int i7 = this.squareIconResId;
        int i8 = this.rectangleIconResId;
        Boolean bool = this.isMultiBattery;
        StringBuilder sb = new StringBuilder("PanelDevice(deviceId=");
        sb.append(strMaskName);
        sb.append(", deviceType= ");
        sb.append(deviceType);
        sb.append(", secondaryDeviceType=");
        sb.append(num);
        sb.append(", batteryList=");
        sb.append(list);
        sb.append(", name=");
        sb.append(strMaskName2);
        sb.append(", deviceStatus=");
        sb.append(deviceStatus);
        sb.append(", deviceState=");
        sb.append(i);
        sb.append(", deviceItemType=");
        sb.append(deviceItemType);
        sb.append(", connectState=");
        sb.append(connectState);
        sb.append(", iconUri=");
        sb.append(str);
        sb.append(", clickEvents=");
        sb.append(list2);
        sb.append(", extraMap=");
        sb.append(map);
        sb.append(", coordinationType=");
        sb.append(synergyCoordinationState);
        sb.append(", squareIconInUseResId=");
        sb.append(i2);
        sb.append(", squareIconNotInUseResId=");
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", rectangleIconInUseResId=", ", rectangleIconNotInUseResId=", sb);
        RectList$$ExternalSyntheticOutline0.m(i5, i6, ", classicDefaultIconResId=", ", squareIconResId=", sb);
        RectList$$ExternalSyntheticOutline0.m(i7, i8, ", rectangleIconResId=", ", isMultiBattery=", sb);
        sb.append(bool);
        sb.append(")");
        return sb.toString();
    }

    public PanelDevice(String str, DeviceType deviceType, Integer num, List<BatteryInfo> list, Map<String, ? extends Object> map, String str2, DeviceStatus deviceStatus, String str3, int i, List<ClickEvent> list2, DeviceItemType deviceItemType, ConnectState connectState, SynergyCoordinationState synergyCoordinationState, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Boolean bool) {
        this.deviceId = str;
        this.deviceType = deviceType;
        this.secondaryDeviceType = num;
        this.batteryList = list;
        this.extraMap = map;
        this.name = str2;
        this.deviceStatus = deviceStatus;
        this.iconUri = str3;
        this.deviceState = i;
        this.clickEvents = list2;
        this.deviceItemType = deviceItemType;
        this.connectState = connectState;
        this.coordinationType = synergyCoordinationState;
        this.squareIconInUseResId = i2;
        this.squareIconNotInUseResId = i3;
        this.rectangleIconInUseResId = i4;
        this.rectangleIconNotInUseResId = i5;
        this.classicDefaultIconResId = i6;
        this.squareIconResId = i7;
        this.rectangleIconResId = i8;
        this.isMultiBattery = bool;
    }
}
