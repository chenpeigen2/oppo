package com.android.systemui.complication;

import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComplicationLayoutParams extends ViewGroup.LayoutParams {
    public static final Map INVALID_DIRECTIONS;
    public static final int[] INVALID_POSITIONS = {3, 12};
    public final int mConstraint;
    public final int mDirection;
    public final int mDirectionalSpacing;
    public final int mPosition;
    public final int mWeight;

    static {
        HashMap map = new HashMap();
        INVALID_DIRECTIONS = map;
        map.put(2, 2);
        map.put(1, 1);
        map.put(4, 4);
        map.put(8, 8);
    }

    public ComplicationLayoutParams(int i, int i2, int i3, int i4, int i5) {
        super(i, -2);
        int[] iArr = INVALID_POSITIONS;
        for (int i6 = 0; i6 < 2; i6++) {
            int i7 = iArr[i6];
            if ((6 & i7) == i7) {
                Path$$ExternalSyntheticBUOutline0.m("invalid position:6");
                throw null;
            }
        }
        this.mPosition = 6;
        for (int i8 = 1; i8 <= 8; i8 <<= 1) {
            if ((6 & i8) == i8) {
                Map map = INVALID_DIRECTIONS;
                if (map.containsKey(Integer.valueOf(i8)) && (((Integer) map.get(Integer.valueOf(i8))).intValue() & i2) != 0) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "invalid direction:"));
                    throw null;
                }
            }
        }
        this.mDirection = i2;
        this.mWeight = i3;
        this.mDirectionalSpacing = i4;
        this.mConstraint = i5;
    }

    public static void iteratePositions(Consumer consumer, int i) {
        for (int i2 = 1; i2 <= 8; i2 <<= 1) {
            if ((i & i2) == i2) {
                consumer.accept(Integer.valueOf(i2));
            }
        }
    }

    public int getConstraint() {
        return this.mConstraint;
    }

    public int getDirection() {
        return this.mDirection;
    }

    public int getPosition() {
        return this.mPosition;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public ComplicationLayoutParams(int i, int i2, int i3) {
        this(i, i2, i3, -1, -1);
    }
}
