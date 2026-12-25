package androidx.compose.ui.node;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.layout.Ruler;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RulerTrackingMap {
    public int size;
    private Ruler[] rulers = new Ruler[32];
    private float[] values = new float[32];
    private byte[] accessFlags = new byte[32];
    private MutableScatterSet layoutNodes = ScatterSetKt.mutableScatterSetOf();
    private final MutableScatterSet newRulers = ScatterSetKt.mutableScatterSetOf();

    public final void clear() {
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            this.rulers[i2] = null;
            this.values[i2] = Float.NaN;
            this.accessFlags[i2] = 0;
        }
        this.size = 0;
    }

    public final boolean contains(Ruler ruler) {
        return ArraysKt___ArraysKt.contains(this.rulers, ruler);
    }

    public final float getOrDefault(Ruler ruler, float f) {
        int iIndexOf = ArraysKt___ArraysKt.indexOf(this.rulers, ruler);
        return iIndexOf < 0 ? f : this.values[iIndexOf];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyChanged(boolean r23, androidx.compose.ui.node.LookaheadCapablePlaceable r24, androidx.collection.MutableScatterMap r25) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.RulerTrackingMap.notifyChanged(boolean, androidx.compose.ui.node.LookaheadCapablePlaceable, androidx.collection.MutableScatterMap):void");
    }

    public final void set(Ruler ruler, float f) {
        int iIndexOf = ArraysKt___ArraysKt.indexOf(this.rulers, ruler);
        if (iIndexOf >= 0) {
            float[] fArr = this.values;
            if (fArr[iIndexOf] != f) {
                fArr[iIndexOf] = f;
                this.accessFlags[iIndexOf] = 1;
                return;
            } else {
                byte[] bArr = this.accessFlags;
                if (bArr[iIndexOf] == 2) {
                    bArr[iIndexOf] = 0;
                    return;
                }
                return;
            }
        }
        int i = this.size;
        Ruler[] rulerArr = this.rulers;
        if (i == rulerArr.length) {
            int i2 = i * 2;
            this.rulers = (Ruler[]) Arrays.copyOf(rulerArr, i2);
            this.values = Arrays.copyOf(this.values, i2);
            this.accessFlags = Arrays.copyOf(this.accessFlags, i2);
        }
        this.rulers[i] = ruler;
        this.accessFlags[i] = 3;
        this.values[i] = f;
        this.size++;
    }
}
