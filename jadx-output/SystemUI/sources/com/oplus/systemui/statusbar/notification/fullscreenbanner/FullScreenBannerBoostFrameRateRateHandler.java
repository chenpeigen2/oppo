package com.oplus.systemui.statusbar.notification.fullscreenbanner;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.framerate.BoostFrameRateManager;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullScreenBannerBoostFrameRateRateHandler {
    public boolean isBoostFrameRate;
    private final FullScreenBanner view;

    public FullScreenBannerBoostFrameRateRateHandler(FullScreenBanner fullScreenBanner) {
        this.view = fullScreenBanner;
    }

    public final void boostFrameRate(Animator animator) {
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.notification.fullscreenbanner.FullScreenBannerBoostFrameRateRateHandler.boostFrameRate.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                FullScreenBannerBoostFrameRateRateHandler.this.setBoostFrameRate(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                FullScreenBannerBoostFrameRateRateHandler.this.setBoostFrameRate(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                FullScreenBannerBoostFrameRateRateHandler.this.setBoostFrameRate(true);
            }
        });
    }

    public final FullScreenBanner getView() {
        return this.view;
    }

    public final void setBoostFrameRate(boolean z) {
        if (this.isBoostFrameRate != z) {
            this.isBoostFrameRate = z;
            ((BoostFrameRateManager) DependencyEx.sDependency.getDependency(BoostFrameRateManager.class)).boostFrameRate(this.view, this.isBoostFrameRate);
        }
    }
}
