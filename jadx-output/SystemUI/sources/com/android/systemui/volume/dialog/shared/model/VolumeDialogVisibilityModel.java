package com.android.systemui.volume.dialog.shared.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogVisibilityModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dismissed implements Invisible {
        public final int reason;

        public Dismissed(int i) {
            this.reason = i;
        }

        public final Dismissed copy(int i) {
            return new Dismissed(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Dismissed) && this.reason == ((Dismissed) obj).reason;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.reason);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.reason, "Dismissed(reason=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Invisible extends VolumeDialogVisibilityModel {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion implements Invisible {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Visible implements VolumeDialogVisibilityModel {
        public final boolean keyguardLocked;
        public final int lockTaskModeState;
        public final int reason;

        public Visible(int i, int i2, boolean z) {
            this.reason = i;
            this.keyguardLocked = z;
            this.lockTaskModeState = i2;
        }

        public final Visible copy(int i, boolean z, int i2) {
            return new Visible(i, i2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) obj;
            return this.reason == visible.reason && this.keyguardLocked == visible.keyguardLocked && this.lockTaskModeState == visible.lockTaskModeState;
        }

        public final boolean getKeyguardLocked() {
            return this.keyguardLocked;
        }

        public final int getLockTaskModeState() {
            return this.lockTaskModeState;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.lockTaskModeState) + ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.reason) * 31, 31, this.keyguardLocked);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.lockTaskModeState, ")", KeyguardLogger$$ExternalSyntheticOutline0.m("Visible(reason=", this.reason, ", keyguardLocked=", ", lockTaskModeState=", this.keyguardLocked));
        }
    }
}
