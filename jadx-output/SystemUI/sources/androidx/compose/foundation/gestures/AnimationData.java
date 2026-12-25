package androidx.compose.foundation.gestures;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimationData {
    public final float degrees;
    public final long offset;
    public final float zoom;

    public AnimationData(float f, float f2, long j) {
        this.zoom = f;
        this.offset = j;
        this.degrees = f2;
    }

    /* renamed from: copy-d-4ec7I, reason: not valid java name */
    public final AnimationData m250copyd4ec7I(float f, long j, float f2) {
        return new AnimationData(f, f2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnimationData)) {
            return false;
        }
        AnimationData animationData = (AnimationData) obj;
        return Float.compare(this.zoom, animationData.zoom) == 0 && Offset.m2831equalsimpl0(this.offset, animationData.offset) && Float.compare(this.degrees, animationData.degrees) == 0;
    }

    public final float getDegrees() {
        return this.degrees;
    }

    /* renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public final long m251getOffsetF1C5BW0() {
        return this.offset;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public final int hashCode() {
        return Float.hashCode(this.degrees) + ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.zoom) * 31, 31, this.offset);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AnimationData(zoom=");
        sb.append(this.zoom);
        sb.append(", offset=");
        sb.append((Object) Offset.m2837toStringimpl(this.offset));
        sb.append(", degrees=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.degrees, ')');
    }
}
