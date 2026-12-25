package com.oplus.systemui.keyguard.anim.transition;

import android.os.Handler;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl this$0;

    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Handler handler = this.this$0.mainHandler;
                OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = this.this$0;
                OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 = new OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(4);
                oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1.this$0 = oplusKgdTransitionAnimationControllerImpl;
                VarHandle.storeStoreFence();
                handler.post(oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1);
                break;
            case 1:
                OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl2 = this.this$0;
                OplusKgdTransitionAnimationControllerImpl.Companion companion = OplusKgdTransitionAnimationControllerImpl.Companion;
                oplusKgdTransitionAnimationControllerImpl2.getClass();
                break;
            case 2:
                if (OplusKgdTransitionAnimationControllerImpl.access$shouldHideImmersiveOnQuickLaunch(this.this$0)) {
                    this.this$0.hideImmersiveForQuickLaunch("remoteAppOpenEnd");
                    break;
                }
                break;
            case 3:
                if (!this.this$0.spruceOccludeAnim && this.this$0.getShortcutWakePendingFirstSpruce()) {
                    this.this$0.shortcutWakePendingFirstSpruce = false;
                    KgdLogUtil.i("OplusKgdTransitionAnimationControllerImpl", "shortcutWakePendingFirstSpruce=false reason=timeout");
                    break;
                }
                break;
            default:
                if (this.this$0.immersiveHiddenByQuickLaunch && !this.this$0.remoteAppExitRunning) {
                    this.this$0.restoreImmersiveAfterQuickLaunch("openCancelledNoExit");
                    break;
                }
                break;
        }
    }
}
