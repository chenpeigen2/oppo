package com.oplus.systemui.statusbar.phone;

import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScrimGlobalThemeTransitionHelper$buildTransition$1$3 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ViewGroup $scrimParent;
    public /* synthetic */ ScrimGlobalThemeTransitionHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "ScrimGlobalThemeTransitionHelper", "updateEditMode() transition End", null, 8);
        ViewGroup viewGroup = this.$scrimParent;
        ScrimGlobalThemeTransitionHelper scrimGlobalThemeTransitionHelper = this.this$0;
        viewGroup.removeView(scrimGlobalThemeTransitionHelper.cloneScrimView);
        scrimGlobalThemeTransitionHelper.cloneScrimView = null;
        if (z) {
            return;
        }
        scrimGlobalThemeTransitionHelper.curTransitionProgress = 0.0f;
    }
}
