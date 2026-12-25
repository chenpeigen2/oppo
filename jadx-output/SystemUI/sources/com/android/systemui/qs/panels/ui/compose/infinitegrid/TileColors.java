package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TileColors {
    public final long background;
    public final long icon;
    public final long iconBackground;
    public final long label;
    public final long secondaryLabel;

    public TileColors(long j, long j2, long j3, long j4, long j5) {
        this.background = j;
        this.iconBackground = j2;
        this.label = j3;
        this.secondaryLabel = j4;
        this.icon = j5;
    }

    /* renamed from: copy-t635Npw, reason: not valid java name */
    public final TileColors m6458copyt635Npw(long j, long j2, long j3, long j4, long j5) {
        return new TileColors(j, j2, j3, j4, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TileColors)) {
            return false;
        }
        TileColors tileColors = (TileColors) obj;
        long j = tileColors.background;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.background, j) && ULong.m10838equalsimpl0(this.iconBackground, tileColors.iconBackground) && ULong.m10838equalsimpl0(this.label, tileColors.label) && ULong.m10838equalsimpl0(this.secondaryLabel, tileColors.secondaryLabel) && ULong.m10838equalsimpl0(this.icon, tileColors.icon);
    }

    /* renamed from: getBackground-0d7_KjU, reason: not valid java name */
    public final long m6459getBackground0d7_KjU() {
        return this.background;
    }

    /* renamed from: getIcon-0d7_KjU, reason: not valid java name */
    public final long m6460getIcon0d7_KjU() {
        return this.icon;
    }

    /* renamed from: getIconBackground-0d7_KjU, reason: not valid java name */
    public final long m6461getIconBackground0d7_KjU() {
        return this.iconBackground;
    }

    /* renamed from: getLabel-0d7_KjU, reason: not valid java name */
    public final long m6462getLabel0d7_KjU() {
        return this.label;
    }

    /* renamed from: getSecondaryLabel-0d7_KjU, reason: not valid java name */
    public final long m6463getSecondaryLabel0d7_KjU() {
        return this.secondaryLabel;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.icon) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.background) * 31, 31, this.iconBackground), 31, this.label), 31, this.secondaryLabel);
    }

    public String toString() {
        String strM3003toStringimpl = Color.m3003toStringimpl(this.background);
        String strM3003toStringimpl2 = Color.m3003toStringimpl(this.iconBackground);
        String strM3003toStringimpl3 = Color.m3003toStringimpl(this.label);
        String strM3003toStringimpl4 = Color.m3003toStringimpl(this.secondaryLabel);
        String strM3003toStringimpl5 = Color.m3003toStringimpl(this.icon);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("TileColors(background=", strM3003toStringimpl, ", iconBackground=", strM3003toStringimpl2, ", label=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl3, ", secondaryLabel=", strM3003toStringimpl4, ", icon=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sbM, strM3003toStringimpl5, ")");
    }
}
