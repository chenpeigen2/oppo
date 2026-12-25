package com.oplus.systemui.keyguard;

import android.util.Log;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardTipsViewAnimController$immersiveAlphaEndListenser$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusKeyguardTipsViewAnimController this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardTipsViewAnimController-->".concat("immersiveAlphaEndListenser onAnimationEnd: isCanceled=" + z + ",currValue=" + f));
        }
        this.this$0.getImmersiveAlphaAnimation().removeEndListener(this);
    }
}
