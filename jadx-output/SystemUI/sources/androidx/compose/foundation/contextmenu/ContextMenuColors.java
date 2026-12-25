package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContextMenuColors {
    public final long backgroundColor;
    public final long disabledIconColor;
    public final long disabledTextColor;
    public final long iconColor;
    public final long textColor;

    public ContextMenuColors(long j, long j2, long j3, long j4, long j5) {
        this.backgroundColor = j;
        this.textColor = j2;
        this.iconColor = j3;
        this.disabledTextColor = j4;
        this.disabledIconColor = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ContextMenuColors)) {
            return false;
        }
        ContextMenuColors contextMenuColors = (ContextMenuColors) obj;
        long j = contextMenuColors.backgroundColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.backgroundColor, j) && ULong.m10838equalsimpl0(this.textColor, contextMenuColors.textColor) && ULong.m10838equalsimpl0(this.iconColor, contextMenuColors.iconColor) && ULong.m10838equalsimpl0(this.disabledTextColor, contextMenuColors.disabledTextColor) && ULong.m10838equalsimpl0(this.disabledIconColor, contextMenuColors.disabledIconColor);
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m207getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    /* renamed from: getDisabledIconColor-0d7_KjU, reason: not valid java name */
    public final long m208getDisabledIconColor0d7_KjU() {
        return this.disabledIconColor;
    }

    /* renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m209getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m210getIconColor0d7_KjU() {
        return this.iconColor;
    }

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m211getTextColor0d7_KjU() {
        return this.textColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.disabledIconColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.backgroundColor) * 31, 31, this.textColor), 31, this.iconColor), 31, this.disabledTextColor);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.backgroundColor, ", textColor=", sb);
        ChangeSize$$ExternalSyntheticOutline0.m(this.textColor, ", iconColor=", sb);
        ChangeSize$$ExternalSyntheticOutline0.m(this.iconColor, ", disabledTextColor=", sb);
        ChangeSize$$ExternalSyntheticOutline0.m(this.disabledTextColor, ", disabledIconColor=", sb);
        sb.append((Object) Color.m3003toStringimpl(this.disabledIconColor));
        sb.append(')');
        return sb.toString();
    }
}
