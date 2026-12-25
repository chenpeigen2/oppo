package com.oplus.systemui.keyguard.anim;

import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1 implements Runnable {
    public /* synthetic */ RemoteAnimationTarget[] $apps;
    public /* synthetic */ SurfaceControl $mainLeash;
    public /* synthetic */ long $oneShotCutDelayMs;
    public /* synthetic */ RemoteAnimationTarget[] $wallpapers;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner this$0;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl this$1;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.cancelled) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->oneShotAnim clearAlpha skipped, cancelled");
                return;
            }
            return;
        }
        long j = this.$oneShotCutDelayMs;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(j, "playPanoramicRemoteAnimation: oneShotAnim clearAlpha applied, delayMs=", "OplusKeyguardAppearAnimControllerImpl-->", "SystemUi--Keyguard");
        }
        ((OplusKgdMaskInteractor) this.this$1.oplusKgdMaskInteractor.get()).updateMaskState(OplusKgdMaskInteractor.MaskState.PANORAMIC, "appear", false);
        SmoothTransitionController.Companion.getInstance(this.this$1.context).setPowerOffUiStateFromRemoteTransition();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner panoramicAodAppearAnimRunner = this.this$0;
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.$apps;
        RemoteAnimationTarget[] remoteAnimationTargetArr2 = this.$wallpapers;
        SurfaceControl surfaceControl = this.$mainLeash;
        panoramicAodAppearAnimRunner.applyOneShotLeashAlpha(transaction, remoteAnimationTargetArr, remoteAnimationTargetArr2);
        panoramicAodAppearAnimRunner.submitMerged(transaction, surfaceControl);
    }
}
