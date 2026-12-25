package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ RemoteAnimationTarget[] $apps$inlined;
    public /* synthetic */ IRemoteAnimationFinishedCallback $finishedCallback$inlined;
    public /* synthetic */ SurfaceControl $mainLeash$inlined;
    public /* synthetic */ boolean $oneShotAnim$inlined;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->onEnd");
        }
        this.$finishedCallback$inlined.onAnimationFinished();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ComponentName componentName;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (!this.$oneShotAnim$inlined) {
            for (RemoteAnimationTarget remoteAnimationTarget : this.$apps$inlined) {
                if (OplusKeyguardUnlockAnimationControllerExImpl.Companion.isFlexibleFreeform(remoteAnimationTarget.taskInfo)) {
                    transaction.setVisibility(remoteAnimationTarget.leash, false);
                }
                if (remoteAnimationTarget.isTranslucent) {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sb = new StringBuilder("OplusKeyguardAppearAnimControllerImpl-->");
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        sb.append("isTranslucent and setMetadata, pkg=" + ((runningTaskInfo == null || (componentName = runningTaskInfo.baseActivity) == null) ? null : componentName.getPackageName()));
                        Log.d("SystemUi--Keyguard", sb.toString());
                    }
                    transaction.setMetadata(remoteAnimationTarget.leash, 104, 1);
                }
            }
        }
        this.this$0.submitMerged(transaction, this.$mainLeash$inlined);
    }
}
