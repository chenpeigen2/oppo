package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.animation.Animator;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchBaseContainer$startLongPressAnim$2 implements Animator.AnimatorListener {
    public /* synthetic */ QuickLaunchContainer this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        QuickLaunchContainer quickLaunchContainer = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("startLongPressAnim - onAnimationEnd, isTouchDownOrMove=", ", isFastGlided=", "QuickLaunchContainer-->", quickLaunchContainer.getTouchDownOrMove(), quickLaunchContainer.isFastGlided));
        }
        if (this.this$0.getTouchDownOrMove()) {
            this.this$0.triggerQuickLaunch();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
