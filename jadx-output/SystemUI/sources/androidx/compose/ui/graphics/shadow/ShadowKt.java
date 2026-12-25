package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Interpolatable;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.util.MathHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShadowKt {
    public static final Shadow lerp(Shadow shadow, Shadow shadow2, float f) {
        if (shadow == null && shadow2 == null) {
            return null;
        }
        if (shadow != null) {
            return shadow2 == null ? lerpNonNull(shadow, shadow.transparentCopy$ui_graphics(), f) : lerpNonNull(shadow, shadow2, f);
        }
        shadow2.getClass();
        return lerpNonNull(shadow2.transparentCopy$ui_graphics(), shadow2, f);
    }

    public static final Shadow lerpNonNull(Shadow shadow, Shadow shadow2, float f) {
        float fM4524lerpMdfbLM = DpKt.m4524lerpMdfbLM(shadow.m3316getRadiusD9Ej5fM(), shadow2.m3316getRadiusD9Ej5fM(), f);
        float fM4524lerpMdfbLM2 = DpKt.m4524lerpMdfbLM(shadow.m3317getSpreadD9Ej5fM(), shadow2.m3317getSpreadD9Ej5fM(), f);
        long jM3315getOffsetRKDOV3M = shadow.m3315getOffsetRKDOV3M();
        long jM3315getOffsetRKDOV3M2 = shadow2.m3315getOffsetRKDOV3M();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(MathHelpersKt.lerp(DpOffset.m4528getXD9Ej5fM(jM3315getOffsetRKDOV3M), DpOffset.m4528getXD9Ej5fM(jM3315getOffsetRKDOV3M2), f)) << 32) | (Float.floatToRawIntBits(MathHelpersKt.lerp(DpOffset.m4530getYD9Ej5fM(jM3315getOffsetRKDOV3M), DpOffset.m4530getYD9Ej5fM(jM3315getOffsetRKDOV3M2), f)) & 4294967295L);
        long jM3038lerpjxsXWHM = ColorKt.m3038lerpjxsXWHM(shadow.m3314getColor0d7_KjU(), shadow2.m3314getColor0d7_KjU(), f);
        Object objLerp = Interpolatable.Companion.lerp(shadow.getBrush(), shadow2.getBrush(), f);
        return new Shadow(fM4524lerpMdfbLM, fM4524lerpMdfbLM2, jFloatToRawIntBits, jM3038lerpjxsXWHM, objLerp instanceof Brush ? (Brush) objLerp : null, MathHelpersKt.lerp(shadow.getAlpha(), shadow2.getAlpha(), f), f < 0.5f ? shadow.m3313getBlendMode0nO6VwU() : shadow2.m3313getBlendMode0nO6VwU());
    }
}
