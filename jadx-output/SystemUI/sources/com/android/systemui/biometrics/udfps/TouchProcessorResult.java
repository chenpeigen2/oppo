package com.android.systemui.biometrics.udfps;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TouchProcessorResult {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Failure extends TouchProcessorResult {
        private final String reason;

        public Failure(String str) {
            this.reason = str;
        }

        public final String component1() {
            return this.reason;
        }

        public final Failure copy(String str) {
            return new Failure(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failure) && Intrinsics.areEqual(this.reason, ((Failure) obj).reason);
        }

        public final String getReason() {
            return this.reason;
        }

        public final int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Failure(reason=", this.reason, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProcessedTouch extends TouchProcessorResult {
        private final InteractionEvent event;
        public final int pointerOnSensorId;
        private final NormalizedTouchData touchData;

        public ProcessedTouch(InteractionEvent interactionEvent, int i, NormalizedTouchData normalizedTouchData) {
            this.event = interactionEvent;
            this.pointerOnSensorId = i;
            this.touchData = normalizedTouchData;
        }

        public final InteractionEvent component1() {
            return this.event;
        }

        public final NormalizedTouchData component3() {
            return this.touchData;
        }

        public final ProcessedTouch copy(InteractionEvent interactionEvent, int i, NormalizedTouchData normalizedTouchData) {
            return new ProcessedTouch(interactionEvent, i, normalizedTouchData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProcessedTouch)) {
                return false;
            }
            ProcessedTouch processedTouch = (ProcessedTouch) obj;
            return this.event == processedTouch.event && this.pointerOnSensorId == processedTouch.pointerOnSensorId && Intrinsics.areEqual(this.touchData, processedTouch.touchData);
        }

        public final InteractionEvent getEvent() {
            return this.event;
        }

        public final int getPointerOnSensorId() {
            return this.pointerOnSensorId;
        }

        public final NormalizedTouchData getTouchData() {
            return this.touchData;
        }

        public final int hashCode() {
            return this.touchData.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.pointerOnSensorId, this.event.hashCode() * 31, 31);
        }

        public String toString() {
            return "ProcessedTouch(event=" + this.event + ", pointerOnSensorId=" + this.pointerOnSensorId + ", touchData=" + this.touchData + ")";
        }
    }
}
