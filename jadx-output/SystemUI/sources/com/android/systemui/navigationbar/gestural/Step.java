package com.android.systemui.navigationbar.gestural;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Step {
    public final Object postThreshold;
    public final Object preThreshold;
    public Value previousValue;
    public final Value startValue;
    public final float lowerFactor = 0.95000005f;
    public boolean hasCrossedUpperBoundAtLeastOnce = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Value {
        public final boolean isNewState;
        public final Object value;

        public Value(Object obj, boolean z) {
            this.value = obj;
            this.isNewState = z;
        }

        public final Value copy(Object obj, boolean z) {
            return new Value(obj, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return false;
            }
            Value value = (Value) obj;
            return Intrinsics.areEqual(this.value, value.value) && this.isNewState == value.isNewState;
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            return Boolean.hashCode(this.isNewState) + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public String toString() {
            return "Value(value=" + this.value + ", isNewState=" + this.isNewState + ")";
        }
    }

    public Step(Object obj, Object obj2) {
        this.postThreshold = obj;
        this.preThreshold = obj2;
        Value value = new Value(obj2, false);
        this.startValue = value;
        this.previousValue = value;
    }

    public final Value get(float f) {
        Value value;
        boolean z = f > 0.17325f;
        boolean z2 = f > 0.165f * this.lowerFactor;
        if (z && !this.hasCrossedUpperBoundAtLeastOnce) {
            this.hasCrossedUpperBoundAtLeastOnce = true;
            value = new Value(this.postThreshold, true);
        } else if (z2) {
            Value value2 = this.previousValue;
            if (value2 == null) {
                value2 = null;
            }
            value = value2.copy(value2.value, false);
        } else if (this.hasCrossedUpperBoundAtLeastOnce) {
            this.hasCrossedUpperBoundAtLeastOnce = false;
            value = new Value(this.preThreshold, true);
        } else {
            value = this.startValue;
        }
        this.previousValue = value;
        return value;
    }
}
