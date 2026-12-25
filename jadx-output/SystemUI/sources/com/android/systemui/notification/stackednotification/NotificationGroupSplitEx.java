package com.android.systemui.notification.stackednotification;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.OplusPhysicsInterpolator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotificationGroupSplitEx {
    public static final Companion Companion = new Companion();
    public static final String KEY_GROUPED_NOTIFICATION_EXPANDING = "key_grouped_notification_expanding";
    public int expandRowIndex;
    public long maxDelay;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExpansionFinishedState {
        public final boolean expectedFinishExpansionState;
        public final boolean hasGroupExpansionAnim;

        public ExpansionFinishedState(boolean z, boolean z2) {
            this.hasGroupExpansionAnim = z;
            this.expectedFinishExpansionState = z2;
        }

        public final ExpansionFinishedState copy(boolean z, boolean z2) {
            return new ExpansionFinishedState(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExpansionFinishedState)) {
                return false;
            }
            ExpansionFinishedState expansionFinishedState = (ExpansionFinishedState) obj;
            return this.hasGroupExpansionAnim == expansionFinishedState.hasGroupExpansionAnim && this.expectedFinishExpansionState == expansionFinishedState.expectedFinishExpansionState;
        }

        public final boolean getExpectedFinishExpansionState() {
            return this.expectedFinishExpansionState;
        }

        public final boolean getHasGroupExpansionAnim() {
            return this.hasGroupExpansionAnim;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.expectedFinishExpansionState) + (Boolean.hashCode(this.hasGroupExpansionAnim) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("ExpansionFinishedState(hasGroupExpansionAnim=", ", expectedFinishExpansionState=", ")", this.hasGroupExpansionAnim, this.expectedFinishExpansionState);
        }
    }

    public void bind(StackStateAnimator stackStateAnimator, NotificationStackScrollLayout notificationStackScrollLayout) {
    }

    public long getExpandGroupMaxDelay(ExpandableView expandableView) {
        return 0L;
    }

    public AnimationFilter getFilter() {
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        animationFilter.animateScale();
        return animationFilter;
    }

    public void initGroupChildCustomAnimType(ExpandableNotificationRow expandableNotificationRow, AnimationProperties animationProperties, int i) {
    }

    public void initGroupChildCustomDelay(ExpandableView expandableView, AnimationProperties animationProperties, int i) {
    }

    public void notificationGroupExpansionInterpolator(AnimationProperties animationProperties, boolean z, boolean z2, OplusPhysicsInterpolator oplusPhysicsInterpolator) {
    }

    public void onChildrenExpanded(boolean z, ExpandableNotificationRow expandableNotificationRow) {
    }

    public void recordExpansionAnimState(ArrayList<NotificationStackScrollLayout.AnimationEvent> arrayList) {
    }
}
