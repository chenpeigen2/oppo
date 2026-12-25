package com.oplus.posteffect.agsl.effects;

import com.oplus.posteffect.params.CornerType;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShaderBuildContext {
    private final Set<String> activeEffectIds;
    private final CornerType cornerType;
    public final boolean enableMetaBall;

    public ShaderBuildContext(CornerType cornerType, boolean z, Set<String> set) {
        this.cornerType = cornerType;
        this.enableMetaBall = z;
        this.activeEffectIds = set;
    }

    public final CornerType component1() {
        return this.cornerType;
    }

    public final Set<String> component3() {
        return this.activeEffectIds;
    }

    public final ShaderBuildContext copy(CornerType cornerType, boolean z, Set<String> set) {
        return new ShaderBuildContext(cornerType, z, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShaderBuildContext)) {
            return false;
        }
        ShaderBuildContext shaderBuildContext = (ShaderBuildContext) obj;
        return this.cornerType == shaderBuildContext.cornerType && this.enableMetaBall == shaderBuildContext.enableMetaBall && Intrinsics.areEqual(this.activeEffectIds, shaderBuildContext.activeEffectIds);
    }

    public final Set<String> getActiveEffectIds() {
        return this.activeEffectIds;
    }

    public final CornerType getCornerType() {
        return this.cornerType;
    }

    public final boolean getEnableMetaBall() {
        return this.enableMetaBall;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.cornerType.hashCode() * 31;
        boolean z = this.enableMetaBall;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.activeEffectIds.hashCode() + ((iHashCode + i) * 31);
    }

    public final boolean isEffectActive(String str) {
        return this.activeEffectIds.contains(str);
    }

    public String toString() {
        return "ShaderBuildContext(cornerType=" + this.cornerType + ", enableMetaBall=" + this.enableMetaBall + ", activeEffectIds=" + this.activeEffectIds + ')';
    }
}
