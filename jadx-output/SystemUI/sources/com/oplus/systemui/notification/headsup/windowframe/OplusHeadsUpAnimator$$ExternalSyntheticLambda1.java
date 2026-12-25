package com.oplus.systemui.notification.headsup.windowframe;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusHeadsUpAnimator$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OplusHeadsUpAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusHeadsUpAnimator oplusHeadsUpAnimator = this.f$0;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.3f).setResponse(0.5f));
        cOUISpringAnimation.setMinimumVisibleChange(1.0f);
        OplusHeadsUpAnimator$springAnimation$2$1$1 oplusHeadsUpAnimator$springAnimation$2$1$1 = new OplusHeadsUpAnimator$springAnimation$2$1$1();
        oplusHeadsUpAnimator$springAnimation$2$1$1.this$0 = oplusHeadsUpAnimator;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusHeadsUpAnimator$springAnimation$2$1$1);
        return cOUISpringAnimation;
    }
}
