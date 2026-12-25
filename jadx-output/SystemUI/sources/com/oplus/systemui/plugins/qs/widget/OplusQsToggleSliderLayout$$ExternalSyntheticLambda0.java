package com.oplus.systemui.plugins.qs.widget;

import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.editmodeswitch.IEditModeSwitcher;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;
import com.oplusos.systemui.common.olivelink.Spring;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusQsToggleSliderLayout$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusQsToggleSliderLayout f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusQsToggleSliderLayout oplusQsToggleSliderLayout = this.f$0;
        OplusQsToggleSliderLayout.Companion companion = OplusQsToggleSliderLayout.Companion;
        Spring springConfig = IEditModeSwitcher.Companion.getSpringConfig("enter_exit_edit_mode_main_transition");
        COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
        if (springConfig != null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(springConfig.bounce());
            cOUISpringForce.setResponse(springConfig.response());
            cOUISpringAnimation.setMinimumVisibleChange(0.00390625f);
            cOUISpringAnimation.setSpring(cOUISpringForce);
        }
        OplusQsToggleSliderLayout$springAnimation$2$1$2 oplusQsToggleSliderLayout$springAnimation$2$1$2 = new OplusQsToggleSliderLayout$springAnimation$2$1$2();
        oplusQsToggleSliderLayout$springAnimation$2$1$2.this$0 = oplusQsToggleSliderLayout;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addUpdateListener(oplusQsToggleSliderLayout$springAnimation$2$1$2);
        OplusQsToggleSliderLayout$springAnimation$2$1$3 oplusQsToggleSliderLayout$springAnimation$2$1$3 = new OplusQsToggleSliderLayout$springAnimation$2$1$3();
        oplusQsToggleSliderLayout$springAnimation$2$1$3.this$0 = oplusQsToggleSliderLayout;
        VarHandle.storeStoreFence();
        cOUISpringAnimation.addEndListener(oplusQsToggleSliderLayout$springAnimation$2$1$3);
        return cOUISpringAnimation;
    }
}
