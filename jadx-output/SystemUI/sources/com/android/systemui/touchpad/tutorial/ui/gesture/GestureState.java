package com.android.systemui.touchpad.tutorial.ui.gesture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface GestureState {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Error implements GestureState {
        public static final Error INSTANCE = new Error();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public final int hashCode() {
            return -1685839892;
        }

        public String toString() {
            return "Error";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Finished implements GestureState {
        public static final Finished INSTANCE = new Finished();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Finished);
        }

        public final int hashCode() {
            return 421656590;
        }

        public String toString() {
            return "Finished";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotStarted implements GestureState {
        public static final NotStarted INSTANCE = new NotStarted();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotStarted);
        }

        public final int hashCode() {
            return 1497410250;
        }

        public String toString() {
            return "NotStarted";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PartialSuccess implements GestureState {
        public static final PartialSuccess INSTANCE = new PartialSuccess();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PartialSuccess);
        }

        public final int hashCode() {
            return 1442094558;
        }

        public String toString() {
            return "PartialSuccess";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InProgress implements GestureState {
        private final GestureDirection direction;
        public final float progress;

        public /* synthetic */ InProgress(float f, int i) {
            this((i & 1) != 0 ? 0.0f : f, (GestureDirection) null);
        }

        public final GestureDirection component2() {
            return this.direction;
        }

        public final InProgress copy(float f, GestureDirection gestureDirection) {
            return new InProgress(f, gestureDirection);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InProgress)) {
                return false;
            }
            InProgress inProgress = (InProgress) obj;
            return Float.compare(this.progress, inProgress.progress) == 0 && this.direction == inProgress.direction;
        }

        public final GestureDirection getDirection() {
            return this.direction;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.progress) * 31;
            GestureDirection gestureDirection = this.direction;
            return iHashCode + (gestureDirection == null ? 0 : gestureDirection.hashCode());
        }

        public String toString() {
            return "InProgress(progress=" + this.progress + ", direction=" + this.direction + ")";
        }

        public InProgress(float f, GestureDirection gestureDirection) {
            this.progress = f;
            this.direction = gestureDirection;
        }
    }
}
