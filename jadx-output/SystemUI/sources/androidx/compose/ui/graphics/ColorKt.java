package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.colorspace.ColorModel;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ColorKt {
    /* JADX WARN: Removed duplicated region for block: B:106:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long Color(float r21, float r22, float r23, float r24, androidx.compose.ui.graphics.colorspace.ColorSpace r25) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.Color(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long UncheckedColor(float r17, float r18, float r19, float r20, androidx.compose.ui.graphics.colorspace.ColorSpace r21) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.ColorKt.UncheckedColor(float, float, float, float, androidx.compose.ui.graphics.colorspace.ColorSpace):long");
    }

    /* renamed from: compositeOver--OWjLjI, reason: not valid java name */
    public static final long m3037compositeOverOWjLjI(long j, long j2) {
        float f;
        float f2;
        long jM2996convertvNxB06k = Color.m2996convertvNxB06k(j, Color.m3000getColorSpaceimpl(j2));
        float fM2998getAlphaimpl = Color.m2998getAlphaimpl(j2);
        float fM2998getAlphaimpl2 = Color.m2998getAlphaimpl(jM2996convertvNxB06k);
        float f3 = 1.0f - fM2998getAlphaimpl2;
        float f4 = (fM2998getAlphaimpl * f3) + fM2998getAlphaimpl2;
        float fM3002getRedimpl = Color.m3002getRedimpl(jM2996convertvNxB06k);
        float fM3002getRedimpl2 = Color.m3002getRedimpl(j2);
        float f5 = 0.0f;
        if (f4 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fM3002getRedimpl2 * fM2998getAlphaimpl) * f3) + (fM3002getRedimpl * fM2998getAlphaimpl2)) / f4;
        }
        float fM3001getGreenimpl = Color.m3001getGreenimpl(jM2996convertvNxB06k);
        float fM3001getGreenimpl2 = Color.m3001getGreenimpl(j2);
        if (f4 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fM3001getGreenimpl2 * fM2998getAlphaimpl) * f3) + (fM3001getGreenimpl * fM2998getAlphaimpl2)) / f4;
        }
        float fM2999getBlueimpl = Color.m2999getBlueimpl(jM2996convertvNxB06k);
        float fM2999getBlueimpl2 = Color.m2999getBlueimpl(j2);
        if (f4 != 0.0f) {
            f5 = (((fM2999getBlueimpl2 * fM2998getAlphaimpl) * f3) + (fM2999getBlueimpl * fM2998getAlphaimpl2)) / f4;
        }
        return UncheckedColor(f, f2, f5, f4, Color.m3000getColorSpaceimpl(j2));
    }

    public static /* synthetic */ void getUnspecifiedColor$annotations() {
    }

    /* renamed from: lerp-jxsXWHM, reason: not valid java name */
    public static final long m3038lerpjxsXWHM(long j, long j2, float f) {
        ColorSpace oklab = ColorSpaces.INSTANCE.getOklab();
        long jM2996convertvNxB06k = Color.m2996convertvNxB06k(j, oklab);
        long jM2996convertvNxB06k2 = Color.m2996convertvNxB06k(j2, oklab);
        float fM2998getAlphaimpl = Color.m2998getAlphaimpl(jM2996convertvNxB06k);
        float fM3002getRedimpl = Color.m3002getRedimpl(jM2996convertvNxB06k);
        float fM3001getGreenimpl = Color.m3001getGreenimpl(jM2996convertvNxB06k);
        float fM2999getBlueimpl = Color.m2999getBlueimpl(jM2996convertvNxB06k);
        float fM2998getAlphaimpl2 = Color.m2998getAlphaimpl(jM2996convertvNxB06k2);
        float fM3002getRedimpl2 = Color.m3002getRedimpl(jM2996convertvNxB06k2);
        float fM3001getGreenimpl2 = Color.m3001getGreenimpl(jM2996convertvNxB06k2);
        float fM2999getBlueimpl2 = Color.m2999getBlueimpl(jM2996convertvNxB06k2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        return Color.m2996convertvNxB06k(UncheckedColor(MathHelpersKt.lerp(fM3002getRedimpl, fM3002getRedimpl2, f), MathHelpersKt.lerp(fM3001getGreenimpl, fM3001getGreenimpl2, f), MathHelpersKt.lerp(fM2999getBlueimpl, fM2999getBlueimpl2, f), MathHelpersKt.lerp(fM2998getAlphaimpl, fM2998getAlphaimpl2, f), oklab), Color.m3000getColorSpaceimpl(j2));
    }

    /* renamed from: luminance-8_81llA, reason: not valid java name */
    public static final float m3039luminance8_81llA(long j) {
        ColorSpace colorSpaceM3000getColorSpaceimpl = Color.m3000getColorSpaceimpl(j);
        if (!ColorModel.m3187equalsimpl0(colorSpaceM3000getColorSpaceimpl.m3193getModelxdoWZVw(), ColorModel.Companion.m3191getRgbxdoWZVw())) {
            InlineClassHelperKt.throwIllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m3188toStringimpl(colorSpaceM3000getColorSpaceimpl.m3193getModelxdoWZVw())));
        }
        DoubleFunction eotfFunc$ui_graphics = ((Rgb) colorSpaceM3000getColorSpaceimpl).getEotfFunc$ui_graphics();
        double dInvoke = eotfFunc$ui_graphics.invoke(Color.m3002getRedimpl(j));
        float fInvoke = (float) ((eotfFunc$ui_graphics.invoke(Color.m2999getBlueimpl(j)) * 0.0722d) + (eotfFunc$ui_graphics.invoke(Color.m3001getGreenimpl(j)) * 0.7152d) + (dInvoke * 0.2126d));
        if (fInvoke < 0.0f) {
            fInvoke = 0.0f;
        }
        if (fInvoke > 1.0f) {
            return 1.0f;
        }
        return fInvoke;
    }

    /* renamed from: takeOrElse-DxMtmZc, reason: not valid java name */
    public static final long m3040takeOrElseDxMtmZc(long j, Function0 function0) {
        return j != 16 ? j : ((Color) function0.invoke()).value;
    }

    /* renamed from: toArgb-8_81llA, reason: not valid java name */
    public static final int m3041toArgb8_81llA(long j) {
        return (int) (Color.m2996convertvNxB06k(j, ColorSpaces.INSTANCE.getSrgb()) >>> 32);
    }

    public static final long Color(int i) {
        long j = i << 32;
        Color.Companion companion = Color.Companion;
        return j;
    }

    public static final long Color(long j) {
        long j2 = j << 32;
        Color.Companion companion = Color.Companion;
        return j2;
    }
}
