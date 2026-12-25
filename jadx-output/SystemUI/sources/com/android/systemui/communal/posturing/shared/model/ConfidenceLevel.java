package com.android.systemui.communal.posturing.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConfidenceLevel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Negative implements ConfidenceLevel {
        public float confidence;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Negative m5598boximpl(float f) {
            Negative negative = new Negative();
            negative.confidence = f;
            VarHandle.storeStoreFence();
            return negative;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Negative) && Float.compare(this.confidence, ((Negative) obj).confidence) == 0;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.ConfidenceLevel
        public float getConfidence() {
            return this.confidence;
        }

        public final int hashCode() {
            return Float.hashCode(this.confidence);
        }

        public final String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.confidence, "Negative(confidence=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Positive implements ConfidenceLevel {
        public float confidence;

        public final boolean equals(Object obj) {
            return (obj instanceof Positive) && Float.compare(this.confidence, ((Positive) obj).confidence) == 0;
        }

        @Override // com.android.systemui.communal.posturing.shared.model.ConfidenceLevel
        public float getConfidence() {
            return this.confidence;
        }

        public final int hashCode() {
            return Float.hashCode(this.confidence);
        }

        public final String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.confidence, "Positive(confidence=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unknown implements ConfidenceLevel {
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.android.systemui.communal.posturing.shared.model.ConfidenceLevel
        public float getConfidence() {
            return 0.0f;
        }

        public final int hashCode() {
            return -202491888;
        }

        public String toString() {
            return "Unknown";
        }
    }

    float getConfidence();
}
