package androidx.constraintlayout.core.motion.utils;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.text.DecimalFormat;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SplineSet {
    public int mCount;
    public CurveFit mCurveFit;
    public int[] mTimePoints;
    public String mType;
    public float[] mValues;

    public final float get(float f) {
        return (float) this.mCurveFit.getPos(f);
    }

    public CurveFit getCurveFit() {
        return this.mCurveFit;
    }

    public void setPoint(float f, int i) {
        int[] iArr = this.mTimePoints;
        if (iArr.length < this.mCount + 1) {
            this.mTimePoints = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.mValues;
            this.mValues = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.mTimePoints;
        int i2 = this.mCount;
        iArr2[i2] = i;
        this.mValues[i2] = f;
        this.mCount = i2 + 1;
    }

    public void setType(String str) {
        this.mType = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setup(int r18) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.SplineSet.setup(int):void");
    }

    public final String toString() {
        String string = this.mType;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.mCount; i++) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, "[");
            sbM16m.append(this.mTimePoints[i]);
            sbM16m.append(" , ");
            sbM16m.append(decimalFormat.format(this.mValues[i]));
            sbM16m.append("] ");
            string = sbM16m.toString();
        }
        return string;
    }
}
