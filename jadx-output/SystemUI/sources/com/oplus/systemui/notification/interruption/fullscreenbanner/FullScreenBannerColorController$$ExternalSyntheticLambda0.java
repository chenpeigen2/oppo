package com.oplus.systemui.notification.interruption.fullscreenbanner;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.notification.blur.NotificationBlurMixColorParams;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FullScreenBannerColorController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FullScreenBannerColorController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FullScreenBannerColorController fullScreenBannerColorController = this.f$0;
        Spring springResolveHeadsUpTransitionSpring = NotificationBlurMixColorParams.INSTANCE.resolveHeadsUpTransitionSpring();
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(springResolveHeadsUpTransitionSpring.bounce()).setResponse(springResolveHeadsUpTransitionSpring.response()));
        cOUISpringAnimation.setMinimumVisibleChange(0.01f);
        cOUISpringAnimation.setStartValue(0.0f);
        FullScreenBannerColorController$springAnimation$2$1$1 fullScreenBannerColorController$springAnimation$2$1$1 = new FullScreenBannerColorController$springAnimation$2$1$1();
        fullScreenBannerColorController$springAnimation$2$1$1.this$0 = fullScreenBannerColorController;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(fullScreenBannerColorController$springAnimation$2$1$1);
        FullScreenBannerColorController$springAnimation$2$1$2 fullScreenBannerColorController$springAnimation$2$1$2 = new FullScreenBannerColorController$springAnimation$2$1$2();
        fullScreenBannerColorController$springAnimation$2$1$2.this$0 = fullScreenBannerColorController;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(fullScreenBannerColorController$springAnimation$2$1$2);
        return cOUISpringAnimation;
    }
}
