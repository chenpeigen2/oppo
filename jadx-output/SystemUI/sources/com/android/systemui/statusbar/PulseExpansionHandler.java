package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.PowerManager;
import android.util.IndentingPrintWriter;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.android.app.animation.Interpolators;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PulseExpansionHandler implements Gefingerpoken, Dumpable {
    public static final Companion Companion = new Companion();
    public boolean bouncerShowing;
    private final KeyguardBypassController bypassController;
    private final FalsingManager falsingManager;
    private final HeadsUpManager headsUpManager;
    public boolean isExpanding;
    public boolean leavingLockscreen;
    private final LockscreenShadeTransitionController lockscreenShadeTransitionController;
    public float mInitialTouchX;
    public float mInitialTouchY;
    private final PowerManager mPowerManager;
    public boolean mPulsing;
    private ExpandableView mStartingChild;
    private final int[] mTemp2 = new int[2];
    private Runnable pulseExpandAbortListener;
    private final ShadeInteractor shadeInteractor;
    public NotificationStackScrollLayoutController stackScrollerController;
    private final StatusBarStateController statusBarStateController;
    public float touchSlop;
    private VelocityTracker velocityTracker;
    private final NotificationWakeUpCoordinator wakeUpCoordinator;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.PulseExpansionHandler$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ Context $context;
        public /* synthetic */ PulseExpansionHandler this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
            PulseExpansionHandler pulseExpansionHandler = this.this$0;
            this.$context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
            pulseExpansionHandler.touchSlop = ViewConfiguration.get(r2).getScaledTouchSlop();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.PulseExpansionHandler$reset$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public final class C16241 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ExpandableView $child;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.$child.setFinalActualHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public PulseExpansionHandler(Context context, NotificationWakeUpCoordinator notificationWakeUpCoordinator, KeyguardBypassController keyguardBypassController, HeadsUpManager headsUpManager, ConfigurationController configurationController, StatusBarStateController statusBarStateController, FalsingManager falsingManager, ShadeInteractor shadeInteractor, LockscreenShadeTransitionController lockscreenShadeTransitionController, DumpManager dumpManager) throws Resources.NotFoundException {
        this.wakeUpCoordinator = notificationWakeUpCoordinator;
        this.bypassController = keyguardBypassController;
        this.headsUpManager = headsUpManager;
        this.statusBarStateController = statusBarStateController;
        this.falsingManager = falsingManager;
        this.shadeInteractor = shadeInteractor;
        this.lockscreenShadeTransitionController = lockscreenShadeTransitionController;
        context.getResources().getDimensionPixelSize(R.dimen.keyguard_drag_down_min_distance);
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        this.mPowerManager = (PowerManager) context.getSystemService(PowerManager.class);
        dumpManager.registerDumpable(this);
    }

    private final void setExpanding(boolean z) {
        boolean z2 = this.isExpanding != z;
        this.isExpanding = z;
        this.bypassController.setPulseExpanding(z);
        if (z2) {
            if (z) {
                this.lockscreenShadeTransitionController.onPulseExpansionStarted();
            } else if (!this.leavingLockscreen) {
                this.bypassController.maybePerformPendingUnlock();
                Runnable runnable = this.pulseExpandAbortListener;
                if (runnable != null) {
                    runnable.run();
                }
            }
            this.headsUpManager.unpinAll(true, "PulseExpansionHandler.isExpanding=false");
        }
    }

    public final boolean canHandleMotionEvent() {
        return (!this.wakeUpCoordinator.getCanShowPulsingHuns() || ((Boolean) this.shadeInteractor.isQsExpanded().getValue()).booleanValue() || this.bouncerShowing) ? false : true;
    }

    public final void cancelExpansion() {
        setExpanding(false);
        ExpandableView expandableView = this.mStartingChild;
        if (expandableView != null) {
            expandableView.getClass();
            reset(expandableView, 375L);
            this.mStartingChild = null;
        }
        this.lockscreenShadeTransitionController.finishPulseAnimation(true);
        this.wakeUpCoordinator.setNotificationsVisibleForExpansion(false, true, false);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("PulseExpansionHandler:");
        indentingPrintWriter.increaseIndent();
        ExpandHelper$$ExternalSyntheticOutline0.m("isExpanding: ", this.isExpanding, indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("leavingLockscreen: ", this.leavingLockscreen, indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("mPulsing: ", this.mPulsing, indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("bouncerShowing: ", this.bouncerShowing, indentingPrintWriter);
    }

    public final boolean getBouncerShowing() {
        return this.bouncerShowing;
    }

    public final boolean getLeavingLockscreen() {
        return this.leavingLockscreen;
    }

    public final Runnable getPulseExpandAbortListener() {
        return this.pulseExpandAbortListener;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return canHandleMotionEvent() && startExpansion(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.PulseExpansionHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void reset(final ExpandableView expandableView, long j) {
        if (expandableView.getActualHeight() == expandableView.getCollapsedHeight()) {
            if (expandableView instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) expandableView).setUserSwipingToExpandRow(false);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(expandableView.getActualHeight(), expandableView.getCollapsedHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfInt.setDuration(j);
        C16241 c16241 = new C16241();
        c16241.$child = expandableView;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(c16241);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.PulseExpansionHandler.reset.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ExpandableView expandableView2 = expandableView;
                if (expandableView2 instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) expandableView2).setUserSwipingToExpandRow(false);
                }
            }
        });
        valueAnimatorOfInt.start();
    }

    public final void setBouncerShowing(boolean z) {
        this.bouncerShowing = z;
    }

    public final void setPulseExpandAbortListener(Runnable runnable) {
        this.pulseExpandAbortListener = runnable;
    }

    public final void setPulsing(boolean z) {
        this.mPulsing = z;
    }

    public final void setUp(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.stackScrollerController = notificationStackScrollLayoutController;
    }

    public final boolean startExpansion(MotionEvent motionEvent) {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        velocityTracker.getClass();
        velocityTracker.addMovement(motionEvent);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        ExpandableView expandableView = null;
        if (actionMasked == 0) {
            setExpanding(false);
            this.leavingLockscreen = false;
            this.mStartingChild = null;
            this.mInitialTouchY = y;
            this.mInitialTouchX = x;
            return false;
        }
        if (actionMasked == 1) {
            VelocityTracker velocityTracker2 = this.velocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            this.velocityTracker = null;
            setExpanding(false);
            return false;
        }
        if (actionMasked == 2) {
            float f = y - this.mInitialTouchY;
            if (f > this.touchSlop && f > Math.abs(x - this.mInitialTouchX)) {
                setExpanding(true);
                float f2 = this.mInitialTouchX;
                float f3 = this.mInitialTouchY;
                if (this.mStartingChild == null && !this.bypassController.getBypassEnabled()) {
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.stackScrollerController;
                    if (notificationStackScrollLayoutController == null) {
                        notificationStackScrollLayoutController = null;
                    }
                    notificationStackScrollLayoutController.mView.getLocationOnScreen(this.mTemp2);
                    int[] iArr = this.mTemp2;
                    float f4 = f2 + iArr[0];
                    float f5 = f3 + iArr[1];
                    NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.stackScrollerController;
                    if (notificationStackScrollLayoutController2 == null) {
                        notificationStackScrollLayoutController2 = null;
                    }
                    ExpandableView childAtRawPosition = notificationStackScrollLayoutController2.mView.getChildAtRawPosition(f4, f5);
                    if (childAtRawPosition != null && childAtRawPosition.isContentExpandable()) {
                        expandableView = childAtRawPosition;
                    }
                    this.mStartingChild = expandableView;
                    if (expandableView != null && (expandableView instanceof ExpandableNotificationRow)) {
                        ((ExpandableNotificationRow) expandableView).setUserSwipingToExpandRow(true);
                    }
                }
                this.mInitialTouchY = y;
                this.mInitialTouchX = x;
                return true;
            }
        } else if (actionMasked == 3) {
            VelocityTracker velocityTracker3 = this.velocityTracker;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
            }
            this.velocityTracker = null;
            setExpanding(false);
            return false;
        }
        return false;
    }
}
