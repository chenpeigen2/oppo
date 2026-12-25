package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FloatingToolbarColors {
    public final long fabContainerColor;
    public final long fabContentColor;
    public final long toolbarContainerColor;
    public final long toolbarContentColor;

    public FloatingToolbarColors(long j, long j2, long j3, long j4) {
        this.toolbarContainerColor = j;
        this.toolbarContentColor = j2;
        this.fabContainerColor = j3;
        this.fabContentColor = j4;
    }

    /* renamed from: copy-jRlVdoo, reason: not valid java name */
    public final FloatingToolbarColors m1283copyjRlVdoo(long j, long j2, long j3, long j4) {
        return new FloatingToolbarColors(j != 16 ? j : this.toolbarContainerColor, j2 != 16 ? j2 : this.toolbarContentColor, j3 != 16 ? j3 : this.fabContainerColor, j4 != 16 ? j4 : this.fabContentColor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof FloatingToolbarColors)) {
            return false;
        }
        FloatingToolbarColors floatingToolbarColors = (FloatingToolbarColors) obj;
        long j = floatingToolbarColors.toolbarContainerColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.toolbarContainerColor, j) && ULong.m10838equalsimpl0(this.toolbarContentColor, floatingToolbarColors.toolbarContentColor) && ULong.m10838equalsimpl0(this.fabContainerColor, floatingToolbarColors.fabContainerColor) && ULong.m10838equalsimpl0(this.fabContentColor, floatingToolbarColors.fabContentColor);
    }

    /* renamed from: getFabContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1284getFabContainerColor0d7_KjU() {
        return this.fabContainerColor;
    }

    /* renamed from: getFabContentColor-0d7_KjU, reason: not valid java name */
    public final long m1285getFabContentColor0d7_KjU() {
        return this.fabContentColor;
    }

    /* renamed from: getToolbarContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1286getToolbarContainerColor0d7_KjU() {
        return this.toolbarContainerColor;
    }

    /* renamed from: getToolbarContentColor-0d7_KjU, reason: not valid java name */
    public final long m1287getToolbarContentColor0d7_KjU() {
        return this.toolbarContentColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.fabContentColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.toolbarContainerColor) * 31, 31, this.toolbarContentColor), 31, this.fabContainerColor);
    }
}
