package androidx.graphics.path;

import com.heytap.accessory.constant.AFConstants;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConicConverter {
    public int currentQuadratic;
    public int quadraticCount;
    private float[] quadraticData = new float[AFConstants.DEVICE_BOND_STATE_NONE];

    private final native int internalConicToQuadratics(float[] fArr, int i, float[] fArr2, float f, float f2);

    public final void convert(float[] fArr, float f, float f2, int i) {
        ConicConverter conicConverter;
        if (StringsKt__StringsJVMKt.equals("dalvik", System.getProperty("java.vm.name"), true)) {
            int iInternalConicToQuadratics = internalConicToQuadratics(fArr, i, this.quadraticData, f, f2);
            conicConverter = this;
            conicConverter.quadraticCount = iInternalConicToQuadratics;
            int i2 = (iInternalConicToQuadratics * 4) + 2;
            if (i2 > conicConverter.quadraticData.length) {
                float[] fArr2 = new float[i2];
                conicConverter.quadraticData = fArr2;
                conicConverter.quadraticCount = conicConverter.internalConicToQuadratics(fArr, i, fArr2, f, f2);
            }
        } else {
            conicConverter = this;
            conicConverter.quadraticData = ConicsImplKt.conicToQuadratics(fArr, i, f, f2);
            conicConverter.quadraticCount = (r7.length - 2) / 4;
        }
        conicConverter.currentQuadratic = 0;
    }

    public final int getCurrentQuadratic() {
        return this.currentQuadratic;
    }

    public final int getQuadraticCount() {
        return this.quadraticCount;
    }

    public final boolean nextQuadratic(float[] fArr, int i) {
        int i2 = this.currentQuadratic;
        if (i2 >= this.quadraticCount) {
            return false;
        }
        int i3 = i2 * 4;
        float[] fArr2 = this.quadraticData;
        fArr[i] = fArr2[i3];
        fArr[i + 1] = fArr2[i3 + 1];
        fArr[i + 2] = fArr2[i3 + 2];
        fArr[i + 3] = fArr2[i3 + 3];
        fArr[i + 4] = fArr2[i3 + 4];
        fArr[i + 5] = fArr2[i3 + 5];
        this.currentQuadratic = i2 + 1;
        return true;
    }

    public final void setCurrentQuadratic(int i) {
        this.currentQuadratic = i;
    }
}
