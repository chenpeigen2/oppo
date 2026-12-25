package com.oplus.systemui.separate.event;

import android.content.Context;
import android.graphics.PointF;
import com.android.systemui.R;
import com.oplus.systemui.separate.OplusPanelViewPagerController;
import com.oplus.systemui.separate.event.OplusAxisSwipeDetector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAxisSwipeDetector$yScroll$1 implements OplusAxisSwipeDetector.ScrollCondition {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusAxisSwipeDetector this$0;

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public final boolean canStartScroll(PointF pointF) {
        return Float.compare(pointF.y, this.this$0.touchSlop) >= 0;
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public float getOverScrollMaxDisplacement() {
        return 0.0f;
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public float getScrollNextFlingMinDisplacement() {
        return this.$context.getResources().getDimensionPixelSize(R.dimen.qs_noti_min_fling_displacement);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public float getScrollNextFlingMinVelocity() {
        return this.$context.getResources().getDimensionPixelSize(R.dimen.qs_noti_min_fling_velocity);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public float getScrollNextMinDisplacement() {
        return ((OplusPanelViewPagerController) this.this$0.scrollListener).isKeyguardVisible$1() ? this.$context.getResources().getDimensionPixelSize(R.dimen.threshold_for_seperateqs_appearance) : OplusSwipeDetector.Companion.getQS_EXPAND_MIN_DISPLACEMENT();
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public final boolean isHotArea(PointF pointF) {
        return this.this$0.scrollListener.isInScrollYHotZone(pointF);
    }
}
