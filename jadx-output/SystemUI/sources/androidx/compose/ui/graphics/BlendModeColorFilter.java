package androidx.compose.ui.graphics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BlendModeColorFilter extends ColorFilter {
    public final int blendMode;
    public final long color;

    public BlendModeColorFilter(long j, int i, android.graphics.ColorFilter colorFilter) {
        super(colorFilter);
        this.color = j;
        this.blendMode = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlendModeColorFilter)) {
            return false;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) obj;
        long j = blendModeColorFilter.color;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.color, j) && this.blendMode == blendModeColorFilter.blendMode;
    }

    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m2968getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m2969getColor0d7_KjU() {
        return this.color;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Integer.hashCode(this.blendMode) + (Long.hashCode(this.color) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.color, ", blendMode=", sb);
        sb.append((Object) BlendMode.m2938toStringimpl(this.blendMode));
        sb.append(')');
        return sb.toString();
    }
}
