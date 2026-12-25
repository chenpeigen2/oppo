package com.oplus.systemui.statusbar.seeding.anim;

import android.animation.Animator;
import android.content.Context;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarAnimatorManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatusBarAnimatorManager";
    private final StatusBarCoordAnimator animatorProvider;
    private Animator runningAnimator;
    private Long runningAnimatorId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public StatusBarAnimatorManager(Context context, IStatusBarViewProvider iStatusBarViewProvider) {
        this.animatorProvider = new StatusBarCoordAnimator(context, iStatusBarViewProvider);
    }

    public final void cancelAnimation(StatusBarAnimationData statusBarAnimationData) {
    }

    public final void endAnimation(StatusBarAnimationData statusBarAnimationData) {
    }

    public final void prepareAnimation(StatusBarAnimationData statusBarAnimationData) {
        Animator animator = this.runningAnimator;
        if (animator != null) {
            if (!animator.isRunning()) {
                animator = null;
            }
            if (animator != null) {
                LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "prepareAnimation: force end running animator", null, 8);
                animator.cancel();
            }
        }
        this.runningAnimatorId = Long.valueOf(statusBarAnimationData.getId());
        this.runningAnimator = this.animatorProvider.createFromAnimationData(statusBarAnimationData);
    }

    public final void startAnimation(StatusBarAnimationData statusBarAnimationData) {
        long id = statusBarAnimationData.getId();
        Long l = this.runningAnimatorId;
        if (l == null || id != l.longValue()) {
            LogUtil.w$default(LogUtil.TAG_STATUSBAR, TAG, "startAnimation: id not match", null, 8);
            return;
        }
        Animator animator = this.runningAnimator;
        if (animator != null) {
            animator.start();
        }
    }
}
