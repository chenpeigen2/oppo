package com.oplus.systemui.scenario.host.api.data.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTilePluginActionInfo implements ScenarioTileActionInfo {
    private final String category;

    public ScenarioTilePluginActionInfo(String str) {
        this.category = str;
    }

    public final String component1() {
        return this.category;
    }

    public final ScenarioTilePluginActionInfo copy(String str) {
        return new ScenarioTilePluginActionInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ScenarioTilePluginActionInfo) && Intrinsics.areEqual(this.category, ((ScenarioTilePluginActionInfo) obj).category);
    }

    public final String getCategory() {
        return this.category;
    }

    public final int hashCode() {
        return this.category.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ScenarioTilePluginActionInfo(category=", this.category, ")");
    }
}
