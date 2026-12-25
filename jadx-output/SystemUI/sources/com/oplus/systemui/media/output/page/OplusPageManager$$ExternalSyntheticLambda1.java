package com.oplus.systemui.media.output.page;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPageManager$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusPageManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                final OplusPageManager oplusPageManager = (OplusPageManager) obj;
                return new SpringTransition() { // from class: com.oplus.systemui.media.output.page.OplusPageManager$createSpringTransition$1
                    {
                        super("view_change");
                    }

                    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
                    public final COUISpringAnimation createSpringAnimation() {
                        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                        COUISpringForce cOUISpringForce = new COUISpringForce();
                        OplusPageManager oplusPageManager2 = oplusPageManager;
                        cOUISpringForce.setBounce(oplusPageManager2.springConfig.bounce());
                        cOUISpringForce.setResponse(oplusPageManager2.springConfig.response());
                        cOUISpringAnimation.setMinimumVisibleChange(0.002f);
                        cOUISpringAnimation.setSpring(cOUISpringForce);
                        cOUISpringAnimation.setStartVelocity(oplusPageManager2.springConfig.velocity());
                        cOUISpringAnimation.setStartValue(0.0f);
                        return cOUISpringAnimation;
                    }
                };
            case 1:
                return OplusPageManager.$r8$lambda$o7hmY2DheLOKtMgDsnTQdj2IGtg((OplusPageManager) obj);
            case 2:
                return OplusPageManager.$r8$lambda$BZ6bBcJahd7Bw6BYJsDIVVB0GZw((OplusPageManager) obj);
            default:
                ((OplusPageManager$$ExternalSyntheticLambda4) obj).invoke();
                return Unit.INSTANCE;
        }
    }
}
