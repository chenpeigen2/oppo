package com.android.systemui.qs.footer.ui.compose;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonColors {
    public final long background;
    public final long icon;

    public ButtonColors(long j, long j2) {
        this.icon = j;
        this.background = j2;
    }

    /* renamed from: copy--OWjLjI, reason: not valid java name */
    public final ButtonColors m6423copyOWjLjI(long j, long j2) {
        return new ButtonColors(j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonColors)) {
            return false;
        }
        ButtonColors buttonColors = (ButtonColors) obj;
        long j = buttonColors.icon;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.icon, j) && ULong.m10838equalsimpl0(this.background, buttonColors.background);
    }

    /* renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m6424getBackground0d7_KjU() {
        return this.background;
    }

    /* renamed from: getIcon-0d7_KjU, reason: not valid java name */
    public final long m6425getIcon0d7_KjU() {
        return this.icon;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.background) + (Long.hashCode(this.icon) * 31);
    }

    public String toString() {
        return CarZone$$ExternalSyntheticOutline0.m("ButtonColors(icon=", Color.m3003toStringimpl(this.icon), ", background=", Color.m3003toStringimpl(this.background), ")");
    }
}
