package com.oplus.keyguard.color;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BlendConfig {
    public final int blendMode;
    private final Integer bottomColor;
    private final Integer middleColor;
    private final Integer topColor;

    public BlendConfig(int i, Integer num, Integer num2, Integer num3) {
        this.blendMode = i;
        this.bottomColor = num;
        this.middleColor = num2;
        this.topColor = num3;
    }

    public final Integer component2() {
        return this.bottomColor;
    }

    public final Integer component3() {
        return this.middleColor;
    }

    public final Integer component4() {
        return this.topColor;
    }

    public final BlendConfig copy(int i, Integer num, Integer num2, Integer num3) {
        return new BlendConfig(i, num, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlendConfig)) {
            return false;
        }
        BlendConfig blendConfig = (BlendConfig) obj;
        return this.blendMode == blendConfig.blendMode && Intrinsics.areEqual(this.bottomColor, blendConfig.bottomColor) && Intrinsics.areEqual(this.middleColor, blendConfig.middleColor) && Intrinsics.areEqual(this.topColor, blendConfig.topColor);
    }

    public final int getBlendMode() {
        return this.blendMode;
    }

    public final Integer getBottomColor() {
        return this.bottomColor;
    }

    public final Integer getMiddleColor() {
        return this.middleColor;
    }

    public final Integer getTopColor() {
        return this.topColor;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.blendMode) * 31;
        Integer num = this.bottomColor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.middleColor;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.topColor;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "BlendConfig(blendMode=" + this.blendMode + ", bottomColor=" + this.bottomColor + ", middleColor=" + this.middleColor + ", topColor=" + this.topColor + ")";
    }
}
