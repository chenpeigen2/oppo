package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OplusSpringOverScroller;
import com.android.app.animation.Interpolators;
import com.android.systemui.LogWindowBase;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.oplusos.systemui.common.BaseViewBinder;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface NotificationStackScrollLayoutExt extends BaseViewBinder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt$runAfterExpansionAnimationFinished$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ExpandableNotificationRow $changedRow;

        @Override // java.lang.Runnable
        public final void run() {
            this.$changedRow.onFinishedExpansionChange();
        }
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* bridge */ /* synthetic */ default void bind(View view) {
        super.bind(view);
    }

    default boolean canChildBeExpandedByDragGesture(View view) {
        return true;
    }

    default boolean canViewBeDismissed(NotificationEntry notificationEntry) {
        return false;
    }

    default void cancelLongPress(NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z, boolean z2) {
    }

    default void clearPositionChangingView(ExpandableView expandableView) {
    }

    default Animator computeFlingOverScrollerProperties(float f, float f2, float f3, float f4) {
        return ValueAnimator.ofFloat(0.0f, 1.0f);
    }

    default OplusSpringOverScroller createOplusSpringOverScroller(Context context) {
        return new OplusSpringOverScroller(context);
    }

    default boolean dispatchTouchEvent(NotificationStackScrollLayoutController notificationStackScrollLayoutController, boolean z, MotionEvent motionEvent, int i) {
        return false;
    }

    int doLayeredOverScroll(NotificationStackScrollLayout notificationStackScrollLayout, int i, OplusSpringOverScroller oplusSpringOverScroller);

    default void drawBoundaryIfDebug(LogWindowBase.TestPaintBoundary testPaintBoundary, Canvas canvas, Path path) {
    }

    void flingDown(OplusSpringOverScroller oplusSpringOverScroller, int i, int i2, int i3, float f, int i4);

    void flingUp(OplusSpringOverScroller oplusSpringOverScroller, int i, int i2, int i3, float f, int i4);

    default int getAppearPositionWhenHasNoVisibleNotification(StackScrollerDecorView stackScrollerDecorView, boolean z, int i, boolean z2) {
        return stackScrollerDecorView.getHeight();
    }

    int getCurrentStackHeight(NotificationStackScrollLayout notificationStackScrollLayout);

    Set<Function0> getExtraAnimationEventGenAction();

    Set<NotificationStackScrollLayout.AnimationEvent> getExtraAnimationEvents();

    default ExpandableView getFocusedRemoteInputRow(NotificationStackScrollLayout notificationStackScrollLayout) {
        return null;
    }

    default int getMinimumPaddingsScrimTop() {
        return 0;
    }

    default Interpolator getOverScrollerInterpolator() {
        return Interpolators.FAST_OUT_SLOW_IN;
    }

    default int getOverY() {
        return 0;
    }

    default int getQuickQsOffsetHeight() {
        return 0;
    }

    default TimeInterpolator getScrollInterpolator(int i, int i2) {
        return null;
    }

    default int getScrollYWhenDown() {
        return 0;
    }

    default float getStackedBottomBorder() {
        return Float.MAX_VALUE;
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ View getView();

    default float getViewNegativeExpandOffset() {
        return 0.0f;
    }

    default boolean hookStackScrollLayoutAmbientVisible(AmbientState ambientState) {
        return !ambientState.isFullyHidden();
    }

    default void initView(Context context) {
    }

    default boolean isEmptyShadeViewOnKeyguard(int i, ExpandableView expandableView) {
        return false;
    }

    default boolean isInsideKgNtfCenterHeader(MotionEvent motionEvent) {
        return false;
    }

    default boolean isOplusCustomRow(View view) {
        return false;
    }

    default boolean isPositionChangingView(ExpandableView expandableView) {
        return false;
    }

    default boolean isTextNeedUseLightColorWhenLight(Context context) {
        return false;
    }

    default void onGroupExpandChanged(ExpandableNotificationRow expandableNotificationRow, boolean z) {
    }

    default void onRemoveTransientView(View view) {
    }

    default boolean onSwipeBeginOverride(NotificationStackScrollLayout notificationStackScrollLayout, View view, NotificationSectionsManager notificationSectionsManager, NotificationSection[] notificationSectionArr) {
        return false;
    }

    default void onViewAdded(ExpandableView expandableView) {
    }

    void onViewRemoved(ExpandableView expandableView, ViewGroup viewGroup);

    default void requestScreenState(View view, int i) {
    }

    void resetAllClearButtonVisibility(int i, NotificationPanelViewController notificationPanelViewController, boolean z);

    default void runAfterExpansionAnimationFinished(ExpandableNotificationRow expandableNotificationRow) {
        NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) getView();
        if (notificationStackScrollLayout != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$changedRow = expandableNotificationRow;
            VarHandle.storeStoreFence();
            notificationStackScrollLayout.runAfterAnimationFinished$1(anonymousClass1);
        }
    }

    void setChildDismissUsingRowTranslationX(View view, boolean z, NotificationSectionsManager notificationSectionsManager);

    void setClearAll(boolean z);

    default void setEmptyShadeView(EmptyShadeView emptyShadeView) {
    }

    default void setEmptyShadeViewTextColor(Context context, EmptyShadeView emptyShadeView, int i, int i2) {
        emptyShadeView.setTextColors(i, i2);
    }

    default void setExpandingEnabled(boolean z) {
        NotificationStackScrollLayout notificationStackScrollLayout = (NotificationStackScrollLayout) getView();
        if (notificationStackScrollLayout != null) {
            notificationStackScrollLayout.setExpandingEnabled(z);
        }
    }

    default void setFirstChildTranslationY(ExpandableView expandableView, int i, boolean z) {
    }

    void setFlingState(boolean z);

    default void setHorizontalSwitchState(boolean z) {
    }

    void setOverDistanceAndRefresh(float f);

    default void setOverScrollerInterpolatorOverride(TimeInterpolator timeInterpolator) {
    }

    default void setOwnScrollY(int i) {
    }

    default void setPositionChangingView(ExpandableView expandableView) {
    }

    void setScrollToDefaultOrTopPositionState(boolean z);

    void setScrollingEnabled(boolean z);

    default void setShowDismissExt(boolean z) {
    }

    default void setStackScrollerOverScrolling(boolean z) {
    }

    default void setStatusBarState(int i) {
    }

    @Override // com.oplusos.systemui.common.BaseViewBinder
    /* synthetic */ void setView(View view);

    void setWindowInsetChangedListener(Function0 function0);

    default boolean shouldSkipHeightUpdate(AmbientState ambientState) {
        return false;
    }

    default boolean shouldSuppressPromotionAnimations(ExpandableView expandableView, String str) {
        return false;
    }

    int targetScrollForView(NotificationStackScrollLayout notificationStackScrollLayout, ExpandableView expandableView, int i);

    default void updateColors(FooterView footerView) {
        if (footerView != null) {
            footerView.updateColors$1();
        }
    }

    void updateHasVisibleKeyguardElement(NotificationStackScrollLayout notificationStackScrollLayout);

    default void updatePanelHeight(NotificationPanelViewController notificationPanelViewController) {
    }
}
