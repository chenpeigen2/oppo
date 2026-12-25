package com.oplusos.systemui.common.blurability;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MixColorWithShader {
    public static final Companion Companion = new Companion();
    private static final MixColorWithShader EMPTY = new MixColorWithShader(0, 0, 0, 0);
    public final int bottomLayerColor;
    public final int bottomMode;
    public final int topLayerColor;
    public final int topMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MixColorWithShader getEMPTY() {
            return MixColorWithShader.EMPTY;
        }
    }

    public MixColorWithShader(int i, int i2, int i3, int i4) {
        this.topMode = i;
        this.topLayerColor = i2;
        this.bottomMode = i3;
        this.bottomLayerColor = i4;
    }

    public final MixColorWithShader copy(int i, int i2, int i3, int i4) {
        return new MixColorWithShader(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixColorWithShader)) {
            return false;
        }
        MixColorWithShader mixColorWithShader = (MixColorWithShader) obj;
        return this.topMode == mixColorWithShader.topMode && this.topLayerColor == mixColorWithShader.topLayerColor && this.bottomMode == mixColorWithShader.bottomMode && this.bottomLayerColor == mixColorWithShader.bottomLayerColor;
    }

    public final int getBottomLayerColor() {
        return this.bottomLayerColor;
    }

    public final int getBottomMode() {
        return this.bottomMode;
    }

    public final int getTopLayerColor() {
        return this.topLayerColor;
    }

    public final int getTopMode() {
        return this.topMode;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottomLayerColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.bottomMode, MonoSpline$$ExternalSyntheticOutline0.m(this.topLayerColor, Integer.hashCode(this.topMode) * 31, 31), 31);
    }

    public String toString() {
        return "MixColorWithShader(topMode=" + this.topMode + ", topLayerColor=" + Integer.toHexString(this.topLayerColor) + ", bottomMode=" + this.bottomMode + ", bottomLayerColor=" + Integer.toHexString(this.bottomLayerColor) + ')';
    }
}
