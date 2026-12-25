package com.android.systemui.statusbar.chips.screenrecord.domain.model;

import android.app.ActivityManager;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenRecordChipModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DoingNothing implements ScreenRecordChipModel {
        public static final DoingNothing INSTANCE = new DoingNothing();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DoingNothing);
        }

        public final int hashCode() {
            return 1662958005;
        }

        public String toString() {
            return "DoingNothing";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Recording implements ScreenRecordChipModel {
        private final String hostPackage;
        private final ActivityManager.RunningTaskInfo recordedTask;

        public Recording(String str, ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.hostPackage = str;
            this.recordedTask = runningTaskInfo;
        }

        public final String component1() {
            return this.hostPackage;
        }

        public final ActivityManager.RunningTaskInfo component2() {
            return this.recordedTask;
        }

        public final Recording copy(String str, ActivityManager.RunningTaskInfo runningTaskInfo) {
            return new Recording(str, runningTaskInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Recording)) {
                return false;
            }
            Recording recording = (Recording) obj;
            return Intrinsics.areEqual(this.hostPackage, recording.hostPackage) && Intrinsics.areEqual(this.recordedTask, recording.recordedTask);
        }

        public final String getHostPackage() {
            return this.hostPackage;
        }

        public final ActivityManager.RunningTaskInfo getRecordedTask() {
            return this.recordedTask;
        }

        public final int hashCode() {
            String str = this.hostPackage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.recordedTask;
            return iHashCode + (runningTaskInfo != null ? runningTaskInfo.hashCode() : 0);
        }

        public String toString() {
            return "Recording(hostPackage=" + this.hostPackage + ", recordedTask=" + this.recordedTask + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Starting implements ScreenRecordChipModel {
        public final long millisUntilStarted;

        public Starting(long j) {
            this.millisUntilStarted = j;
        }

        public final Starting copy(long j) {
            return new Starting(j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Starting) && this.millisUntilStarted == ((Starting) obj).millisUntilStarted;
        }

        public final long getMillisUntilStarted() {
            return this.millisUntilStarted;
        }

        public final int hashCode() {
            return Long.hashCode(this.millisUntilStarted);
        }

        public String toString() {
            return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.millisUntilStarted, "Starting(millisUntilStarted=", ")");
        }
    }
}
