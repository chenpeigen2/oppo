package com.oplus.systemui.statusbar.seeding;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class IScaledAncestorViewKt {
    public static final void applyAncestorViewScale(final View view, float f, boolean z, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, final Function0 function0) {
        Object tag = view.getTag(R.id.tag_scale_animator);
        ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            valueAnimator.removeAllListeners();
            valueAnimator.removeAllUpdateListeners();
        }
        if (!z) {
            view.setScaleX(f);
            view.setScaleY(f);
            view.setTag(R.id.tag_scale_animator, null);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getScaleX(), f);
        valueAnimatorOfFloat.setDuration(200L);
        IScaledAncestorViewKt$applyAncestorViewScale$animator$1$1 iScaledAncestorViewKt$applyAncestorViewScale$animator$1$1 = new IScaledAncestorViewKt$applyAncestorViewScale$animator$1$1();
        iScaledAncestorViewKt$applyAncestorViewScale$animator$1$1.$this_applyAncestorViewScale = view;
        iScaledAncestorViewKt$applyAncestorViewScale$animator$1$1.$animatorUpdateListener = animatorUpdateListener;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(iScaledAncestorViewKt$applyAncestorViewScale$animator$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.seeding.IScaledAncestorViewKt$applyAncestorViewScale$animator$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                view.setTag(R.id.tag_scale_animator, null);
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        view.setTag(R.id.tag_scale_animator, valueAnimatorOfFloat);
        valueAnimatorOfFloat.start();
    }

    public static /* synthetic */ void applyAncestorViewScale$default(View view, float f, boolean z, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, int i) {
        if ((i & 4) != 0) {
            animatorUpdateListener = null;
        }
        applyAncestorViewScale(view, f, z, animatorUpdateListener, null);
    }
}
