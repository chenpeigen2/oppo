package androidx.core.graphics;

import android.graphics.Color;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ColorUtils {
    public static final ThreadLocal TEMP_ARRAY = new ThreadLocal();

    public static int HSLToColor(float[] fArr) {
        int iRound;
        int iRound2;
        int iRound3 = 0;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float fAbs = (1.0f - Math.abs((f3 * 2.0f) - 1.0f)) * f2;
        float f4 = f3 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f) / 60) {
            case 0:
                iRound3 = Math.round((fAbs + f4) * 255.0f);
                iRound = Math.round((fAbs2 + f4) * 255.0f);
                iRound2 = Math.round(f4 * 255.0f);
                break;
            case 1:
                iRound3 = Math.round((fAbs2 + f4) * 255.0f);
                iRound = Math.round((fAbs + f4) * 255.0f);
                iRound2 = Math.round(f4 * 255.0f);
                break;
            case 2:
                iRound3 = Math.round(f4 * 255.0f);
                iRound = Math.round((fAbs + f4) * 255.0f);
                iRound2 = Math.round((fAbs2 + f4) * 255.0f);
                break;
            case 3:
                iRound3 = Math.round(f4 * 255.0f);
                iRound = Math.round((fAbs2 + f4) * 255.0f);
                iRound2 = Math.round((fAbs + f4) * 255.0f);
                break;
            case 4:
                iRound3 = Math.round((fAbs2 + f4) * 255.0f);
                iRound = Math.round(f4 * 255.0f);
                iRound2 = Math.round((fAbs + f4) * 255.0f);
                break;
            case 5:
            case 6:
                iRound3 = Math.round((fAbs + f4) * 255.0f);
                iRound = Math.round(f4 * 255.0f);
                iRound2 = Math.round((fAbs2 + f4) * 255.0f);
                break;
            default:
                iRound2 = 0;
                iRound = 0;
                break;
        }
        return Color.rgb(constrain(iRound3), constrain(iRound), constrain(iRound2));
    }

    public static int LABToColor(double d, double d2) {
        double[] tempDouble3Array = getTempDouble3Array();
        double d3 = (d / 500.0d) + 0.7413793103448276d;
        double d4 = 0.7413793103448276d - (d2 / 200.0d);
        double dPow = Math.pow(d3, 3.0d);
        if (dPow <= 0.008856d) {
            dPow = ((d3 * 116.0d) - 16.0d) / 903.3d;
        }
        double dPow2 = Math.pow(0.7413793103448276d, 3.0d);
        double dPow3 = Math.pow(d4, 3.0d);
        if (dPow3 <= 0.008856d) {
            dPow3 = ((d4 * 116.0d) - 16.0d) / 903.3d;
        }
        double d5 = dPow * 95.047d;
        tempDouble3Array[0] = d5;
        double d6 = dPow2 * 100.0d;
        tempDouble3Array[1] = d6;
        double d7 = dPow3 * 108.883d;
        tempDouble3Array[2] = d7;
        return XYZToColor(d5, d6, d7);
    }

    public static void RGBToHSL(int i, int i2, float[] fArr, int i3) {
        float fM;
        float fAbs;
        float f = i / 255.0f;
        float f2 = i2 / 255.0f;
        float f3 = i3 / 255.0f;
        float fMax = Math.max(f, Math.max(f2, f3));
        float fMin = Math.min(f, Math.min(f2, f3));
        float f4 = fMax - fMin;
        float f5 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            fM = 0.0f;
            fAbs = 0.0f;
        } else {
            fM = fMax == f ? ((f2 - f3) / f4) % 6.0f : fMax == f2 ? ChangeSize$$ExternalSyntheticOutline0.m(f3, f, f4, 2.0f) : ChangeSize$$ExternalSyntheticOutline0.m(f, f2, f4, 4.0f);
            fAbs = f4 / (1.0f - Math.abs((2.0f * f5) - 1.0f));
        }
        float f6 = (fM * 60.0f) % 360.0f;
        if (f6 < 0.0f) {
            f6 += 360.0f;
        }
        fArr[0] = f6 < 0.0f ? 0.0f : Math.min(f6, 360.0f);
        fArr[1] = fAbs < 0.0f ? 0.0f : Math.min(fAbs, 1.0f);
        fArr[2] = f5 >= 0.0f ? Math.min(f5, 1.0f) : 0.0f;
    }

    public static void RGBToXYZ(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            Path$$ExternalSyntheticBUOutline0.m("outXyz must have a length of 3.");
            return;
        }
        double d = i / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = i2 / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = i3 / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        dArr[1] = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
    }

    public static int XYZToColor(double d, double d2, double d3) {
        double d4 = (((-0.4986d) * d3) + (((-1.5372d) * d2) + (3.2406d * d))) / 100.0d;
        double d5 = ((0.0415d * d3) + ((1.8758d * d2) + ((-0.9689d) * d))) / 100.0d;
        double d6 = ((1.057d * d3) + (((-0.204d) * d2) + (0.0557d * d))) / 100.0d;
        return Color.rgb(constrain((int) Math.round((d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d) * 255.0d)), constrain((int) Math.round((d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d) * 255.0d)), constrain((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d)));
    }

    public static int blendARGB(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i2) * f) + (Color.alpha(i) * f2)), (int) ((Color.red(i2) * f) + (Color.red(i) * f2)), (int) ((Color.green(i2) * f) + (Color.green(i) * f2)), (int) ((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    public static double calculateContrast(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            Regex$$ExternalSyntheticBUOutline0.m(Integer.toHexString(i2), "background can not be translucent: #");
            return 0.0d;
        }
        if (Color.alpha(i) < 255) {
            i = compositeColors(i, i2);
        }
        double dCalculateLuminance = calculateLuminance(i) + 0.05d;
        double dCalculateLuminance2 = calculateLuminance(i2) + 0.05d;
        return Math.max(dCalculateLuminance, dCalculateLuminance2) / Math.min(dCalculateLuminance, dCalculateLuminance2);
    }

    public static double calculateLuminance(int i) {
        double[] tempDouble3Array = getTempDouble3Array();
        RGBToXYZ(Color.red(i), Color.green(i), Color.blue(i), tempDouble3Array);
        return tempDouble3Array[1] / 100.0d;
    }

    public static int calculateMinimumAlpha(float f, int i, int i2) {
        int i3 = 255;
        if (Color.alpha(i2) != 255) {
            Regex$$ExternalSyntheticBUOutline0.m(Integer.toHexString(i2), "background can not be translucent: #");
            return 0;
        }
        double d = f;
        if (calculateContrast(setAlphaComponent(i, 255), i2) < d) {
            return -1;
        }
        int i4 = 0;
        for (int i5 = 0; i5 <= 10 && i3 - i4 > 1; i5++) {
            int i6 = (i4 + i3) / 2;
            if (calculateContrast(setAlphaComponent(i, i6), i2) < d) {
                i4 = i6;
            } else {
                i3 = i6;
            }
        }
        return i3;
    }

    public static void colorToHSL(int i, float[] fArr) {
        RGBToHSL(Color.red(i), Color.green(i), fArr, Color.blue(i));
    }

    public static void colorToLAB(double[] dArr, int i) {
        RGBToXYZ(Color.red(i), Color.green(i), Color.blue(i), dArr);
        double d = dArr[0];
        double d2 = dArr[1];
        double d3 = dArr[2];
        if (dArr.length != 3) {
            Path$$ExternalSyntheticBUOutline0.m("outLab must have a length of 3.");
            return;
        }
        double dPivotXyzComponent = pivotXyzComponent(d / 95.047d);
        double dPivotXyzComponent2 = pivotXyzComponent(d2 / 100.0d);
        double dPivotXyzComponent3 = pivotXyzComponent(d3 / 108.883d);
        dArr[0] = Math.max(0.0d, (116.0d * dPivotXyzComponent2) - 16.0d);
        dArr[1] = (dPivotXyzComponent - dPivotXyzComponent2) * 500.0d;
        dArr[2] = (dPivotXyzComponent2 - dPivotXyzComponent3) * 200.0d;
    }

    public static int compositeColors(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int i3 = 255 - (((255 - iAlpha2) * (255 - iAlpha)) / 255);
        return Color.argb(i3, compositeComponent(Color.red(i), iAlpha2, Color.red(i2), iAlpha, i3), compositeComponent(Color.green(i), iAlpha2, Color.green(i2), iAlpha, i3), compositeComponent(Color.blue(i), iAlpha2, Color.blue(i2), iAlpha, i3));
    }

    public static int compositeComponent(int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        return (((255 - i2) * (i3 * i4)) + ((i * 255) * i2)) / (i5 * 255);
    }

    public static int constrain(int i) {
        if (i < 0) {
            return 0;
        }
        return Math.min(i, 255);
    }

    private static double[] getTempDouble3Array() {
        ThreadLocal threadLocal = TEMP_ARRAY;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    public static double pivotXyzComponent(double d) {
        return d > 0.008856d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.3d) + 16.0d) / 116.0d;
    }

    public static int setAlphaComponent(int i, int i2) {
        if (i2 >= 0 && i2 <= 255) {
            return (i & 16777215) | (i2 << 24);
        }
        Path$$ExternalSyntheticBUOutline0.m("alpha must be between 0 and 255.");
        return 0;
    }
}
