package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BeamShape implements Shape {
    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        Path Path = AndroidPath_androidKt.Path();
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i) / 2.0f;
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) / 2.0f;
        long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat2);
        Specs specs = Specs.INSTANCE;
        float fMo239toPx0680j_4 = density.mo239toPx0680j_4(specs.m5765getMIN_TRACK_HEIGHTD9Ej5fM());
        int i3 = (int) (4294967295L & ((jFloatToRawIntBits << 32) | (jFloatToRawIntBits2 & 4294967295L)));
        float f = fMo239toPx0680j_4 / 2.0f;
        float fIntBitsToFloat3 = Float.intBitsToFloat(i3) - f;
        float fIntBitsToFloat4 = Float.intBitsToFloat(i3) + f;
        float fMo239toPx0680j_42 = ((density.mo239toPx0680j_4(specs.m5764getMAX_TRACK_HEIGHTD9Ej5fM()) - fMo239toPx0680j_4) / 2.0f) / density.mo239toPx0680j_4(specs.m5773getTRACK_LENGTHD9Ej5fM());
        float f2 = fMo239toPx0680j_42 * f;
        float fSqrt = (float) Math.sqrt(Math.pow(fMo239toPx0680j_4 / 2.0d, 2.0d) + Math.pow(f2, 2.0d));
        float degrees = (float) Math.toDegrees(Math.atan(fMo239toPx0680j_42));
        AndroidPath androidPath = (AndroidPath) Path;
        androidPath.moveTo(f, fIntBitsToFloat3);
        androidPath.lineTo(Float.intBitsToFloat(i), 0.0f);
        androidPath.lineTo(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        androidPath.lineTo(f, fIntBitsToFloat4);
        androidPath.arcTo(new Rect(f2, Float.intBitsToFloat(i3) - fSqrt, (fSqrt * 2.0f) + f2, Float.intBitsToFloat(i3) + fSqrt), 90.0f + degrees, 180.0f - (degrees * 2.0f), false);
        return new Outline.Generic(Path);
    }
}
