package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.graphics.Color;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextButtonColors {
    public final long background;
    private final BorderStroke border;
    public final long content;

    public TextButtonColors(long j, long j2, BorderStroke borderStroke) {
        this.content = j;
        this.background = j2;
        this.border = borderStroke;
    }

    public final BorderStroke component3() {
        return this.border;
    }

    /* renamed from: copy-jxsXWHM, reason: not valid java name */
    public final TextButtonColors m6429copyjxsXWHM(long j, long j2, BorderStroke borderStroke) {
        return new TextButtonColors(j, j2, borderStroke);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextButtonColors)) {
            return false;
        }
        TextButtonColors textButtonColors = (TextButtonColors) obj;
        long j = textButtonColors.content;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.content, j) && ULong.m10838equalsimpl0(this.background, textButtonColors.background) && Intrinsics.areEqual(this.border, textButtonColors.border);
    }

    /* renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m6430getBackground0d7_KjU() {
        return this.background;
    }

    public final BorderStroke getBorder() {
        return this.border;
    }

    /* renamed from: getContent-0d7_KjU, reason: not valid java name */
    public final long m6431getContent0d7_KjU() {
        return this.content;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.content) * 31, 31, this.background);
        BorderStroke borderStroke = this.border;
        return iM + (borderStroke == null ? 0 : borderStroke.hashCode());
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.content);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.background);
        BorderStroke borderStroke = this.border;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("TextButtonColors(content=", strM3003toStringimpl, ", background=", strM3003toStringimpl2, ", border=");
        sbM.append(borderStroke);
        sbM.append(")");
        return sbM.toString();
    }
}
