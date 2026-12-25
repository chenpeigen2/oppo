package com.oplus.flashback.utils;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class InitialSizes {
    public int density;
    public int height;
    public int width;

    public InitialSizes(int i, int i2, int i3) {
        this.density = i;
        this.width = i2;
        this.height = i3;
    }

    public final InitialSizes copy(int i, int i2, int i3) {
        return new InitialSizes(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitialSizes)) {
            return false;
        }
        InitialSizes initialSizes = (InitialSizes) obj;
        return this.density == initialSizes.density && this.width == initialSizes.width && this.height == initialSizes.height;
    }

    public final int getDensity() {
        return this.density;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + MonoSpline$$ExternalSyntheticOutline0.m(this.width, Integer.hashCode(this.density) * 31, 31);
    }

    public final void setDensity(int i) {
        this.density = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("InitialSizes(density=");
        sb.append(this.density);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.height, ')');
    }
}
