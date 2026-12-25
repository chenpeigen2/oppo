package com.coui.appcompat.segmentbutton;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.log.COUILog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUISegmentButtonLayout$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUISegmentButtonLayout f$0;

    public /* synthetic */ COUISegmentButtonLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        COUISegmentButtonLayout cOUISegmentButtonLayout = this.f$0;
        switch (i) {
            case 0:
                COUISegmentButtonLayout.m8931$r8$lambda$mBimvBj3kSBoqE_TFFrl7Pt4M(cOUISegmentButtonLayout, f);
                break;
            case 1:
                cOUISegmentButtonLayout.mIndicatorWidth = f;
                if (COUISegmentButtonLayout.COUI_DEBUG) {
                    COUILog.d("COUISegmentButtonLayout", "update width: " + cOUISegmentButtonLayout.mIndicatorWidth);
                }
                cOUISegmentButtonLayout.updateIndicatorRect();
                break;
            case 2:
                boolean z = COUISegmentButtonLayout.COUI_DEBUG;
                cOUISegmentButtonLayout.mIndicatorHeight = Math.abs(f);
                cOUISegmentButtonLayout.updateIndicatorRect();
                break;
            default:
                cOUISegmentButtonLayout.mIndicatorCenterX = f;
                cOUISegmentButtonLayout.updateIndicatorRect();
                break;
        }
    }
}
