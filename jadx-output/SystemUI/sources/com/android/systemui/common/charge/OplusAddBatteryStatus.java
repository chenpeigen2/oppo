package com.android.systemui.common.charge;

import android.content.Intent;
import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusAddBatteryStatus {
    private static final String CPA_CHARGE_WATTAGE = "cpa_charge_wattage";
    public static final Companion Companion = new Companion();
    private static final String KEY_SUPPORT_SINGLE_SPEED_CHARGE = "is_support_speed_charge";
    public boolean batteryCharging;
    public int chargerTechnology;
    public int chargerWattage;
    public int chargerWattageOrigin;
    public boolean highLowLevelChange;
    public boolean isFull;
    public boolean isHeatStateActive;
    public boolean isWirelessCharging;
    public boolean isWirelessChargingReverse;
    public int level;
    public int notifyCode;
    public int plugged;
    public int status = 1;
    public boolean supportSingleSmartCharge;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void deepClone(OplusAddBatteryStatus oplusAddBatteryStatus) {
        this.chargerTechnology = oplusAddBatteryStatus.chargerTechnology;
        this.chargerWattage = oplusAddBatteryStatus.chargerWattage;
        this.chargerWattageOrigin = oplusAddBatteryStatus.chargerWattageOrigin;
        this.isWirelessCharging = oplusAddBatteryStatus.isWirelessCharging;
        this.isHeatStateActive = oplusAddBatteryStatus.isHeatStateActive;
        this.plugged = oplusAddBatteryStatus.plugged;
        this.isFull = oplusAddBatteryStatus.isFull;
        this.batteryCharging = oplusAddBatteryStatus.batteryCharging;
        this.status = oplusAddBatteryStatus.status;
        this.notifyCode = oplusAddBatteryStatus.notifyCode;
        this.isWirelessChargingReverse = oplusAddBatteryStatus.isWirelessChargingReverse;
        this.level = oplusAddBatteryStatus.level;
        this.highLowLevelChange = oplusAddBatteryStatus.highLowLevelChange;
        this.supportSingleSmartCharge = oplusAddBatteryStatus.supportSingleSmartCharge;
    }

    public final boolean equal(OplusAddBatteryStatus oplusAddBatteryStatus) {
        return this.chargerTechnology == oplusAddBatteryStatus.chargerTechnology && this.chargerWattage == oplusAddBatteryStatus.chargerWattage && this.chargerWattageOrigin == oplusAddBatteryStatus.chargerWattageOrigin && this.isWirelessCharging == oplusAddBatteryStatus.isWirelessCharging && this.isWirelessChargingReverse == oplusAddBatteryStatus.isWirelessChargingReverse && this.isHeatStateActive == oplusAddBatteryStatus.isHeatStateActive && this.plugged == oplusAddBatteryStatus.plugged && this.batteryCharging == oplusAddBatteryStatus.batteryCharging && this.status == oplusAddBatteryStatus.status && this.notifyCode == oplusAddBatteryStatus.notifyCode && this.supportSingleSmartCharge == oplusAddBatteryStatus.supportSingleSmartCharge;
    }

    public final boolean getBatteryCharging() {
        return this.batteryCharging;
    }

    public final int getChargerTechnology() {
        return this.chargerTechnology;
    }

    public final int getChargerWattage() {
        return this.chargerWattage;
    }

    public final int getChargerWattageOrigin() {
        return this.chargerWattageOrigin;
    }

    public final boolean getHighLowLevelChange() {
        return this.highLowLevelChange;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getPlugged() {
        return this.plugged;
    }

    public final boolean getSupportSingleSmartCharge() {
        return this.supportSingleSmartCharge;
    }

    public final boolean isChargingForKeyguard() {
        if (isRealCharging() || isClockFullCharge() || this.isWirelessChargingReverse) {
            return true;
        }
        return !isPluggin() && this.level < 20;
    }

    public final boolean isClockFullCharge() {
        return isPluggin() && this.status == 5 && !isHighOrLowTmpFull();
    }

    public final boolean isHighOrLowTmpFull() {
        int i = this.notifyCode;
        return ((i & 1024) == 0 && (i & 2048) == 0 && (i & 8) == 0 && (i & 16) == 0) ? false : true;
    }

    public final boolean isPluggin() {
        return this.plugged != 0;
    }

    public final boolean isRealCharging() {
        return isPluggin() && this.status == 2;
    }

    public final boolean isSuperVoocCharge() {
        return this.chargerTechnology == 3;
    }

    public final boolean isSuperVoocCharge150W() {
        if (this.chargerTechnology != 3) {
            return false;
        }
        FlavorOneFeatureOption.INSTANCE.getClass();
        return FlavorOneFeatureOption.sShowChargingWithUltraDart && this.chargerWattage == 100;
    }

    public final boolean isWirelessNormalCharge() {
        return this.isWirelessCharging && !isSuperVoocCharge();
    }

    public final boolean isWirelessVoocCharge() {
        return this.isWirelessCharging && isSuperVoocCharge();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshChargingDerivedState() {
        /*
            r5 = this;
            int r0 = r5.status
            r1 = 5
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L16
            int r0 = r5.notifyCode
            r1 = r0 & 1024(0x400, float:1.435E-42)
            r4 = 1024(0x400, float:1.435E-42)
            if (r1 == r4) goto L16
            r1 = 2048(0x800, float:2.87E-42)
            r0 = r0 & r1
            if (r0 == r1) goto L16
            r0 = r3
            goto L17
        L16:
            r0 = r2
        L17:
            r5.isFull = r0
            int r0 = r5.notifyCode
            r1 = r0 & 2
            if (r1 != 0) goto L26
            r0 = r0 & 32
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = r2
            goto L27
        L26:
            r0 = r3
        L27:
            boolean r1 = r5.isPluggin()
            if (r1 == 0) goto L35
            boolean r1 = r5.isFull
            if (r1 != 0) goto L35
            if (r0 != 0) goto L35
            r0 = r3
            goto L36
        L35:
            r0 = r2
        L36:
            r5.batteryCharging = r0
            if (r0 == 0) goto L40
            r0 = 4
            int r1 = r5.plugged
            if (r0 != r1) goto L40
            r2 = r3
        L40:
            r5.isWirelessCharging = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.charge.OplusAddBatteryStatus.refreshChargingDerivedState():void");
    }

    public final void setChargerWattage(int i) {
        this.chargerWattage = i;
    }

    public final void setHighLowLevelChange(boolean z) {
        this.highLowLevelChange = z;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setSupportSingleSmartCharge(boolean z) {
        this.supportSingleSmartCharge = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OplusAddBatteryStatus(");
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.plugged, "plugged = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.status, ", status = ", sb);
        sb.append(", batteryCharging = " + this.batteryCharging);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.chargerTechnology, ", chargerTechnology = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.chargerWattage, ", chargerWattage = ", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.chargerWattageOrigin, ", chargerWattageOrigin = ", sb);
        sb.append(", isWirelessCharging = " + this.isWirelessCharging);
        sb.append(", isWirelessChargingReverse = " + this.isWirelessChargingReverse);
        sb.append(", isHeatStateActive = " + this.isHeatStateActive);
        sb.append(", notifyCode = " + this.notifyCode);
        sb.append(", realCharging = " + isRealCharging());
        sb.append(", keyguardCharging = " + isChargingForKeyguard());
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.level, ", level = ", sb);
        sb.append(", lowLevelChange = " + this.highLowLevelChange);
        sb.append(", supportSingleSmartCharge = " + this.supportSingleSmartCharge);
        sb.append(")");
        return sb.toString();
    }

    public final void updateChargingStateFromUiIntent(Intent intent) {
        this.plugged = intent.getIntExtra("chargeplugged", 0);
        this.chargerTechnology = intent.getIntExtra("chargertechnology", 0);
        this.chargerWattageOrigin = intent.getIntExtra(CPA_CHARGE_WATTAGE, -1);
        updateCommonExtras(intent);
        refreshChargingDerivedState();
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusBatteryController.TAG, "updateChargingStateFromUiIntent():broadcast = " + intent.getAction() + "," + this, null, 8);
    }

    public final void updateCommonExtras(Intent intent) {
        this.status = intent.getIntExtra("status", 1);
        this.notifyCode = intent.getIntExtra("notifycode", 0);
        this.isHeatStateActive = intent.getIntExtra("bms_heating_status", 0) == 1;
        this.supportSingleSmartCharge = intent.getIntExtra(KEY_SUPPORT_SINGLE_SPEED_CHARGE, 2) == 1;
        this.isWirelessChargingReverse = 1 == intent.getIntExtra("wireless_reverse_chg_type", 0);
    }

    public final void updateIntent(int i, Intent intent) {
        this.level = i;
        updateCommonExtras(intent);
        this.chargerWattage = intent.getIntExtra("chargewattage", -1);
        refreshChargingDerivedState();
        this.highLowLevelChange = false;
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusBatteryController.TAG, "updateIntent():broadcast = " + intent.getAction() + "," + this, null, 8);
    }
}
