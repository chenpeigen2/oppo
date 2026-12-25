package com.oplus.systemui.aod.anim;

import android.animation.Animator;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$addNoneLocalHBMPanoramicMaskDimmingAnimation$2 implements Animator.AnimatorPauseListener {
    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in non-local-hbm-panoramic onAnimationPause");
        }
    }

    @Override // android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODMaskAnimController-->mask dimming in non-local-hbm-panoramic onAnimationResume");
        }
    }
}
