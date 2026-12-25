package com.oplus.glcomponent.math;

import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RandomXS128 extends Random {
    public static final Companion Companion = new Companion(null);
    private static final double NORM_DOUBLE = 1.1102230246251565E-16d;
    private static final double NORM_FLOAT = 5.960464477539063E-8d;
    private long seed0;
    private long seed1;

    public RandomXS128() {
        setSeed(new Random().nextLong());
    }

    public final long getState(int i) {
        return i == 0 ? this.seed0 : this.seed1;
    }

    @Override // java.util.Random
    public int next(int i) {
        return (int) (((1 << i) - 1) & nextLong());
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return (nextLong() & 1) != 0;
    }

    @Override // java.util.Random
    public void nextBytes(byte[] bArr) {
        int length = bArr.length;
        while (length != 0) {
            int i = length < 8 ? length : 8;
            long jNextLong = nextLong();
            while (true) {
                int i2 = i - 1;
                if (i != 0) {
                    length--;
                    bArr[length] = (byte) jNextLong;
                    jNextLong >>= 8;
                    i = i2;
                }
            }
        }
    }

    @Override // java.util.Random
    public double nextDouble() {
        return (nextLong() >>> 11) * NORM_DOUBLE;
    }

    @Override // java.util.Random
    public float nextFloat() {
        return (float) ((nextLong() >>> 40) * NORM_FLOAT);
    }

    @Override // java.util.Random
    public int nextInt(int i) {
        return (int) nextLong(i);
    }

    public final long nextLong(long j) {
        long jNextLong;
        long j2;
        if (!(j > 0)) {
            Path$$ExternalSyntheticBUOutline0.m("n must be positive");
            return 0L;
        }
        do {
            jNextLong = nextLong() >>> 1;
            j2 = jNextLong % j;
        } while ((j - 1) + (jNextLong - j2) < 0);
        return j2;
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        Companion companion = Companion;
        if (j == 0) {
            j = Long.MIN_VALUE;
        }
        long jMurmurHash3 = companion.murmurHash3(j);
        setState(jMurmurHash3, companion.murmurHash3(jMurmurHash3));
    }

    public final void setState(long j, long j2) {
        this.seed0 = j;
        this.seed1 = j2;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long murmurHash3(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        private Companion() {
        }
    }

    @Override // java.util.Random
    public int nextInt() {
        return (int) nextLong();
    }

    public RandomXS128(long j) {
        setSeed(j);
    }

    public RandomXS128(long j, long j2) {
        setState(j, j2);
    }

    @Override // java.util.Random
    public long nextLong() {
        long j = this.seed0;
        long j2 = this.seed1;
        this.seed0 = j2;
        long j3 = j ^ (j << 23);
        long j4 = ((j3 >>> 17) ^ (j3 ^ j2)) ^ (j2 >>> 26);
        this.seed1 = j4;
        return j4 + j2;
    }
}
