package com.oplus.systemui.statusbar.notification.row;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusExpandableViewExImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OplusExpandableViewExImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusExpandableViewExImpl oplusExpandableViewExImpl = this.f$0;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setStiffness(750.0f).setDampingRatio(1.0f).setBounce(0.0f).setResponse(0.25f));
        cOUISpringAnimation.setMinimumVisibleChange(0.01f);
        cOUISpringAnimation.setStartValue(1.0f);
        OplusExpandableViewExImpl$touchScaleAnimator$2$1$1 oplusExpandableViewExImpl$touchScaleAnimator$2$1$1 = new OplusExpandableViewExImpl$touchScaleAnimator$2$1$1();
        oplusExpandableViewExImpl$touchScaleAnimator$2$1$1.this$0 = oplusExpandableViewExImpl;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusExpandableViewExImpl$touchScaleAnimator$2$1$1);
        OplusExpandableViewExImpl$touchScaleAnimator$2$1$2 oplusExpandableViewExImpl$touchScaleAnimator$2$1$2 = new OplusExpandableViewExImpl$touchScaleAnimator$2$1$2();
        oplusExpandableViewExImpl$touchScaleAnimator$2$1$2.$this_apply = cOUISpringAnimation;
        oplusExpandableViewExImpl$touchScaleAnimator$2$1$2.this$0 = oplusExpandableViewExImpl;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusExpandableViewExImpl$touchScaleAnimator$2$1$2);
        return cOUISpringAnimation;
    }
}
