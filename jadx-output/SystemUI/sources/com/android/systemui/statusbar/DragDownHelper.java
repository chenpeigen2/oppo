package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.keyguard.domain.interactor.NaturalScrollingSettingObserver;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.wm.shell.shared.animation.Interpolators;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplusos.keyguard.OplusLockIconViewController;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DragDownHelper implements Gefingerpoken {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DragDownHelper";
    public float dragDownAmountOnStart;
    private final LockscreenShadeTransitionController dragDownCallback;
    public boolean draggedFarEnough;
    public ExpandHelper.Callback expandCallback;
    private final FalsingManager falsingManager;
    public boolean initialShadeLockdown;
    public float initialTouchX;
    public float initialTouchY;
    public boolean isDraggingDown;
    public float lastHeight;
    public int minDragDistance;
    private final NaturalScrollingSettingObserver naturalScrollingSettingObserver;
    private OplusLockIconViewController oplusLockIconViewController;
    private final ShadeRepository shadeRepository;
    public float slopMultiplier;
    private ExpandableView startingChild;
    public float touchSlop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.DragDownHelper$cancelChildExpansion$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView $child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.$child.setFinalActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public DragDownHelper(FalsingManager falsingManager, LockscreenShadeTransitionController lockscreenShadeTransitionController, NaturalScrollingSettingObserver naturalScrollingSettingObserver, ShadeRepository shadeRepository, Context context) {
        this.falsingManager = falsingManager;
        this.dragDownCallback = lockscreenShadeTransitionController;
        this.naturalScrollingSettingObserver = naturalScrollingSettingObserver;
        this.shadeRepository = shadeRepository;
        updateResources(context);
    }

    private final void setDraggingDown(boolean z) {
        if (this.isDraggingDown != z) {
            this.isDraggingDown = z;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("isDraggingDown = ", "DragDownHelper-->", "SystemUi--Notification", z);
            }
        }
    }

    public final void cancelChildExpansion(final ExpandableView expandableView, long j) {
        if (expandableView.getActualHeight() == expandableView.getCollapsedHeight()) {
            ((NotificationStackScrollLayout.AnonymousClass11) getExpandCallback()).setUserSwipingToExpand(expandableView, false);
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableView.getActualHeight(), expandableView.getCollapsedHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfInt.setDuration(j);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$child = expandableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(anonymousClass1);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.DragDownHelper.cancelChildExpansion.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ((NotificationStackScrollLayout.AnonymousClass11) DragDownHelper.this.getExpandCallback()).setUserSwipingToExpand(expandableView, false);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final ExpandHelper.Callback getExpandCallback() {
        ExpandHelper.Callback callback = this.expandCallback;
        if (callback != null) {
            return callback;
        }
        return null;
    }

    public final boolean getInitialShadeLockdown() {
        return this.initialShadeLockdown;
    }

    public final boolean isDragDownEnabled() {
        return this.dragDownCallback.isDragDownEnabledForView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(null);
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.dragDownCallback.getLockscreenShadeTransitionControllerEx().isOnOrGoingOrLeavingNtfCenter() && !((ILockScreenExtStateController) DependencyEx.sDependency.getDependency(ILockScreenExtStateController.class)).isImmersiveState()) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().isNeedIgnoreDragDownInterceptForEngineView(motionEvent, getExpandCallback())) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "DragDownHelper-->StatusBarEvent--onInterceptTouchEvent--ignoreDragDown");
                }
                if (motionEvent.getActionMasked() == 0) {
                    this.initialTouchY = y;
                    this.initialTouchX = x;
                    this.draggedFarEnough = false;
                    setDraggingDown(false);
                    this.startingChild = null;
                    return false;
                }
            } else {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    this.draggedFarEnough = false;
                    setDraggingDown(false);
                    this.startingChild = null;
                    this.initialShadeLockdown = false;
                    this.initialTouchY = y;
                    this.initialTouchX = x;
                    this.dragDownCallback.setBlockClockDragFlag(false);
                    return false;
                }
                if (actionMasked == 2) {
                    float f = y - this.initialTouchY;
                    int classification = motionEvent.getClassification();
                    float f2 = this.touchSlop;
                    if (classification == 1) {
                        f2 *= this.slopMultiplier;
                    }
                    if (f > f2 && f > Math.abs(x - this.initialTouchX) && !((Boolean) this.shadeRepository.getLegacyShadeTracking().getValue()).booleanValue()) {
                        setDraggingDown(true);
                        this.dragDownCallback.setBlockClockDragFlag(this.startingChild != null);
                        this.initialTouchY = y;
                        this.initialTouchX = x;
                        this.dragDownCallback.onDragDownStarted$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.startingChild);
                        this.dragDownAmountOnStart = this.dragDownCallback.getDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                        z = this.startingChild != null || this.dragDownCallback.isDragDownAnywhereEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                        if (z) {
                            this.shadeRepository.setLegacyLockscreenShadeTracking(true);
                        }
                        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.dragDownCallback.nsslController;
                        this.initialShadeLockdown = (notificationStackScrollLayoutController != null ? notificationStackScrollLayoutController : null).isInLockedDownShade();
                    }
                }
            }
        }
        return z;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isDraggingDown) {
            return false;
        }
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return false;
                }
                stopDragging();
                return false;
            }
            float f = y - this.initialTouchY;
            this.lastHeight = f;
            this.dragDownCallback.setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(f + this.dragDownAmountOnStart);
            float f2 = this.lastHeight;
            float f3 = this.minDragDistance;
            boolean z = this.draggedFarEnough;
            if (f2 > f3) {
                if (!z) {
                    this.draggedFarEnough = true;
                    this.dragDownCallback.getClass();
                    return true;
                }
            } else if (z) {
                this.draggedFarEnough = false;
                this.dragDownCallback.getClass();
            }
            return true;
        }
        OplusLockIconViewController oplusLockIconViewController = this.oplusLockIconViewController;
        if (oplusLockIconViewController != null && oplusLockIconViewController.dragDownToLock(motionEvent, this.draggedFarEnough, this.initialTouchY)) {
            stopDragging();
            return false;
        }
        if (this.falsingManager.isUnlockingDisabled() || ((this.dragDownCallback.isFalsingCheckNeeded$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() && (this.falsingManager.isFalseTouch(2) || !this.draggedFarEnough)) || !this.dragDownCallback.canDragDown$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.startingChild))) {
            stopDragging();
            return false;
        }
        this.dragDownCallback.onDraggedDown$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(this.startingChild, (int) (y - this.initialTouchY));
        if (this.startingChild != null) {
            ((NotificationStackScrollLayout.AnonymousClass11) getExpandCallback()).setUserSwipingToExpand(this.startingChild, false);
            this.startingChild = null;
        }
        setDraggingDown(false);
        this.shadeRepository.setLegacyLockscreenShadeTracking(false);
        return true;
    }

    public final void setExpandCallback(ExpandHelper.Callback callback) {
        this.expandCallback = callback;
    }

    public final void setOplusLockIconViewController(OplusLockIconViewController oplusLockIconViewController) {
        this.oplusLockIconViewController = oplusLockIconViewController;
    }

    public final void stopDragging() {
        ExpandableView expandableView = this.startingChild;
        if (expandableView != null) {
            cancelChildExpansion(expandableView, 375L);
            this.startingChild = null;
        }
        setDraggingDown(false);
        this.shadeRepository.setLegacyLockscreenShadeTracking(false);
        this.dragDownCallback.onDragDownReset$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    public final void updateResources(Context context) {
        this.minDragDistance = context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.slopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
    }
}
