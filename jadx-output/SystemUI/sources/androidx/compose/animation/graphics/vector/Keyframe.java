package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Easing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Keyframe {
    public final float fraction;
    private final Easing interpolator;
    public final Object value;

    public Keyframe(float f, Object obj, Easing easing) {
        this.fraction = f;
        this.value = obj;
        this.interpolator = easing;
    }

    public final Easing component3() {
        return this.interpolator;
    }

    public final Keyframe copy(float f, Object obj, Easing easing) {
        return new Keyframe(f, obj, easing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Keyframe)) {
            return false;
        }
        Keyframe keyframe = (Keyframe) obj;
        return Float.compare(this.fraction, keyframe.fraction) == 0 && Intrinsics.areEqual(this.value, keyframe.value) && Intrinsics.areEqual(this.interpolator, keyframe.interpolator);
    }

    public final float getFraction() {
        return this.fraction;
    }

    public final Easing getInterpolator() {
        return this.interpolator;
    }

    public final Object getValue() {
        return this.value;
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.fraction) * 31;
        Object obj = this.value;
        return this.interpolator.hashCode() + ((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31);
    }

    public String toString() {
        return "Keyframe(fraction=" + this.fraction + ", value=" + this.value + ", interpolator=" + this.interpolator + ')';
    }
}
