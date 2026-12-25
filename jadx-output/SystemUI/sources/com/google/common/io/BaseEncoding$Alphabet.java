package com.google.common.io;

import com.google.common.base.Strings;
import com.google.common.math.IntMath;
import java.math.RoundingMode;
import java.util.Arrays;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BaseEncoding$Alphabet {
    public final int bitsPerChar;
    public final int bytesPerChunk;
    public final char[] chars;
    public final int charsPerChunk;
    public final byte[] decodabet;
    public final int mask;
    public final String name;

    public BaseEncoding$Alphabet(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i = 0;
        while (true) {
            if (i >= cArr.length) {
                this.name = str;
                this.chars = cArr;
                try {
                    int length = cArr.length;
                    RoundingMode roundingMode = RoundingMode.UNNECESSARY;
                    int iLog2 = IntMath.log2(length);
                    this.bitsPerChar = iLog2;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iLog2);
                    int i2 = 1 << (3 - iNumberOfTrailingZeros);
                    this.charsPerChunk = i2;
                    this.bytesPerChunk = iLog2 >> iNumberOfTrailingZeros;
                    this.mask = cArr.length - 1;
                    this.decodabet = bArr;
                    boolean[] zArr = new boolean[i2];
                    for (int i3 = 0; i3 < this.bytesPerChunk; i3++) {
                        int i4 = this.bitsPerChar;
                        RoundingMode roundingMode2 = RoundingMode.CEILING;
                        zArr[IntMath.divide(i3 * 8, i4)] = true;
                    }
                    return;
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
                }
            }
            char c = cArr[i];
            if (!(c < 128)) {
                Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
            if (!(bArr[c] == -1)) {
                Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("Duplicate character: %s", Character.valueOf(c)));
                throw null;
            }
            bArr[c] = (byte) i;
            i++;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BaseEncoding$Alphabet) && Arrays.equals(this.chars, ((BaseEncoding$Alphabet) obj).chars);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.chars) + 1237;
    }

    public final String toString() {
        return this.name;
    }
}
