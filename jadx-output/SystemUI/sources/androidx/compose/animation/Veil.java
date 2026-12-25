package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Veil {
    private final FiniteAnimationSpec animationSpec;
    public final long initialColor;
    public final boolean matchParentSize;
    public final long targetColor;

    public Veil(long j, long j2, FiniteAnimationSpec finiteAnimationSpec, boolean z) {
        this.initialColor = j;
        this.targetColor = j2;
        this.animationSpec = finiteAnimationSpec;
        this.matchParentSize = z;
    }

    public final FiniteAnimationSpec component3() {
        return this.animationSpec;
    }

    /* renamed from: copy-RFnl5yQ, reason: not valid java name */
    public final Veil m88copyRFnl5yQ(long j, long j2, FiniteAnimationSpec finiteAnimationSpec, boolean z) {
        return new Veil(j, j2, finiteAnimationSpec, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Veil)) {
            return false;
        }
        Veil veil = (Veil) obj;
        long j = veil.initialColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.initialColor, j) && ULong.m10838equalsimpl0(this.targetColor, veil.targetColor) && Intrinsics.areEqual(this.animationSpec, veil.animationSpec) && this.matchParentSize == veil.matchParentSize;
    }

    public final FiniteAnimationSpec getAnimationSpec() {
        return this.animationSpec;
    }

    /* renamed from: getInitialColor-0d7_KjU, reason: not valid java name */
    public final long m89getInitialColor0d7_KjU() {
        return this.initialColor;
    }

    public final boolean getMatchParentSize() {
        return this.matchParentSize;
    }

    /* renamed from: getTargetColor-0d7_KjU, reason: not valid java name */
    public final long m90getTargetColor0d7_KjU() {
        return this.targetColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Boolean.hashCode(this.matchParentSize) + ((this.animationSpec.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.initialColor) * 31, 31, this.targetColor)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Veil(initialColor=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.initialColor, ", targetColor=", sb);
        ChangeSize$$ExternalSyntheticOutline0.m(this.targetColor, ", animationSpec=", sb);
        sb.append(this.animationSpec);
        sb.append(", matchParentSize=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.matchParentSize, ')');
    }
}
