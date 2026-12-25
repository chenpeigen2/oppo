package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedDpInsets implements WindowInsets {
    public float bottomDp;
    public float leftDp;
    public float rightDp;
    public float topDp;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FixedDpInsets)) {
            return false;
        }
        FixedDpInsets fixedDpInsets = (FixedDpInsets) obj;
        return Dp.m4515equalsimpl0(this.leftDp, fixedDpInsets.leftDp) && Dp.m4515equalsimpl0(this.topDp, fixedDpInsets.topDp) && Dp.m4515equalsimpl0(this.rightDp, fixedDpInsets.rightDp) && Dp.m4515equalsimpl0(this.bottomDp, fixedDpInsets.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(Density density) {
        return density.mo233roundToPx0680j_4(this.bottomDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(Density density, LayoutDirection layoutDirection) {
        return density.mo233roundToPx0680j_4(this.leftDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(Density density, LayoutDirection layoutDirection) {
        return density.mo233roundToPx0680j_4(this.rightDp);
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(Density density) {
        return density.mo233roundToPx0680j_4(this.topDp);
    }

    public final int hashCode() {
        float f = this.leftDp;
        Dp.Companion companion = Dp.Companion;
        return Float.hashCode(this.bottomDp) + ChangeSize$$ExternalSyntheticOutline0.m(this.rightDp, ChangeSize$$ExternalSyntheticOutline0.m(this.topDp, Float.hashCode(f) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Insets(left=");
        ClickableElement$$ExternalSyntheticOutline0.m(this.leftDp, ", top=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.topDp, ", right=", sb);
        ClickableElement$$ExternalSyntheticOutline0.m(this.rightDp, ", bottom=", sb);
        sb.append((Object) Dp.m4516toStringimpl(this.bottomDp));
        sb.append(')');
        return sb.toString();
    }
}
