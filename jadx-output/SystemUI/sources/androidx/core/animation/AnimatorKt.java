package androidx.core.animation;

import android.animation.Animator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AnimatorKt {
    public static final Animator.AnimatorListener addListener(android.animation.Animator animator, Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1();
        animatorKt$addListener$listener$1.$onRepeat = function14;
        animatorKt$addListener$listener$1.$onEnd = function1;
        animatorKt$addListener$listener$1.$onCancel = function13;
        animatorKt$addListener$listener$1.$onStart = function12;
        VarHandle.storeStoreFence();
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static final Animator.AnimatorPauseListener addPauseListener(android.animation.Animator animator, Function1 function1, Function1 function12) {
        AnimatorKt$addPauseListener$listener$1 animatorKt$addPauseListener$listener$1 = new AnimatorKt$addPauseListener$listener$1();
        animatorKt$addPauseListener$listener$1.$onPause = function12;
        animatorKt$addPauseListener$listener$1.$onResume = function1;
        VarHandle.storeStoreFence();
        animator.addPauseListener(animatorKt$addPauseListener$listener$1);
        return animatorKt$addPauseListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(android.animation.Animator animator, Function1 function1, Function1 function12, int i) {
        if ((i & 1) != 0) {
            final int i2 = 0;
            function1 = new Function1() { // from class: androidx.core.animation.AnimatorKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i2) {
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i & 2) != 0) {
            final int i3 = 1;
            function12 = new Function1() { // from class: androidx.core.animation.AnimatorKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i3) {
                    }
                    return Unit.INSTANCE;
                }
            };
        }
        return addPauseListener(animator, function1, function12);
    }

    public static final Animator.AnimatorListener doOnCancel(android.animation.Animator animator, Function1 function1) {
        AnimatorKt$doOnEnd$$inlined$addListener$default$1 animatorKt$doOnEnd$$inlined$addListener$default$1 = new AnimatorKt$doOnEnd$$inlined$addListener$default$1(1);
        animatorKt$doOnEnd$$inlined$addListener$default$1.$onEnd = function1;
        VarHandle.storeStoreFence();
        animator.addListener(animatorKt$doOnEnd$$inlined$addListener$default$1);
        return animatorKt$doOnEnd$$inlined$addListener$default$1;
    }

    public static final Animator.AnimatorListener doOnEnd(android.animation.Animator animator, Function1 function1) {
        AnimatorKt$doOnEnd$$inlined$addListener$default$1 animatorKt$doOnEnd$$inlined$addListener$default$1 = new AnimatorKt$doOnEnd$$inlined$addListener$default$1(0);
        animatorKt$doOnEnd$$inlined$addListener$default$1.$onEnd = function1;
        VarHandle.storeStoreFence();
        animator.addListener(animatorKt$doOnEnd$$inlined$addListener$default$1);
        return animatorKt$doOnEnd$$inlined$addListener$default$1;
    }

    public static final Animator.AnimatorPauseListener doOnPause(android.animation.Animator animator, Function1 function1) {
        return addPauseListener$default(animator, null, function1, 1);
    }

    public static final Animator.AnimatorListener doOnRepeat(android.animation.Animator animator, Function1 function1) {
        AnimatorKt$doOnEnd$$inlined$addListener$default$1 animatorKt$doOnEnd$$inlined$addListener$default$1 = new AnimatorKt$doOnEnd$$inlined$addListener$default$1(2);
        animatorKt$doOnEnd$$inlined$addListener$default$1.$onEnd = function1;
        VarHandle.storeStoreFence();
        animator.addListener(animatorKt$doOnEnd$$inlined$addListener$default$1);
        return animatorKt$doOnEnd$$inlined$addListener$default$1;
    }

    public static final Animator.AnimatorPauseListener doOnResume(android.animation.Animator animator, Function1 function1) {
        return addPauseListener$default(animator, function1, null, 2);
    }

    public static final Animator.AnimatorListener doOnStart(android.animation.Animator animator, Function1 function1) {
        AnimatorKt$doOnEnd$$inlined$addListener$default$1 animatorKt$doOnEnd$$inlined$addListener$default$1 = new AnimatorKt$doOnEnd$$inlined$addListener$default$1(3);
        animatorKt$doOnEnd$$inlined$addListener$default$1.$onEnd = function1;
        VarHandle.storeStoreFence();
        animator.addListener(animatorKt$doOnEnd$$inlined$addListener$default$1);
        return animatorKt$doOnEnd$$inlined$addListener$default$1;
    }
}
