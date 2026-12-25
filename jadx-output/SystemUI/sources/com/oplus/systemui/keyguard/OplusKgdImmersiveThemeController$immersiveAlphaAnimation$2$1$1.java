package com.oplus.systemui.keyguard;

import android.view.View;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.base.OplusKeyguardCtrl;
import com.android.systemui.DependencyEx;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.uiengine.KeyguardEngineContainerController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusKgdImmersiveThemeController this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View exactLockView;
        OplusKgdImmersiveThemeController oplusKgdImmersiveThemeController = this.this$0;
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (((DefaultKeyguardInSettingsObserver) oplusKgdImmersiveThemeController.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            return;
        }
        oplusKgdImmersiveThemeController.setClockAlpha(f);
        OplusKeyguardCtrl oplusKeyguardCtrl = ((KeyguardEngineContainerController) oplusKgdImmersiveThemeController.keyguardEngineContainerController.get()).getOplusKeyguardCtrl();
        if (oplusKeyguardCtrl != null && (exactLockView = oplusKeyguardCtrl.getExactLockView()) != null) {
            exactLockView.setAlpha(1.0f - f);
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusPictorialEngineController().updateKeyguardSlideAndEngineAlpha(1.0f - f);
    }
}
