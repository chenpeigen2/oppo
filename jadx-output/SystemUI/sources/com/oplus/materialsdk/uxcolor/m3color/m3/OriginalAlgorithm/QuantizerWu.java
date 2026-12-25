package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import com.google.gson.Gson$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuantizerWu {
    public Box[] cubes;
    public double[] moments;
    public int[] momentsB;
    public int[] momentsG;
    public int[] momentsR;
    public int[] weights;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Box {
        public int b0;
        public int b1;
        public int g0;
        public int g1;
        public int r0;
        public int r1;
        public int vol;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction BLUE;
        public static final Direction GREEN;
        public static final Direction RED;

        static {
            Direction direction = new Direction("RED", 0);
            RED = direction;
            Direction direction2 = new Direction("GREEN", 1);
            GREEN = direction2;
            Direction direction3 = new Direction("BLUE", 2);
            BLUE = direction3;
            $VALUES = new Direction[]{direction, direction2, direction3};
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MaximizeResult {
        public int cutLocation;
        public double maximum;
    }

    public static int bottom(Box box, Direction direction, int[] iArr) {
        int i;
        int i2;
        int iOrdinal = direction.ordinal();
        if (iOrdinal == 0) {
            i = (-iArr[getIndex(box.r0, box.g1, box.b1)]) + iArr[getIndex(box.r0, box.g1, box.b0)] + iArr[getIndex(box.r0, box.g0, box.b1)];
            i2 = iArr[getIndex(box.r0, box.g0, box.b0)];
        } else if (iOrdinal == 1) {
            i = (-iArr[getIndex(box.r1, box.g0, box.b1)]) + iArr[getIndex(box.r1, box.g0, box.b0)] + iArr[getIndex(box.r0, box.g0, box.b1)];
            i2 = iArr[getIndex(box.r0, box.g0, box.b0)];
        } else {
            if (iOrdinal != 2) {
                Gson$$ExternalSyntheticBUOutline0.m(direction, "unexpected direction ");
                return 0;
            }
            i = (-iArr[getIndex(box.r1, box.g1, box.b0)]) + iArr[getIndex(box.r1, box.g0, box.b0)] + iArr[getIndex(box.r0, box.g1, box.b0)];
            i2 = iArr[getIndex(box.r0, box.g0, box.b0)];
        }
        return i - i2;
    }

    public static int getIndex(int i, int i2, int i3) {
        return (i << 10) + (i << 6) + i + (i2 << 5) + i2 + i3;
    }

    public static int top(Box box, Direction direction, int i, int[] iArr) {
        int i2;
        int i3;
        int iOrdinal = direction.ordinal();
        if (iOrdinal == 0) {
            i2 = (iArr[getIndex(i, box.g1, box.b1)] - iArr[getIndex(i, box.g1, box.b0)]) - iArr[getIndex(i, box.g0, box.b1)];
            i3 = iArr[getIndex(i, box.g0, box.b0)];
        } else if (iOrdinal == 1) {
            i2 = (iArr[getIndex(box.r1, i, box.b1)] - iArr[getIndex(box.r1, i, box.b0)]) - iArr[getIndex(box.r0, i, box.b1)];
            i3 = iArr[getIndex(box.r0, i, box.b0)];
        } else {
            if (iOrdinal != 2) {
                Gson$$ExternalSyntheticBUOutline0.m(direction, "unexpected direction ");
                return 0;
            }
            i2 = (iArr[getIndex(box.r1, box.g1, i)] - iArr[getIndex(box.r1, box.g0, i)]) - iArr[getIndex(box.r0, box.g1, i)];
            i3 = iArr[getIndex(box.r0, box.g0, i)];
        }
        return i2 + i3;
    }

    public static int volume(Box box, int[] iArr) {
        return ((((((iArr[getIndex(box.r1, box.g1, box.b1)] - iArr[getIndex(box.r1, box.g1, box.b0)]) - iArr[getIndex(box.r1, box.g0, box.b1)]) + iArr[getIndex(box.r1, box.g0, box.b0)]) - iArr[getIndex(box.r0, box.g1, box.b1)]) + iArr[getIndex(box.r0, box.g1, box.b0)]) + iArr[getIndex(box.r0, box.g0, box.b1)]) - iArr[getIndex(box.r0, box.g0, box.b0)];
    }

    public final MaximizeResult maximize(Box box, Direction direction, int i, int i2, int i3, int i4, int i5, int i6) {
        QuantizerWu quantizerWu = this;
        Box box2 = box;
        int iBottom = bottom(box2, direction, quantizerWu.momentsR);
        int iBottom2 = bottom(box2, direction, quantizerWu.momentsG);
        int iBottom3 = bottom(box2, direction, quantizerWu.momentsB);
        int iBottom4 = bottom(box2, direction, quantizerWu.weights);
        int i7 = -1;
        double d = 0.0d;
        int i8 = i;
        while (i8 < i2) {
            int pVar = top(box2, direction, i8, quantizerWu.momentsR) + iBottom;
            int pVar2 = top(box2, direction, i8, quantizerWu.momentsG) + iBottom2;
            int pVar3 = top(box2, direction, i8, quantizerWu.momentsB) + iBottom3;
            int pVar4 = top(box2, direction, i8, quantizerWu.weights) + iBottom4;
            if (pVar4 != 0) {
                double d2 = ((pVar3 * pVar3) + ((pVar2 * pVar2) + (pVar * pVar))) / pVar4;
                int i9 = i3 - pVar;
                int i10 = i4 - pVar2;
                int i11 = i5 - pVar3;
                int i12 = i6 - pVar4;
                if (i12 != 0) {
                    int i13 = i11 * i11;
                    double d3 = ((i13 + ((i10 * i10) + (i9 * i9))) / i12) + d2;
                    if (d3 > d) {
                        i7 = i8;
                        d = d3;
                    }
                }
            }
            i8++;
            quantizerWu = this;
            box2 = box;
        }
        MaximizeResult maximizeResult = new MaximizeResult();
        maximizeResult.cutLocation = i7;
        maximizeResult.maximum = d;
        return maximizeResult;
    }

    public final double variance(Box box) {
        int iVolume = volume(box, this.momentsR);
        int iVolume2 = volume(box, this.momentsG);
        int iVolume3 = volume(box, this.momentsB);
        return (((((((this.moments[getIndex(box.r1, box.g1, box.b1)] - this.moments[getIndex(box.r1, box.g1, box.b0)]) - this.moments[getIndex(box.r1, box.g0, box.b1)]) + this.moments[getIndex(box.r1, box.g0, box.b0)]) - this.moments[getIndex(box.r0, box.g1, box.b1)]) + this.moments[getIndex(box.r0, box.g1, box.b0)]) + this.moments[getIndex(box.r0, box.g0, box.b1)]) - this.moments[getIndex(box.r0, box.g0, box.b0)]) - (((iVolume3 * iVolume3) + ((iVolume2 * iVolume2) + (iVolume * iVolume))) / volume(box, this.weights));
    }
}
