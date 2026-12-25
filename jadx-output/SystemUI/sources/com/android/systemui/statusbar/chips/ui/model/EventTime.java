package com.android.systemui.statusbar.chips.ui.model;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EventTime {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockTime extends EventTime {
        private final Instant instant;

        public ClockTime(Instant instant) {
            this.instant = instant;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.EventTime
        public long asElapsedRealtime(SystemClock systemClock) {
            ((SystemClockImpl) systemClock).getClass();
            return (this.instant.toEpochMilli() - System.currentTimeMillis()) + android.os.SystemClock.elapsedRealtime();
        }

        public final Instant component1() {
            return this.instant;
        }

        public final ClockTime copy(Instant instant) {
            return new ClockTime(instant);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ClockTime) && Intrinsics.areEqual(this.instant, ((ClockTime) obj).instant);
        }

        public final Instant getInstant() {
            return this.instant;
        }

        public final int hashCode() {
            return this.instant.hashCode();
        }

        public String toString() {
            return "ClockTime(instant=" + this.instant + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ElapsedRealtime extends EventTime {
        public final long elapsedRealtime;

        public ElapsedRealtime(long j) {
            this.elapsedRealtime = j;
        }

        @Override // com.android.systemui.statusbar.chips.ui.model.EventTime
        public long asElapsedRealtime(SystemClock systemClock) {
            return this.elapsedRealtime;
        }

        public final ElapsedRealtime copy(long j) {
            return new ElapsedRealtime(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ElapsedRealtime) && this.elapsedRealtime == ((ElapsedRealtime) obj).elapsedRealtime;
        }

        public final long getElapsedRealtime() {
            return this.elapsedRealtime;
        }

        public final int hashCode() {
            return Long.hashCode(this.elapsedRealtime);
        }

        public String toString() {
            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.elapsedRealtime, "ElapsedRealtime(elapsedRealtime=", ")");
        }
    }

    public abstract long asElapsedRealtime(SystemClock systemClock);
}
