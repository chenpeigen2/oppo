package com.oplus.systemui.keyguard.anim;

import android.content.Intent;
import android.view.View;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.plugins.ActivityStarter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ boolean $animate;
    public /* synthetic */ boolean $animationBlurEnable;
    public /* synthetic */ float $cornerRadius;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl $oplusPanelKeyguardAnimControllerImpl;
    public /* synthetic */ float $radiusWeight;
    public /* synthetic */ View $view;
    public /* synthetic */ WidgetActivityStarter this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        View view = this.$view;
        float f = this.$cornerRadius;
        float f2 = this.$radiusWeight;
        boolean z = this.$animationBlurEnable;
        OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.$oplusPanelKeyguardAnimControllerImpl;
        WidgetActivityStarter widgetActivityStarter = this.this$0;
        boolean z2 = this.$animate;
        Intent intent = this.$intent;
        WidgetTransitionAnimatorController widgetTransitionAnimatorController = new WidgetTransitionAnimatorController(view, f, f2, z, oplusPanelKeyguardAnimControllerImpl);
        ActivityTransitionAnimator activityTransitionAnimator = widgetActivityStarter.activityTransitionAnimator;
        ActivityTransitionAnimator.Controller activityTransitionAnimator2 = widgetTransitionAnimatorController.getActivityTransitionAnimator();
        String str = intent.getPackage();
        WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0 widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0 = new WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0();
        widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0.f$0 = widgetActivityStarter;
        widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0.f$1 = intent;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.startIntentWithAnimation$default(activityTransitionAnimator, activityTransitionAnimator2, z2, str, false, widgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0, 24);
        return this.$animate;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean willRunAnimationOnKeyguard() {
        return this.$animate;
    }
}
