package com.oplus.systemui.plugins.qs.customize.component.proxy;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.plugins.ToastPlugin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileOperationHintAction$hideToastRunnable$1 implements Runnable {
    public /* synthetic */ TileOperationHintAction this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Animator outAnimation;
        ToastPlugin.Toast toast = this.this$0.systemUIToast;
        if (toast == null || (outAnimation = toast.getOutAnimation()) == null) {
            return;
        }
        final TileOperationHintAction tileOperationHintAction = this.this$0;
        outAnimation.start();
        outAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.plugins.qs.customize.component.proxy.TileOperationHintAction$hideToastRunnable$1$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                tileOperationHintAction.hideHintImmediate();
            }
        });
    }
}
