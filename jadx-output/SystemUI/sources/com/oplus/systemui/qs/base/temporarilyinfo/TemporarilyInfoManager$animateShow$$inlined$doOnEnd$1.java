package com.oplus.systemui.qs.base.temporarilyinfo;

import android.animation.Animator;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TemporarilyInfoManager$animateShow$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ TemporarilyInfoView $localShownTextView$inlined;
    public /* synthetic */ TemporarilyInfoManager this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws NoSuchFieldException {
        TemporarilyInfoView temporarilyInfoView = this.$localShownTextView$inlined;
        if (temporarilyInfoView != null) {
            TemporarilyInfoManager.resetTemporarilyInfoView(temporarilyInfoView);
            LogUtil.i$default(LogUtil.TAG_QS, "TemporarilyInfoManager", "[animateShow] remove " + temporarilyInfoView, null, 8);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
