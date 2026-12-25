package androidx.compose.ui.geometry;

import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RoundRectKt {
    public static final RoundRect RoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L);
        return new RoundRect(f, f2, f3, f4, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    /* renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final RoundRect m2867RoundRectZAM2FJo(Rect rect, long j, long j2, long j3, long j4) {
        return new RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), j, j2, j3, j4);
    }

    /* renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final RoundRect m2868RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        return RoundRect(f, f2, f3, f4, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final RoundRect m2869RoundRectsniSvfs(Rect rect, long j) {
        return RoundRect(rect, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public static final Rect getBoundingRect(RoundRect roundRect) {
        return new Rect(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
    }

    public static final long getCenter(RoundRect roundRect) {
        float width = (roundRect.getWidth() / 2.0f) + roundRect.getLeft();
        float height = (roundRect.getHeight() / 2.0f) + roundRect.getTop();
        return (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L);
    }

    public static final float getMaxDimension(RoundRect roundRect) {
        return Math.max(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final float getMinDimension(RoundRect roundRect) {
        return Math.min(Math.abs(roundRect.getWidth()), Math.abs(roundRect.getHeight()));
    }

    public static final Rect getSafeInnerRect(RoundRect roundRect) {
        float fMax = Math.max(Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() >> 32)));
        float fMax2 = Math.max(Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 4294967295L)), Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() & 4294967295L)));
        return new Rect((fMax * 0.29289323f) + roundRect.getLeft(), (fMax2 * 0.29289323f) + roundRect.getTop(), roundRect.getRight() - (Math.max(Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() >> 32))) * 0.29289323f), roundRect.getBottom() - (Math.max(Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() & 4294967295L)), Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() & 4294967295L))) * 0.29289323f));
    }

    public static final boolean isCircle(RoundRect roundRect) {
        return roundRect.getWidth() == roundRect.getHeight() && isEllipse(roundRect);
    }

    public static final boolean isEllipse(RoundRect roundRect) {
        return roundRect.m2865getTopLeftCornerRadiuskKHJgLs() == roundRect.m2866getTopRightCornerRadiuskKHJgLs() && roundRect.m2866getTopRightCornerRadiuskKHJgLs() == roundRect.m2864getBottomRightCornerRadiuskKHJgLs() && roundRect.m2864getBottomRightCornerRadiuskKHJgLs() == roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() && ((double) roundRect.getWidth()) <= ((double) Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() >> 32))) * 2.0d && ((double) roundRect.getHeight()) <= ((double) Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 4294967295L))) * 2.0d;
    }

    public static final boolean isEmpty(RoundRect roundRect) {
        return roundRect.getLeft() >= roundRect.getRight() || roundRect.getTop() >= roundRect.getBottom();
    }

    public static final boolean isFinite(RoundRect roundRect) {
        return (Float.floatToRawIntBits(roundRect.getLeft()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getTop()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getRight()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(roundRect.getBottom()) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final boolean isRect(RoundRect roundRect) {
        long jM2865getTopLeftCornerRadiuskKHJgLs = roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM2865getTopLeftCornerRadiuskKHJgLs) & (jM2865getTopLeftCornerRadiuskKHJgLs - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM2866getTopRightCornerRadiuskKHJgLs = roundRect.m2866getTopRightCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM2866getTopRightCornerRadiuskKHJgLs) & (jM2866getTopRightCornerRadiuskKHJgLs - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM2863getBottomLeftCornerRadiuskKHJgLs = roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() & 9223372034707292159L;
        if (((~jM2863getBottomLeftCornerRadiuskKHJgLs) & (jM2863getBottomLeftCornerRadiuskKHJgLs - 4294967297L) & (-9223372034707292160L)) == 0) {
            return false;
        }
        long jM2864getBottomRightCornerRadiuskKHJgLs = roundRect.m2864getBottomRightCornerRadiuskKHJgLs() & 9223372034707292159L;
        return (((~jM2864getBottomRightCornerRadiuskKHJgLs) & (jM2864getBottomRightCornerRadiuskKHJgLs - 4294967297L)) & (-9223372034707292160L)) != 0;
    }

    public static final boolean isSimple(RoundRect roundRect) {
        long jM2865getTopLeftCornerRadiuskKHJgLs = roundRect.m2865getTopLeftCornerRadiuskKHJgLs();
        return (jM2865getTopLeftCornerRadiuskKHJgLs >>> 32) == (jM2865getTopLeftCornerRadiuskKHJgLs & 4294967295L) && roundRect.m2865getTopLeftCornerRadiuskKHJgLs() == roundRect.m2866getTopRightCornerRadiuskKHJgLs() && roundRect.m2865getTopLeftCornerRadiuskKHJgLs() == roundRect.m2864getBottomRightCornerRadiuskKHJgLs() && roundRect.m2865getTopLeftCornerRadiuskKHJgLs() == roundRect.m2863getBottomLeftCornerRadiuskKHJgLs();
    }

    public static final RoundRect lerp(RoundRect roundRect, RoundRect roundRect2, float f) {
        return new RoundRect(MathHelpersKt.lerp(roundRect.getLeft(), roundRect2.getLeft(), f), MathHelpersKt.lerp(roundRect.getTop(), roundRect2.getTop(), f), MathHelpersKt.lerp(roundRect.getRight(), roundRect2.getRight(), f), MathHelpersKt.lerp(roundRect.getBottom(), roundRect2.getBottom(), f), CornerRadiusKt.m2813lerp3Ry4LBc(roundRect.m2865getTopLeftCornerRadiuskKHJgLs(), roundRect2.m2865getTopLeftCornerRadiuskKHJgLs(), f), CornerRadiusKt.m2813lerp3Ry4LBc(roundRect.m2866getTopRightCornerRadiuskKHJgLs(), roundRect2.m2866getTopRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m2813lerp3Ry4LBc(roundRect.m2864getBottomRightCornerRadiuskKHJgLs(), roundRect2.m2864getBottomRightCornerRadiuskKHJgLs(), f), CornerRadiusKt.m2813lerp3Ry4LBc(roundRect.m2863getBottomLeftCornerRadiuskKHJgLs(), roundRect2.m2863getBottomLeftCornerRadiuskKHJgLs(), f));
    }

    /* renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final RoundRect m2870translateUv8p0NA(RoundRect roundRect, long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new RoundRect(roundRect.getLeft() + Float.intBitsToFloat(i), Float.intBitsToFloat(i2) + roundRect.getTop(), roundRect.getRight() + Float.intBitsToFloat(i), Float.intBitsToFloat(i2) + roundRect.getBottom(), roundRect.m2865getTopLeftCornerRadiuskKHJgLs(), roundRect.m2866getTopRightCornerRadiuskKHJgLs(), roundRect.m2864getBottomRightCornerRadiuskKHJgLs(), roundRect.m2863getBottomLeftCornerRadiuskKHJgLs());
    }

    public static final RoundRect RoundRect(Rect rect, float f, float f2) {
        return RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f, f2);
    }
}
