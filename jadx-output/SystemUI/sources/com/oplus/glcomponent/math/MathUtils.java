package com.oplus.glcomponent.math;

import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.Random;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MathUtils {
    private static final double BIG_ENOUGH_CEIL = 16384.999999999996d;
    private static final double BIG_ENOUGH_FLOOR = 16384.0d;
    private static final int BIG_ENOUGH_INT = 16384;
    private static final double BIG_ENOUGH_ROUND = 16384.5d;
    private static final double CEIL = 0.9999999d;
    public static final float E = 2.7182817f;
    public static final float FLOAT_ROUNDING_ERROR = 1.0E-6f;
    public static final float PI = 3.1415927f;
    public static final float PI2 = 6.2831855f;
    private static final int SIN_BITS = 14;
    private static final int SIN_COUNT = 16384;
    private static final int SIN_MASK = 16383;
    private static final float degFull = 360.0f;
    public static final float degRad = 0.017453292f;
    private static final float degToIndex = 45.511112f;
    public static final float degreesToRadians = 0.017453292f;
    public static final float nanoToSec = 1.0E-9f;
    public static final float radDeg = 57.295776f;
    private static final float radFull = 6.2831855f;
    private static final float radToIndex = 2607.5945f;
    public static final float radiansToDegrees = 57.295776f;
    public static final MathUtils INSTANCE = new MathUtils();
    private static Random random = new RandomXS128();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    final class Sin {
        public static final Sin INSTANCE = new Sin();
        private static final float[] table = new float[FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR];

        static {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                table[i] = (float) Math.sin(((i + 0.5f) / 16384.0f) * 6.2831855f);
                if (i2 >= 16384) {
                    break;
                } else {
                    i = i2;
                }
            }
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, 360), 90);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return;
            }
            while (true) {
                int i3 = first + step;
                table[((int) (MathUtils.degToIndex * first)) & MathUtils.SIN_MASK] = (float) Math.sin(r5 * 0.017453292f);
                if (first == last) {
                    return;
                } else {
                    first = i3;
                }
            }
        }

        private Sin() {
        }

        public final float[] getTable() {
            return table;
        }
    }

    private MathUtils() {
    }

    public static /* synthetic */ float randomTriangular$default(MathUtils mathUtils, float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f3 = (f + f2) * 0.5f;
        }
        return mathUtils.randomTriangular(f, f2, f3);
    }

    public final float atan2(float f, float f2) {
        if (f2 == 0.0f) {
            if (f > 0.0f) {
                return 1.5707964f;
            }
            return f == 0.0f ? 0.0f : -1.5707964f;
        }
        float f3 = f / f2;
        if (Math.abs(f3) >= 1.0f) {
            float f4 = 1.5707964f - (f3 / ((f3 * f3) + 0.28f));
            return f < 0.0f ? f4 - 3.1415927f : f4;
        }
        float f5 = f3 / (((0.28f * f3) * f3) + 1.0f);
        if (f2 < 0.0f) {
            return f5 + (f < 0.0f ? -3.1415927f : 3.1415927f);
        }
        return f5;
    }

    public final int ceil(float f) {
        return 16384 - ((int) (BIG_ENOUGH_FLOOR - f));
    }

    public final int ceilPositive(float f) {
        return (int) (f + CEIL);
    }

    public final double clamp(double d, double d2, double d3) {
        return d < d2 ? d2 : d > d3 ? d3 : d;
    }

    public final float cos(float f) {
        return Sin.INSTANCE.getTable()[((int) ((f + 1.5707964f) * radToIndex)) & SIN_MASK];
    }

    public final float cosDeg(float f) {
        return Sin.INSTANCE.getTable()[((int) ((f + 90.0f) * degToIndex)) & SIN_MASK];
    }

    public final int floor(float f) {
        return ((int) (f + BIG_ENOUGH_FLOOR)) - 16384;
    }

    public final int floorPositive(float f) {
        return (int) f;
    }

    public final Random getRandom() {
        return random;
    }

    public final boolean isEqual(float f, float f2) {
        return Math.abs(f - f2) <= 1.0E-6f;
    }

    public final boolean isPowerOfTwo(int i) {
        return i != 0 && ((i + (-1)) & i) == 0;
    }

    public final boolean isZero(float f) {
        return Math.abs(f) <= 1.0E-6f;
    }

    public final float lerp(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
    }

    public final float lerpAngle(float f, float f2, float f3) {
        return ((((((((f2 - f) + 6.2831855f) + 3.1415927f) % 6.2831855f) - 3.1415927f) * f3) + f) + 6.2831855f) % 6.2831855f;
    }

    public final float lerpAngleDeg(float f, float f2, float f3) {
        return ((((((((f2 - f) + degFull) + 180.0f) % degFull) - 180.0f) * f3) + f) + degFull) % degFull;
    }

    public final float log(float f, float f2) {
        return (float) (Math.log(f2) / Math.log(f));
    }

    public final float log2(float f) {
        return log(2.0f, f);
    }

    public final float map(float f, float f2, float f3, float f4, float f5) {
        return (((f - f2) / (f3 - f2)) * (f5 - f4)) + f4;
    }

    public final float mix(float f, float f2, float f3) {
        return f3 < 0.0f ? f : f3 > 1.0f ? f2 : DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
    }

    public final int nextPowerOfTwo(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = i - 1;
        int i3 = i2 | (i2 >> 1);
        int i4 = i3 | (i3 >> 2);
        int i5 = i4 | (i4 >> 4);
        int i6 = i5 | (i5 >> 8);
        return (i6 | (i6 >> 16)) + 1;
    }

    public final long random(long j, long j2) {
        return j + ((long) (random.nextDouble() * (j2 - j)));
    }

    public final boolean randomBoolean(float f) {
        return random() < f;
    }

    public final int randomSign() {
        return (random.nextInt() >> 31) | 1;
    }

    public final float randomTriangular(float f, float f2, float f3) {
        float f4 = f3 - f;
        return random.nextFloat() <= f4 / (f2 - f) ? f + ((float) Math.sqrt(r3 * r0 * f4)) : f2 - ((float) Math.sqrt(((1.0f - r3) * r0) * (f2 - f3)));
    }

    public final int round(float f) {
        return ((int) (f + BIG_ENOUGH_ROUND)) - 16384;
    }

    public final int roundPositive(float f) {
        return (int) (f + 0.5f);
    }

    public final void setRandom(Random random2) {
        random = random2;
    }

    public final float sin(float f) {
        return Sin.INSTANCE.getTable()[((int) (f * radToIndex)) & SIN_MASK];
    }

    public final float sinDeg(float f) {
        return Sin.INSTANCE.getTable()[((int) (f * degToIndex)) & SIN_MASK];
    }

    public final float clamp(float f, float f2, float f3) {
        return f < f2 ? f2 : f > f3 ? f3 : f;
    }

    public static final int random(int i, int i2) {
        return random.nextInt((i2 - i) + 1) + i;
    }

    public final int clamp(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public final boolean randomBoolean() {
        return random.nextBoolean();
    }

    public final long clamp(long j, long j2, long j3) {
        return j < j2 ? j2 : j > j3 ? j3 : j;
    }

    public final long random(long j) {
        return (long) (random.nextDouble() * j);
    }

    public final short clamp(short s, short s2, short s3) {
        return s < s2 ? s2 : s > s3 ? s3 : s;
    }

    public final int random(int i) {
        return random.nextInt(i + 1);
    }

    public final boolean isZero(float f, float f2) {
        return Math.abs(f) <= f2;
    }

    public final float random() {
        return random.nextFloat();
    }

    public final boolean isEqual(float f, float f2, float f3) {
        return Math.abs(f - f2) <= f3;
    }

    public final float random(float f) {
        return random.nextFloat() * f;
    }

    public final float random(float f, float f2) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, random.nextFloat(), f);
    }

    public final float randomTriangular() {
        return random.nextFloat() - random.nextFloat();
    }

    public final float randomTriangular(float f) {
        return (random.nextFloat() - random.nextFloat()) * f;
    }

    public final float randomTriangular(float f, float f2) {
        return randomTriangular$default(this, f, f2, 0.0f, 4, null);
    }
}
