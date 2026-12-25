package com.coui.component.responsiveui.window;

import android.content.Context;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.coui.component.responsiveui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LayoutGridWindowSize {
    public int height;
    public int width;

    public LayoutGridWindowSize(Context context, Dp dp, Dp dp2) {
        this((int) dp.toPixel(context), (int) dp2.toPixel(context));
    }

    public static /* synthetic */ LayoutGridWindowSize copy$default(LayoutGridWindowSize layoutGridWindowSize, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = layoutGridWindowSize.width;
        }
        if ((i3 & 2) != 0) {
            i2 = layoutGridWindowSize.height;
        }
        return layoutGridWindowSize.copy(i, i2);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final LayoutGridWindowSize copy(int i, int i2) {
        return new LayoutGridWindowSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && LayoutGridWindowSize.class == obj.getClass()) {
            LayoutGridWindowSize layoutGridWindowSize = (LayoutGridWindowSize) obj;
            if (this.width == layoutGridWindowSize.width && this.height == layoutGridWindowSize.height) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(width = ");
        sb.append(this.width);
        sb.append(", height = ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.height, ')');
    }

    public LayoutGridWindowSize(LayoutGridWindowSize layoutGridWindowSize) {
        this(layoutGridWindowSize.width, layoutGridWindowSize.height);
    }

    public LayoutGridWindowSize(int i, int i2) {
        this.width = i;
        this.height = i2;
    }
}
