package com.android.systemui.statusbar;

import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusLockscreenShadeTransitionControllerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusLockscreenShadeTransitionControllerEx";
    private final Lazy animBreakerEx$delegate = LazyKt__LazyJVMKt.lazy(new OplusLockscreenShadeTransitionControllerEx$$ExternalSyntheticLambda0());
    private final StateFlow isKgNtfCenterExpanded = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    private final StateFlow lockscreenAnimFraction = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Float.valueOf(1.0f)));
    private final StateFlow notificationCenterAnimFraction = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(Float.valueOf(0.0f)));
    public float notificationDragAmount;
    public int ntfTopPaddingInLockscreen;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    private final LockscreenNotificationCenterAnimBreakerEx getAnimBreakerEx() {
        return (LockscreenNotificationCenterAnimBreakerEx) this.animBreakerEx$delegate.getValue();
    }

    public boolean backToKgFirstWhenTouchOnKgNtfCenter() {
        return false;
    }

    public void clearConflictAnimationRunnable() {
    }

    public void executeRunnableAnimationFinish(Runnable runnable) {
    }

    public LockscreenNotificationCenterAnimBreakerEx getAnimBreaker() {
        return getAnimBreakerEx();
    }

    public float getAnimFinalPosition() {
        return 0.0f;
    }

    public float getGotoLockscreenNtfVelocity() {
        return 0.0f;
    }

    public long getGotoLockscreenNtfVelocitySetTime() {
        return 0L;
    }

    public float getGotoLockscreenVelocity() {
        return 0.0f;
    }

    public StateFlow getLockscreenAnimFraction() {
        return this.lockscreenAnimFraction;
    }

    public StateFlow getNotificationCenterAnimFraction() {
        return this.notificationCenterAnimFraction;
    }

    public float getNotificationDragAmount() {
        return this.notificationDragAmount;
    }

    public int getNtfTopPaddingInLockscreen() {
        return this.ntfTopPaddingInLockscreen;
    }

    public int getNtfTopPaddingInLockscreenNtfCenter() {
        return 0;
    }

    public void gotoKeyguardState(boolean z, String str, float f) {
    }

    public void gotoShadeLockState(boolean z, String str, float f) {
    }

    public boolean isAnimRunning() {
        return false;
    }

    public boolean isAnimatingToCollapse() {
        return false;
    }

    public boolean isAnimatingToExpand() {
        return false;
    }

    public StateFlow isKgNtfCenterExpanded() {
        return this.isKgNtfCenterExpanded;
    }

    public boolean isOnLockscreenNtfCenter() {
        return false;
    }

    public boolean isOnOrGoingKeyguard(boolean z) {
        return z;
    }

    public boolean isOnOrGoingOrLeavingNtfCenter() {
        return false;
    }

    public void notifyBreakAnim(String str, float f) {
    }

    public void onOverscrollTopChanged() {
    }

    public void setNotificationDragAmount(float f) {
        this.notificationDragAmount = f;
    }

    public void setNotificationPanelController(NotificationPanelViewController notificationPanelViewController) {
    }

    public void setNtfTopPaddingInLockscreen(int i) {
        this.ntfTopPaddingInLockscreen = i;
    }

    public void setStackScroller(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
    }

    public boolean shouldHoldLockscreenShadeExpansion() {
        return isOnOrGoingOrLeavingNtfCenter();
    }
}
