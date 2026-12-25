package com.oplus.systemui.plugins.qs.animator;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QSPanelExpandFraction$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSPanelExpandFraction f$0;

    public /* synthetic */ QSPanelExpandFraction$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QSPanelExpandFraction qSPanelExpandFraction = this.f$0;
        switch (i) {
            case 0:
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                cOUISpringAnimation.setSpring(new COUISpringForce().setDampingRatio(1.0f));
                cOUISpringAnimation.setStartValue(0.0f);
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                ref$FloatRef.element = qSPanelExpandFraction.maxFastResponse;
                QSPanelExpandFraction$fractionAnimation$2$1$1 qSPanelExpandFraction$fractionAnimation$2$1$1 = new QSPanelExpandFraction$fractionAnimation$2$1$1(0);
                qSPanelExpandFraction$fractionAnimation$2$1$1.this$0 = qSPanelExpandFraction;
                qSPanelExpandFraction$fractionAnimation$2$1$1.$lastResponse = ref$FloatRef;
                qSPanelExpandFraction$fractionAnimation$2$1$1.$this_apply = cOUISpringAnimation;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addUpdateListener(qSPanelExpandFraction$fractionAnimation$2$1$1);
                QSPanelExpandFraction$fractionAnimation$2$1$2 qSPanelExpandFraction$fractionAnimation$2$1$2 = new QSPanelExpandFraction$fractionAnimation$2$1$2(0);
                qSPanelExpandFraction$fractionAnimation$2$1$2.this$0 = qSPanelExpandFraction;
                qSPanelExpandFraction$fractionAnimation$2$1$2.$lastResponse = ref$FloatRef;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addEndListener(qSPanelExpandFraction$fractionAnimation$2$1$2);
                return cOUISpringAnimation;
            default:
                COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
                cOUISpringAnimation2.setSpring(new COUISpringForce().setDampingRatio(1.0f));
                cOUISpringAnimation2.getSpring().setResponse(0.35f);
                cOUISpringAnimation2.setStartValue(0.0f);
                cOUISpringAnimation2.setMinimumVisibleChange(0.001f);
                Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                ref$FloatRef2.element = qSPanelExpandFraction.maxFastBlurResponse;
                QSPanelExpandFraction$fractionAnimation$2$1$1 qSPanelExpandFraction$fractionAnimation$2$1$12 = new QSPanelExpandFraction$fractionAnimation$2$1$1(1);
                qSPanelExpandFraction$fractionAnimation$2$1$12.this$0 = qSPanelExpandFraction;
                qSPanelExpandFraction$fractionAnimation$2$1$12.$lastResponse = ref$FloatRef2;
                qSPanelExpandFraction$fractionAnimation$2$1$12.$this_apply = cOUISpringAnimation2;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addUpdateListener(qSPanelExpandFraction$fractionAnimation$2$1$12);
                QSPanelExpandFraction$fractionAnimation$2$1$2 qSPanelExpandFraction$fractionAnimation$2$1$22 = new QSPanelExpandFraction$fractionAnimation$2$1$2(1);
                qSPanelExpandFraction$fractionAnimation$2$1$22.this$0 = qSPanelExpandFraction;
                qSPanelExpandFraction$fractionAnimation$2$1$22.$lastResponse = ref$FloatRef2;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addEndListener(qSPanelExpandFraction$fractionAnimation$2$1$22);
                return cOUISpringAnimation2;
        }
    }
}
