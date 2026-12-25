package com.oplus.systemui.scenario.host.api.data.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScenarioTileStatisticInfo {
    private final String alias;

    public ScenarioTileStatisticInfo(String str) {
        this.alias = str;
    }

    public final String component1() {
        return this.alias;
    }

    public final ScenarioTileStatisticInfo copy(String str) {
        return new ScenarioTileStatisticInfo(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ScenarioTileStatisticInfo) && Intrinsics.areEqual(this.alias, ((ScenarioTileStatisticInfo) obj).alias);
    }

    public final String getAlias() {
        return this.alias;
    }

    public final int hashCode() {
        return this.alias.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ScenarioTileStatisticInfo(alias=", this.alias, ")");
    }
}
