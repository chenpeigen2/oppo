package com.android.systemui.screenshot.policy;

import android.graphics.Rect;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CaptureType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullScreen implements CaptureType {
        public final int displayId;

        public FullScreen(int i) {
            this.displayId = i;
        }

        public final FullScreen copy(int i) {
            return new FullScreen(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FullScreen) && this.displayId == ((FullScreen) obj).displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.displayId, "FullScreen(displayId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IsolatedTask implements CaptureType {
        private final Rect taskBounds;
        public final int taskId;

        public IsolatedTask(int i, Rect rect) {
            this.taskId = i;
            this.taskBounds = rect;
        }

        public final Rect component2() {
            return this.taskBounds;
        }

        public final IsolatedTask copy(int i, Rect rect) {
            return new IsolatedTask(i, rect);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IsolatedTask)) {
                return false;
            }
            IsolatedTask isolatedTask = (IsolatedTask) obj;
            return this.taskId == isolatedTask.taskId && Intrinsics.areEqual(this.taskBounds, isolatedTask.taskBounds);
        }

        public final Rect getTaskBounds() {
            return this.taskBounds;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.taskId) * 31;
            Rect rect = this.taskBounds;
            return iHashCode + (rect == null ? 0 : rect.hashCode());
        }

        public String toString() {
            return "IsolatedTask(taskId=" + this.taskId + ", taskBounds=" + this.taskBounds + ")";
        }
    }
}
