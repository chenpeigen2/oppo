package com.android.settingslib.volume.data.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface VolumeControllerEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Dismiss implements VolumeControllerEvent {
        public static final Dismiss INSTANCE = new Dismiss();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dismiss);
        }

        public final int hashCode() {
            return 524319987;
        }

        public String toString() {
            return "Dismiss";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplayCsdWarning implements VolumeControllerEvent {
        public final int csdWarning;
        public final int displayDurationMs;

        public DisplayCsdWarning(int i, int i2) {
            this.csdWarning = i;
            this.displayDurationMs = i2;
        }

        public final DisplayCsdWarning copy(int i, int i2) {
            return new DisplayCsdWarning(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayCsdWarning)) {
                return false;
            }
            DisplayCsdWarning displayCsdWarning = (DisplayCsdWarning) obj;
            return this.csdWarning == displayCsdWarning.csdWarning && this.displayDurationMs == displayCsdWarning.displayDurationMs;
        }

        public final int getCsdWarning() {
            return this.csdWarning;
        }

        public final int getDisplayDurationMs() {
            return this.displayDurationMs;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayDurationMs) + (Integer.hashCode(this.csdWarning) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("DisplayCsdWarning(csdWarning=", this.csdWarning, this.displayDurationMs, ", displayDurationMs=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DisplaySafeVolumeWarning implements VolumeControllerEvent {
        public final int flags;

        public DisplaySafeVolumeWarning(int i) {
            this.flags = i;
        }

        public final DisplaySafeVolumeWarning copy(int i) {
            return new DisplaySafeVolumeWarning(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplaySafeVolumeWarning) && this.flags == ((DisplaySafeVolumeWarning) obj).flags;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.flags, "DisplaySafeVolumeWarning(flags=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MasterMuteChanged implements VolumeControllerEvent {
        public final int flags;

        public MasterMuteChanged(int i) {
            this.flags = i;
        }

        public final MasterMuteChanged copy(int i) {
            return new MasterMuteChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MasterMuteChanged) && this.flags == ((MasterMuteChanged) obj).flags;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.flags, "MasterMuteChanged(flags=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SetA11yMode implements VolumeControllerEvent {
        public final int mode;

        public SetA11yMode(int i) {
            this.mode = i;
        }

        public final SetA11yMode copy(int i) {
            return new SetA11yMode(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetA11yMode) && this.mode == ((SetA11yMode) obj).mode;
        }

        public final int getMode() {
            return this.mode;
        }

        public final int hashCode() {
            return Integer.hashCode(this.mode);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.mode, "SetA11yMode(mode=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class SetLayoutDirection implements VolumeControllerEvent {
        public final int layoutDirection;

        public SetLayoutDirection(int i) {
            this.layoutDirection = i;
        }

        public final SetLayoutDirection copy(int i) {
            return new SetLayoutDirection(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetLayoutDirection) && this.layoutDirection == ((SetLayoutDirection) obj).layoutDirection;
        }

        public final int getLayoutDirection() {
            return this.layoutDirection;
        }

        public final int hashCode() {
            return Integer.hashCode(this.layoutDirection);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.layoutDirection, "SetLayoutDirection(layoutDirection=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class VolumeChanged implements VolumeControllerEvent {
        public final int flags;
        public final int streamType;

        public VolumeChanged(int i, int i2) {
            this.streamType = i;
            this.flags = i2;
        }

        public final VolumeChanged copy(int i, int i2) {
            return new VolumeChanged(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeChanged)) {
                return false;
            }
            VolumeChanged volumeChanged = (VolumeChanged) obj;
            return this.streamType == volumeChanged.streamType && this.flags == volumeChanged.flags;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getStreamType() {
            return this.streamType;
        }

        public final int hashCode() {
            return Integer.hashCode(this.flags) + (Integer.hashCode(this.streamType) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("VolumeChanged(streamType=", this.streamType, this.flags, ", flags=", ")");
        }
    }
}
