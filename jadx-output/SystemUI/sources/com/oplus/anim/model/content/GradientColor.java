package com.oplus.anim.model.content;

import com.oplus.anim.utils.GammaEvaluator;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GradientColor {
    public final int[] colors;
    public final float[] positions;

    public GradientColor(int[] iArr, float[] fArr) {
        this.positions = fArr;
        this.colors = iArr;
    }

    public final GradientColor copyWithPositions(float[] fArr) {
        int iEvaluate;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.positions;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.colors;
            if (iBinarySearch >= 0) {
                iEvaluate = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iEvaluate = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iEvaluate = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iEvaluate = GammaEvaluator.evaluate((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                }
            }
            iArr[i] = iEvaluate;
        }
        return new GradientColor(iArr, fArr);
    }

    public int[] getColors() {
        return this.colors;
    }

    public float[] getPositions() {
        return this.positions;
    }

    public int getSize() {
        return this.colors.length;
    }
}
