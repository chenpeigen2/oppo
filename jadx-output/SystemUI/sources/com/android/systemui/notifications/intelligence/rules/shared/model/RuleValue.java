package com.android.systemui.notifications.intelligence.rules.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.material.ripple.Ripple_androidKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface RuleValue {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Ambiguous implements RuleValue {
        private final String placeholderText;

        public Ambiguous(String str) {
            this.placeholderText = str;
        }

        public final String component1() {
            return this.placeholderText;
        }

        public final Ambiguous copy(String str) {
            return new Ambiguous(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Ambiguous) && Intrinsics.areEqual(this.placeholderText, ((Ambiguous) obj).placeholderText);
        }

        public final String getPlaceholderText() {
            return this.placeholderText;
        }

        public final int hashCode() {
            return this.placeholderText.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Ambiguous(placeholderText=", this.placeholderText, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Specified implements RuleValue {
        public final Object value;

        public Specified(Object obj) {
            this.value = obj;
        }

        public final Specified copy(Object obj) {
            return new Specified(obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Specified) && Intrinsics.areEqual(this.value, ((Specified) obj).value);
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
            return Ripple_androidKt$$ExternalSyntheticOutline0.m(this.value, "Specified(value=", ")");
        }
    }
}
