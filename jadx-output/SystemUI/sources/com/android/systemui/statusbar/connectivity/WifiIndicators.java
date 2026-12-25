package com.android.systemui.statusbar.connectivity;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WifiIndicators {
    public final boolean activityIn;
    public final boolean activityOut;
    public final String description;
    public final boolean enabled;
    public final boolean isCaptivePortal;
    public final boolean isTransient;
    public final IconState qsIcon;
    public final IconState statusIcon;
    public final String statusLabel;

    public WifiIndicators(boolean z, IconState iconState, IconState iconState2, boolean z2, boolean z3, String str, boolean z4, String str2, boolean z5) {
        this.enabled = z;
        this.statusIcon = iconState;
        this.qsIcon = iconState2;
        this.activityIn = z2;
        this.activityOut = z3;
        this.description = str;
        this.isTransient = z4;
        this.statusLabel = str2;
        this.isCaptivePortal = z5;
    }

    public final IconState component2() {
        return this.statusIcon;
    }

    public final IconState component3() {
        return this.qsIcon;
    }

    public final String component6() {
        return this.description;
    }

    public final String component8() {
        return this.statusLabel;
    }

    public final WifiIndicators copy(boolean z, IconState iconState, IconState iconState2, boolean z2, boolean z3, String str, boolean z4, String str2, boolean z5) {
        return new WifiIndicators(z, iconState, iconState2, z2, z3, str, z4, str2, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WifiIndicators)) {
            return false;
        }
        WifiIndicators wifiIndicators = (WifiIndicators) obj;
        return this.enabled == wifiIndicators.enabled && Intrinsics.areEqual(this.statusIcon, wifiIndicators.statusIcon) && Intrinsics.areEqual(this.qsIcon, wifiIndicators.qsIcon) && this.activityIn == wifiIndicators.activityIn && this.activityOut == wifiIndicators.activityOut && Intrinsics.areEqual(this.description, wifiIndicators.description) && this.isTransient == wifiIndicators.isTransient && Intrinsics.areEqual(this.statusLabel, wifiIndicators.statusLabel) && this.isCaptivePortal == wifiIndicators.isCaptivePortal;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        IconState iconState = this.statusIcon;
        int iHashCode2 = (iHashCode + (iconState == null ? 0 : iconState.hashCode())) * 31;
        IconState iconState2 = this.qsIcon;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (iconState2 == null ? 0 : iconState2.hashCode())) * 31, 31, this.activityIn), 31, this.activityOut);
        String str = this.description;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.isTransient);
        String str2 = this.statusLabel;
        return Boolean.hashCode(this.isCaptivePortal) + ((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String string;
        String string2;
        StringBuilder sb = new StringBuilder("WifiIndicators[enabled=");
        sb.append(this.enabled);
        sb.append(",statusIcon=");
        IconState iconState = this.statusIcon;
        String str = "";
        if (iconState == null || (string = iconState.toString()) == null) {
            string = "";
        }
        sb.append(string);
        sb.append(",qsIcon=");
        IconState iconState2 = this.qsIcon;
        if (iconState2 != null && (string2 = iconState2.toString()) != null) {
            str = string2;
        }
        sb.append(str);
        sb.append(",activityIn=");
        sb.append(this.activityIn);
        sb.append(",activityOut=");
        sb.append(this.activityOut);
        sb.append(",qsDescription=");
        sb.append(this.description);
        sb.append(",isTransient=");
        sb.append(this.isTransient);
        sb.append(",statusLabel=");
        sb.append(this.statusLabel);
        sb.append(",isCaptivePortal=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.isCaptivePortal, ']');
    }
}
