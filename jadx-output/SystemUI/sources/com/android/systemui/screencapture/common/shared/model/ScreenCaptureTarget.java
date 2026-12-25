package com.android.systemui.screencapture.common.shared.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenCaptureTarget {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class App implements ScreenCaptureTarget {
        public final int displayId;
        public final int taskId;

        public App(int i, int i2) {
            this.displayId = i;
            this.taskId = i2;
        }

        public final App copy(int i, int i2) {
            return new App(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof App)) {
                return false;
            }
            App app = (App) obj;
            return this.displayId == app.displayId && this.taskId == app.taskId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.taskId) + (Integer.hashCode(this.displayId) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("App(displayId=", this.displayId, this.taskId, ", taskId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppContent implements ScreenCaptureTarget {
        public final int contentId;

        public AppContent(int i) {
            this.contentId = i;
        }

        public final AppContent copy(int i) {
            return new AppContent(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AppContent) && this.contentId == ((AppContent) obj).contentId;
        }

        public final int getContentId() {
            return this.contentId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.contentId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.contentId, "AppContent(contentId=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Fullscreen implements ScreenCaptureTarget {
        public final int displayId;

        public Fullscreen(int i) {
            this.displayId = i;
        }

        public final Fullscreen copy(int i) {
            return new Fullscreen(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Fullscreen) && this.displayId == ((Fullscreen) obj).displayId;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.displayId, "Fullscreen(displayId=", ")");
        }
    }
}
