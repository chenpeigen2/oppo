package androidx.compose.material3.internal.colorUtil;

import androidx.compose.material3.carousel.KeylinesKt$$ExternalSyntheticOutline0;
import androidx.core.graphics.ColorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Cam {
    public static final Companion Companion = new Companion();
    public final float astar;
    public final float bstar;
    public final float chroma;
    public final float hue;
    public final float j;
    public float jstar;
    public final float m;
    public final float s;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static Cam fromJch(float f, float f2, float f3) {
            float flRoot = Frame.Companion.getDefault().getFlRoot() * f2;
            float fSqrt = ((float) Math.sqrt((r0.getC() * (f2 / ((float) Math.sqrt(f / 100.0d)))) / (r0.getAw() + 4.0f))) * 50.0f;
            float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
            float fLog = ((float) Math.log((flRoot * 0.0228d) + 1.0d)) * 43.85965f;
            double d = (3.1415927f * f3) / 180.0f;
            return new Cam(f3, f2, f, flRoot, fSqrt, f4, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
        }

        public final Cam fromInt(int i) {
            Frame frame = Frame.Companion.getDefault();
            CamUtils camUtils = CamUtils.INSTANCE;
            float[] fArrXyzFromInt = camUtils.xyzFromInt(i);
            float[][] xyz_to_cam16rgb = camUtils.getXYZ_TO_CAM16RGB();
            float f = fArrXyzFromInt[0];
            float[] fArr = xyz_to_cam16rgb[0];
            float f2 = fArr[0] * f;
            float f3 = fArrXyzFromInt[1];
            float f4 = (fArr[1] * f3) + f2;
            float f5 = fArrXyzFromInt[2];
            float f6 = (fArr[2] * f5) + f4;
            float[] fArr2 = xyz_to_cam16rgb[1];
            float f7 = (fArr2[2] * f5) + (fArr2[1] * f3) + (fArr2[0] * f);
            float[] fArr3 = xyz_to_cam16rgb[2];
            float f8 = (f5 * fArr3[2]) + (f3 * fArr3[1]) + (f * fArr3[0]);
            float f9 = frame.getRgbD()[0] * f6;
            float f10 = frame.getRgbD()[1] * f7;
            float f11 = frame.getRgbD()[2] * f8;
            float fPow = (float) Math.pow((Math.abs(f9) * frame.getFl()) / 100.0f, 0.41999998688697815d);
            float fPow2 = (float) Math.pow((Math.abs(f10) * frame.getFl()) / 100.0f, 0.41999998688697815d);
            float fPow3 = (float) Math.pow((Math.abs(f11) * frame.getFl()) / 100.0f, 0.41999998688697815d);
            float fSignum = ((Math.signum(f9) * 400.0f) * fPow) / (fPow + 27.13f);
            float fSignum2 = ((Math.signum(f10) * 400.0f) * fPow2) / (fPow2 + 27.13f);
            float fSignum3 = ((Math.signum(f11) * 400.0f) * fPow3) / (fPow3 + 27.13f);
            float f12 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
            float fM = KeylinesKt$$ExternalSyntheticOutline0.m(fSignum3, 2.0f, fSignum + fSignum2, 9.0f);
            float f13 = fSignum2 * 20.0f;
            float f14 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f13)) / 20.0f;
            float f15 = (((fSignum * 40.0f) + f13) + fSignum3) / 20.0f;
            float fAtan2 = (((float) Math.atan2(fM, f12)) * 180.0f) / 3.1415927f;
            if (fAtan2 < 0.0f) {
                fAtan2 += 360.0f;
            } else if (fAtan2 >= 360.0f) {
                fAtan2 -= 360.0f;
            }
            float f16 = fAtan2;
            float f17 = (f16 * 3.1415927f) / 180.0f;
            float fPow4 = ((float) Math.pow((frame.getNbb() * f15) / frame.getAw(), frame.getZ() * frame.getC())) * 100.0f;
            float fPow5 = ((float) Math.pow(((frame.getNcb() * (frame.getNc() * (((((float) Math.cos(Cam$$ExternalSyntheticOutline0.m$1(((double) f16) < 20.14d ? f16 + 360.0f : f16, 3.1415927f, 180.0f, 2.0f))) + 3.8f) * 0.25f) * 3846.1538f))) * ((float) Math.sqrt((fM * fM) + (f12 * f12)))) / (f14 + 0.305f), 0.8999999761581421d)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.28999999165534973d, frame.getN())), 0.7300000190734863d)) * ((float) Math.sqrt(fPow4 / 100.0f));
            float flRoot = frame.getFlRoot() * fPow5;
            float fSqrt = ((float) Math.sqrt((frame.getC() * r1) / (frame.getAw() + 4.0f))) * 50.0f;
            float f18 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
            float fLog = ((float) Math.log((0.0228f * flRoot) + 1.0f)) * 43.85965f;
            double d = f17;
            return new Cam(f16, fPow5, fPow4, flRoot, fSqrt, f18, fLog * ((float) Math.cos(d)), fLog * ((float) Math.sin(d)));
        }
    }

    public Cam(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.hue = f;
        this.chroma = f2;
        this.j = f3;
        this.m = f4;
        this.s = f5;
        this.jstar = f6;
        this.astar = f7;
        this.bstar = f8;
    }

    public final float distance(Cam cam) {
        float f = this.jstar - cam.jstar;
        float f2 = this.astar - cam.astar;
        float f3 = this.bstar - cam.bstar;
        return (float) (Math.pow(Math.sqrt((f3 * f3) + (f2 * f2) + (f * f)), 0.63d) * 1.41d);
    }

    public final float getAstar() {
        return this.astar;
    }

    public final float getBstar() {
        return this.bstar;
    }

    public final float getChroma() {
        return this.chroma;
    }

    public final float getHue() {
        return this.hue;
    }

    public final float getJ() {
        return this.j;
    }

    public final float getJstar() {
        return this.jstar;
    }

    public final float getM() {
        return this.m;
    }

    public final float getS() {
        return this.s;
    }

    public final void setJstar(float f) {
        this.jstar = f;
    }

    public final int viewed(Frame frame) {
        float f = this.chroma;
        float fSqrt = ((f == 0.0f || this.j == 0.0f) ? 0.0f : f / ((float) Math.sqrt(r3 / 100.0f))) / ((float) Math.pow(1.64f - ((float) Math.pow((float) Math.pow(0.28999999165534973d, frame.getN()), 0.7300000190734863d)), 1.1111111640930176d));
        float f2 = (this.hue * 3.1415927f) / 180.0f;
        float fCos = (((float) Math.cos(2.0f + f2)) + 3.8f) * 0.25f;
        float aw = frame.getAw() * ((float) Math.pow(r3 / 100.0f, (1.0f / frame.getC()) / frame.getZ()));
        float ncb = frame.getNcb() * frame.getNc() * fCos * 3846.1538f;
        float nbb = aw / frame.getNbb();
        double d = f2;
        float fSin = (float) Math.sin(d);
        float fCos2 = (float) Math.cos(d);
        float fM = (((0.305f + nbb) * 23.0f) * fSqrt) / (((fSqrt * 108.0f) * fSin) + Cam$$ExternalSyntheticOutline0.m(fSqrt, 11.0f, fCos2, ncb * 23.0f));
        float f3 = fCos2 * fM;
        float f4 = fM * fSin;
        float f5 = nbb * 460.0f;
        float fM2 = KeylinesKt$$ExternalSyntheticOutline0.m(f4, 261.0f, f5 - (891.0f * f3), 1403.0f);
        float fM3 = KeylinesKt$$ExternalSyntheticOutline0.m(f4, 6300.0f, f5 - (f3 * 220.0f), 1403.0f);
        float fl = (100.0f / frame.getFl()) * Math.signum(((288.0f * f4) + ((451.0f * f3) + f5)) / 1403.0f) * ((float) Math.pow(Math.max(0.0f, (Math.abs(r0) * 27.13f) / (400.0f - Math.abs(r0))), 2.3809523582458496d));
        float fl2 = (100.0f / frame.getFl()) * Math.signum(fM2) * ((float) Math.pow(Math.max(0.0f, (Math.abs(fM2) * 27.13f) / (400.0f - Math.abs(fM2))), 2.3809523582458496d));
        float fl3 = (100.0f / frame.getFl()) * Math.signum(fM3) * ((float) Math.pow(Math.max(0.0f, (Math.abs(fM3) * 27.13f) / (400.0f - Math.abs(fM3))), 2.3809523582458496d));
        float f6 = fl / frame.getRgbD()[0];
        float f7 = fl2 / frame.getRgbD()[1];
        float f8 = fl3 / frame.getRgbD()[2];
        float[][] cam16rgb_to_xyz = CamUtils.INSTANCE.getCAM16RGB_TO_XYZ();
        float[] fArr = cam16rgb_to_xyz[0];
        float f9 = (fArr[2] * f8) + (fArr[1] * f7) + (fArr[0] * f6);
        float[] fArr2 = cam16rgb_to_xyz[1];
        float f10 = (fArr2[2] * f8) + (fArr2[1] * f7) + (fArr2[0] * f6);
        float[] fArr3 = cam16rgb_to_xyz[2];
        return ColorUtils.XYZToColor(f9, f10, (f8 * fArr3[2]) + (f7 * fArr3[1]) + (f6 * fArr3[0]));
    }
}
