package com.oplus.systemui.notification.row;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.util.FloatProperty;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.SwipeHelper;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface OplusSwipeHelperEx extends BaseBinder {
    default boolean canChildBeDragged(SwipeHelper.Callback callback, View view) {
        callback.getClass();
        return true;
    }

    default void cancelParallelDismissAlphaAnimation(View view) {
    }

    void doLongClickCallback(View view, int i, int i2);

    default void endParallelDismissAlphaAnimation(View view) {
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ Object getBase();

    default boolean getHasOplusLogic() {
        return false;
    }

    NotificationMenuRowPlugin getProvider(View view);

    FloatProperty<View> getTranslateContent(View view);

    Animator getTranslateViewAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    boolean isNeedResetTouchedView(View view, View view2, boolean z);

    default boolean isOplusCustomRow(View view) {
        return false;
    }

    boolean isRemoved(View view);

    default boolean onInterceptTouchEvent(View view, MotionEvent motionEvent, boolean z, SwipeHelper swipeHelper) {
        return z;
    }

    default void resetChildView(View view) {
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    /* synthetic */ void setBase(Object obj);

    default boolean shouldNotShowMenuExt(MotionEvent motionEvent, View view, float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        return false;
    }

    default boolean shouldSkipTouch(MotionEvent motionEvent, View view) {
        return false;
    }

    default boolean shouldSnapChildToDismiss(View view, View view2, float f) {
        return false;
    }

    default boolean shouldSwipeStates(View view) {
        return false;
    }

    void startMenuDismissAnimation(View view);

    default void startParallelDismissAlphaAnimation(View view, Animator animator) {
    }
}
