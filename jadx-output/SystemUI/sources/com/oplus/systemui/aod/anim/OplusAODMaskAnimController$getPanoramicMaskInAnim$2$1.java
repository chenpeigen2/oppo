package com.oplus.systemui.aod.anim;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.View;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Object $mask;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusAODMaskAnimController$getPanoramicMaskInAnim$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                ((View) this.$mask).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                ((View) this.$mask).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                if (AODDisplayUtil.getInstance(((OplusAODMaskAnimController) this.$mask).getMContext()).getAodRealBlock() && ((Float) valueAnimator.getAnimatedValue()).floatValue() <= 0.85f && AodData.getInstance(((OplusAODMaskAnimController) this.$mask).getMContext()).mAodIsInShow) {
                    if (!SmoothTransitionController.Companion.getInstance(((OplusAODMaskAnimController) this.$mask).getMContext()).isSupportPanoramicAllDay || !AodData.getInstance(((OplusAODMaskAnimController) this.$mask).getMContext()).mAodOptionsMgr.isCurrentAodEnableTimeOpen() || CommonUtils.checkInDuration(((OplusAODMaskAnimController) this.$mask).getMContext())) {
                        AODDisplayUtil.getInstance(((OplusAODMaskAnimController) this.$mask).getMContext()).refreshRealPowerBlock(Boolean.FALSE, "panoramic-aod-show-off-while-dreaming");
                        break;
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->addPanoramicMaskOffWhileDreaming, showPowerBlockForTimeOpen");
                        break;
                    }
                }
                break;
        }
    }
}
