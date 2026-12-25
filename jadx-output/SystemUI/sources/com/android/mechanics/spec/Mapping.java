package com.android.mechanics.spec;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface Mapping {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Fixed Zero = new Fixed(0.0f);
        private static final Fixed One = new Fixed(1.0f);
        private static final Fixed Two = new Fixed(2.0f);

        public final Linear Linear(float f, float f2, float f3, float f4) {
            if (f == f3) {
                Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(f, "Cannot define a linear function with both inputs being the same (", ")."));
                return null;
            }
            float f5 = (f4 - f2) / (f3 - f);
            return new Linear(f5, f2 - (f * f5));
        }

        public final Fixed getOne() {
            return One;
        }

        public final Fixed getTwo() {
            return Two;
        }

        public final Fixed getZero() {
            return Zero;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fixed implements Mapping {
        public final float value;

        public Fixed(float f) {
            this.value = f;
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }

        public final Fixed copy(float f) {
            return new Fixed(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Fixed) && Float.compare(this.value, ((Fixed) obj).value) == 0;
        }

        public final float getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Float.hashCode(this.value);
        }

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return this.value;
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.value, "Fixed(value=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Identity implements Mapping {
        public static final Identity INSTANCE = new Identity();

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return f;
        }

        public String toString() {
            return "Identity";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Linear implements Mapping {
        public final float factor;
        public final float offset;

        public Linear(float f, float f2) {
            this.factor = f;
            this.offset = f2;
            if (Math.abs(f) > Float.MAX_VALUE) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                throw null;
            }
            if (Math.abs(f2) <= Float.MAX_VALUE) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }

        public final Linear copy(float f, float f2) {
            return new Linear(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Linear)) {
                return false;
            }
            Linear linear = (Linear) obj;
            return Float.compare(this.factor, linear.factor) == 0 && Float.compare(this.offset, linear.offset) == 0;
        }

        public final float getFactor() {
            return this.factor;
        }

        public final float getOffset() {
            return this.offset;
        }

        public final int hashCode() {
            return Float.hashCode(this.offset) + (Float.hashCode(this.factor) * 31);
        }

        @Override // com.android.mechanics.spec.Mapping
        public final float map(float f) {
            return (f * this.factor) + this.offset;
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m("Linear(factor=", this.factor, ", offset=", this.offset, ")");
        }
    }

    float map(float f);
}
