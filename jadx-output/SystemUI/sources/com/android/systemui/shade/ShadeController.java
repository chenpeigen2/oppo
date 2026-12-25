package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.CoreStartable;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.statusbar.NotificationPresenter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface ShadeController extends CoreStartable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface ShadeVisibilityListener {
    }

    void addPostCollapseAction(Runnable runnable);

    void animateCollapseShade(float f, int i, boolean z, boolean z2);

    default void animateCollapseShade(int i) {
        animateCollapseShade(1.0f, i, false, false);
    }

    default void animateCollapseShadeForcedDelayed() {
        animateCollapseShade(1.0f, 2, true, true);
    }

    void cancelExpansionAndCollapseShade();

    void closeShadeIfOpen();

    void collapseOnMainThread();

    void collapseShade();

    void collapseShade(boolean z);

    void collapseShadeForActivityStart();

    void collapseWithDuration(int i);

    void instantCollapseShade();

    void instantExpandShade();

    boolean isExpandedVisible();

    boolean isExpandingOrCollapsing();

    boolean isShadeEnabled();

    boolean isShadeFullyOpen();

    void makeExpandedInvisible();

    void makeExpandedVisible(boolean z);

    void onStatusBarTouch(MotionEvent motionEvent);

    void performHapticFeedback(int i);

    default void postAnimateCollapseQs() {
    }

    void postAnimateCollapseShade();

    void postAnimateExpandQs();

    void postAnimateForceCollapseShade();

    void postOnShadeExpanded(Runnable runnable);

    default void setBrightnessMirrorController(BrightnessMirrorController brightnessMirrorController) {
    }

    default void setBrightnessMirrorVisible(boolean z) {
    }

    default void setNotificationPresenter(NotificationPresenter notificationPresenter) {
    }

    default void setVisibilityListener(ShadeVisibilityListener shadeVisibilityListener) {
    }
}
