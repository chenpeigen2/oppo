package com.android.systemui.keyguard.data.model;

import android.app.ActivityManager;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.shared.TaskInfoExtKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface OcclusionEventModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OccludedFromWm implements OcclusionEventModel {
        public final boolean isOccluded;

        public OccludedFromWm(boolean z) {
            this.isOccluded = z;
        }

        public final OccludedFromWm copy(boolean z) {
            return new OccludedFromWm(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OccludedFromWm) && this.isOccluded == ((OccludedFromWm) obj).isOccluded;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isOccluded);
        }

        public String toString() {
            return OplusLockIconView$$ExternalSyntheticOutline0.m("OccludedFromWm(isOccluded=", ")", this.isOccluded);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OccludingTaskChanged implements OcclusionEventModel {
        private final ActivityManager.RunningTaskInfo taskInfo;

        public OccludingTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.taskInfo = runningTaskInfo;
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.taskInfo;
        }

        public final OccludingTaskChanged copy(ActivityManager.RunningTaskInfo runningTaskInfo) {
            return new OccludingTaskChanged(runningTaskInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OccludingTaskChanged) && Intrinsics.areEqual(this.taskInfo, ((OccludingTaskChanged) obj).taskInfo);
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final int hashCode() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            if (runningTaskInfo == null) {
                return 0;
            }
            return runningTaskInfo.hashCode();
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("OccludingTaskChanged(taskInfo=", TaskInfoExtKt.format(this.taskInfo), ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StartedRemoteAnimation implements OcclusionEventModel {
        public final boolean onTop;
        private final ActivityManager.RunningTaskInfo taskInfo;

        public StartedRemoteAnimation(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.onTop = z;
            this.taskInfo = runningTaskInfo;
        }

        public final ActivityManager.RunningTaskInfo component2() {
            return this.taskInfo;
        }

        public final StartedRemoteAnimation copy(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
            return new StartedRemoteAnimation(z, runningTaskInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartedRemoteAnimation)) {
                return false;
            }
            StartedRemoteAnimation startedRemoteAnimation = (StartedRemoteAnimation) obj;
            return this.onTop == startedRemoteAnimation.onTop && Intrinsics.areEqual(this.taskInfo, startedRemoteAnimation.taskInfo);
        }

        public final boolean getOnTop() {
            return this.onTop;
        }

        public final ActivityManager.RunningTaskInfo getTaskInfo() {
            return this.taskInfo;
        }

        public final int hashCode() {
            int iHashCode = Boolean.hashCode(this.onTop) * 31;
            ActivityManager.RunningTaskInfo runningTaskInfo = this.taskInfo;
            return iHashCode + (runningTaskInfo == null ? 0 : runningTaskInfo.hashCode());
        }

        public String toString() {
            return "StartedRemoteAnimation(onTop=" + this.onTop + ", taskInfo=" + TaskInfoExtKt.format(this.taskInfo) + ")";
        }
    }
}
