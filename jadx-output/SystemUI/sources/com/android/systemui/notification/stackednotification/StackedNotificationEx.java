package com.android.systemui.notification.stackednotification;

import android.view.View;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import java.util.List;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StackedNotificationEx {
    public static final Companion Companion = new Companion();
    private final StateFlow isAnyNotificationVisibleForClock = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public void applyOverlayInfo(AnimationProperties animationProperties) {
    }

    public void clearNotificationStackedState(ExpandableView expandableView) {
    }

    public boolean disallowSwipeExpandableView(View view) {
        return false;
    }

    public AnimationFilter getFilter() {
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        animationFilter.animateHideSensitive = true;
        animationFilter.animateHeight = true;
        animationFilter.animateTopInset = true;
        animationFilter.animateY = true;
        animationFilter.animateZ = true;
        animationFilter.animateScale();
        animationFilter.hasDelays = true;
        return animationFilter;
    }

    public StateFlow isAnyNotificationVisibleForClock() {
        return this.isAnyNotificationVisibleForClock;
    }

    public final boolean isKgNotificationSummary(ExpandableView expandableView) {
        return isKgNotificationSummary(expandableView, true);
    }

    public boolean isStackedNotification$1() {
        return false;
    }

    public boolean markAnimateWhenNotificationRemoved(ExpandableView expandableView) {
        return false;
    }

    public void prepareAddOrRemoveAnimationForOverlay(View view, View view2, boolean z) {
    }

    public void updateAppearanceForStackedNotification(Sequence sequence, Sequence sequence2, NotificationShelf notificationShelf) {
    }

    public void updateShelfStateForStackedNotification(NotificationShelf notificationShelf, AmbientState ambientState, List<? extends ExpandableView> list) {
    }

    public void updateStackedNotification(List<? extends ExpandableView> list, AmbientState ambientState, float f) {
    }

    public void updateStackedStateForChildren(ExpandableNotificationRow expandableNotificationRow, ExpandableViewState expandableViewState, ExpandableViewState expandableViewState2, int i) {
    }

    public boolean isKgNotificationSummary(ExpandableView expandableView, boolean z) {
        return false;
    }
}
