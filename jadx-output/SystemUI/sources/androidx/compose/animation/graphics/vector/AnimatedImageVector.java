package androidx.compose.animation.graphics.vector;

import androidx.compose.ui.graphics.vector.ImageVector;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatedImageVector {
    public static final Companion Companion = new Companion();
    private final ImageVector imageVector;
    private final List<AnimatedVectorTarget> targets;
    public final int totalDuration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AnimatedImageVector(ImageVector imageVector, List<AnimatedVectorTarget> list) {
        AnimatedVectorTarget animatedVectorTarget;
        Animator animator;
        this.imageVector = imageVector;
        this.targets = list;
        int totalDuration = 0;
        if (list.isEmpty()) {
            animatedVectorTarget = null;
        } else {
            animatedVectorTarget = list.get(0);
            int totalDuration2 = animatedVectorTarget.getAnimator().getTotalDuration();
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    AnimatedVectorTarget animatedVectorTarget2 = list.get(i);
                    int totalDuration3 = animatedVectorTarget2.getAnimator().getTotalDuration();
                    if (totalDuration2 < totalDuration3) {
                        animatedVectorTarget = animatedVectorTarget2;
                        totalDuration2 = totalDuration3;
                    }
                    if (i == lastIndex) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        AnimatedVectorTarget animatedVectorTarget3 = animatedVectorTarget;
        if (animatedVectorTarget3 != null && (animator = animatedVectorTarget3.getAnimator()) != null) {
            totalDuration = animator.getTotalDuration();
        }
        this.totalDuration = totalDuration;
    }

    public final ImageVector getImageVector() {
        return this.imageVector;
    }

    public final List<AnimatedVectorTarget> getTargets$animation_graphics() {
        return this.targets;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }
}
