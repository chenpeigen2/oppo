package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EncodeHelper {
    private Parcel parcel = Parcel.obtain();

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void encode(androidx.compose.ui.text.SpanStyle r10) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.EncodeHelper.encode(androidx.compose.ui.text.SpanStyle):void");
    }

    /* renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m4035encodeR2X_6o(long j) {
        long jM4584getTypeUIouoOA = TextUnit.m4584getTypeUIouoOA(j);
        TextUnitType.Companion companion = TextUnitType.Companion;
        byte b = 0;
        if (!TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4599getUnspecifiedUIouoOA())) {
            if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4598getSpUIouoOA())) {
                b = 1;
            } else if (TextUnitType.m4595equalsimpl0(jM4584getTypeUIouoOA, companion.m4597getEmUIouoOA())) {
                b = 2;
            }
        }
        encode(b);
        if (TextUnitType.m4595equalsimpl0(TextUnit.m4584getTypeUIouoOA(j), companion.m4599getUnspecifiedUIouoOA())) {
            return;
        }
        encode(TextUnit.m4585getValueimpl(j));
    }

    /* renamed from: encode-8_81llA, reason: not valid java name */
    public final void m4036encode8_81llA(long j) {
        long j2 = 63 & j;
        if (Long.compareUnsigned(j2, 16L) >= 0) {
            j = (j & (-64)) | (j2 - 1);
        }
        this.parcel.writeLong(j);
    }

    public final String encodedString() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    public final void reset() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }

    public final void encode(FontWeight fontWeight) {
        this.parcel.writeInt(fontWeight.getWeight());
    }

    public final void encode(TextGeometricTransform textGeometricTransform) {
        encode(textGeometricTransform.getScaleX());
        encode(textGeometricTransform.getSkewX());
    }

    public final void encode(TextDecoration textDecoration) {
        this.parcel.writeInt(textDecoration.getMask());
    }

    public final void encode(Shadow shadow) {
        m4036encode8_81llA(shadow.m3147getColor0d7_KjU());
        encode(Float.intBitsToFloat((int) (shadow.m3148getOffsetF1C5BW0() >> 32)));
        encode(Float.intBitsToFloat((int) (shadow.m3148getOffsetF1C5BW0() & 4294967295L)));
        encode(shadow.getBlurRadius());
    }

    public final void encode(byte b) {
        this.parcel.writeByte(b);
    }

    public final void encode(float f) {
        this.parcel.writeFloat(f);
    }

    public final void encode(String str) {
        this.parcel.writeString(str);
    }
}
