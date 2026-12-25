package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SolidColor extends Brush implements Interpolatable {
    public final long value;

    public SolidColor(long j) {
        this.value = j;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* renamed from: applyTo-Pq9zytI */
    public void mo2971applyToPq9zytI(long j, Paint paint, float f) {
        paint.setAlpha(1.0f);
        long jColor = this.value;
        if (f != 1.0f) {
            jColor = ColorKt.Color(Color.m3002getRedimpl(jColor), Color.m3001getGreenimpl(jColor), Color.m2999getBlueimpl(jColor), Color.m2998getAlphaimpl(jColor) * f, Color.m3000getColorSpaceimpl(jColor));
        }
        paint.mo2912setColor8_81llA(jColor);
        if (paint.getShader() != null) {
            paint.setShader(null);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SolidColor)) {
            return false;
        }
        long j = ((SolidColor) obj).value;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.value, j);
    }

    /* renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m3159getValue0d7_KjU() {
        return this.value;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.value);
    }

    @Override // androidx.compose.ui.graphics.Interpolatable
    public Object lerp(Object obj, float f) {
        if (obj == null) {
            obj = new SolidColor(Color.Companion.m3027getTransparent0d7_KjU());
        }
        if (!(obj instanceof SolidColor)) {
            return null;
        }
        return new SolidColor(ColorKt.m3038lerpjxsXWHM(this.value, ((SolidColor) obj).value, f));
    }

    public String toString() {
        return "SolidColor(value=" + ((Object) Color.m3003toStringimpl(this.value)) + ')';
    }
}
