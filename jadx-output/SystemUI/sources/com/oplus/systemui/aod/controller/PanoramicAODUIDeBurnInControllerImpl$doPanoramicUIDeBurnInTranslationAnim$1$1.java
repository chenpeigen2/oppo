package com.oplus.systemui.aod.controller;

import android.animation.ValueAnimator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.ui.view.SharedNotificationContainer;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanoramicAODUIDeBurnInControllerImpl$doPanoramicUIDeBurnInTranslationAnim$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $endTranslationY;
    public /* synthetic */ float $startTranslationY;
    public /* synthetic */ PanoramicAODUIDeBurnInControllerImpl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = this.$startTranslationY;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.$endTranslationY, f, animatedFraction, f);
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.this$0.oplusKeyguardStyleClockLayout;
        if (customOplusKeyguardStyleClock != null) {
            customOplusKeyguardStyleClock.setTranslationY(fM);
        }
        SharedNotificationContainer sharedNotificationContainer = this.this$0.notificationContainer;
        if (sharedNotificationContainer != null) {
            sharedNotificationContainer.setTranslationY(fM);
        }
        ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get()).notifyPanoramicUiDeBurnInTranslationY(fM);
        this.this$0.notifyLiveClockMirrorRedraw();
        float f2 = (-1.0f) * fM;
        this.this$0.setDeepSceneTranslationY(f2);
        this.this$0.deepSceneContainerTranslationY = f2;
    }
}
