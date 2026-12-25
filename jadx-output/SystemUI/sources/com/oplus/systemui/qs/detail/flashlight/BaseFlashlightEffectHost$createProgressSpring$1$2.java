package com.oplus.systemui.qs.detail.flashlight;

import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseFlashlightEffectHost$createProgressSpring$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public static final BaseFlashlightEffectHost$createProgressSpring$1$2 INSTANCE = new BaseFlashlightEffectHost$createProgressSpring$1$2();

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("springAnim end. value=", f, "FlashlightEffectHost-->", "SystemUi--QuickSettings");
        }
    }
}
