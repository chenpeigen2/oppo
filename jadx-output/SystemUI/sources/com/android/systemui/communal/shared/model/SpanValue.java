package com.android.systemui.communal.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SpanValue {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fixed implements SpanValue {
        public int value;

        public final boolean equals(Object obj) {
            return (obj instanceof Fixed) && this.value == ((Fixed) obj).value;
        }

        @Override // com.android.systemui.communal.shared.model.SpanValue
        public int getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public final String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.value, "Fixed(value=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Responsive implements SpanValue {
        public int value;

        public final boolean equals(Object obj) {
            return (obj instanceof Responsive) && this.value == ((Responsive) obj).value;
        }

        @Override // com.android.systemui.communal.shared.model.SpanValue
        public int getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Integer.hashCode(this.value);
        }

        public final String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.value, "Responsive(value=", ")");
        }
    }

    int getValue();
}
