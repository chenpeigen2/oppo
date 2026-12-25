package com.coui.animatekit.core.calculator;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SpringBlendConfig {
    public final long blendDurationNanos;
    private final Float initialResponse;

    public SpringBlendConfig(Float f, long j) {
        this.initialResponse = f;
        this.blendDurationNanos = j;
    }

    public final Float component1() {
        return this.initialResponse;
    }

    public final SpringBlendConfig copy(Float f, long j) {
        return new SpringBlendConfig(f, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpringBlendConfig)) {
            return false;
        }
        SpringBlendConfig springBlendConfig = (SpringBlendConfig) obj;
        return Intrinsics.areEqual((Object) this.initialResponse, (Object) springBlendConfig.initialResponse) && this.blendDurationNanos == springBlendConfig.blendDurationNanos;
    }

    public final long getBlendDurationNanos() {
        return this.blendDurationNanos;
    }

    public final Float getInitialResponse() {
        return this.initialResponse;
    }

    public final int hashCode() {
        Float f = this.initialResponse;
        return Long.hashCode(this.blendDurationNanos) + ((f == null ? 0 : f.hashCode()) * 31);
    }

    public String toString() {
        return "SpringBlendConfig(initialResponse=" + this.initialResponse + ", blendDurationNanos=" + this.blendDurationNanos + ")";
    }

    public /* synthetic */ SpringBlendConfig() {
        this(null, 0L);
    }
}
