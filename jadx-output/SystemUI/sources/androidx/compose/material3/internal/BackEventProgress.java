package androidx.compose.material3.internal;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface BackEventProgress {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Completed implements BackEventProgress {
        public static final Completed INSTANCE = new Completed();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InProgress implements BackEventProgress {
        public final float progress;
        private final SwipeEdge swipeEdge;
        public final float touchX;
        public final float touchY;

        public InProgress(float f, float f2, float f3, SwipeEdge swipeEdge) {
            this.touchX = f;
            this.touchY = f2;
            this.progress = f3;
            this.swipeEdge = swipeEdge;
        }

        public final SwipeEdge component4() {
            return this.swipeEdge;
        }

        public final InProgress copy(float f, float f2, float f3, SwipeEdge swipeEdge) {
            return new InProgress(f, f2, f3, swipeEdge);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Float.compare(this.touchX, inProgress.touchX) == 0 && Float.compare(this.touchY, inProgress.touchY) == 0 && Float.compare(this.progress, inProgress.progress) == 0 && this.swipeEdge == inProgress.swipeEdge;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final SwipeEdge getSwipeEdge() {
            return this.swipeEdge;
        }

        public final float getTouchX() {
            return this.touchX;
        }

        public final float getTouchY() {
            return this.touchY;
        }

        public final int hashCode() {
            return this.swipeEdge.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.progress, ChangeSize$$ExternalSyntheticOutline0.m(this.touchY, Float.hashCode(this.touchX) * 31, 31), 31);
        }

        public String toString() {
            return "InProgress(touchX=" + this.touchX + ", touchY=" + this.touchY + ", progress=" + this.progress + ", swipeEdge=" + this.swipeEdge + ')';
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotRunning implements BackEventProgress {
        public static final NotRunning INSTANCE = new NotRunning();
    }
}
