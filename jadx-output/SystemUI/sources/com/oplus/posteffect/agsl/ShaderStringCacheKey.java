package com.oplus.posteffect.agsl;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.posteffect.params.CornerType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShaderStringCacheKey {
    public final int blendAlgorithmMask;
    public final int blendCount;
    private final CornerType cornerType;
    private final Map<String, Object> effectStructuralKeys;
    public final boolean enableMetaBall;

    public ShaderStringCacheKey(int i, int i2, CornerType cornerType, boolean z, Map<String, ? extends Object> map) {
        this.blendAlgorithmMask = i;
        this.blendCount = i2;
        this.cornerType = cornerType;
        this.enableMetaBall = z;
        this.effectStructuralKeys = map;
    }

    public final CornerType component3() {
        return this.cornerType;
    }

    public final Map<String, Object> component5() {
        return this.effectStructuralKeys;
    }

    public final ShaderStringCacheKey copy(int i, int i2, CornerType cornerType, boolean z, Map<String, ? extends Object> map) {
        return new ShaderStringCacheKey(i, i2, cornerType, z, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShaderStringCacheKey)) {
            return false;
        }
        ShaderStringCacheKey shaderStringCacheKey = (ShaderStringCacheKey) obj;
        return this.blendAlgorithmMask == shaderStringCacheKey.blendAlgorithmMask && this.blendCount == shaderStringCacheKey.blendCount && this.cornerType == shaderStringCacheKey.cornerType && this.enableMetaBall == shaderStringCacheKey.enableMetaBall && Intrinsics.areEqual(this.effectStructuralKeys, shaderStringCacheKey.effectStructuralKeys);
    }

    public final int getBlendAlgorithmMask() {
        return this.blendAlgorithmMask;
    }

    public final int getBlendCount() {
        return this.blendCount;
    }

    public final CornerType getCornerType() {
        return this.cornerType;
    }

    public final Map<String, Object> getEffectStructuralKeys() {
        return this.effectStructuralKeys;
    }

    public final boolean getEnableMetaBall() {
        return this.enableMetaBall;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.cornerType.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.blendCount, Integer.hashCode(this.blendAlgorithmMask) * 31, 31)) * 31;
        boolean z = this.enableMetaBall;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.effectStructuralKeys.hashCode() + ((iHashCode + i) * 31);
    }

    public String toString() {
        return "ShaderStringCacheKey(blendAlgorithmMask=" + this.blendAlgorithmMask + ", blendCount=" + this.blendCount + ", cornerType=" + this.cornerType + ", enableMetaBall=" + this.enableMetaBall + ", effectStructuralKeys=" + this.effectStructuralKeys + ')';
    }
}
