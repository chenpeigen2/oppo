package com.google.android.msdl.domain;

import android.os.VibrationAttributes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface InteractionProperties {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DynamicVibrationScale implements InteractionProperties {
        public final float scale;
        private final VibrationAttributes vibrationAttributes;

        public DynamicVibrationScale(float f, VibrationAttributes vibrationAttributes) {
            this.scale = f;
            this.vibrationAttributes = vibrationAttributes;
        }

        public final VibrationAttributes component2() {
            return this.vibrationAttributes;
        }

        public final DynamicVibrationScale copy(float f, VibrationAttributes vibrationAttributes) {
            return new DynamicVibrationScale(f, vibrationAttributes);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DynamicVibrationScale)) {
                return false;
            }
            DynamicVibrationScale dynamicVibrationScale = (DynamicVibrationScale) obj;
            return Float.compare(this.scale, dynamicVibrationScale.scale) == 0 && Intrinsics.areEqual(this.vibrationAttributes, dynamicVibrationScale.vibrationAttributes);
        }

        public final float getScale() {
            return this.scale;
        }

        @Override // com.google.android.msdl.domain.InteractionProperties
        public VibrationAttributes getVibrationAttributes() {
            return this.vibrationAttributes;
        }

        public final int hashCode() {
            return this.vibrationAttributes.hashCode() + (Float.hashCode(this.scale) * 31);
        }

        public String toString() {
            return "DynamicVibrationScale(scale=" + this.scale + ", vibrationAttributes=" + this.vibrationAttributes + ")";
        }
    }

    VibrationAttributes getVibrationAttributes();
}
