package androidx.compose.foundation.gestures;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TransformEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransformDelta extends TransformEvent {
        public final long centroid;
        public final long panChange;
        public final float rotationChange;
        public final float zoomChange;

        public TransformDelta(long j, float f, long j2, float f2) {
            this.centroid = j;
            this.zoomChange = f;
            this.panChange = j2;
            this.rotationChange = f2;
        }

        /* renamed from: getCentroid-F1C5BW0, reason: not valid java name */
        public final long m334getCentroidF1C5BW0() {
            return this.centroid;
        }

        /* renamed from: getPanChange-F1C5BW0, reason: not valid java name */
        public final long m335getPanChangeF1C5BW0() {
            return this.panChange;
        }

        public final float getRotationChange() {
            return this.rotationChange;
        }

        public final float getZoomChange() {
            return this.zoomChange;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransformStarted extends TransformEvent {
        public static final TransformStarted INSTANCE = new TransformStarted();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransformStopped extends TransformEvent {
        public static final TransformStopped INSTANCE = new TransformStopped();
    }
}
