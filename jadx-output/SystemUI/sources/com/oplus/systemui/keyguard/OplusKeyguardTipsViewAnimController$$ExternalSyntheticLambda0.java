package com.oplus.systemui.keyguard;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.keyguard.OplusKeyguardTipsViewAnimController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKeyguardTipsViewAnimController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardTipsViewAnimController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardTipsViewAnimController oplusKeyguardTipsViewAnimController = this.f$0;
        OplusKeyguardTipsViewAnimController.Companion companion = OplusKeyguardTipsViewAnimController.Companion;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.6f));
        cOUISpringAnimation.setMinimumVisibleChange(5.0f);
        OplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1 oplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1 = new OplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1();
        oplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1.this$0 = oplusKeyguardTipsViewAnimController;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusKeyguardTipsViewAnimController$immersiveAlphaAnimation$2$1$1);
        return cOUISpringAnimation;
    }
}
