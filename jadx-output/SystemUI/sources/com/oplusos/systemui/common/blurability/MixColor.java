package com.oplusos.systemui.common.blurability;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MixColor {
    public static final Companion Companion = new Companion();
    private static final MixColor EMPTY = new MixColor(0, 0, 0);
    public final int bottomLayerColor;
    public final int mode;
    public final int topLayerColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final MixColor getEMPTY() {
            return MixColor.EMPTY;
        }
    }

    public MixColor(int i, int i2, int i3) {
        this.mode = i;
        this.topLayerColor = i2;
        this.bottomLayerColor = i3;
    }

    public final MixColor copy(int i, int i2, int i3) {
        return new MixColor(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MixColor)) {
            return false;
        }
        MixColor mixColor = (MixColor) obj;
        return this.mode == mixColor.mode && this.topLayerColor == mixColor.topLayerColor && this.bottomLayerColor == mixColor.bottomLayerColor;
    }

    public final int getBottomLayerColor() {
        return this.bottomLayerColor;
    }

    public final int getMode() {
        return this.mode;
    }

    public final int getTopLayerColor() {
        return this.topLayerColor;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottomLayerColor) + MonoSpline$$ExternalSyntheticOutline0.m(this.topLayerColor, Integer.hashCode(this.mode) * 31, 31);
    }

    public String toString() {
        return "MixColor(mode=" + this.mode + ", topLayerColor=" + Integer.toHexString(this.topLayerColor) + ", bottomLayerColor=" + Integer.toHexString(this.bottomLayerColor) + ')';
    }
}
