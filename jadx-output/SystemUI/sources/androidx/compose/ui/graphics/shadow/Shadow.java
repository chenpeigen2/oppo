package androidx.compose.ui.graphics.shadow;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Shadow {
    public final float alpha;
    public final int blendMode;
    private final Brush brush;
    public final long color;
    public final long offset;
    public final float radius;
    public final float spread;

    public Shadow(float f, float f2, long j, long j2, Brush brush, float f3, int i) {
        this.radius = f;
        this.spread = f2;
        this.offset = j;
        this.blendMode = i;
        if (brush instanceof SolidColor) {
            this.color = ((SolidColor) brush).m3159getValue0d7_KjU();
            this.brush = null;
        } else {
            this.color = j2;
            this.brush = brush;
        }
        this.alpha = RangesKt___RangesKt.coerceIn(f3, 0.0f, 1.0f);
    }

    public final Shadow copyWithoutOffset$ui_graphics() {
        return new Shadow(this.radius, this.spread, DpOffset.Companion.m4534getZeroRKDOV3M(), this.color, this.brush, this.alpha, this.blendMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Shadow) {
            Shadow shadow = (Shadow) obj;
            if (Dp.m4515equalsimpl0(this.radius, shadow.radius) && Dp.m4515equalsimpl0(this.spread, shadow.spread) && this.offset == shadow.offset && this.alpha == shadow.alpha && this.blendMode == shadow.blendMode) {
                long j = shadow.color;
                Color.Companion companion = Color.Companion;
                if (ULong.m10838equalsimpl0(this.color, j) && Intrinsics.areEqual(this.brush, shadow.brush)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m3313getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m3314getColor0d7_KjU() {
        return this.color;
    }

    /* renamed from: getOffset-RKDOV3M, reason: not valid java name */
    public final long m3315getOffsetRKDOV3M() {
        return this.offset;
    }

    /* renamed from: getRadius-D9Ej5fM, reason: not valid java name */
    public final float m3316getRadiusD9Ej5fM() {
        return this.radius;
    }

    /* renamed from: getSpread-D9Ej5fM, reason: not valid java name */
    public final float m3317getSpreadD9Ej5fM() {
        return this.spread;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.blendMode, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.spread, Float.hashCode(this.radius) * 31, 31), 31, this.offset), 31), 31);
        Color.Companion companion2 = Color.Companion;
        int iM2 = ChangeSize$$ExternalSyntheticOutline0.m(iM, 31, this.color);
        Brush brush = this.brush;
        return iM2 + (brush != null ? brush.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Shadow(radius=");
        ClickableElement$$ExternalSyntheticOutline0.m(this.radius, ", spread=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.spread, ", offset=", sb);
        sb.append((Object) DpOffset.m4532toStringimpl(this.offset));
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", blendMode=");
        sb.append((Object) BlendMode.m2938toStringimpl(this.blendMode));
        sb.append(", color=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.color, ", brush=", sb);
        sb.append(this.brush);
        sb.append(')');
        return sb.toString();
    }

    public final Shadow transparentCopy$ui_graphics() {
        return new Shadow(this.radius, Color.Companion.m3027getTransparent0d7_KjU(), this.spread, this.offset, this.alpha, this.blendMode);
    }

    public Shadow(float f, Brush brush, float f2, long j, float f3, int i) {
        this(f, f2, j, Color.Companion.m3018getBlack0d7_KjU(), brush, f3, i);
    }

    public Shadow(float f, long j, float f2, long j2, float f3, int i) {
        this(f, f2, j2, j == 16 ? Color.Companion.m3018getBlack0d7_KjU() : j, null, f3, i);
    }
}
