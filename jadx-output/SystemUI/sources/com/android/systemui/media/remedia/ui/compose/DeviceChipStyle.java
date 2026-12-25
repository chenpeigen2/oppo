package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceChipStyle {
    private final Color borderColor;
    public final long contentColor;
    public final long fillColor;

    public DeviceChipStyle(long j, long j2, Color color) {
        this.fillColor = j;
        this.contentColor = j2;
        this.borderColor = color;
    }

    /* renamed from: component3-QN2ZGVo, reason: not valid java name */
    public final Color m6104component3QN2ZGVo() {
        return this.borderColor;
    }

    /* renamed from: copy-yT9C2bc, reason: not valid java name */
    public final DeviceChipStyle m6105copyyT9C2bc(long j, long j2, Color color) {
        return new DeviceChipStyle(j, j2, color);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceChipStyle)) {
            return false;
        }
        DeviceChipStyle deviceChipStyle = (DeviceChipStyle) obj;
        long j = deviceChipStyle.fillColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.fillColor, j) && ULong.m10838equalsimpl0(this.contentColor, deviceChipStyle.contentColor) && Intrinsics.areEqual(this.borderColor, deviceChipStyle.borderColor);
    }

    /* renamed from: getBorderColor-QN2ZGVo, reason: not valid java name */
    public final Color m6106getBorderColorQN2ZGVo() {
        return this.borderColor;
    }

    /* renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m6107getContentColor0d7_KjU() {
        return this.contentColor;
    }

    /* renamed from: getFillColor-0d7_KjU, reason: not valid java name */
    public final long m6108getFillColor0d7_KjU() {
        return this.fillColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.fillColor) * 31, 31, this.contentColor);
        Color color = this.borderColor;
        return iM + (color == null ? 0 : Long.hashCode(color.value));
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.fillColor);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.contentColor);
        Color color = this.borderColor;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("DeviceChipStyle(fillColor=", strM3003toStringimpl, ", contentColor=", strM3003toStringimpl2, ", borderColor=");
        sbM.append(color);
        sbM.append(")");
        return sbM.toString();
    }
}
