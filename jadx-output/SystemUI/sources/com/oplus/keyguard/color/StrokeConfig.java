package com.oplus.keyguard.color;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StrokeConfig {
    private final String configTag;
    private final StrokeBaseConfig strokePropForBrightScene;
    private final StrokeBaseConfig strokePropForDarkScene;

    public StrokeConfig(String str, StrokeBaseConfig strokeBaseConfig, StrokeBaseConfig strokeBaseConfig2) {
        this.configTag = str;
    }

    public final String component1() {
        return this.configTag;
    }

    public final StrokeBaseConfig component2() {
        return null;
    }

    public final StrokeBaseConfig component3() {
        return null;
    }

    public final StrokeConfig copy(String str, StrokeBaseConfig strokeBaseConfig, StrokeBaseConfig strokeBaseConfig2) {
        return new StrokeConfig(str, strokeBaseConfig, strokeBaseConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StrokeConfig) && Intrinsics.areEqual(this.configTag, ((StrokeConfig) obj).configTag);
    }

    public final String getConfigTag() {
        return this.configTag;
    }

    public final StrokeBaseConfig getStrokePropForBrightScene() {
        return null;
    }

    public final StrokeBaseConfig getStrokePropForDarkScene() {
        return null;
    }

    public final int hashCode() {
        this.configTag.hashCode();
        throw null;
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("StrokeConfig(configTag=", this.configTag, ", strokePropForBrightScene=null, strokePropForDarkScene=null)");
    }
}
