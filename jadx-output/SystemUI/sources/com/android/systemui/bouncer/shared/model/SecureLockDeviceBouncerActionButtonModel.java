package com.android.systemui.bouncer.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SecureLockDeviceBouncerActionButtonModel {
    private final Integer contentDescriptionId;
    public final int labelResId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConfirmStrongBiometricAuthButtonModel extends SecureLockDeviceBouncerActionButtonModel {
        public final int contentDescId;
        public final int labelResourceId;

        public ConfirmStrongBiometricAuthButtonModel(int i, int i2) {
            super(i, Integer.valueOf(i2));
            this.labelResourceId = i;
            this.contentDescId = i2;
        }

        public final ConfirmStrongBiometricAuthButtonModel copy(int i, int i2) {
            return new ConfirmStrongBiometricAuthButtonModel(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfirmStrongBiometricAuthButtonModel)) {
                return false;
            }
            ConfirmStrongBiometricAuthButtonModel confirmStrongBiometricAuthButtonModel = (ConfirmStrongBiometricAuthButtonModel) obj;
            return this.labelResourceId == confirmStrongBiometricAuthButtonModel.labelResourceId && this.contentDescId == confirmStrongBiometricAuthButtonModel.contentDescId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.contentDescId) + (Integer.hashCode(this.labelResourceId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("ConfirmStrongBiometricAuthButtonModel(labelResourceId=", this.labelResourceId, this.contentDescId, ", contentDescId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TryAgainButtonModel extends SecureLockDeviceBouncerActionButtonModel {
        public final int contentDescId;
        public final int labelResourceId;

        public TryAgainButtonModel(int i, int i2) {
            super(i, Integer.valueOf(i2));
            this.labelResourceId = i;
            this.contentDescId = i2;
        }

        public final TryAgainButtonModel copy(int i, int i2) {
            return new TryAgainButtonModel(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TryAgainButtonModel)) {
                return false;
            }
            TryAgainButtonModel tryAgainButtonModel = (TryAgainButtonModel) obj;
            return this.labelResourceId == tryAgainButtonModel.labelResourceId && this.contentDescId == tryAgainButtonModel.contentDescId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.contentDescId) + (Integer.hashCode(this.labelResourceId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("TryAgainButtonModel(labelResourceId=", this.labelResourceId, this.contentDescId, ", contentDescId=", ")");
        }
    }

    public SecureLockDeviceBouncerActionButtonModel(int i, Integer num) {
        this.labelResId = i;
        this.contentDescriptionId = num;
    }

    public final Integer getContentDescriptionId() {
        return this.contentDescriptionId;
    }

    public final int getLabelResId() {
        return this.labelResId;
    }
}
