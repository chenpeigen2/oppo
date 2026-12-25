package com.oplus.systemui.scenario.host.api.data.model;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileProviderActionInfo implements ScenarioTileActionInfo {
    private final String args;
    private final Map<String, String> extras;
    private final String inoperable;
    private final String key;
    private final String method;
    private final String off;
    private final String on;
    private final String unavailable;
    private final String uri;

    public ScenarioTileProviderActionInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map) {
        this.uri = str;
        this.key = str2;
        this.on = str3;
        this.off = str4;
        this.unavailable = str5;
        this.inoperable = str6;
        this.method = str7;
        this.args = str8;
        this.extras = map;
    }

    public final String component1() {
        return this.uri;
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

    public final String component7() {
        return this.method;
    }

    public final String component8() {
        return this.args;
    }

    public final Map<String, String> component9() {
        return this.extras;
    }

    public final ScenarioTileProviderActionInfo copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map) {
        return new ScenarioTileProviderActionInfo(str, str2, str3, str4, str5, str6, str7, str8, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileProviderActionInfo)) {
            return false;
        }
        ScenarioTileProviderActionInfo scenarioTileProviderActionInfo = (ScenarioTileProviderActionInfo) obj;
        return Intrinsics.areEqual(this.uri, scenarioTileProviderActionInfo.uri) && Intrinsics.areEqual(this.key, scenarioTileProviderActionInfo.key) && Intrinsics.areEqual(this.on, scenarioTileProviderActionInfo.on) && Intrinsics.areEqual(this.off, scenarioTileProviderActionInfo.off) && Intrinsics.areEqual(this.unavailable, scenarioTileProviderActionInfo.unavailable) && Intrinsics.areEqual(this.inoperable, scenarioTileProviderActionInfo.inoperable) && Intrinsics.areEqual(this.method, scenarioTileProviderActionInfo.method) && Intrinsics.areEqual(this.args, scenarioTileProviderActionInfo.args) && Intrinsics.areEqual(this.extras, scenarioTileProviderActionInfo.extras);
    }

    public final String getArgs() {
        return this.args;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getInoperable() {
        return this.inoperable;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getOff() {
        return this.off;
    }

    public final String getOn() {
        return this.on;
    }

    public final String getUnavailable() {
        return this.unavailable;
    }

    public final String getUri() {
        return this.uri;
    }

    public final int hashCode() {
        int iHashCode = this.uri.hashCode() * 31;
        String str = this.key;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.on;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.off;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unavailable;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.inoperable;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.method);
        String str6 = this.args;
        int iHashCode6 = (iM + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, String> map = this.extras;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        String str = this.uri;
        String str2 = this.key;
        String str3 = this.on;
        String str4 = this.off;
        String str5 = this.unavailable;
        String str6 = this.inoperable;
        String str7 = this.method;
        String str8 = this.args;
        Map<String, String> map = this.extras;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ScenarioTileProviderActionInfo(uri=", str, ", key=", str2, ", on=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", off=", str4, ", unavailable=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str5, ", inoperable=", str6, ", method=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str7, ", args=", str8, ", extras=");
        sbM.append(map);
        sbM.append(")");
        return sbM.toString();
    }
}
