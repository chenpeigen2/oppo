package com.android.systemui.statusbar.notification.headsup;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface RemainingDuration {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class HideImmediately implements RemainingDuration {
        public static final HideImmediately INSTANCE = new HideImmediately();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HideImmediately);
        }

        public final int hashCode() {
            return 1590246497;
        }

        public String toString() {
            return "HideImmediately";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class UpdatedDuration implements RemainingDuration {
        public final int duration;

        public UpdatedDuration(int i) {
            this.duration = i;
        }

        public final UpdatedDuration copy(int i) {
            return new UpdatedDuration(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdatedDuration) && this.duration == ((UpdatedDuration) obj).duration;
        }

        public final int getDuration() {
            return this.duration;
        }

        public final int hashCode() {
            return Integer.hashCode(this.duration);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.duration, "UpdatedDuration(duration=", ")");
        }
    }
}
