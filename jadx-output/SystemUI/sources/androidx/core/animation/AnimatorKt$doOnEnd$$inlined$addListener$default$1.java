package androidx.core.animation;

import android.animation.Animator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimatorKt$doOnEnd$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Function1 $onEnd;
    public final /* synthetic */ int $r8$classId;

    private final void onAnimationCancel$androidx$core$animation$AnimatorKt$doOnEnd$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationCancel$androidx$core$animation$AnimatorKt$doOnRepeat$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationCancel$androidx$core$animation$AnimatorKt$doOnStart$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationEnd$androidx$core$animation$AnimatorKt$doOnCancel$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationEnd$androidx$core$animation$AnimatorKt$doOnRepeat$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationEnd$androidx$core$animation$AnimatorKt$doOnStart$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationRepeat$androidx$core$animation$AnimatorKt$doOnCancel$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationRepeat$androidx$core$animation$AnimatorKt$doOnEnd$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationRepeat$androidx$core$animation$AnimatorKt$doOnStart$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationStart$androidx$core$animation$AnimatorKt$doOnCancel$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationStart$androidx$core$animation$AnimatorKt$doOnEnd$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    private final void onAnimationStart$androidx$core$animation$AnimatorKt$doOnRepeat$$inlined$addListener$default$1(android.animation.Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(android.animation.Animator animator) {
        switch (this.$r8$classId) {
            case 1:
                this.$onEnd.invoke(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(android.animation.Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$onEnd.invoke(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(android.animation.Animator animator) {
        switch (this.$r8$classId) {
            case 2:
                this.$onEnd.invoke(animator);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(android.animation.Animator animator) {
        switch (this.$r8$classId) {
            case 0:
            case 1:
            case 2:
                break;
            default:
                this.$onEnd.invoke(animator);
                break;
        }
    }
}
