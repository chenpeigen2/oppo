package com.android.compose.animation.scene;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SharedColorType implements SharedValueType {
    public static final SharedColorType INSTANCE = new SharedColorType();
    public static final long unspecifiedValue = Color.Companion.m3028getUnspecified0d7_KjU();
    private static final ColorDelta zeroDeltaValue = new ColorDelta(0.0f, 0.0f, 0.0f, 0.0f);

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* synthetic */ Object addWeighted(float f, Object obj, Object obj2) {
        return Color.m2994boximpl(m4907addWeightedswEIR5s(((Color) obj).value, (ColorDelta) obj2, f));
    }

    /* renamed from: addWeighted-swEIR5s, reason: not valid java name */
    public long m4907addWeightedswEIR5s(long j, ColorDelta colorDelta, float f) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        long jM2996convertvNxB06k = Color.m2996convertvNxB06k(j, colorSpaces.getOklab());
        return Color.m2996convertvNxB06k(ColorKt.Color((colorDelta.getRed() * f) + Color.m3002getRedimpl(jM2996convertvNxB06k), (colorDelta.getGreen() * f) + Color.m3001getGreenimpl(jM2996convertvNxB06k), (colorDelta.getBlue() * f) + Color.m2999getBlueimpl(jM2996convertvNxB06k), (colorDelta.getAlpha() * f) + Color.m2998getAlphaimpl(jM2996convertvNxB06k), colorSpaces.getOklab()), Color.m3000getColorSpaceimpl(j));
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final /* synthetic */ Object diff(Object obj, Object obj2) {
        return m4908diffOWjLjI(((Color) obj).value, ((Color) obj2).value);
    }

    /* renamed from: diff--OWjLjI, reason: not valid java name */
    public ColorDelta m4908diffOWjLjI(long j, long j2) {
        ColorSpaces colorSpaces = ColorSpaces.INSTANCE;
        long jM2996convertvNxB06k = Color.m2996convertvNxB06k(j, colorSpaces.getOklab());
        long jM2996convertvNxB06k2 = Color.m2996convertvNxB06k(j2, colorSpaces.getOklab());
        return new ColorDelta(Color.m3002getRedimpl(jM2996convertvNxB06k) - Color.m3002getRedimpl(jM2996convertvNxB06k2), Color.m3001getGreenimpl(jM2996convertvNxB06k) - Color.m3001getGreenimpl(jM2996convertvNxB06k2), Color.m2999getBlueimpl(jM2996convertvNxB06k) - Color.m2999getBlueimpl(jM2996convertvNxB06k2), Color.m2998getAlphaimpl(jM2996convertvNxB06k) - Color.m2998getAlphaimpl(jM2996convertvNxB06k2));
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public /* bridge */ /* synthetic */ Object getUnspecifiedValue() {
        return Color.m2994boximpl(m4909getUnspecifiedValue0d7_KjU());
    }

    /* renamed from: getUnspecifiedValue-0d7_KjU, reason: not valid java name */
    public long m4909getUnspecifiedValue0d7_KjU() {
        return unspecifiedValue;
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public final Object lerp(Object obj, Object obj2, float f) {
        return Color.m2994boximpl(ColorKt.m3038lerpjxsXWHM(((Color) obj).value, ((Color) obj2).value, f));
    }

    @Override // com.android.compose.animation.scene.SharedValueType
    public ColorDelta getZeroDeltaValue() {
        return zeroDeltaValue;
    }
}
