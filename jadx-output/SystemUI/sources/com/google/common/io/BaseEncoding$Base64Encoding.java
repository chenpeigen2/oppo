package com.google.common.io;

import com.google.common.base.Preconditions;
import com.heytap.accessory.constant.FastPairConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BaseEncoding$Base64Encoding extends BaseEncoding$StandardBaseEncoding {
    public BaseEncoding$Base64Encoding(String str, String str2) {
        this(new BaseEncoding$Alphabet(str, str2.toCharArray()), (Character) '=');
    }

    public final void encodeTo(Appendable appendable, byte[] bArr, int i) {
        BaseEncoding$Alphabet baseEncoding$Alphabet;
        int i2 = 0;
        Preconditions.checkPositionIndexes(0, i, bArr.length);
        int i3 = i;
        int i4 = 0;
        while (true) {
            baseEncoding$Alphabet = this.alphabet;
            if (i3 < 3) {
                break;
            }
            int i5 = i4 + 2;
            int i6 = ((bArr[i4 + 1] & FastPairConstants.GO_INTENT_NOT_SET) << 8) | ((bArr[i4] & FastPairConstants.GO_INTENT_NOT_SET) << 16);
            i4 += 3;
            int i7 = i6 | (bArr[i5] & FastPairConstants.GO_INTENT_NOT_SET);
            char[] cArr = baseEncoding$Alphabet.chars;
            char[] cArr2 = baseEncoding$Alphabet.chars;
            char c = cArr[i7 >>> 18];
            StringBuilder sb = (StringBuilder) appendable;
            sb.append(c);
            sb.append(cArr2[(i7 >>> 12) & 63]);
            sb.append(cArr2[(i7 >>> 6) & 63]);
            sb.append(cArr2[i7 & 63]);
            i3 -= 3;
        }
        if (i4 < i) {
            int i8 = i - i4;
            Preconditions.checkPositionIndexes(i4, i4 + i8, bArr.length);
            int i9 = baseEncoding$Alphabet.bytesPerChunk;
            int i10 = baseEncoding$Alphabet.bitsPerChar;
            Preconditions.checkArgument(i8 <= i9);
            long j = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                j = (j | (bArr[i4 + i11] & FastPairConstants.GO_INTENT_NOT_SET)) << 8;
            }
            int i12 = ((i8 + 1) * 8) - i10;
            while (i2 < i8 * 8) {
                ((StringBuilder) appendable).append(baseEncoding$Alphabet.chars[((int) (j >>> (i12 - i2))) & baseEncoding$Alphabet.mask]);
                i2 += i10;
            }
            Character ch = this.paddingChar;
            if (ch != null) {
                while (i2 < baseEncoding$Alphabet.bytesPerChunk * 8) {
                    ((StringBuilder) appendable).append(ch.charValue());
                    i2 += i10;
                }
            }
        }
    }

    public BaseEncoding$Base64Encoding(BaseEncoding$Alphabet baseEncoding$Alphabet, Character ch) {
        super(baseEncoding$Alphabet, ch);
        Preconditions.checkArgument(baseEncoding$Alphabet.chars.length == 64);
    }
}
