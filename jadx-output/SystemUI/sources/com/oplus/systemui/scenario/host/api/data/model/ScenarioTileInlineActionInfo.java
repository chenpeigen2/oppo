package com.oplus.systemui.scenario.host.api.data.model;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileInlineActionInfo implements ScenarioTileActionInfo {
    private final String category;
    private final String component;

    public ScenarioTileInlineActionInfo(String str, String str2) {
        this.component = str;
        this.category = str2;
    }

    public final String component1() {
        return this.component;
    }

    public final String component2() {
        return this.category;
    }

    public final ScenarioTileInlineActionInfo copy(String str, String str2) {
        return new ScenarioTileInlineActionInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScenarioTileInlineActionInfo)) {
            return false;
        }
        ScenarioTileInlineActionInfo scenarioTileInlineActionInfo = (ScenarioTileInlineActionInfo) obj;
        return Intrinsics.areEqual(this.component, scenarioTileInlineActionInfo.component) && Intrinsics.areEqual(this.category, scenarioTileInlineActionInfo.category);
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getComponent() {
        return this.component;
    }

    public final int hashCode() {
        return this.category.hashCode() + (this.component.hashCode() * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("ScenarioTileInlineActionInfo(component=", this.component, ", category=", this.category, ")");
    }
}
