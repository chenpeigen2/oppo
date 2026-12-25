package com.airbnb.lottie.compose;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.airbnb.lottie.LottieComposition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LottieClipSpec {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Frame extends LottieClipSpec {
        private final Integer actualMaxFrame;
        private final Integer max;
        public final boolean maxInclusive;
        private final Integer min;

        public Frame(Integer num, Integer num2, boolean z) {
            this.min = num;
            this.max = num2;
            this.maxInclusive = z;
            if (num2 == null) {
                num2 = null;
            } else if (!z) {
                num2 = Integer.valueOf(num2.intValue() - 1);
            }
            this.actualMaxFrame = num2;
        }

        public final Integer component1() {
            return this.min;
        }

        public final Integer component2() {
            return this.max;
        }

        public final Frame copy(Integer num, Integer num2, boolean z) {
            return new Frame(num, num2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Frame)) {
                return false;
            }
            Frame frame = (Frame) obj;
            return Intrinsics.areEqual(this.min, frame.min) && Intrinsics.areEqual(this.max, frame.max) && this.maxInclusive == frame.maxInclusive;
        }

        public final Integer getMax() {
            return this.max;
        }

        public final boolean getMaxInclusive() {
            return this.maxInclusive;
        }

        @Override // com.airbnb.lottie.compose.LottieClipSpec
        public float getMaxProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition) {
            if (this.actualMaxFrame == null) {
                return 1.0f;
            }
            return RangesKt___RangesKt.coerceIn(r1.intValue() / lottieComposition.getEndFrame(), 0.0f, 1.0f);
        }

        public final Integer getMin() {
            return this.min;
        }

        @Override // com.airbnb.lottie.compose.LottieClipSpec
        public float getMinProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition) {
            if (this.min == null) {
                return 0.0f;
            }
            return RangesKt___RangesKt.coerceIn(r1.intValue() / lottieComposition.getEndFrame(), 0.0f, 1.0f);
        }

        public final int hashCode() {
            Integer num = this.min;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.max;
            return Boolean.hashCode(this.maxInclusive) + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
        }

        public String toString() {
            Integer num = this.min;
            Integer num2 = this.max;
            StringBuilder sb = new StringBuilder("Frame(min=");
            sb.append(num);
            sb.append(", max=");
            sb.append(num2);
            sb.append(", maxInclusive=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.maxInclusive);
        }
    }

    public abstract float getMaxProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition);

    public abstract float getMinProgress$external__lottie__android_common__lottie_compose(LottieComposition lottieComposition);
}
