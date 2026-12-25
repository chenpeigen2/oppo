package com.oplus.systemui.aod.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$getPanoramicMaskInAnim$2$2 extends AnimatorListenerAdapter {
    public final /* synthetic */ View $mask;
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object $this_apply;
    public final /* synthetic */ OplusAODMaskAnimController this$0;

    public OplusAODMaskAnimController$getPanoramicMaskInAnim$2$2(View view, OplusAODMaskAnimController oplusAODMaskAnimController, ValueAnimator valueAnimator) {
        this.$mask = view;
        this.this$0 = oplusAODMaskAnimController;
        this.$this_apply = valueAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 1:
                if (this.this$0.interruptedMaskRollbackAnimator == animator) {
                    this.this$0.interruptedMaskRollbackAnimator = null;
                }
                String str = (String) this.$this_apply;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("interrupted AOD anim cancel, reason=", str, " ", "OplusAODMaskAnimController-->", "SystemUi--Aod");
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->startPanoramicMaskInAnim end");
                    break;
                }
                break;
            default:
                if (this.this$0.interruptedMaskRollbackAnimator == animator) {
                    this.$mask.setAlpha(0.0f);
                    this.this$0.interruptedMaskRollbackAnimator = null;
                    this.this$0.hideAodBlackViewImmediately("interruptedMaskRollbackEnd#" + ((String) this.$this_apply) + " ");
                    break;
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->ignore stale interrupted AOD mask rollback end");
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.$mask.setVisibility(0);
                ValueAnimator valueAnimator = (ValueAnimator) this.$this_apply;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(valueAnimator.getDuration(), "startPanoramicMaskInAnim start, duration:", "OplusAODMaskAnimController-->", "SystemUi--Aod");
                }
                AODDisplayUtil.getInstance(this.this$0.getMContext()).requestScreenState(1, 700, "AOD-mask-trigger-in-anim");
                break;
            default:
                if (this.this$0.interruptedMaskRollbackAnimator == animator) {
                    this.$mask.setVisibility(0);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->interrupted onAnimationStart ~");
                        break;
                    }
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->ignore stale interrupted AOD mask rollback end");
                    break;
                }
                break;
        }
    }

    public OplusAODMaskAnimController$getPanoramicMaskInAnim$2$2(OplusAODMaskAnimController oplusAODMaskAnimController, View view, String str) {
        this.this$0 = oplusAODMaskAnimController;
        this.$mask = view;
        this.$this_apply = str;
    }
}
