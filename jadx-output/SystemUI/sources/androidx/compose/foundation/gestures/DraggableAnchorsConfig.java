package androidx.compose.foundation.gestures;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DraggableAnchorsConfig {
    private final List<Object> keys = new ArrayList();
    private float[] positions;

    public DraggableAnchorsConfig() {
        float[] fArr = new float[5];
        for (int i = 0; i < 5; i++) {
            fArr[i] = Float.NaN;
        }
        this.positions = fArr;
    }

    public final void at(Object obj, float f) {
        this.keys.add(obj);
        if (this.positions.length < this.keys.size()) {
            this.positions = Arrays.copyOf(this.positions, this.keys.size() + 2);
        }
        this.positions[this.keys.size() - 1] = f;
    }

    public final List<Object> buildKeys$foundation() {
        return this.keys;
    }

    public final float[] buildPositions$foundation() {
        return ArraysKt___ArraysJvmKt.copyOfRange(this.positions, 0, this.keys.size());
    }

    public final List<Object> getKeys$foundation() {
        return this.keys;
    }

    public final float[] getPositions$foundation() {
        return this.positions;
    }

    public final void setPositions$foundation(float[] fArr) {
        this.positions = fArr;
    }
}
