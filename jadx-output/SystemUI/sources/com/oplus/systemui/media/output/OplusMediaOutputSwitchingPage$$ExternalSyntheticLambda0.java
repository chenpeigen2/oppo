package com.oplus.systemui.media.output;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaOutputSwitchingPage f$0;

    public /* synthetic */ OplusMediaOutputSwitchingPage$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        final OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.f$0;
        switch (i) {
            case 0:
                final String str = "fadeTransition";
                return new SpringTransition(str) { // from class: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$createSpringTransition$1
                    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
                    public final COUISpringAnimation createSpringAnimation() {
                        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                        COUISpringForce cOUISpringForce = new COUISpringForce();
                        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage2 = oplusMediaOutputSwitchingPage;
                        cOUISpringForce.setBounce(oplusMediaOutputSwitchingPage2.springConfig.bounce());
                        cOUISpringForce.setResponse(oplusMediaOutputSwitchingPage2.springConfig.response());
                        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                        cOUISpringAnimation.setSpring(cOUISpringForce);
                        cOUISpringAnimation.setStartVelocity(oplusMediaOutputSwitchingPage2.springConfig.velocity());
                        cOUISpringAnimation.setStartValue(0.0f);
                        return cOUISpringAnimation;
                    }
                };
            case 1:
                final String str2 = "moveTransition";
                return new SpringTransition(str2) { // from class: com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage$createSpringTransition$1
                    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
                    public final COUISpringAnimation createSpringAnimation() {
                        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                        COUISpringForce cOUISpringForce = new COUISpringForce();
                        OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage2 = oplusMediaOutputSwitchingPage;
                        cOUISpringForce.setBounce(oplusMediaOutputSwitchingPage2.springConfig.bounce());
                        cOUISpringForce.setResponse(oplusMediaOutputSwitchingPage2.springConfig.response());
                        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                        cOUISpringAnimation.setSpring(cOUISpringForce);
                        cOUISpringAnimation.setStartVelocity(oplusMediaOutputSwitchingPage2.springConfig.velocity());
                        cOUISpringAnimation.setStartValue(0.0f);
                        return cOUISpringAnimation;
                    }
                };
            case 2:
                return OplusMediaOutputSwitchingPage.m10270$r8$lambda$ld_uoW2ju5bU47ln_Vs9Btli6E(oplusMediaOutputSwitchingPage);
            default:
                return OplusMediaOutputSwitchingPage.$r8$lambda$FsBl7obA1d2sFLMmBYRZYs0DQTI(oplusMediaOutputSwitchingPage);
        }
    }
}
