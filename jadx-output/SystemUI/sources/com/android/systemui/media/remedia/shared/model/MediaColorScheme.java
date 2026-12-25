package com.android.systemui.media.remedia.shared.model;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaColorScheme {
    public final long background;
    public final long onPrimary;
    public final long primary;

    public MediaColorScheme(long j, long j2, long j3) {
        this.primary = j;
        this.onPrimary = j2;
        this.background = j3;
    }

    /* renamed from: copy-ysEtTa8, reason: not valid java name */
    public final MediaColorScheme m6097copyysEtTa8(long j, long j2, long j3) {
        return new MediaColorScheme(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaColorScheme)) {
            return false;
        }
        MediaColorScheme mediaColorScheme = (MediaColorScheme) obj;
        long j = mediaColorScheme.primary;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.primary, j) && ULong.m10838equalsimpl0(this.onPrimary, mediaColorScheme.onPrimary) && ULong.m10838equalsimpl0(this.background, mediaColorScheme.background);
    }

    /* renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m6098getBackground0d7_KjU() {
        return this.background;
    }

    /* renamed from: getOnPrimary-0d7_KjU, reason: not valid java name */
    public final long m6099getOnPrimary0d7_KjU() {
        return this.onPrimary;
    }

    /* renamed from: getPrimary-0d7_KjU, reason: not valid java name */
    public final long m6100getPrimary0d7_KjU() {
        return this.primary;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.background) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.primary) * 31, 31, this.onPrimary);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.primary);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.onPrimary);
        return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("MediaColorScheme(primary=", strM3003toStringimpl, ", onPrimary=", strM3003toStringimpl2, ", background="), Color.m3003toStringimpl(this.background), ")");
    }
}
