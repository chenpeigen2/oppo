package androidx.graphics.shapes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CornerRounding {
    public static final Companion Companion = new Companion();
    public static final CornerRounding Unrounded = new CornerRounding(0.0f, 3);
    public final float radius;
    public final float smoothing;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public /* synthetic */ CornerRounding(float f, int i) {
        this((i & 1) != 0 ? 0.0f : f, 0.0f);
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getSmoothing() {
        return this.smoothing;
    }

    public CornerRounding(float f, float f2) {
        this.radius = f;
        this.smoothing = f2;
    }
}
