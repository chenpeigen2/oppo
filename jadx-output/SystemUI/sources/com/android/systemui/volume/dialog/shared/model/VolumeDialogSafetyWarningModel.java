package com.android.systemui.volume.dialog.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogSafetyWarningModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Invisible implements VolumeDialogSafetyWarningModel {
        public static final Invisible INSTANCE = new Invisible();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Invisible);
        }

        public final int hashCode() {
            return -599633027;
        }

        public String toString() {
            return "Invisible";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible implements VolumeDialogSafetyWarningModel {
        public final int flags;

        public Visible(int i) {
            this.flags = i;
        }

        public final Visible copy(int i) {
            return new Visible(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Visible) && this.flags == ((Visible) obj).flags;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.flags, "Visible(flags=", ")");
        }
    }
}
