package com.oplus.systemui.panelanimation;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanelAnimationExImpl$PanelExpandedFraction$fractionAnimation$1$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelAnimationExImpl.PanelExpandedFraction this$0;

    public /* synthetic */ OplusPanelAnimationExImpl$PanelExpandedFraction$fractionAnimation$1$1(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.setRawFraction(f);
                break;
            default:
                OplusPanelAnimationExImpl.PanelExpandedFraction panelExpandedFraction = this.this$0;
                panelExpandedFraction.setBlurFraction(OplusPanelAnimationExImpl.PanelExpandedFraction.access$getBlurFraction(panelExpandedFraction, f));
                break;
        }
    }
}
