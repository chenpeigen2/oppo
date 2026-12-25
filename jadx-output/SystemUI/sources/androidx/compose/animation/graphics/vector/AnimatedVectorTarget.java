package androidx.compose.animation.graphics.vector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedVectorTarget {
    private final Animator animator;
    private final String name;

    public AnimatedVectorTarget(String str, Animator animator) {
        this.name = str;
        this.animator = animator;
    }

    public final Animator getAnimator() {
        return this.animator;
    }

    public final String getName() {
        return this.name;
    }
}
