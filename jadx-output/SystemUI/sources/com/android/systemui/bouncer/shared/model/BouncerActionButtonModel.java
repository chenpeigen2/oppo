package com.android.systemui.bouncer.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BouncerActionButtonModel {
    public final int labelResId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmergencyButtonModel extends BouncerActionButtonModel {
        public final int labelResourceId;

        public EmergencyButtonModel(int i) {
            super(i);
            this.labelResourceId = i;
        }

        public final EmergencyButtonModel copy(int i) {
            return new EmergencyButtonModel(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmergencyButtonModel) && this.labelResourceId == ((EmergencyButtonModel) obj).labelResourceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelResourceId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.labelResourceId, "EmergencyButtonModel(labelResourceId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ReturnToCallButtonModel extends BouncerActionButtonModel {
        public final int labelResourceId;

        public ReturnToCallButtonModel(int i) {
            super(i);
            this.labelResourceId = i;
        }

        public final ReturnToCallButtonModel copy(int i) {
            return new ReturnToCallButtonModel(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReturnToCallButtonModel) && this.labelResourceId == ((ReturnToCallButtonModel) obj).labelResourceId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.labelResourceId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.labelResourceId, "ReturnToCallButtonModel(labelResourceId=", ")");
        }
    }

    public BouncerActionButtonModel(int i) {
        this.labelResId = i;
    }

    public final int getLabelResId() {
        return this.labelResId;
    }
}
