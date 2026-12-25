package androidx.constraintlayout.core.motion.utils;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyCycleOscillator {
    public CurveFit mCurveFit;
    public CycleOscillator mCycleOscillator;
    public String mType;
    public int mVariesBy;
    public ArrayList mWavePoints;
    public int mWaveShape;
    public String mWaveString;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((WavePoint) obj).mPosition, ((WavePoint) obj2).mPosition);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CycleOscillator {
        public CurveFit mCurveFit;
        public float[] mOffsetArr;
        public Oscillator mOscillator;
        public float[] mPeriod;
        public float[] mPhaseArr;
        public double[] mPosition;
        public double[] mSplineValueCache;
        public float[] mValues;

        public double getLastPhase() {
            return this.mSplineValueCache[1];
        }

        public void setup(float f) {
            float[] fArr = this.mPeriod;
            Oscillator oscillator = this.mOscillator;
            double[] dArr = this.mPosition;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, dArr.length, 3);
            float[] fArr2 = this.mValues;
            this.mSplineValueCache = new double[fArr2.length + 2];
            double[] dArr3 = new double[fArr2.length + 2];
            double d = 0.0d;
            if (dArr[0] > 0.0d) {
                oscillator.addPoint(0.0d, fArr[0]);
            }
            int length = dArr.length - 1;
            if (dArr[length] < 1.0d) {
                oscillator.addPoint(1.0d, fArr[length]);
            }
            for (int i = 0; i < dArr2.length; i++) {
                double[] dArr4 = dArr2[i];
                dArr4[0] = this.mOffsetArr[i];
                dArr4[1] = this.mPhaseArr[i];
                dArr4[2] = fArr2[i];
                oscillator.addPoint(dArr[i], fArr[i]);
            }
            int i2 = 0;
            double d2 = 0.0d;
            while (true) {
                if (i2 >= oscillator.mPeriod.length) {
                    break;
                }
                d2 += r9[i2];
                i2++;
            }
            int i3 = 1;
            double d3 = 0.0d;
            while (true) {
                float[] fArr3 = oscillator.mPeriod;
                if (i3 >= fArr3.length) {
                    break;
                }
                int i4 = i3 - 1;
                float f2 = (fArr3[i4] + fArr3[i3]) / 2.0f;
                double[] dArr5 = oscillator.mPosition;
                d3 = ((dArr5[i3] - dArr5[i4]) * f2) + d3;
                i3++;
            }
            int i5 = 0;
            while (true) {
                float[] fArr4 = oscillator.mPeriod;
                if (i5 >= fArr4.length) {
                    break;
                }
                fArr4[i5] = fArr4[i5] * ((float) (d2 / d3));
                i5++;
                d = d;
            }
            oscillator.mArea[0] = d;
            int i6 = 1;
            while (true) {
                float[] fArr5 = oscillator.mPeriod;
                if (i6 >= fArr5.length) {
                    break;
                }
                int i7 = i6 - 1;
                float f3 = (fArr5[i7] + fArr5[i6]) / 2.0f;
                double[] dArr6 = oscillator.mPosition;
                double d4 = dArr6[i6] - dArr6[i7];
                double[] dArr7 = oscillator.mArea;
                dArr7[i6] = (d4 * f3) + dArr7[i7];
                i6++;
            }
            if (dArr.length > 1) {
                this.mCurveFit = CurveFit.get(0, dArr, dArr2);
            } else {
                this.mCurveFit = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WavePoint {
        public final float mOffset;
        public final float mPeriod;
        public final float mPhase;
        public final int mPosition;
        public final float mValue;

        public WavePoint(float f, float f2, float f3, float f4, int i) {
            this.mPosition = i;
            this.mValue = f4;
            this.mOffset = f2;
            this.mPeriod = f;
            this.mPhase = f3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float get(float r22) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.get(float):float");
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public void setCustom(Object obj) {
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setup(float f) {
        char c;
        char c2;
        int i;
        CycleOscillator cycleOscillator;
        int size = this.mWavePoints.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.mWavePoints, new AnonymousClass1());
        double[] dArr = new double[size];
        int i2 = 0;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        int i3 = this.mWaveShape;
        String str = this.mWaveString;
        CycleOscillator cycleOscillator2 = new CycleOscillator();
        Oscillator oscillator = new Oscillator();
        oscillator.mPeriod = new float[0];
        oscillator.mPosition = new double[0];
        cycleOscillator2.mOscillator = oscillator;
        oscillator.mType = i3;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            c2 = 1;
            int i4 = 0;
            while (iIndexOf2 != -1) {
                dArr3[i4] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                int i5 = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, i5);
                i4++;
                iIndexOf = i5;
            }
            dArr3[i4] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr3, i4 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d = 1.0d / length2;
            c = 2;
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr5 = new double[length];
            int i6 = 0;
            while (i6 < dArrCopyOf.length) {
                double d2 = dArrCopyOf[i6];
                int i7 = i6 + length2;
                dArr4[i7][i2] = d2;
                int i8 = i2;
                CycleOscillator cycleOscillator3 = cycleOscillator2;
                double d3 = i6 * d;
                dArr5[i7] = d3;
                if (i6 > 0) {
                    int i9 = (length2 * 2) + i6;
                    dArr4[i9][i8] = d2 + 1.0d;
                    dArr5[i9] = d3 + 1.0d;
                    int i10 = i6 - 1;
                    dArr4[i10][i8] = (d2 - 1.0d) - d;
                    dArr5[i10] = (d3 - 1.0d) - d;
                }
                i6++;
                i2 = i8;
                cycleOscillator2 = cycleOscillator3;
            }
            i = i2;
            cycleOscillator = cycleOscillator2;
            oscillator.mCustomCurve = new MonotonicCurveFit(dArr5, dArr4);
        } else {
            c = 2;
            c2 = 1;
            i = 0;
            cycleOscillator = cycleOscillator2;
        }
        CycleOscillator cycleOscillator4 = cycleOscillator;
        cycleOscillator4.mValues = new float[size];
        cycleOscillator4.mPosition = new double[size];
        cycleOscillator4.mPeriod = new float[size];
        cycleOscillator4.mOffsetArr = new float[size];
        cycleOscillator4.mPhaseArr = new float[size];
        float[] fArr = new float[size];
        this.mCycleOscillator = cycleOscillator4;
        ArrayList arrayList = this.mWavePoints;
        int size2 = arrayList.size();
        int i11 = i;
        int i12 = i11;
        while (i12 < size2) {
            Object obj = arrayList.get(i12);
            i12++;
            WavePoint wavePoint = (WavePoint) obj;
            float f2 = wavePoint.mPeriod;
            dArr[i11] = f2 * 0.01d;
            double[] dArr6 = dArr2[i11];
            float f3 = wavePoint.mValue;
            dArr6[i] = f3;
            float f4 = wavePoint.mOffset;
            dArr6[c2] = f4;
            float f5 = wavePoint.mPhase;
            dArr6[c] = f5;
            CycleOscillator cycleOscillator5 = this.mCycleOscillator;
            cycleOscillator5.mPosition[i11] = wavePoint.mPosition / 100.0d;
            cycleOscillator5.mPeriod[i11] = f2;
            cycleOscillator5.mOffsetArr[i11] = f4;
            cycleOscillator5.mPhaseArr[i11] = f5;
            cycleOscillator5.mValues[i11] = f3;
            i11++;
        }
        this.mCycleOscillator.setup(f);
        this.mCurveFit = CurveFit.get(i, dArr, dArr2);
    }

    public final String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.mWavePoints;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, "[");
            sbM16m.append(((WavePoint) obj).mPosition);
            sbM16m.append(" , ");
            sbM16m.append(decimalFormat.format(r4.mValue));
            sbM16m.append("] ");
            string = sbM16m.toString();
        }
        return string;
    }
}
