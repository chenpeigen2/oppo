package com.coui.iola;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ColorData {
    public float a;
    public float b;
    public float g;
    public float r;
    public static final Companion Companion = new Companion();
    private static final ColorData BLACK = new ColorData(0.0f, 0.0f, 0.0f, 1.0f);
    private static final ColorData WHITE = new ColorData(1.0f, 1.0f, 1.0f, 1.0f);
    private static final ColorData RED = new ColorData(1.0f, 0.0f, 0.0f, 1.0f);
    private static final ColorData GREEN = new ColorData(0.0f, 1.0f, 0.0f, 1.0f);
    private static final ColorData BLUE = new ColorData(0.0f, 0.0f, 1.0f, 1.0f);
    private static final ColorData TRANSPARENT = new ColorData(0.0f, 0.0f, 0.0f, 0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ColorData fromArgb(int i) {
            return new ColorData(Color.red(i) / 255.0f, Color.green(i) / 255.0f, Color.blue(i) / 255.0f, Color.alpha(i) / 255.0f);
        }

        public final ColorData getBLACK() {
            return ColorData.BLACK;
        }

        public final ColorData getBLUE() {
            return ColorData.BLUE;
        }

        public final ColorData getGREEN() {
            return ColorData.GREEN;
        }

        public final ColorData getRED() {
            return ColorData.RED;
        }

        public final ColorData getTRANSPARENT() {
            return ColorData.TRANSPARENT;
        }

        public final ColorData getWHITE() {
            return ColorData.WHITE;
        }
    }

    public ColorData(float f, float f2, float f3, float f4) {
        this.r = f;
        this.g = f2;
        this.b = f3;
        this.a = f4;
    }

    public final ColorData copy(float f, float f2, float f3, float f4) {
        return new ColorData(f, f2, f3, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ColorData)) {
            return false;
        }
        ColorData colorData = (ColorData) obj;
        return Float.compare(this.r, colorData.r) == 0 && Float.compare(this.g, colorData.g) == 0 && Float.compare(this.b, colorData.b) == 0 && Float.compare(this.a, colorData.a) == 0;
    }

    public final float getA() {
        return this.a;
    }

    public final float getB() {
        return this.b;
    }

    public final float getG() {
        return this.g;
    }

    public final float getR() {
        return this.r;
    }

    public final int hashCode() {
        return Float.hashCode(this.a) + ChangeSize$$ExternalSyntheticOutline0.m(this.b, ChangeSize$$ExternalSyntheticOutline0.m(this.g, Float.hashCode(this.r) * 31, 31), 31);
    }

    public final void setA(float f) {
        this.a = f;
    }

    public final void setB(float f) {
        this.b = f;
    }

    public final void setG(float f) {
        this.g = f;
    }

    public final void setR(float f) {
        this.r = f;
    }

    public final int toArgb() {
        return Color.argb(RangesKt___RangesKt.coerceIn((int) (this.a * 255.0f), 0, 255), RangesKt___RangesKt.coerceIn((int) (this.r * 255.0f), 0, 255), RangesKt___RangesKt.coerceIn((int) (this.g * 255.0f), 0, 255), RangesKt___RangesKt.coerceIn((int) (this.b * 255.0f), 0, 255));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ColorData(r=");
        sb.append(this.r);
        sb.append(", g=");
        sb.append(this.g);
        sb.append(", b=");
        sb.append(this.b);
        sb.append(", a=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.a, ')');
    }
}
