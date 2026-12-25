package com.oplus.systemui.qs.detail.flashlight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ProgressRenderMode {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Animated extends ProgressRenderMode {
        public abstract float getBounce();

        public abstract float getResponse();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BounceAnimated extends Animated {
        public static final BounceAnimated INSTANCE = new BounceAnimated();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BounceAnimated);
        }

        @Override // com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode.Animated
        public float getBounce() {
            return 0.25f;
        }

        @Override // com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode.Animated
        public float getResponse() {
            return 0.45f;
        }

        public final int hashCode() {
            return 1392841717;
        }

        public String toString() {
            return "BounceAnimated";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultAnimated extends Animated {
        public static final DefaultAnimated INSTANCE = new DefaultAnimated();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DefaultAnimated);
        }

        @Override // com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode.Animated
        public float getBounce() {
            return 0.0f;
        }

        @Override // com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode.Animated
        public float getResponse() {
            return 0.4f;
        }

        public final int hashCode() {
            return 6811802;
        }

        public String toString() {
            return "DefaultAnimated";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Immediate extends ProgressRenderMode {
        public static final Immediate INSTANCE = new Immediate();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Immediate);
        }

        public final int hashCode() {
            return -1877115449;
        }

        public String toString() {
            return "Immediate";
        }
    }
}
