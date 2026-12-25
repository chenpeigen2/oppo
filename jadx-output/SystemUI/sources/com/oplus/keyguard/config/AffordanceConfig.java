package com.oplus.keyguard.config;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AffordanceConfig extends Config {
    private final String affordanceId;

    public /* synthetic */ AffordanceConfig(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ AffordanceConfig copy$default(AffordanceConfig affordanceConfig, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = affordanceConfig.affordanceId;
        }
        return affordanceConfig.copy(str);
    }

    public final String component1() {
        return this.affordanceId;
    }

    public final AffordanceConfig copy(String str) {
        return new AffordanceConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AffordanceConfig) && Intrinsics.areEqual(this.affordanceId, ((AffordanceConfig) obj).affordanceId);
    }

    public final String getAffordanceId() {
        return this.affordanceId;
    }

    public int hashCode() {
        return this.affordanceId.hashCode();
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("AffordanceConfig(affordanceId=", this.affordanceId, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AffordanceConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AffordanceConfig(String str) {
        this.affordanceId = str;
    }
}
