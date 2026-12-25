package com.android.systemui.media.taptotransfer.receiver;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaTttChipControllerReceiver$animateViewIn$1 implements Runnable {
    public /* synthetic */ ViewGroup $iconContainerView;
    public /* synthetic */ float $translationYBy;
    public /* synthetic */ MediaTttChipControllerReceiver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.this$0;
        ViewGroup viewGroup = this.$iconContainerView;
        float f = this.$translationYBy * 0.15f;
        if (mediaTttChipControllerReceiver.bounceAnimator.isStarted()) {
            return;
        }
        float translationY = viewGroup.getTranslationY();
        ValueAnimator valueAnimator = mediaTttChipControllerReceiver.bounceAnimator;
        MediaTttChipControllerReceiver$addViewToBounceAnimation$1 mediaTttChipControllerReceiver$addViewToBounceAnimation$1 = new MediaTttChipControllerReceiver$addViewToBounceAnimation$1();
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$view = viewGroup;
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$prevTranslationY = translationY;
        mediaTttChipControllerReceiver$addViewToBounceAnimation$1.$translationYBy = f;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(mediaTttChipControllerReceiver$addViewToBounceAnimation$1);
        viewGroup.setAccessibilityLiveRegion(0);
        mediaTttChipControllerReceiver.bounceAnimator.start();
    }
}
