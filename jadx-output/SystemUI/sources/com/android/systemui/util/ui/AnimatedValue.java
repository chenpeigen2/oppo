package com.android.systemui.util.ui;

import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AnimatedValue {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Animating implements AnimatedValue {
        private final Function0 onStopAnimating;
        public final Object value;

        public Animating(Object obj, Function0 function0) {
            this.value = obj;
            this.onStopAnimating = function0;
        }

        public final Function0 component2() {
            return this.onStopAnimating;
        }

        public final Animating copy(Object obj, Function0 function0) {
            return new Animating(obj, function0);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Animating)) {
                return false;
            }
            Animating animating = (Animating) obj;
            return Intrinsics.areEqual(this.value, animating.value) && Intrinsics.areEqual(this.onStopAnimating, animating.onStopAnimating);
        }

        public final Function0 getOnStopAnimating() {
            return this.onStopAnimating;
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            return this.onStopAnimating.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public String toString() {
            return "Animating(value=" + this.value + ", onStopAnimating=" + this.onStopAnimating + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class NotAnimating implements AnimatedValue {
        public final Object value;

        public NotAnimating(Object obj) {
            this.value = obj;
        }

        public final NotAnimating copy(Object obj) {
            return new NotAnimating(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof NotAnimating) && Intrinsics.areEqual(this.value, ((NotAnimating) obj).value);
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            Object obj = this.value;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.value, "NotAnimating(value=", ")");
        }
    }
}
