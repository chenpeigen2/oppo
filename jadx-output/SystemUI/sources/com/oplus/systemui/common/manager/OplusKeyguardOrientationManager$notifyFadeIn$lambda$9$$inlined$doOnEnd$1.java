package com.oplus.systemui.common.manager;

import android.animation.Animator;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardOrientationManager this$0;

    public /* synthetic */ OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationCancel$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationEnd$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationEnd$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationStart$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$oplus$systemui$common$manager$OplusKeyguardOrientationManager$notifyFadeIn$lambda$9$$inlined$doOnEnd$1(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 1:
                Iterator it = this.this$0.callbacks.iterator();
                while (it.hasNext()) {
                    ((OplusKeyguardOrientationManager.OrientationAnimationListener) it.next()).onAppearAnimationCancel();
                }
                LogUtil.i$default(LogUtil.TAG_COMMON, "OplusKeyguardOrientationManager", "doFadeIn cancel", null, 8);
                this.this$0.animationJob = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                Iterator it = this.this$0.callbacks.iterator();
                while (it.hasNext()) {
                    ((OplusKeyguardOrientationManager.OrientationAnimationListener) it.next()).onAppearAnimationEnd();
                }
                this.this$0.animationJob = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
            case 1:
                break;
            default:
                Iterator it = this.this$0.callbacks.iterator();
                while (it.hasNext()) {
                    ((OplusKeyguardOrientationManager.OrientationAnimationListener) it.next()).getClass();
                }
                break;
        }
    }
}
