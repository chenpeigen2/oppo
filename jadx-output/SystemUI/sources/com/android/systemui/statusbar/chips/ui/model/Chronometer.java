package com.android.systemui.statusbar.chips.ui.model;

import java.time.Duration;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class Chronometer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Paused extends Chronometer {
        private final Duration atDuration;

        public Paused(Duration duration) {
            this.atDuration = duration;
        }

        public final Duration component1() {
            return this.atDuration;
        }

        public final Paused copy(Duration duration) {
            return new Paused(duration);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Paused) && Intrinsics.areEqual(this.atDuration, ((Paused) obj).atDuration);
        }

        public final Duration getAtDuration() {
            return this.atDuration;
        }

        public final int hashCode() {
            return this.atDuration.hashCode();
        }

        public String toString() {
            return "Paused(atDuration=" + this.atDuration + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Running extends Chronometer {
        private final EventTime eventTime;
        public final boolean isCountdown;

        public Running(EventTime eventTime, boolean z) {
            this.eventTime = eventTime;
            this.isCountdown = z;
        }

        public final EventTime component1() {
            return this.eventTime;
        }

        public final Running copy(EventTime eventTime, boolean z) {
            return new Running(eventTime, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Running)) {
                return false;
            }
            Running running = (Running) obj;
            return Intrinsics.areEqual(this.eventTime, running.eventTime) && this.isCountdown == running.isCountdown;
        }

        public final EventTime getEventTime() {
            return this.eventTime;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isCountdown) + (this.eventTime.hashCode() * 31);
        }

        public String toString() {
            return "Running(eventTime=" + this.eventTime + ", isCountdown=" + this.isCountdown + ")";
        }
    }
}
