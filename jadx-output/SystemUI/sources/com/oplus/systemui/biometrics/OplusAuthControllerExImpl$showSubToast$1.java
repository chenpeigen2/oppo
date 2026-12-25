package com.oplus.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.WindowManager;
import com.oplus.systemui.toast.OplusSystemUIToast;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAuthControllerExImpl$showSubToast$1 implements Runnable {
    public /* synthetic */ OplusSystemUIToast $systemUIToast;
    public /* synthetic */ View $toastView;
    public /* synthetic */ WindowManager $wm;

    @Override // java.lang.Runnable
    public final void run() {
        Animator outAnimation = this.$systemUIToast.getOutAnimation();
        if (outAnimation != null) {
            outAnimation.start();
            final WindowManager windowManager = this.$wm;
            final View view = this.$toastView;
            outAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.biometrics.OplusAuthControllerExImpl$showSubToast$1.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    WindowManager windowManager2 = windowManager;
                    if (windowManager2 != null) {
                        windowManager2.removeViewImmediate(view);
                    }
                }
            });
        }
    }
}
