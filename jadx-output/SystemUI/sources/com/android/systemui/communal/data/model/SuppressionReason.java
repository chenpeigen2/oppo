package com.android.systemui.communal.data.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SuppressionReason {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonCarProjection implements SuppressionReason {
        public static final ReasonCarProjection INSTANCE = new ReasonCarProjection();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonCarProjection);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 1;
        }

        public final int hashCode() {
            return -433527650;
        }

        public String toString() {
            return "ReasonCarProjection";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonDevicePolicy implements SuppressionReason {
        public static final ReasonDevicePolicy INSTANCE = new ReasonDevicePolicy();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonDevicePolicy);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return -265435027;
        }

        public String toString() {
            return "ReasonDevicePolicy";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonFlagDisabled implements SuppressionReason {
        public static final ReasonFlagDisabled INSTANCE = new ReasonFlagDisabled();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonFlagDisabled);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1502028621;
        }

        public String toString() {
            return "ReasonFlagDisabled";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonSecondaryUser implements SuppressionReason {
        public static final ReasonSecondaryUser INSTANCE = new ReasonSecondaryUser();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonSecondaryUser);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1008627386;
        }

        public String toString() {
            return "ReasonSecondaryUser";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonSettingDisabled implements SuppressionReason {
        public static final ReasonSettingDisabled INSTANCE = new ReasonSettingDisabled();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonSettingDisabled);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 12806535;
        }

        public String toString() {
            return "ReasonSettingDisabled";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonUnknown implements SuppressionReason {
        public final int suppressedFeatures;

        public ReasonUnknown(int i) {
            this.suppressedFeatures = i;
        }

        public final ReasonUnknown copy(int i) {
            return new ReasonUnknown(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReasonUnknown) && this.suppressedFeatures == ((ReasonUnknown) obj).suppressedFeatures;
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return this.suppressedFeatures;
        }

        public final int hashCode() {
            return Integer.hashCode(this.suppressedFeatures);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.suppressedFeatures, "ReasonUnknown(suppressedFeatures=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReasonUserLocked implements SuppressionReason {
        public static final ReasonUserLocked INSTANCE = new ReasonUserLocked();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReasonUserLocked);
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return 7;
        }

        public final int hashCode() {
            return 1302529338;
        }

        public String toString() {
            return "ReasonUserLocked";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class ReasonWhenToAutoShow implements SuppressionReason {
        public final int suppressedFeatures;

        public ReasonWhenToAutoShow(int i) {
            this.suppressedFeatures = i;
        }

        public final ReasonWhenToAutoShow copy(int i) {
            return new ReasonWhenToAutoShow(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReasonWhenToAutoShow) && this.suppressedFeatures == ((ReasonWhenToAutoShow) obj).suppressedFeatures;
        }

        @Override // com.android.systemui.communal.data.model.SuppressionReason
        public int getSuppressedFeatures() {
            return this.suppressedFeatures;
        }

        public final int hashCode() {
            return Integer.hashCode(this.suppressedFeatures);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.suppressedFeatures, "ReasonWhenToAutoShow(suppressedFeatures=", ")");
        }
    }

    static /* synthetic */ void getSuppressedFeatures$annotations() {
    }

    int getSuppressedFeatures();
}
