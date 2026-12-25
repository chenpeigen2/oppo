package com.android.systemui.screenrecord.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecordingStatus {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Started implements ScreenRecordingStatus {
        private final ScreenRecordingParameters parameters;

        public Started(ScreenRecordingParameters screenRecordingParameters) {
            this.parameters = screenRecordingParameters;
        }

        public final ScreenRecordingParameters component1() {
            return this.parameters;
        }

        public final Started copy(ScreenRecordingParameters screenRecordingParameters) {
            return new Started(screenRecordingParameters);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Started) && Intrinsics.areEqual(this.parameters, ((Started) obj).parameters);
        }

        public final ScreenRecordingParameters getParameters() {
            return this.parameters;
        }

        public final int hashCode() {
            return this.parameters.hashCode();
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus
        public final boolean isRecording() {
            return true;
        }

        public String toString() {
            return "Started(parameters=" + this.parameters + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Starting implements ScreenRecordingStatus {
        private final ScreenRecordingParameters parameters;
        public final long untilStarted;

        public Starting(long j, ScreenRecordingParameters screenRecordingParameters) {
            this.untilStarted = j;
            this.parameters = screenRecordingParameters;
        }

        public final ScreenRecordingParameters component2() {
            return this.parameters;
        }

        /* renamed from: copy-VtjQ1oo, reason: not valid java name */
        public final Starting m6631copyVtjQ1oo(long j, ScreenRecordingParameters screenRecordingParameters) {
            return new Starting(j, screenRecordingParameters);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Starting) {
                Starting starting = (Starting) obj;
                long j = starting.untilStarted;
                Duration.Companion companion = Duration.Companion;
                if (this.untilStarted == j && Intrinsics.areEqual(this.parameters, starting.parameters)) {
                    return true;
                }
            }
            return false;
        }

        public final ScreenRecordingParameters getParameters() {
            return this.parameters;
        }

        /* renamed from: getUntilStarted-UwyO8pc, reason: not valid java name */
        public final long m6632getUntilStartedUwyO8pc() {
            return this.untilStarted;
        }

        public final int hashCode() {
            Duration.Companion companion = Duration.Companion;
            return this.parameters.hashCode() + (Long.hashCode(this.untilStarted) * 31);
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus
        public final boolean isRecording() {
            return true;
        }

        public String toString() {
            return "Starting(untilStarted=" + Duration.m11105toStringimpl(this.untilStarted) + ", parameters=" + this.parameters + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Stopped implements ScreenRecordingStatus {
        public static final Companion Companion = new Companion();
        public final int reason;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public Stopped(int i) {
            this.reason = i;
        }

        public final Stopped copy(int i) {
            return new Stopped(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Stopped) && this.reason == ((Stopped) obj).reason;
        }

        public final int getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return Integer.hashCode(this.reason);
        }

        @Override // com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus
        public final boolean isRecording() {
            return false;
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.reason, "Stopped(reason=", ")");
        }
    }

    boolean isRecording();
}
