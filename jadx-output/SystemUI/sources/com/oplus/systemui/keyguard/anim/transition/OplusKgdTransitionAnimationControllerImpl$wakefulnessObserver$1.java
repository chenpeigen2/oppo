package com.oplus.systemui.keyguard.anim.transition;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdTransitionAnimationControllerImpl$wakefulnessObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = this.this$0;
        OplusKgdTransitionAnimationControllerImpl.Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
        oplusKgdTransitionAnimationControllerImpl.clearCacheAnimParam(false);
        this.this$0.mainHandler.removeCallbacks(this.this$0.clearShortcutWakePendingFirstSpruceRunnable);
        this.this$0.shortcutWakePendingFirstSpruce = false;
    }
}
