package com.android.systemui.screenshot;

import android.animation.Animator;
import android.os.RemoteException;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import com.android.systemui.screenshot.ui.viewmodel.AnimationState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    public /* synthetic */ ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnStart$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ScreenshotShelfViewProxy$createScreenshotDropInAnimation$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$screenshot$ScreenshotShelfViewProxy$startLongScreenshotTransition$$inlined$doOnEnd$1(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws RemoteException {
        switch (this.$r8$classId) {
            case 0:
                ScreenshotShelfViewProxy.ScreenshotViewCallback callbacks = this.this$0.getCallbacks();
                if (callbacks != null) {
                    ((ScreenshotController$reloadAssets$1) callbacks).this$0.finishDismiss();
                    break;
                }
                break;
            case 1:
                ScreenshotShelfViewProxy.ScreenshotViewCallback callbacks2 = this.this$0.getCallbacks();
                if (callbacks2 != null) {
                    ((ScreenshotController$reloadAssets$1) callbacks2).this$0.screenshotHandler.resetTimeout();
                }
                this.this$0.thumbnailObserver.getClass();
                this.this$0.viewModel.setAnimationState(AnimationState.ENTRANCE_COMPLETE);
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
                this.this$0.thumbnailObserver.getClass();
                this.this$0.viewModel.setAnimationState(AnimationState.ENTRANCE_STARTED);
                break;
        }
    }
}
