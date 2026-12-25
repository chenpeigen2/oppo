package com.oplus.systemui.keyguard;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKgdImmersiveThemeController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKgdImmersiveThemeController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKgdImmersiveThemeController oplusKgdImmersiveThemeController = this.f$0;
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        cOUISpringAnimation.setSpring(new COUISpringForce().setBounce(0.0f).setResponse(0.6f));
        cOUISpringAnimation.setMinimumVisibleChange(0.05f);
        OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1 oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1 = new OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1();
        oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1.this$0 = oplusKgdImmersiveThemeController;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1);
        OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2 oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2 = new OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2();
        oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2.this$0 = oplusKgdImmersiveThemeController;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2);
        return cOUISpringAnimation;
    }
}
