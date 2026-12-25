package com.oplus.flashback.model.bean;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RateLimitInfo {
    private final String funcName;
    public final double maxBurstSeconds;
    public final double permitsPerSecond;

    public RateLimitInfo(String str, double d, double d2) {
        this.funcName = str;
        this.permitsPerSecond = d;
        this.maxBurstSeconds = d2;
    }

    public final String component1() {
        return this.funcName;
    }

    public final RateLimitInfo copy(String str, double d, double d2) {
        return new RateLimitInfo(str, d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateLimitInfo)) {
            return false;
        }
        RateLimitInfo rateLimitInfo = (RateLimitInfo) obj;
        return Intrinsics.areEqual(this.funcName, rateLimitInfo.funcName) && Double.compare(this.permitsPerSecond, rateLimitInfo.permitsPerSecond) == 0 && Double.compare(this.maxBurstSeconds, rateLimitInfo.maxBurstSeconds) == 0;
    }

    public final String getFuncName() {
        return this.funcName;
    }

    public final double getMaxBurstSeconds() {
        return this.maxBurstSeconds;
    }

    public final double getPermitsPerSecond() {
        return this.permitsPerSecond;
    }

    public final int hashCode() {
        return Double.hashCode(this.maxBurstSeconds) + ((Double.hashCode(this.permitsPerSecond) + (this.funcName.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "RateLimitInfo(funcName=" + this.funcName + ", permitsPerSecond=" + this.permitsPerSecond + ", maxBurstSeconds=" + this.maxBurstSeconds + ')';
    }
}
