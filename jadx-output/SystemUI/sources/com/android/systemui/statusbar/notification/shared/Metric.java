package com.android.systemui.statusbar.notification.shared;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import java.time.Duration;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface Metric {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Text implements Metric {
        private final CharSequence label;
        private final List<CharSequence> textVariants;

        /* JADX WARN: Multi-variable type inference failed */
        public Text(List<? extends CharSequence> list, CharSequence charSequence) {
            this.textVariants = list;
            this.label = charSequence;
        }

        public final List<CharSequence> component1() {
            return this.textVariants;
        }

        public final CharSequence component2() {
            return this.label;
        }

        public final Text copy(List<? extends CharSequence> list, CharSequence charSequence) {
            return new Text(list, charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Text)) {
                return false;
            }
            Text text = (Text) obj;
            return Intrinsics.areEqual(this.textVariants, text.textVariants) && Intrinsics.areEqual(this.label, text.label);
        }

        @Override // com.android.systemui.statusbar.notification.shared.Metric
        public CharSequence getLabel() {
            return this.label;
        }

        public final List<CharSequence> getTextVariants() {
            return this.textVariants;
        }

        public final int hashCode() {
            return this.label.hashCode() + (this.textVariants.hashCode() * 31);
        }

        public String toString() {
            return "Text(textVariants=" + this.textVariants + ", label=" + ((Object) this.label) + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TimeDifference extends Metric {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ElapsedRealtime implements TimeDifference {
            public final boolean isTimer;
            private final CharSequence label;
            public final boolean useAdaptiveFormat;
            public final long zeroElapsedRealtime;

            public ElapsedRealtime(long j, boolean z, boolean z2, CharSequence charSequence) {
                this.zeroElapsedRealtime = j;
                this.isTimer = z;
                this.useAdaptiveFormat = z2;
                this.label = charSequence;
            }

            public final CharSequence component4() {
                return this.label;
            }

            public final ElapsedRealtime copy(long j, boolean z, boolean z2, CharSequence charSequence) {
                return new ElapsedRealtime(j, z, z2, charSequence);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ElapsedRealtime)) {
                    return false;
                }
                ElapsedRealtime elapsedRealtime = (ElapsedRealtime) obj;
                return this.zeroElapsedRealtime == elapsedRealtime.zeroElapsedRealtime && this.isTimer == elapsedRealtime.isTimer && this.useAdaptiveFormat == elapsedRealtime.useAdaptiveFormat && Intrinsics.areEqual(this.label, elapsedRealtime.label);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference, com.android.systemui.statusbar.notification.shared.Metric
            public CharSequence getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public boolean getUseAdaptiveFormat() {
                return this.useAdaptiveFormat;
            }

            public final long getZeroElapsedRealtime() {
                return this.zeroElapsedRealtime;
            }

            public final int hashCode() {
                return this.label.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.zeroElapsedRealtime) * 31, 31, this.isTimer), 31, this.useAdaptiveFormat);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public final boolean isTimer() {
                return this.isTimer;
            }

            public String toString() {
                return "ElapsedRealtime(zeroElapsedRealtime=" + this.zeroElapsedRealtime + ", isTimer=" + this.isTimer + ", useAdaptiveFormat=" + this.useAdaptiveFormat + ", label=" + ((Object) this.label) + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Instant implements TimeDifference {
            public final boolean isTimer;
            private final CharSequence label;
            public final boolean useAdaptiveFormat;
            private final java.time.Instant zeroTime;

            public Instant(java.time.Instant instant, boolean z, boolean z2, CharSequence charSequence) {
                this.zeroTime = instant;
                this.isTimer = z;
                this.useAdaptiveFormat = z2;
                this.label = charSequence;
            }

            public final java.time.Instant component1() {
                return this.zeroTime;
            }

            public final CharSequence component4() {
                return this.label;
            }

            public final Instant copy(java.time.Instant instant, boolean z, boolean z2, CharSequence charSequence) {
                return new Instant(instant, z, z2, charSequence);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Instant)) {
                    return false;
                }
                Instant instant = (Instant) obj;
                return Intrinsics.areEqual(this.zeroTime, instant.zeroTime) && this.isTimer == instant.isTimer && this.useAdaptiveFormat == instant.useAdaptiveFormat && Intrinsics.areEqual(this.label, instant.label);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference, com.android.systemui.statusbar.notification.shared.Metric
            public CharSequence getLabel() {
                return this.label;
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public boolean getUseAdaptiveFormat() {
                return this.useAdaptiveFormat;
            }

            public final java.time.Instant getZeroTime() {
                return this.zeroTime;
            }

            public final int hashCode() {
                return this.label.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.zeroTime.hashCode() * 31, 31, this.isTimer), 31, this.useAdaptiveFormat);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public final boolean isTimer() {
                return this.isTimer;
            }

            public String toString() {
                return "Instant(zeroTime=" + this.zeroTime + ", isTimer=" + this.isTimer + ", useAdaptiveFormat=" + this.useAdaptiveFormat + ", label=" + ((Object) this.label) + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Paused implements TimeDifference {
            public final boolean isTimer;
            private final CharSequence label;
            private final Duration pausedDuration;
            public final boolean useAdaptiveFormat;

            public Paused(Duration duration, boolean z, boolean z2, CharSequence charSequence) {
                this.pausedDuration = duration;
                this.isTimer = z;
                this.useAdaptiveFormat = z2;
                this.label = charSequence;
            }

            public final Duration component1() {
                return this.pausedDuration;
            }

            public final CharSequence component4() {
                return this.label;
            }

            public final Paused copy(Duration duration, boolean z, boolean z2, CharSequence charSequence) {
                return new Paused(duration, z, z2, charSequence);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Paused)) {
                    return false;
                }
                Paused paused = (Paused) obj;
                return Intrinsics.areEqual(this.pausedDuration, paused.pausedDuration) && this.isTimer == paused.isTimer && this.useAdaptiveFormat == paused.useAdaptiveFormat && Intrinsics.areEqual(this.label, paused.label);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference, com.android.systemui.statusbar.notification.shared.Metric
            public CharSequence getLabel() {
                return this.label;
            }

            public final Duration getPausedDuration() {
                return this.pausedDuration;
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public boolean getUseAdaptiveFormat() {
                return this.useAdaptiveFormat;
            }

            public final int hashCode() {
                return this.label.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.pausedDuration.hashCode() * 31, 31, this.isTimer), 31, this.useAdaptiveFormat);
            }

            @Override // com.android.systemui.statusbar.notification.shared.Metric.TimeDifference
            public final boolean isTimer() {
                return this.isTimer;
            }

            public String toString() {
                return "Paused(pausedDuration=" + this.pausedDuration + ", isTimer=" + this.isTimer + ", useAdaptiveFormat=" + this.useAdaptiveFormat + ", label=" + ((Object) this.label) + ")";
            }
        }

        @Override // com.android.systemui.statusbar.notification.shared.Metric
        /* synthetic */ CharSequence getLabel();

        boolean getUseAdaptiveFormat();

        boolean isTimer();
    }

    CharSequence getLabel();
}
