package com.android.systemui.volume.dialog.domain.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.VolumeDialogController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogEventModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AccessibilityModeChanged implements VolumeDialogEventModel {
        public final boolean showA11yStream;

        public AccessibilityModeChanged(boolean z) {
            this.showA11yStream = z;
        }

        public final AccessibilityModeChanged copy(boolean z) {
            return new AccessibilityModeChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AccessibilityModeChanged) && this.showA11yStream == ((AccessibilityModeChanged) obj).showA11yStream;
        }

        public final boolean getShowA11yStream() {
            return this.showA11yStream;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.showA11yStream);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("AccessibilityModeChanged(showA11yStream=", ")", this.showA11yStream);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DismissRequested implements VolumeDialogEventModel {
        public final int reason;

        public DismissRequested(int i) {
            this.reason = i;
        }

        public final DismissRequested copy(int i) {
            return new DismissRequested(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DismissRequested) && this.reason == ((DismissRequested) obj).reason;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.reason);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.reason, "DismissRequested(reason=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutDirectionChanged implements VolumeDialogEventModel {
        public final int layoutDirection;

        public LayoutDirectionChanged(int i) {
            this.layoutDirection = i;
        }

        public final LayoutDirectionChanged copy(int i) {
            return new LayoutDirectionChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LayoutDirectionChanged) && this.layoutDirection == ((LayoutDirectionChanged) obj).layoutDirection;
        }

        public final int getLayoutDirection() {
            return this.layoutDirection;
        }

        public final int hashCode() {
            return Integer.hashCode(this.layoutDirection);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.layoutDirection, "LayoutDirectionChanged(layoutDirection=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScreenOff implements VolumeDialogEventModel {
        public static final ScreenOff INSTANCE = new ScreenOff();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ScreenOff);
        }

        public final int hashCode() {
            return 941304516;
        }

        public String toString() {
            return "ScreenOff";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowCsdWarning implements VolumeDialogEventModel {
        public final int csdWarning;
        public final int durationMs;

        public ShowCsdWarning(int i, int i2) {
            this.csdWarning = i;
            this.durationMs = i2;
        }

        public final ShowCsdWarning copy(int i, int i2) {
            return new ShowCsdWarning(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowCsdWarning)) {
                return false;
            }
            ShowCsdWarning showCsdWarning = (ShowCsdWarning) obj;
            return this.csdWarning == showCsdWarning.csdWarning && this.durationMs == showCsdWarning.durationMs;
        }

        public final int getCsdWarning() {
            return this.csdWarning;
        }

        public final int getDurationMs() {
            return this.durationMs;
        }

        public final int hashCode() {
            return Integer.hashCode(this.durationMs) + (Integer.hashCode(this.csdWarning) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("ShowCsdWarning(csdWarning=", this.csdWarning, this.durationMs, ", durationMs=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowRequested implements VolumeDialogEventModel {
        public final boolean keyguardLocked;
        public final int lockTaskModeState;
        public final int reason;

        public ShowRequested(int i, int i2, boolean z) {
            this.reason = i;
            this.keyguardLocked = z;
            this.lockTaskModeState = i2;
        }

        public final ShowRequested copy(int i, boolean z, int i2) {
            return new ShowRequested(i, i2, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowRequested)) {
                return false;
            }
            ShowRequested showRequested = (ShowRequested) obj;
            return this.reason == showRequested.reason && this.keyguardLocked == showRequested.keyguardLocked && this.lockTaskModeState == showRequested.lockTaskModeState;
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
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.lockTaskModeState, ")", KeyguardLogger$$ExternalSyntheticOutline0.m("ShowRequested(reason=", this.reason, ", keyguardLocked=", ", lockTaskModeState=", this.keyguardLocked));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShowSafetyWarning implements VolumeDialogEventModel {
        public final int flags;

        public ShowSafetyWarning(int i) {
            this.flags = i;
        }

        public final ShowSafetyWarning copy(int i) {
            return new ShowSafetyWarning(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowSafetyWarning) && this.flags == ((ShowSafetyWarning) obj).flags;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.flags, "ShowSafetyWarning(flags=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StateChanged implements VolumeDialogEventModel {
        private final VolumeDialogController.State state;

        public StateChanged(VolumeDialogController.State state) {
            this.state = state;
        }

        public final VolumeDialogController.State component1() {
            return this.state;
        }

        public final StateChanged copy(VolumeDialogController.State state) {
            return new StateChanged(state);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StateChanged) && Intrinsics.areEqual(this.state, ((StateChanged) obj).state);
        }

        public final VolumeDialogController.State getState() {
            return this.state;
        }

        public final int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "StateChanged(state=" + this.state + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubscribedToEvents implements VolumeDialogEventModel {
        public static final SubscribedToEvents INSTANCE = new SubscribedToEvents();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SubscribedToEvents);
        }

        public final int hashCode() {
            return 725608877;
        }

        public String toString() {
            return "SubscribedToEvents";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class VolumeChangedFromKey implements VolumeDialogEventModel {
        public static final VolumeChangedFromKey INSTANCE = new VolumeChangedFromKey();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof VolumeChangedFromKey);
        }

        public final int hashCode() {
            return -1496276294;
        }

        public String toString() {
            return "VolumeChangedFromKey";
        }
    }
}
