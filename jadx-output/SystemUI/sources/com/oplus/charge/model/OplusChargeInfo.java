package com.oplus.charge.model;

import androidx.sqlite.SQLite__SQLiteKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusChargeInfo {
    private String chargeWattage = "0";
    public int chargeWattageOrigin;
    public int chargerTechnology;
    public boolean isHeatStateActive;
    public boolean isSupportSingleSmartCharge;
    public boolean isWirelessCharge;
    public int level;

    public final String getChargeWattage() {
        return this.chargeWattage;
    }

    public final int getChargeWattageOrigin() {
        return this.chargeWattageOrigin;
    }

    public final int getChargerTechnology() {
        return this.chargerTechnology;
    }

    public final int getLevel() {
        return this.level;
    }

    public final void setChargeWattage(String str) {
        this.chargeWattage = str;
    }

    public final void setChargeWattageOrigin(int i) {
        this.chargeWattageOrigin = i;
    }

    public final void setChargerTechnology(int i) {
        this.chargerTechnology = i;
    }

    public final void setHeatStateActive(boolean z) {
        this.isHeatStateActive = z;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setSupportSingleSmartCharge(boolean z) {
        this.isSupportSingleSmartCharge = z;
    }

    public final void setWirelessCharge(boolean z) {
        this.isWirelessCharge = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OplusChargeInfo(");
        sb.append(",isWirelessCharge=" + this.isWirelessCharge);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.level, ",level=", sb);
        sb.append(",chargeWattage=" + this.chargeWattage);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.chargeWattageOrigin, ",chargeWattageOrigin=", sb);
        SQLite__SQLiteKt$$ExternalSyntheticOutline0.m(this.chargerTechnology, ",chargerTechnology=", sb);
        sb.append(",isHeatStateActive=" + this.isHeatStateActive);
        sb.append(",isSupportSingleSmartCharge=" + this.isSupportSingleSmartCharge);
        sb.append(")");
        return sb.toString();
    }

    public final boolean updateChargeInfoAndCheckNeedRefresh(boolean z, int i, String str, int i2, int i3, boolean z2, boolean z3) {
        boolean z4;
        if (this.level != i) {
            this.level = i;
        }
        if (this.isWirelessCharge != z) {
            this.isWirelessCharge = z;
            z4 = true;
        } else {
            z4 = false;
        }
        if (!Intrinsics.areEqual(this.chargeWattage, str)) {
            this.chargeWattage = str;
            z4 = true;
        }
        if (this.chargeWattageOrigin != i2) {
            this.chargeWattageOrigin = i2;
            z4 = true;
        }
        if (this.chargerTechnology != i3) {
            this.chargerTechnology = i3;
            z4 = true;
        }
        if (this.isHeatStateActive != z2) {
            this.isHeatStateActive = z2;
            z4 = true;
        }
        if (this.isSupportSingleSmartCharge == z3) {
            return z4;
        }
        this.isSupportSingleSmartCharge = z3;
        return true;
    }
}
