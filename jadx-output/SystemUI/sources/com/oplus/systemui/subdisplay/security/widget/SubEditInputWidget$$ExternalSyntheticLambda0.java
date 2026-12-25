package com.oplus.systemui.subdisplay.security.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import com.coui.appcompat.edittext.COUIEditText;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SubEditInputWidget$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SubEditInputWidget f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final SubEditInputWidget subEditInputWidget = this.f$0;
        COUIEditText cOUIEditText = subEditInputWidget.securityEditText;
        if (cOUIEditText == null) {
            cOUIEditText = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cOUIEditText, "Alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.subdisplay.security.widget.SubEditInputWidget$initShakeAnimtor$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                COUIEditText cOUIEditText2 = subEditInputWidget.securityEditText;
                if (cOUIEditText2 == null) {
                    cOUIEditText2 = null;
                }
                cOUIEditText2.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                COUIEditText cOUIEditText2 = subEditInputWidget.securityEditText;
                if (cOUIEditText2 == null) {
                    cOUIEditText2 = null;
                }
                cOUIEditText2.setAlpha(1.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(150L);
        return objectAnimatorOfFloat;
    }
}
