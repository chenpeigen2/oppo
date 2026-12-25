package androidx.media3.common;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorInfo {
    public static final String FIELD_CHROMA_BITDEPTH;
    public static final String FIELD_COLOR_RANGE;
    public static final String FIELD_COLOR_SPACE;
    public static final String FIELD_COLOR_TRANSFER;
    public static final String FIELD_HDR_STATIC_INFO;
    public static final String FIELD_LUMA_BITDEPTH;
    public final int chromaBitdepth;
    public final int colorRange;
    public final int colorSpace;
    public final int colorTransfer;
    public int hashCode;
    public final byte[] hdrStaticInfo;
    public final int lumaBitdepth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public byte[] hdrStaticInfo;

        public Builder setChromaBitdepth(int i) {
            return this;
        }

        public Builder setColorRange(int i) {
            return this;
        }

        public Builder setColorSpace(int i) {
            return this;
        }

        public Builder setColorTransfer(int i) {
            return this;
        }

        public Builder setHdrStaticInfo(byte[] bArr) {
            this.hdrStaticInfo = bArr;
            return this;
        }

        public Builder setLumaBitdepth(int i) {
            return this;
        }
    }

    static {
        new Builder().setColorSpace(1).setColorRange(2).setColorTransfer(3).getClass();
        new Builder().setColorSpace(1).setColorRange(1).setColorTransfer(2).getClass();
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_COLOR_SPACE = Integer.toString(0, 36);
        FIELD_COLOR_RANGE = Integer.toString(1, 36);
        FIELD_COLOR_TRANSFER = Integer.toString(2, 36);
        FIELD_HDR_STATIC_INFO = Integer.toString(3, 36);
        FIELD_LUMA_BITDEPTH = Integer.toString(4, 36);
        FIELD_CHROMA_BITDEPTH = Integer.toString(5, 36);
    }

    public ColorInfo(int i, int i2, int i3, byte[] bArr, int i4, int i5) {
        this.colorSpace = i;
        this.colorRange = i2;
        this.colorTransfer = i3;
        this.hdrStaticInfo = bArr;
        this.lumaBitdepth = i4;
        this.chromaBitdepth = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ColorInfo.class == obj.getClass()) {
            ColorInfo colorInfo = (ColorInfo) obj;
            if (this.colorSpace == colorInfo.colorSpace && this.colorRange == colorInfo.colorRange && this.colorTransfer == colorInfo.colorTransfer && Arrays.equals(this.hdrStaticInfo, colorInfo.hdrStaticInfo) && this.lumaBitdepth == colorInfo.lumaBitdepth && this.chromaBitdepth == colorInfo.chromaBitdepth) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = ((((Arrays.hashCode(this.hdrStaticInfo) + ((((((527 + this.colorSpace) * 31) + this.colorRange) * 31) + this.colorTransfer) * 31)) * 31) + this.lumaBitdepth) * 31) + this.chromaBitdepth;
        }
        return this.hashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ColorInfo(");
        int i = this.colorSpace;
        sb.append(i != -1 ? i != 6 ? i != 1 ? i != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space");
        sb.append(", ");
        int i2 = this.colorRange;
        sb.append(i2 != -1 ? i2 != 1 ? i2 != 2 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range");
        sb.append(", ");
        int i3 = this.colorTransfer;
        sb.append(i3 != -1 ? i3 != 10 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 6 ? i3 != 7 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i3, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer");
        sb.append(", ");
        sb.append(this.hdrStaticInfo != null);
        sb.append(", ");
        String str2 = "NA";
        int i4 = this.lumaBitdepth;
        if (i4 != -1) {
            str = i4 + "bit Luma";
        } else {
            str = "NA";
        }
        sb.append(str);
        sb.append(", ");
        int i5 = this.chromaBitdepth;
        if (i5 != -1) {
            str2 = i5 + "bit Chroma";
        }
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str2, ")");
    }
}
