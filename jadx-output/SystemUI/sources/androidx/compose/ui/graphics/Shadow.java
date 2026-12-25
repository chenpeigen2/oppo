package androidx.compose.ui.graphics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Shadow {
    public static final Companion Companion = new Companion();
    private static final Shadow None = new Shadow(ColorKt.Color(4278190080L), Offset.Companion.m2843getZeroF1C5BW0(), 0.0f);
    public final float blurRadius;
    public final long color;
    public final long offset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getNone$annotations() {
        }

        public final Shadow getNone() {
            return Shadow.None;
        }
    }

    public Shadow(long j, long j2, float f) {
        this.color = j;
        this.offset = j2;
        this.blurRadius = f;
    }

    public static /* synthetic */ void getBlurRadius$annotations() {
    }

    /* renamed from: getColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m3144getColor0d7_KjU$annotations() {
    }

    /* renamed from: getOffset-F1C5BW0$annotations, reason: not valid java name */
    public static /* synthetic */ void m3145getOffsetF1C5BW0$annotations() {
    }

    /* renamed from: copy-qcb84PM, reason: not valid java name */
    public final Shadow m3146copyqcb84PM(long j, long j2, float f) {
        return new Shadow(j, j2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) obj;
        long j = shadow.color;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.color, j) && Offset.m2831equalsimpl0(this.offset, shadow.offset) && this.blurRadius == shadow.blurRadius;
    }

    public final float getBlurRadius() {
        return this.blurRadius;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m3147getColor0d7_KjU() {
        return this.color;
    }

    /* renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m3148getOffsetF1C5BW0() {
        return this.offset;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Float.hashCode(this.blurRadius) + ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.color) * 31, 31, this.offset);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        ChangeSize$$ExternalSyntheticOutline0.m(this.color, ", offset=", sb);
        sb.append((Object) Offset.m2837toStringimpl(this.offset));
        sb.append(", blurRadius=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.blurRadius, ')');
    }
}
