package com.oplus.systemui.aod.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$addPanoramicMaskOffWhileDreaming$3 implements Animator.AnimatorPauseListener {
    public /* synthetic */ View $mask;
    public /* synthetic */ ValueAnimator $maskOutAnimator;

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        View view = this.$mask;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("addPanoramicMaskOffWhileDreaming, Mask out onAnimationPause alpha:", view.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
        }
        this.$maskOutAnimator.setCurrentPlayTime(0L);
        this.$mask.setAlpha(1.0f);
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.$mask;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("addPanoramicMaskOffWhileDreaming, onAnimationResume:", view.getAlpha(), "OplusAODMaskAnimController-->", "SystemUi--Aod");
        }
    }
}
