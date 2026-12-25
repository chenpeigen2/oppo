package androidx.compose.material3.internal.colorUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Frame {
    public static final Companion Companion;
    private static final Frame Default;
    public final float aw;
    public final float c;
    public final float fl;
    public final float flRoot;
    public final float n;
    public final float nbb;
    public final float nc;
    public final float ncb;
    private final float[] rgbD;
    public final float z;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Frame getDefault() {
            return Frame.Default;
        }

        public final Frame make(float[] fArr, float f, float f2, float f3, boolean z) {
            float f4;
            float f5;
            float[][] xyz_to_cam16rgb = CamUtils.INSTANCE.getXYZ_TO_CAM16RGB();
            float f6 = fArr[0];
            float[] fArr2 = xyz_to_cam16rgb[0];
            float f7 = fArr2[0] * f6;
            float f8 = fArr[1];
            float f9 = (fArr2[1] * f8) + f7;
            float f10 = fArr[2];
            float f11 = (fArr2[2] * f10) + f9;
            float[] fArr3 = xyz_to_cam16rgb[1];
            float f12 = (fArr3[2] * f10) + (fArr3[1] * f8) + (fArr3[0] * f6);
            float[] fArr4 = xyz_to_cam16rgb[2];
            float f13 = (f10 * fArr4[2]) + (f8 * fArr4[1]) + (f6 * fArr4[0]);
            float f14 = (f3 / 10.0f) + 0.8f;
            if (f14 >= 0.9d) {
                float f15 = (f14 - 0.9f) * 10.0f;
                f4 = (1.0f - f15) * 0.59f;
                f5 = f15 * 0.69f;
            } else {
                float f16 = (f14 - 0.8f) * 10.0f;
                f4 = (1.0f - f16) * 0.525f;
                f5 = f16 * 0.59f;
            }
            float f17 = f5 + f4;
            float fExp = z ? 1.0f : (1.0f - (((float) Math.exp(((-f) - 42.0f) / 92.0f)) * 0.2777778f)) * f14;
            double d = fExp;
            if (d > 1.0d) {
                fExp = 1.0f;
            } else if (d < 0.0d) {
                fExp = 0.0f;
            }
            float[] fArr5 = {(((100.0f / f11) * fExp) + 1.0f) - fExp, (((100.0f / f12) * fExp) + 1.0f) - fExp, (((100.0f / f13) * fExp) + 1.0f) - fExp};
            float f18 = 1.0f / ((5.0f * f) + 1.0f);
            float f19 = f18 * f18 * f18 * f18;
            float f20 = 1.0f - f19;
            float fCbrt = (0.1f * f20 * f20 * ((float) Math.cbrt(f * 5.0d))) + (f19 * f);
            float fYFromLstar = ((float) CamUtils.yFromLstar(f2)) / fArr[1];
            double d2 = fYFromLstar;
            float fSqrt = ((float) Math.sqrt(d2)) + 1.48f;
            float fPow = 0.725f / ((float) Math.pow(d2, 0.20000000298023224d));
            float[] fArr6 = {(float) Math.pow(((fArr5[0] * fCbrt) * f11) / 100.0f, 0.41999998688697815d), (float) Math.pow(((fArr5[1] * fCbrt) * f12) / 100.0f, 0.41999998688697815d), (float) Math.pow(((fArr5[2] * fCbrt) * f13) / 100.0f, 0.41999998688697815d)};
            float f21 = fArr6[0];
            float f22 = (f21 * 400.0f) / (f21 + 27.13f);
            float f23 = fArr6[1];
            float f24 = (f23 * 400.0f) / (f23 + 27.13f);
            float f25 = fArr6[2];
            float[] fArr7 = {f22, f24, (400.0f * f25) / (f25 + 27.13f)};
            return new Frame(fYFromLstar, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * fPow, fPow, fPow, f17, f14, fArr5, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        Default = companion.make(CamUtils.INSTANCE.getWHITE_POINT_D65(), (float) ((CamUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    }

    public Frame(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.n = f;
        this.aw = f2;
        this.nbb = f3;
        this.ncb = f4;
        this.c = f5;
        this.nc = f6;
        this.rgbD = fArr;
        this.fl = f7;
        this.flRoot = f8;
        this.z = f9;
    }

    public final float getAw() {
        return this.aw;
    }

    public final float getC() {
        return this.c;
    }

    public final float getFl() {
        return this.fl;
    }

    public final float getFlRoot() {
        return this.flRoot;
    }

    public final float getN() {
        return this.n;
    }

    public final float getNbb() {
        return this.nbb;
    }

    public final float getNc() {
        return this.nc;
    }

    public final float getNcb() {
        return this.ncb;
    }

    public final float[] getRgbD() {
        return this.rgbD;
    }

    public final float getZ() {
        return this.z;
    }
}
