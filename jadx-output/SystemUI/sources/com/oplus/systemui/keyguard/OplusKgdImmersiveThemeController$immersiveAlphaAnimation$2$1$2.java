package com.oplus.systemui.keyguard;

import android.util.Log;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveThemeController$immersiveAlphaAnimation$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusKgdImmersiveThemeController this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        OplusKgdImmersiveThemeController oplusKgdImmersiveThemeController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdImmersiveThemeController-->".concat("onAnimationEnd: isCanceled=" + z + ",currValue=" + f));
        }
        if (z) {
            return;
        }
        if (f == 1.0f && !((DefaultKeyguardInSettingsObserver) oplusKgdImmersiveThemeController.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            oplusKgdImmersiveThemeController.enterImmersiveDirectly("immersiveAnimEnd");
        } else {
            if (f != 0.0f || ((DefaultKeyguardInSettingsObserver) oplusKgdImmersiveThemeController.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
                return;
            }
            oplusKgdImmersiveThemeController.exitImmersiveDirectly("immersiveAnimEnd");
        }
    }
}
