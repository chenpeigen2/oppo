package androidx.compose.runtime.composer.gapbuffer;

import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BitVector {
    public long first;
    private long[] others = SlotTableKt.EmptyLongArray;
    public long second;

    public final int getSize() {
        return (this.others.length + 2) * 64;
    }

    public final int nextClear(int i) {
        int iNumberOfTrailingZeros;
        if (i < 64 && (iNumberOfTrailingZeros = Long.numberOfTrailingZeros(((~this.first) >>> i) << i)) < 64) {
            return iNumberOfTrailingZeros;
        }
        if (i < 128) {
            int i2 = i - 64;
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(((~this.second) >>> i2) << i2);
            if (iNumberOfTrailingZeros2 < 64) {
                return iNumberOfTrailingZeros2 + 64;
            }
        }
        int iMax = Math.max(i, 128);
        int i3 = (iMax / 64) - 2;
        long[] jArr = this.others;
        int length = jArr.length;
        for (int i4 = i3; i4 < length; i4++) {
            long j = ~jArr[i4];
            if (i4 == i3) {
                int i5 = iMax % 64;
                j = (j >>> i5) << i5;
            }
            int iNumberOfTrailingZeros3 = Long.numberOfTrailingZeros(j);
            if (iNumberOfTrailingZeros3 < 64) {
                return (i4 * 64) + 128 + iNumberOfTrailingZeros3;
            }
        }
        return Integer.MAX_VALUE;
    }

    public final void setRange(int i, int i2) {
        long j = i < i2 ? -1L : 0L;
        this.first = ((((i < 64 ? 1 : 0) * j) >>> (64 - (Math.min(64, i2) - i))) << i) | this.first;
        if (i2 > 64) {
            int iMax = Math.max(i, 64);
            this.second = (((j * (iMax < 128 ? 1 : 0)) >>> (128 - (Math.min(128, i2) - iMax))) << iMax) | this.second;
            if (i2 > 128) {
                for (int iMax2 = Math.max(iMax, 128); iMax2 < i2; iMax2++) {
                    if (iMax2 < 64) {
                        this.first = (1 << iMax2) | ((~(1 << iMax2)) & this.first);
                    } else if (iMax2 < 128) {
                        this.second = (1 << iMax2) | ((~(1 << (iMax2 - 64))) & this.second);
                    } else {
                        int i3 = iMax2 / 64;
                        int i4 = i3 - 2;
                        int i5 = iMax2 % 64;
                        long j2 = 1 << i5;
                        long[] jArrCopyOf = this.others;
                        if (i4 >= jArrCopyOf.length) {
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i3 - 1);
                            this.others = jArrCopyOf;
                        }
                        jArrCopyOf[i4] = (1 << i5) | ((~j2) & jArrCopyOf[i4]);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitVector ["
            r0.<init>(r1)
            int r1 = r13.getSize()
            r2 = 1
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r1) goto L55
            r5 = 64
            r6 = 0
            r8 = 1
            if (r4 >= r5) goto L21
            long r10 = r13.first
            long r8 = r8 << r4
            long r8 = r8 & r10
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 == 0) goto L52
            goto L47
        L21:
            r5 = 128(0x80, float:1.8E-43)
            if (r4 >= r5) goto L30
            long r10 = r13.second
            int r5 = r4 + (-64)
            long r8 = r8 << r5
            long r8 = r8 & r10
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 == 0) goto L52
            goto L47
        L30:
            long[] r5 = r13.others
            int r10 = r5.length
            if (r10 != 0) goto L36
            goto L52
        L36:
            int r11 = r4 / 64
            int r11 = r11 + (-2)
            if (r11 < r10) goto L3d
            goto L52
        L3d:
            int r10 = r4 % 64
            r11 = r5[r11]
            long r8 = r8 << r10
            long r8 = r8 & r11
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 == 0) goto L52
        L47:
            if (r2 != 0) goto L4e
            java.lang.String r2 = ", "
            r0.append(r2)
        L4e:
            r0.append(r4)
            r2 = r3
        L52:
            int r4 = r4 + 1
            goto Le
        L55:
            r13 = 93
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.composer.gapbuffer.BitVector.toString():java.lang.String");
    }
}
