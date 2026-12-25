package com.android.systemui.accessibility.data.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import java.time.LocalTime;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NightDisplayChangeEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnActivatedChanged implements NightDisplayChangeEvent {
        public final boolean isActivated;

        public OnActivatedChanged(boolean z) {
            this.isActivated = z;
        }

        public final OnActivatedChanged copy(boolean z) {
            return new OnActivatedChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnActivatedChanged) && this.isActivated == ((OnActivatedChanged) obj).isActivated;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isActivated);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnActivatedChanged(isActivated=", ")", this.isActivated);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnAutoModeChanged implements NightDisplayChangeEvent {
        public final int autoMode;

        public OnAutoModeChanged(int i) {
            this.autoMode = i;
        }

        public final OnAutoModeChanged copy(int i) {
            return new OnAutoModeChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnAutoModeChanged) && this.autoMode == ((OnAutoModeChanged) obj).autoMode;
        }

        public final int getAutoMode() {
            return this.autoMode;
        }

        public final int hashCode() {
            return Integer.hashCode(this.autoMode);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.autoMode, "OnAutoModeChanged(autoMode=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCustomEndTimeChanged implements NightDisplayChangeEvent {
        private final LocalTime endTime;

        public OnCustomEndTimeChanged(LocalTime localTime) {
            this.endTime = localTime;
        }

        public final LocalTime component1() {
            return this.endTime;
        }

        public final OnCustomEndTimeChanged copy(LocalTime localTime) {
            return new OnCustomEndTimeChanged(localTime);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCustomEndTimeChanged) && Intrinsics.areEqual(this.endTime, ((OnCustomEndTimeChanged) obj).endTime);
        }

        public final LocalTime getEndTime() {
            return this.endTime;
        }

        public final int hashCode() {
            LocalTime localTime = this.endTime;
            if (localTime == null) {
                return 0;
            }
            return localTime.hashCode();
        }

        public String toString() {
            return "OnCustomEndTimeChanged(endTime=" + this.endTime + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnCustomStartTimeChanged implements NightDisplayChangeEvent {
        private final LocalTime startTime;

        public OnCustomStartTimeChanged(LocalTime localTime) {
            this.startTime = localTime;
        }

        public final LocalTime component1() {
            return this.startTime;
        }

        public final OnCustomStartTimeChanged copy(LocalTime localTime) {
            return new OnCustomStartTimeChanged(localTime);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnCustomStartTimeChanged) && Intrinsics.areEqual(this.startTime, ((OnCustomStartTimeChanged) obj).startTime);
        }

        public final LocalTime getStartTime() {
            return this.startTime;
        }

        public final int hashCode() {
            LocalTime localTime = this.startTime;
            if (localTime == null) {
                return 0;
            }
            return localTime.hashCode();
        }

        public String toString() {
            return "OnCustomStartTimeChanged(startTime=" + this.startTime + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnForceAutoModeChanged implements NightDisplayChangeEvent {
        public final boolean shouldForceAutoMode;

        public OnForceAutoModeChanged(boolean z) {
            this.shouldForceAutoMode = z;
        }

        public final OnForceAutoModeChanged copy(boolean z) {
            return new OnForceAutoModeChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnForceAutoModeChanged) && this.shouldForceAutoMode == ((OnForceAutoModeChanged) obj).shouldForceAutoMode;
        }

        public final boolean getShouldForceAutoMode() {
            return this.shouldForceAutoMode;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldForceAutoMode);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnForceAutoModeChanged(shouldForceAutoMode=", ")", this.shouldForceAutoMode);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OnLocationEnabledChanged implements NightDisplayChangeEvent {
        public final boolean locationEnabled;

        public OnLocationEnabledChanged(boolean z) {
            this.locationEnabled = z;
        }

        public final OnLocationEnabledChanged copy(boolean z) {
            return new OnLocationEnabledChanged(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnLocationEnabledChanged) && this.locationEnabled == ((OnLocationEnabledChanged) obj).locationEnabled;
        }

        public final boolean getLocationEnabled() {
            return this.locationEnabled;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.locationEnabled);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OnLocationEnabledChanged(locationEnabled=", ")", this.locationEnabled);
        }
    }
}
