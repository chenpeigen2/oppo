package com.android.mechanics.haptics;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SegmentHaptics {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None extends SegmentHaptics {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return 1567988192;
        }

        public String toString() {
            return "None";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SpringTension extends SegmentHaptics {
        public final float anchorPointPx;
        public final float attachedMassKg;
        public final float dampingRatio;
        public final float stiffness;

        public SpringTension(float f, float f2, float f3, float f4) {
            this.anchorPointPx = f;
            this.attachedMassKg = f2;
            this.stiffness = f3;
            this.dampingRatio = f4;
        }

        public final SpringTension copy(float f, float f2, float f3, float f4) {
            return new SpringTension(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SpringTension)) {
                return false;
            }
            SpringTension springTension = (SpringTension) obj;
            return Float.compare(this.anchorPointPx, springTension.anchorPointPx) == 0 && Float.compare(this.attachedMassKg, springTension.attachedMassKg) == 0 && Float.compare(this.stiffness, springTension.stiffness) == 0 && Float.compare(this.dampingRatio, springTension.dampingRatio) == 0;
        }

        public final float getAnchorPointPx() {
            return this.anchorPointPx;
        }

        public final float getAttachedMassKg() {
            return this.attachedMassKg;
        }

        public final float getDampingRatio() {
            return this.dampingRatio;
        }

        public final float getStiffness() {
            return this.stiffness;
        }

        public final int hashCode() {
            return Float.hashCode(this.dampingRatio) + ChangeSize$$ExternalSyntheticOutline0.m(this.stiffness, ChangeSize$$ExternalSyntheticOutline0.m(this.attachedMassKg, Float.hashCode(this.anchorPointPx) * 31, 31), 31);
        }

        public String toString() {
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("SpringTension(anchorPointPx=", this.anchorPointPx, ", attachedMassKg=", this.attachedMassKg, ", stiffness="), this.stiffness, ", dampingRatio=", this.dampingRatio, ")");
        }
    }
}
