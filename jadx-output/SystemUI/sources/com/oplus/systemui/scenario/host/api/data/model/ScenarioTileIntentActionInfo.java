package com.oplus.systemui.scenario.host.api.data.model;

import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileIntentActionInfo implements ScenarioTileActionInfo {
    private final String action;
    private final List<String> category;
    private final String component;
    private final String data;
    private final Map<String, String> extras;
    private final String flags;
    public boolean isActivity;
    private final Boolean openByZoomWindow;
    private List<String> packages;

    public ScenarioTileIntentActionInfo(boolean z, List<String> list, String str, String str2, String str3, List<String> list2, Boolean bool, String str4, Map<String, String> map) {
        this.isActivity = z;
        this.packages = list;
        this.component = str;
        this.action = str2;
        this.data = str3;
        this.category = list2;
        this.openByZoomWindow = bool;
        this.flags = str4;
        this.extras = map;
    }

    public final List<String> component2() {
        return this.packages;
    }

    public final String component3() {
        return this.component;
    }

    public final String component4() {
        return this.action;
    }

    public final String component5() {
        return this.data;
    }

    public final List<String> component6() {
        return this.category;
    }

    public final Boolean component7() {
        return this.openByZoomWindow;
    }

    public final String component8() {
        return this.flags;
    }

    public final Map<String, String> component9() {
        return this.extras;
    }

    public final ScenarioTileIntentActionInfo copy(boolean z, List<String> list, String str, String str2, String str3, List<String> list2, Boolean bool, String str4, Map<String, String> map) {
        return new ScenarioTileIntentActionInfo(z, list, str, str2, str3, list2, bool, str4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileIntentActionInfo)) {
            return false;
        }
        ScenarioTileIntentActionInfo scenarioTileIntentActionInfo = (ScenarioTileIntentActionInfo) obj;
        return this.isActivity == scenarioTileIntentActionInfo.isActivity && Intrinsics.areEqual(this.packages, scenarioTileIntentActionInfo.packages) && Intrinsics.areEqual(this.component, scenarioTileIntentActionInfo.component) && Intrinsics.areEqual(this.action, scenarioTileIntentActionInfo.action) && Intrinsics.areEqual(this.data, scenarioTileIntentActionInfo.data) && Intrinsics.areEqual(this.category, scenarioTileIntentActionInfo.category) && Intrinsics.areEqual(this.openByZoomWindow, scenarioTileIntentActionInfo.openByZoomWindow) && Intrinsics.areEqual(this.flags, scenarioTileIntentActionInfo.flags) && Intrinsics.areEqual(this.extras, scenarioTileIntentActionInfo.extras);
    }

    public final String getAction() {
        return this.action;
    }

    public final List<String> getCategory() {
        return this.category;
    }

    public final String getComponent() {
        return this.component;
    }

    public final String getData() {
        return this.data;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getFlags() {
        return this.flags;
    }

    public final Boolean getOpenByZoomWindow() {
        return this.openByZoomWindow;
    }

    public final List<String> getPackages() {
        return this.packages;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isActivity) * 31;
        List<String> list = this.packages;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.component;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.action;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.category;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.openByZoomWindow;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.flags;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.extras;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final void setActivity(boolean z) {
        this.isActivity = z;
    }

    public final void setPackages(List<String> list) {
        this.packages = list;
    }

    public String toString() {
        boolean z = this.isActivity;
        List<String> list = this.packages;
        String str = this.component;
        String str2 = this.action;
        String str3 = this.data;
        List<String> list2 = this.category;
        Boolean bool = this.openByZoomWindow;
        String str4 = this.flags;
        Map<String, String> map = this.extras;
        StringBuilder sb = new StringBuilder("ScenarioTileIntentActionInfo(isActivity=");
        sb.append(z);
        sb.append(", packages=");
        sb.append(list);
        sb.append(", component=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", action=", str2, ", data=");
        sb.append(str3);
        sb.append(", category=");
        sb.append(list2);
        sb.append(", openByZoomWindow=");
        sb.append(bool);
        sb.append(", flags=");
        sb.append(str4);
        sb.append(", extras=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }
}
