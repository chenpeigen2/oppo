package com.oplus.systemui.scenario.host.api.data.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileSettingsActionInfo implements ScenarioTileActionInfo {
    private final String inoperable;
    private final String key;
    private final String off;
    private final String on;
    private final String owner;
    private final String unavailable;

    public ScenarioTileSettingsActionInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.owner = str;
        this.key = str2;
        this.on = str3;
        this.off = str4;
        this.unavailable = str5;
        this.inoperable = str6;
    }

    public final String component1() {
        return this.owner;
    }

    public final String component2() {
        return this.key;
    }

    public final String component3() {
        return this.on;
    }

    public final String component4() {
        return this.off;
    }

    public final String component5() {
        return this.unavailable;
    }

    public final String component6() {
        return this.inoperable;
    }

    public final ScenarioTileSettingsActionInfo copy(String str, String str2, String str3, String str4, String str5, String str6) {
        return new ScenarioTileSettingsActionInfo(str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileSettingsActionInfo)) {
            return false;
        }
        ScenarioTileSettingsActionInfo scenarioTileSettingsActionInfo = (ScenarioTileSettingsActionInfo) obj;
        return Intrinsics.areEqual(this.owner, scenarioTileSettingsActionInfo.owner) && Intrinsics.areEqual(this.key, scenarioTileSettingsActionInfo.key) && Intrinsics.areEqual(this.on, scenarioTileSettingsActionInfo.on) && Intrinsics.areEqual(this.off, scenarioTileSettingsActionInfo.off) && Intrinsics.areEqual(this.unavailable, scenarioTileSettingsActionInfo.unavailable) && Intrinsics.areEqual(this.inoperable, scenarioTileSettingsActionInfo.inoperable);
    }

    public final String getInoperable() {
        return this.inoperable;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getOff() {
        return this.off;
    }

    public final String getOn() {
        return this.on;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final String getUnavailable() {
        return this.unavailable;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.owner.hashCode() * 31, 31, this.key);
        String str = this.on;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.off;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.unavailable;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inoperable;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        String str = this.owner;
        String str2 = this.key;
        String str3 = this.on;
        String str4 = this.off;
        String str5 = this.unavailable;
        String str6 = this.inoperable;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ScenarioTileSettingsActionInfo(owner=", str, ", key=", str2, ", on=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", off=", str4, ", unavailable=");
        return FontRequest$$ExternalSyntheticOutline0.m(sbM, str5, ", inoperable=", str6, ")");
    }
}
