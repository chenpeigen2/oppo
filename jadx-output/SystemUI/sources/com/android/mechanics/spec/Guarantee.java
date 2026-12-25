package com.android.mechanics.spec;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Guarantee {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InputDelta extends Guarantee {
        public final float delta;

        public InputDelta(float f) {
            this.delta = f;
        }

        public final InputDelta copy(float f) {
            return new InputDelta(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof InputDelta) && Float.compare(this.delta, ((InputDelta) obj).delta) == 0;
        }

        public final float getDelta() {
            return this.delta;
        }

        public final int hashCode() {
            return Float.hashCode(this.delta);
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.delta, "InputDelta(delta=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class None extends Guarantee {
        public static final None INSTANCE = new None();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return -1260500794;
        }

        public String toString() {
            return "None";
        }
    }
}
