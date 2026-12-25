package com.android.systemui.statusbar.notification.mergeanimator;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusMergedAnimator$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ OplusMergedAnimator f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusMergedAnimator oplusMergedAnimator = this.f$0;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(OplusMergedAnimator.Companion.getPROGRESS_VALUE_HOLDER(), oplusMergedAnimator);
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(oplusMergedAnimator.bounce);
        cOUISpringForce.setResponse(oplusMergedAnimator.response);
        cOUISpringForce.setFinalPosition(oplusMergedAnimator.endValue);
        cOUISpringAnimation.setSpring(cOUISpringForce);
        cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
        cOUISpringAnimation.setStartValue(oplusMergedAnimator.startValue);
        OplusMergedAnimator$animation$2$1$2 oplusMergedAnimator$animation$2$1$2 = new OplusMergedAnimator$animation$2$1$2();
        oplusMergedAnimator$animation$2$1$2.this$0 = oplusMergedAnimator;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusMergedAnimator$animation$2$1$2);
        return cOUISpringAnimation;
    }
}
