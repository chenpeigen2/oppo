package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusStackStateAnimatorEx {
    public void applyAnimFilterAdditional(long j, AnimationFilter animationFilter) {
    }

    public boolean applyWithoutAnimation(ExpandableView expandableView, ExpandableViewState expandableViewState) {
        return false;
    }

    public long calculateChildAnimationDelayEx(long j, long j2, ExpandableView expandableView, ExpandableViewState expandableViewState, int i) {
        return j;
    }

    public long calculateChildAnimationDelayForStacked(int i, ExpandableViewState expandableViewState, NotificationStackScrollLayout notificationStackScrollLayout) {
        return 0L;
    }

    public void handleRemoveTransientContainer(NotificationStackScrollLayout notificationStackScrollLayout, ExpandableView expandableView, ArrayList<ExpandableView> arrayList) {
    }

    public void initAnimationCustomInterpolator(ExpandableView expandableView, AnimationProperties animationProperties, long j, NotificationStackScrollLayout notificationStackScrollLayout) {
    }

    public void recordExpansionAnimState(ArrayList<NotificationStackScrollLayout.AnimationEvent> arrayList) {
    }
}
