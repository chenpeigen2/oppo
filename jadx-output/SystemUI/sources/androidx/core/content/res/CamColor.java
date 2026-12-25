package androidx.core.content.res;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CamColor {
    public final float mAstar;
    public final float mBstar;
    public final float mChroma;
    public final float mHue;
    public final float mJ;
    public final float mJstar;
    public final float mM;
    public final float mQ;
    public final float mS;

    public CamColor(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.mHue = f;
        this.mChroma = f2;
        this.mJ = f3;
        this.mQ = f4;
        this.mM = f5;
        this.mS = f6;
        this.mJstar = f7;
        this.mAstar = f8;
        this.mBstar = f9;
    }

    public static CamColor fromColor(int i) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        fromColorInViewingConditions(i, ViewingConditions.DEFAULT, fArr, fArr2);
        return new CamColor(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    public static void fromColorInViewingConditions(int i, ViewingConditions viewingConditions, float[] fArr, float[] fArr2) {
        float fLinearized = CamUtils.linearized(Color.red(i));
        float fLinearized2 = CamUtils.linearized(Color.green(i));
        float fLinearized3 = CamUtils.linearized(Color.blue(i));
        float[][] fArr3 = CamUtils.SRGB_TO_XYZ;
        float[] fArr4 = fArr3[0];
        float f = (fArr4[2] * fLinearized3) + (fArr4[1] * fLinearized2) + (fArr4[0] * fLinearized);
        fArr2[0] = f;
        float[] fArr5 = fArr3[1];
        float f2 = (fArr5[2] * fLinearized3) + (fArr5[1] * fLinearized2) + (fArr5[0] * fLinearized);
        fArr2[1] = f2;
        float[] fArr6 = fArr3[2];
        float f3 = (fLinearized3 * fArr6[2]) + (fLinearized2 * fArr6[1]) + (fLinearized * fArr6[0]);
        fArr2[2] = f3;
        float[][] fArr7 = CamUtils.XYZ_TO_CAM16RGB;
        float[] fArr8 = fArr7[0];
        float f4 = (fArr8[2] * f3) + (fArr8[1] * f2) + (fArr8[0] * f);
        float[] fArr9 = fArr7[1];
        float f5 = (fArr9[2] * f3) + (fArr9[1] * f2) + (fArr9[0] * f);
        float[] fArr10 = fArr7[2];
        float f6 = (f3 * fArr10[2]) + (f2 * fArr10[1]) + (f * fArr10[0]);
        float f7 = viewingConditions.getRgbD()[0] * f4;
        float f8 = viewingConditions.getRgbD()[1] * f5;
        float f9 = viewingConditions.getRgbD()[2] * f6;
        float fPow = (float) Math.pow((Math.abs(f7) * viewingConditions.getFl()) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((Math.abs(f8) * viewingConditions.getFl()) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((Math.abs(f9) * viewingConditions.getFl()) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f7) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f8) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f9) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f10 = ((float) (((fSignum2 * (-12.0d)) + (fSignum * 11.0d)) + d)) / 11.0f;
        float f11 = ((float) ((fSignum + fSignum2) - (d * 2.0d))) / 9.0f;
        float f12 = fSignum2 * 20.0f;
        float f13 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f12)) / 20.0f;
        float f14 = (((fSignum * 40.0f) + f12) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f11, f10)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f15 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((viewingConditions.getNbb() * f14) / viewingConditions.getAw(), viewingConditions.getZ() * viewingConditions.getC())) * 100.0f;
        float flRoot = viewingConditions.getFlRoot() * (viewingConditions.getAw() + 4.0f) * (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(fPow4 / 100.0f));
        float fSqrt = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d)) * ((float) Math.pow(((viewingConditions.getNcb() * (viewingConditions.getNc() * ((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f))) * ((float) Math.sqrt((f11 * f11) + (f10 * f10)))) / (f13 + 0.305f), 0.9d));
        float flRoot2 = viewingConditions.getFlRoot() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((viewingConditions.getC() * r0) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f16 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * flRoot2) + 1.0f)) * 43.85965f;
        double d2 = f15;
        float fCos = ((float) Math.cos(d2)) * fLog;
        float fSin = fLog * ((float) Math.sin(d2));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = flRoot;
            fArr[2] = flRoot2;
            fArr[3] = fSqrt2;
            fArr[4] = f16;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    public static CamColor fromJch(float f, float f2, float f3) {
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        float flRoot = viewingConditions.getFlRoot() * (viewingConditions.getAw() + 4.0f) * (4.0f / viewingConditions.getC()) * ((float) Math.sqrt(f / 100.0d));
        float flRoot2 = viewingConditions.getFlRoot() * f2;
        float fSqrt = ((float) Math.sqrt((viewingConditions.getC() * (f2 / ((float) Math.sqrt(r4)))) / (viewingConditions.getAw() + 4.0f))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((flRoot2 * 0.0228d) + 1.0d)) * 43.85965f;
        double d = (3.1415927f * f3) / 180.0f;
        return new CamColor(f3, f2, f, flRoot, flRoot2, fSqrt, f4, ((float) Math.cos(d)) * fLog, fLog * ((float) Math.sin(d)));
    }

    public static int toColor(float f, float f2, float f3) {
        float f4;
        float f5;
        boolean z;
        float f6;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        float f7 = f2;
        if (f7 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return CamUtils.intFromLStar(f3);
        }
        float f8 = 0.0f;
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float f9 = 0.0f;
        boolean z2 = true;
        CamColor camColor = null;
        float fM = f7;
        while (Math.abs(f9 - f7) >= 0.4f) {
            float f10 = 100.0f;
            float f11 = 1000.0f;
            float f12 = f8;
            float f13 = 1000.0f;
            CamColor camColor2 = null;
            while (true) {
                if (Math.abs(f12 - f10) <= 0.01f) {
                    f4 = f8;
                    f5 = fM;
                    z = z2;
                    break;
                }
                float fM2 = ChangeSize$$ExternalSyntheticOutline0.m(f10, f12, 2.0f, f12);
                f4 = f8;
                int iViewed = fromJch(fM2, fM, fMin).viewed(ViewingConditions.DEFAULT);
                float fLStarFromInt = CamUtils.lStarFromInt(iViewed);
                float fAbs = Math.abs(f3 - fLStarFromInt);
                if (fAbs < 0.2f) {
                    CamColor camColorFromColor = fromColor(iViewed);
                    CamColor camColorFromJch = fromJch(camColorFromColor.getJ(), camColorFromColor.getChroma(), fMin);
                    float jStar = camColorFromColor.getJStar() - camColorFromJch.getJStar();
                    float aStar = camColorFromColor.getAStar() - camColorFromJch.getAStar();
                    float bStar = camColorFromColor.getBStar() - camColorFromJch.getBStar();
                    float f14 = (bStar * bStar) + (aStar * aStar) + (jStar * jStar);
                    f6 = fLStarFromInt;
                    f5 = fM;
                    z = z2;
                    float fPow = (float) (Math.pow(Math.sqrt(f14), 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f13 = fPow;
                        f11 = fAbs;
                        camColor2 = camColorFromColor;
                    }
                } else {
                    f6 = fLStarFromInt;
                    f5 = fM;
                    z = z2;
                }
                if (f11 == f4 && f13 == f4) {
                    break;
                }
                if (f6 < f3) {
                    f12 = fM2;
                } else {
                    f10 = fM2;
                }
                f8 = f4;
                fM = f5;
                z2 = z;
            }
            if (!z) {
                if (camColor2 == null) {
                    f7 = f5;
                } else {
                    camColor = camColor2;
                    f9 = f5;
                }
                fM = ChangeSize$$ExternalSyntheticOutline0.m(f7, f9, 2.0f, f9);
                f8 = f4;
                z2 = z;
            } else {
                if (camColor2 != null) {
                    return camColor2.viewed(viewingConditions);
                }
                fM = ChangeSize$$ExternalSyntheticOutline0.m(f7, f9, 2.0f, f9);
                z2 = false;
                f8 = f4;
            }
        }
        return camColor == null ? CamUtils.intFromLStar(f3) : camColor.viewed(viewingConditions);
    }

    public float getAStar() {
        return this.mAstar;
    }

    public float getBStar() {
        return this.mBstar;
    }

    public float getChroma() {
        return this.mChroma;
    }

    public float getHue() {
        return this.mHue;
    }

    public float getJ() {
        return this.mJ;
    }

    public float getJStar() {
        return this.mJstar;
    }

    public float getM() {
        return this.mM;
    }

    public float getQ() {
        return this.mQ;
    }

    public float getS() {
        return this.mS;
    }

    public final int viewed(ViewingConditions viewingConditions) {
        float fPow = (float) Math.pow(((((double) getChroma()) == 0.0d || ((double) getJ()) == 0.0d) ? 0.0f : getChroma() / ((float) Math.sqrt(getJ() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.getN()), 0.73d), 1.1111111111111112d);
        double hue = (getHue() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + hue) + 3.8d)) * 0.25f;
        float aw = viewingConditions.getAw() * ((float) Math.pow(getJ() / 100.0d, (1.0d / viewingConditions.getC()) / viewingConditions.getZ()));
        float ncb = viewingConditions.getNcb() * viewingConditions.getNc() * fCos * 3846.1538f;
        float nbb = aw / viewingConditions.getNbb();
        float fSin = (float) Math.sin(hue);
        float fCos2 = (float) Math.cos(hue);
        float fM = (((0.305f + nbb) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + Cam$$ExternalSyntheticOutline0.m(fPow, 11.0f, fCos2, ncb * 23.0f));
        float f = fCos2 * fM;
        float f2 = fM * fSin;
        float f3 = nbb * 460.0f;
        float fM2 = KeylinesKt$$ExternalSyntheticOutline0.m(f2, 261.0f, f3 - (891.0f * f), 1403.0f);
        float fM3 = KeylinesKt$$ExternalSyntheticOutline0.m(f2, 6300.0f, f3 - (f * 220.0f), 1403.0f);
        float fl = (100.0f / viewingConditions.getFl()) * Math.signum(((288.0f * f2) + ((451.0f * f) + f3)) / 1403.0f) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r1) * 27.13d) / (400.0d - Math.abs(r1))), 2.380952380952381d));
        float fl2 = (100.0f / viewingConditions.getFl()) * Math.signum(fM2) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(fM2) * 27.13d) / (400.0d - Math.abs(fM2))), 2.380952380952381d));
        float fl3 = (100.0f / viewingConditions.getFl()) * Math.signum(fM3) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(fM3) * 27.13d) / (400.0d - Math.abs(fM3))), 2.380952380952381d));
        float f4 = fl / viewingConditions.getRgbD()[0];
        float f5 = fl2 / viewingConditions.getRgbD()[1];
        float f6 = fl3 / viewingConditions.getRgbD()[2];
        float[][] fArr = CamUtils.CAM16RGB_TO_XYZ;
        float[] fArr2 = fArr[0];
        float f7 = (fArr2[2] * f6) + (fArr2[1] * f5) + (fArr2[0] * f4);
        float[] fArr3 = fArr[1];
        float f8 = (fArr3[2] * f6) + (fArr3[1] * f5) + (fArr3[0] * f4);
        float[] fArr4 = fArr[2];
        return ColorUtils.XYZToColor(f7, f8, (f6 * fArr4[2]) + (f5 * fArr4[1]) + (f4 * fArr4[0]));
    }
}
