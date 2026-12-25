package com.coui.animatekit.curve;

import android.animation.TimeInterpolator;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class IAnimCurve {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fling extends IAnimCurve {
        public final float friction;
        public float minimumVisibleChange;

        public Fling(float f, float f2) {
            this.friction = f;
            this.minimumVisibleChange = f2;
        }

        public final Fling copy(float f, float f2) {
            return new Fling(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Fling)) {
                return false;
            }
            Fling fling = (Fling) obj;
            return Float.compare(this.friction, fling.friction) == 0 && Float.compare(this.minimumVisibleChange, fling.minimumVisibleChange) == 0;
        }

        public final float getFriction() {
            return this.friction;
        }

        public final float getMinimumVisibleChange() {
            return this.minimumVisibleChange;
        }

        public final int hashCode() {
            return Float.hashCode(this.minimumVisibleChange) + (Float.hashCode(this.friction) * 31);
        }

        @Override // com.coui.animatekit.curve.IAnimCurve
        public void setMinVisibleChange(float f) {
            this.minimumVisibleChange = f;
        }

        public final void setMinimumVisibleChange(float f) {
            this.minimumVisibleChange = f;
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m("Fling(friction=", this.friction, ", minimumVisibleChange=", this.minimumVisibleChange, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Spring extends IAnimCurve {
        public final long blendDurationMs;
        public final float bounce;
        public float minimumVisibleChange;
        public final float response;

        public Spring(float f, float f2, float f3, long j) {
            this.response = f;
            this.bounce = f2;
            this.minimumVisibleChange = f3;
            this.blendDurationMs = j;
        }

        public final Spring copy(float f, float f2, float f3, long j) {
            return new Spring(f, f2, f3, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Spring)) {
                return false;
            }
            Spring spring = (Spring) obj;
            return Float.compare(this.response, spring.response) == 0 && Float.compare(this.bounce, spring.bounce) == 0 && Float.compare(this.minimumVisibleChange, spring.minimumVisibleChange) == 0 && this.blendDurationMs == spring.blendDurationMs;
        }

        public final long getBlendDurationMs() {
            return this.blendDurationMs;
        }

        public final float getBounce() {
            return this.bounce;
        }

        public final float getMinimumVisibleChange() {
            return this.minimumVisibleChange;
        }

        public final float getResponse() {
            return this.response;
        }

        public final int hashCode() {
            return Long.hashCode(this.blendDurationMs) + ChangeSize$$ExternalSyntheticOutline0.m(this.minimumVisibleChange, ChangeSize$$ExternalSyntheticOutline0.m(this.bounce, Float.hashCode(this.response) * 31, 31), 31);
        }

        @Override // com.coui.animatekit.curve.IAnimCurve
        public void setMinVisibleChange(float f) {
            this.minimumVisibleChange = f;
        }

        public final void setMinimumVisibleChange(float f) {
            this.minimumVisibleChange = f;
        }

        public String toString() {
            float f = this.minimumVisibleChange;
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Spring(response=", this.response, ", bounce=", this.bounce, ", minimumVisibleChange=");
            sbM.append(f);
            sbM.append(", blendDurationMs=");
            sbM.append(this.blendDurationMs);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Timing extends IAnimCurve {
        public final long durationMs;
        private final TimeInterpolator interpolator;

        public Timing(long j, TimeInterpolator timeInterpolator) {
            this.durationMs = j;
            this.interpolator = timeInterpolator;
        }

        public final TimeInterpolator component2() {
            return this.interpolator;
        }

        public final Timing copy(long j, TimeInterpolator timeInterpolator) {
            return new Timing(j, timeInterpolator);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Timing)) {
                return false;
            }
            Timing timing = (Timing) obj;
            return this.durationMs == timing.durationMs && Intrinsics.areEqual(this.interpolator, timing.interpolator);
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final TimeInterpolator getInterpolator() {
            return this.interpolator;
        }

        public final int hashCode() {
            return this.interpolator.hashCode() + (Long.hashCode(this.durationMs) * 31);
        }

        public String toString() {
            return "Timing(durationMs=" + this.durationMs + ", interpolator=" + this.interpolator + ")";
        }
    }

    public void setMinVisibleChange(float f) {
    }
}
