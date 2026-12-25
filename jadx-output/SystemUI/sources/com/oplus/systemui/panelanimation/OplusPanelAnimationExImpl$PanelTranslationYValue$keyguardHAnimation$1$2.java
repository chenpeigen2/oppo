package com.oplus.systemui.panelanimation;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPanelAnimationExImpl$PanelTranslationYValue$keyguardHAnimation$1$2 implements DynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelAnimationExImpl.PanelTranslationYValue this$0;

    public /* synthetic */ OplusPanelAnimationExImpl$PanelTranslationYValue$keyguardHAnimation$1$2(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("keyguardHAnimation onAnimationEnd, value=", f, "PanelAnimationEx-->", "SystemUi--Notification");
                }
                this.this$0.setMblock(null);
                this.this$0.isExpandAnimationRunning = false;
                break;
            default:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("translationYAnimation onAnimationEnd, value=", f, "PanelAnimationEx-->", "SystemUi--Notification");
                }
                this.this$0.isExpandAnimationRunning = false;
                break;
        }
    }
}
