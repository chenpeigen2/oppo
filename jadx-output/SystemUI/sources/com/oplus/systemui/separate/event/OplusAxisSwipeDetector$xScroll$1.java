package com.oplus.systemui.separate.event;

import android.content.Context;
import android.graphics.PointF;
import com.android.systemui.R;
import com.oplus.systemui.separate.event.OplusAxisSwipeDetector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAxisSwipeDetector$xScroll$1 implements OplusAxisSwipeDetector.ScrollCondition {
    public /* synthetic */ Context $context;
    public /* synthetic */ OplusAxisSwipeDetector this$0;

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public final boolean canStartScroll(PointF pointF) {
        return Float.compare(Math.abs(pointF.x), this.this$0.getInSensitiveTouchSlop()) >= 0;
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public float getOverScrollMaxDisplacement() {
        return OplusSwipeDetector.Companion.getMAX_DISPLACEMENT_SCALE_FOR_OVERSCROLL() * this.this$0.getScreenWidth();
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
        return this.$context.getResources().getDimensionPixelSize(R.dimen.qs_noti_scrolltonext_min_displacement);
    }

    @Override // com.oplus.systemui.separate.event.OplusAxisSwipeDetector.ScrollCondition
    public final boolean isHotArea(PointF pointF) {
        return this.this$0.scrollListener.isInScrollXHotZone(pointF);
    }
}
