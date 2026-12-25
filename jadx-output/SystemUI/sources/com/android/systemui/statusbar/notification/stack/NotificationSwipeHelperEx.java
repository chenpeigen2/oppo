package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.FloatProperty;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.SwipeHelper;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.oplus.systemui.notification.row.OplusSwipeHelperEx;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NotificationSwipeHelperEx extends OplusSwipeHelperEx {
    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean canChildBeDragged(SwipeHelper.Callback callback, View view) {
        return super.canChildBeDragged(callback, view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default void cancelParallelDismissAlphaAnimation(View view) {
        super.cancelParallelDismissAlphaAnimation(view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ void doLongClickCallback(View view, int i, int i2);

    default void dump(PrintWriter printWriter, View view, View view2) {
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default void endParallelDismissAlphaAnimation(View view) {
        super.endParallelDismissAlphaAnimation(view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean getHasOplusLogic() {
        return super.getHasOplusLogic();
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ NotificationMenuRowPlugin getProvider(View view);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ FloatProperty getTranslateContent(View view);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ Animator getTranslateViewAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ boolean isNeedResetTouchedView(View view, View view2, boolean z);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean isOplusCustomRow(View view) {
        return super.isOplusCustomRow(view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ boolean isRemoved(View view);

    default void onChildSnappedBack(NotificationSwipeHelper notificationSwipeHelper, View view, NotificationMenuRowPlugin notificationMenuRowPlugin) {
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean onInterceptTouchEvent(View view, MotionEvent motionEvent, boolean z, SwipeHelper swipeHelper) {
        return super.onInterceptTouchEvent(view, motionEvent, z, swipeHelper);
    }

    default void prepareDismissAnimationIfNeeded(View view, Animator animator) {
    }

    default void prepareSnapAnimationIfNeeded(View view, PhysicsAnimator<View> physicsAnimator) {
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default void resetChildView(View view) {
        super.resetChildView(view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx, com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean shouldNotShowMenuExt(MotionEvent motionEvent, View view, float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return super.shouldNotShowMenuExt(motionEvent, view, f, notificationMenuRowPlugin);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean shouldSkipTouch(MotionEvent motionEvent, View view) {
        return super.shouldSkipTouch(motionEvent, view);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean shouldSnapChildToDismiss(View view, View view2, float f) {
        return super.shouldSnapChildToDismiss(view, view2, f);
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default boolean shouldSwipeStates(View view) {
        return super.shouldSwipeStates(view);
    }

    default void snapBackTranslatingRowIfMenuExposedViewNull(NotificationSwipeHelper notificationSwipeHelper, View view, View view2, boolean z) {
    }

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* synthetic */ void startMenuDismissAnimation(View view);

    @Override // com.oplus.systemui.notification.row.OplusSwipeHelperEx
    /* bridge */ /* synthetic */ default void startParallelDismissAlphaAnimation(View view, Animator animator) {
        super.startParallelDismissAlphaAnimation(view, animator);
    }

    default void trackMotionEvent(View view, MotionEvent motionEvent) {
    }
}
