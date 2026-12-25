package com.oplus.systemui.qs.slider.temporarilytips;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTemporarilyTipsManager$showElement$1$1 implements Runnable {
    public /* synthetic */ TextView $textView;
    public /* synthetic */ OplusQsDetailTemporarilyTipsManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQsDetailTemporarilyTipsManager oplusQsDetailTemporarilyTipsManager = this.this$0;
        TextView textView = this.$textView;
        OplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0 oplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0 = new OplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0();
        oplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0.f$0 = oplusQsDetailTemporarilyTipsManager;
        VarHandle.storeStoreFence();
        oplusQsDetailTemporarilyTipsManager.fadeInAnimator.removeAllUpdateListeners();
        oplusQsDetailTemporarilyTipsManager.fadeInAnimator.removeAllListeners();
        oplusQsDetailTemporarilyTipsManager.fadeOutAnimator.removeAllUpdateListeners();
        oplusQsDetailTemporarilyTipsManager.fadeOutAnimator.removeAllListeners();
        ValueAnimator valueAnimator = oplusQsDetailTemporarilyTipsManager.fadeOutAnimator;
        OplusQsDetailTemporarilyTipsManager$animateHide$1 oplusQsDetailTemporarilyTipsManager$animateHide$1 = new OplusQsDetailTemporarilyTipsManager$animateHide$1(0);
        oplusQsDetailTemporarilyTipsManager$animateHide$1.this$0 = oplusQsDetailTemporarilyTipsManager;
        oplusQsDetailTemporarilyTipsManager$animateHide$1.$targetTextView = textView;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(oplusQsDetailTemporarilyTipsManager$animateHide$1);
        ValueAnimator valueAnimator2 = oplusQsDetailTemporarilyTipsManager.fadeOutAnimator;
        OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1 oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1 = new OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(0);
        oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1.this$0 = oplusQsDetailTemporarilyTipsManager;
        oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1.$onEnd$inlined = oplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        valueAnimator2.addListener(oplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1);
        oplusQsDetailTemporarilyTipsManager.fadeOutAnimator.start();
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQsDetailTemporarilyTipsManager", "animateHide " + textView + " start", null, 8);
    }
}
