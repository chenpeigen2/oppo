package com.oplus.systemui.keyguard.watcher;

import com.oplus.systemui.keyguard.view.OplusKgdImmersiveLockMaskView;
import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$replaceAOD$applyMask$1 implements Runnable {
    public /* synthetic */ Float $lockMaskRatio;
    public /* synthetic */ float $maskRatio;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        OplusKgdImmersiveLockMaskView oplusKgdImmersiveLockMaskView = (OplusKgdImmersiveLockMaskView) this.this$0.oplusKgdImmersiveLockMaskView.get();
        boolean z = oplusKgdImmersiveLockMaskView.screenshotOverlayActive;
        if (!this.this$0.isImmersiveSurfaceCovering()) {
            KgdLogUtil.i("OplusKgdImmersiveController", "replaceAOD defer mask until immersive covering");
            oplusKgdImmersiveLockMaskView.updateBlackMaskAlpha(0.0f);
            return;
        }
        if (this.this$0.immersiveRenderMode == OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW && (num = this.this$0.currentImmersiveType) != null && num.intValue() == 2) {
            this.this$0.setMusicBlackMaskRatio(this.$maskRatio);
        } else {
            ((OplusKgdImmersiveMaskView) this.this$0.oplusKgdImmersiveMaskView.get()).setBlackMaskRatio(this.$maskRatio);
        }
        if (z) {
            oplusKgdImmersiveLockMaskView.updateBlackMaskAlpha(0.0f);
            return;
        }
        Float f = this.$lockMaskRatio;
        if (f != null) {
            oplusKgdImmersiveLockMaskView.updateBlackMaskAlpha(f.floatValue());
        } else {
            oplusKgdImmersiveLockMaskView.updateBlackMaskAlpha(this.$maskRatio);
        }
    }
}
