package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchBaseContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchBaseContainer$startGestureAnim$1$1 implements Runnable {
    public /* synthetic */ EffectiveAnimationView $it;
    public /* synthetic */ QuickLaunchBaseContainer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        QuickLaunchBaseContainer quickLaunchBaseContainer = this.this$0;
        QuickLaunchBaseContainer.Companion companion = QuickLaunchBaseContainer.Companion;
        quickLaunchBaseContainer.stopGestureAnim();
        this.$it.setVisibility(0);
        this.$it.playAnimation();
    }
}
