package com.android.systemui.media.controls.ui.controller;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CacheKey {
    public float expansion;
    public boolean gutsVisible;
    public int heightMeasureSpec;
    public int widthMeasureSpec;

    public CacheKey(int i, int i2, float f, boolean z) {
        this.widthMeasureSpec = i;
        this.heightMeasureSpec = i2;
        this.expansion = f;
        this.gutsVisible = z;
    }

    public final CacheKey copy(int i, int i2, float f, boolean z) {
        return new CacheKey(i, i2, f, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CacheKey)) {
            return false;
        }
        CacheKey cacheKey = (CacheKey) obj;
        return this.widthMeasureSpec == cacheKey.widthMeasureSpec && this.heightMeasureSpec == cacheKey.heightMeasureSpec && Float.compare(this.expansion, cacheKey.expansion) == 0 && this.gutsVisible == cacheKey.gutsVisible;
    }

    public final float getExpansion() {
        return this.expansion;
    }

    public final boolean getGutsVisible() {
        return this.gutsVisible;
    }

    public final int getHeightMeasureSpec() {
        return this.heightMeasureSpec;
    }

    public final int getWidthMeasureSpec() {
        return this.widthMeasureSpec;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.gutsVisible) + ChangeSize$$ExternalSyntheticOutline0.m(this.expansion, MonoSpline$$ExternalSyntheticOutline0.m(this.heightMeasureSpec, Integer.hashCode(this.widthMeasureSpec) * 31, 31), 31);
    }

    public final void setExpansion(float f) {
        this.expansion = f;
    }

    public final void setGutsVisible(boolean z) {
        this.gutsVisible = z;
    }

    public final void setHeightMeasureSpec(int i) {
        this.heightMeasureSpec = i;
    }

    public final void setWidthMeasureSpec(int i) {
        this.widthMeasureSpec = i;
    }

    public String toString() {
        int i = this.widthMeasureSpec;
        int i2 = this.heightMeasureSpec;
        float f = this.expansion;
        boolean z = this.gutsVisible;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("CacheKey(widthMeasureSpec=", i, i2, ", heightMeasureSpec=", ", expansion=");
        sbM.append(f);
        sbM.append(", gutsVisible=");
        sbM.append(z);
        sbM.append(")");
        return sbM.toString();
    }
}
