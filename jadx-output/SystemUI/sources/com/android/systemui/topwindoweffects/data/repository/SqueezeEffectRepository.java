package com.android.systemui.topwindoweffects.data.repository;

import java.io.PrintWriter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SqueezeEffectRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GestureProgress {
        public final float progress;
        private final GestureStatus status;

        public GestureProgress(float f, GestureStatus gestureStatus) {
            this.progress = f;
            this.status = gestureStatus;
        }

        public final GestureStatus component2() {
            return this.status;
        }

        public final GestureProgress copy(float f, GestureStatus gestureStatus) {
            return new GestureProgress(f, gestureStatus);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GestureProgress)) {
                return false;
            }
            GestureProgress gestureProgress = (GestureProgress) obj;
            return Float.compare(this.progress, gestureProgress.progress) == 0 && this.status == gestureProgress.status;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final GestureStatus getStatus() {
            return this.status;
        }

        public final int hashCode() {
            return this.status.hashCode() + (Float.hashCode(this.progress) * 31);
        }

        public String toString() {
            return "GestureProgress(progress=" + this.progress + ", status=" + this.status + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GestureStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureStatus[] $VALUES;
        public static final GestureStatus COMPLETED;
        public static final GestureStatus HIDDEN;
        public static final GestureStatus PARTIAL;

        static {
            GestureStatus gestureStatus = new GestureStatus("PARTIAL", 0);
            PARTIAL = gestureStatus;
            GestureStatus gestureStatus2 = new GestureStatus("COMPLETED", 1);
            COMPLETED = gestureStatus2;
            GestureStatus gestureStatus3 = new GestureStatus("HIDDEN", 2);
            HIDDEN = gestureStatus3;
            GestureStatus[] gestureStatusArr = {gestureStatus, gestureStatus2, gestureStatus3};
            $VALUES = gestureStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureStatusArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static GestureStatus valueOf(String str) {
            return (GestureStatus) Enum.valueOf(GestureStatus.class, str);
        }

        public static GestureStatus[] values() {
            return (GestureStatus[]) $VALUES.clone();
        }
    }

    void dump(PrintWriter printWriter, String[] strArr);

    long getGestureInvocationEffectInAnimationDurationMillis();

    Flow getGestureProgress();

    long getInvocationEffectOutAnimationDurationMillis();

    long getLppInvocationEffectInAnimationDurationMillis();

    long getLppInvocationEffectInitialDelayMillis();

    Flow isEffectEnabled();

    Flow isPowerButtonLongPressed();

    Flow isPowerButtonPressedAsSingleGesture();
}
