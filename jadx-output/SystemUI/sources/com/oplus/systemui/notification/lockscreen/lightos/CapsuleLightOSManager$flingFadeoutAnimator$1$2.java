package com.oplus.systemui.notification.lockscreen.lightos;

import android.util.Log;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleLightOSManager$flingFadeoutAnimator$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ CapsuleLightOSManager this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        CapsuleLightOSManager capsuleLightOSManager = this.this$0;
        capsuleLightOSManager.stackStartAppearProgress = capsuleLightOSManager.capsuleProgress;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("flingFadeoutAnimator: EndValue=", f, ", stackStartAppearProgress:", capsuleLightOSManager.stackStartAppearProgress, "CapsuleListOSManager-->"));
        }
    }
}
