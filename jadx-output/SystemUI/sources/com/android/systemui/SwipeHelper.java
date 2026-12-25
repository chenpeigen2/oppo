package com.android.systemui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda7;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelperEx;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.oplus.systemui.notification.row.OplusSwipeHelperEx;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SwipeHelper implements Gefingerpoken, Dumpable {
    public Callback mCallback;
    public boolean mCanCurrViewBeDimissed;
    public float mDensityScale;
    public ArrayMap mDismissPendingMap;
    public float[] mDownLocation;
    public boolean mFadeDependingOnAmountSwiped;
    public FalsingManager mFalsingManager;
    public int mFalsingThreshold;
    public FeatureFlags mFeatureFlags;
    public FlingAnimationUtils mFlingAnimationUtils;
    public Handler mHandler;
    public float mInitialTouchPos;
    public boolean mIsSnapBackAnimationRunning;
    public boolean mIsSwiping;
    public boolean mLongPressSent;
    public long mLongPressTimeout;
    public boolean mMenuRowIntercepting;
    public float mPagingTouchSlop;
    public AnonymousClass1 mPerformLongPress;
    public float mPerpendicularInitialTouchPos;
    public float mSlopMultiplier;
    public float mSnapBackDirection;
    public PhysicsAnimator.SpringConfig mSnapBackSpringConfig;
    public boolean mSnappingChild;
    public OplusSwipeHelperEx mSwipeHelperEx;
    public int mTouchSlop;
    public float mTouchSlopMultiplier;
    public View mTouchedView;
    public float mTranslation;
    public VelocityTracker mVelocityTracker;
    public boolean requestDisallowInterceptTouchEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SwipeHelper$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public int[] mViewOffset;
        public /* synthetic */ NotificationSwipeHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationSwipeHelper notificationSwipeHelper = this.this$0;
            View view = notificationSwipeHelper.mTouchedView;
            if (view == null || notificationSwipeHelper.mLongPressSent) {
                return;
            }
            notificationSwipeHelper.mLongPressSent = true;
            boolean zCanDragAndDrop = false;
            if (view instanceof ExpandableNotificationRow) {
                view.getLocationOnScreen(this.mViewOffset);
                NotificationSwipeHelper notificationSwipeHelper2 = this.this$0;
                float[] fArr = notificationSwipeHelper2.mDownLocation;
                int i = (int) fArr[0];
                int[] iArr = this.mViewOffset;
                int i2 = i - iArr[0];
                int i3 = ((int) fArr[1]) - iArr[1];
                notificationSwipeHelper2.mTouchedView.sendAccessibilityEvent(2);
                ((ExpandableNotificationRow) this.this$0.mTouchedView).doLongClickCallback(i2, i3);
                NotificationSwipeHelper notificationSwipeHelper3 = this.this$0;
                View view2 = notificationSwipeHelper3.mTouchedView;
                if ((notificationSwipeHelper3.mFeatureFlags.isEnabled(Flags.NOTIFICATION_DRAG_TO_CONTENTS) && (view2 instanceof ExpandableNotificationRow)) ? ((ExpandableNotificationRow) view2).getEntryAdapter().canDragAndDrop() : false) {
                    NotificationSwipeHelper notificationSwipeHelper4 = this.this$0;
                    ((SwipeHelper) notificationSwipeHelper4).mCallback.onLongPressSent(notificationSwipeHelper4.mTouchedView);
                }
            }
            NotificationSwipeHelper notificationSwipeHelper5 = this.this$0;
            if (notificationSwipeHelper5.mSwipeHelperEx.isOplusCustomRow(notificationSwipeHelper5.mTouchedView)) {
                this.this$0.mTouchedView.getLocationOnScreen(this.mViewOffset);
                NotificationSwipeHelper notificationSwipeHelper6 = this.this$0;
                float[] fArr2 = notificationSwipeHelper6.mDownLocation;
                int i4 = (int) fArr2[0];
                int[] iArr2 = this.mViewOffset;
                int i5 = i4 - iArr2[0];
                int i6 = ((int) fArr2[1]) - iArr2[1];
                notificationSwipeHelper6.mTouchedView.sendAccessibilityEvent(2);
                NotificationSwipeHelper notificationSwipeHelper7 = this.this$0;
                notificationSwipeHelper7.mSwipeHelperEx.doLongClickCallback(notificationSwipeHelper7.mTouchedView, i5, i6);
                NotificationSwipeHelper notificationSwipeHelper8 = this.this$0;
                View view3 = notificationSwipeHelper8.mTouchedView;
                if (notificationSwipeHelper8.mFeatureFlags.isEnabled(Flags.NOTIFICATION_DRAG_TO_CONTENTS) && (view3 instanceof ExpandableNotificationRow)) {
                    zCanDragAndDrop = ((ExpandableNotificationRow) view3).getEntryAdapter().canDragAndDrop();
                }
                if (zCanDragAndDrop) {
                    NotificationSwipeHelper notificationSwipeHelper9 = this.this$0;
                    ((SwipeHelper) notificationSwipeHelper9).mCallback.onLongPressSent(notificationSwipeHelper9.mTouchedView);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SwipeHelper$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ SwipeHelper this$0;
        public /* synthetic */ View val$animView;
        public /* synthetic */ boolean val$canBeDismissed;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.updateSwipeProgressFromOffset(this.val$animView, ((Float) valueAnimator.getAnimatedValue()).floatValue(), this.val$canBeDismissed);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
        boolean canChildBeDismissed(View view);

        default boolean canChildBeDismissedInDirection(View view, boolean z) {
            return canChildBeDismissed(view);
        }

        View getChildAtPosition(MotionEvent motionEvent);

        default int getConstrainSwipeStartPosition() {
            return 0;
        }

        float getFalsingThresholdFactor();

        ExpandableNotificationRow getSwipeTarget(ExpandableNotificationRow expandableNotificationRow);

        boolean isAntiFalsingNeeded();

        void onBeginDrag(View view);

        void onChildDismissed(View view);

        default void onChildNotDismissed(View view, boolean z, boolean z2) {
        }

        void onChildSnapBackOvershoots();

        void onChildSnappedBack(float f, View view);

        void onDensityScaleChange(float f);

        void onDragCancelled(View view);

        void onLongPressSent(View view);

        void onMagneticInteractionEnd(View view, float f, boolean z);

        default void onSwipeOutAnimStart(View view) {
        }

        void setMagneticAndRoundableTargets(View view);

        boolean updateSwipeProgress(View view, float f, boolean z);
    }

    private int getFalsingThreshold() {
        return (int) (this.mFalsingThreshold * this.mCallback.getFalsingThresholdFactor());
    }

    private float getMaxVelocity() {
        return this.mDensityScale * 4000.0f;
    }

    private float getMinDismissVelocity() {
        return this.mDensityScale * 2000.0f;
    }

    public final void cancelLongPress() {
        this.mHandler.removeCallbacks(this.mPerformLongPress);
    }

    public final void dismissChild(final View view, float f, final NotificationStackScrollLayout$$ExternalSyntheticLambda7 notificationStackScrollLayout$$ExternalSyntheticLambda7, long j, boolean z, long j2, boolean z2) {
        long j3;
        Animator animator;
        Callback callback = this.mCallback;
        final boolean zCanChildBeDismissed = callback.canChildBeDismissed(view);
        if (view == null) {
            return;
        }
        boolean z3 = false;
        boolean z4 = view.getLayoutDirection() == 1;
        if (f == 0.0f && ((getTranslation(view) == 0.0f || z2) && z4)) {
            z3 = true;
        }
        float totalTranslationLength = ((Math.abs(f) <= getEscapeVelocity() || f >= 0.0f) && (getTranslation(view) >= 0.0f || z2) && !z3) ? ((NotificationSwipeHelper) this).mCallback.getTotalTranslationLength(view) : -((NotificationSwipeHelper) this).mCallback.getTotalTranslationLength(view);
        if (j2 != 0 || f == 0.0f) {
            j3 = 0;
        } else {
            j3 = 0;
            Math.min(400L, (int) ((Math.abs(totalTranslationLength - getTranslation(view)) * 1000.0f) / Math.abs(f)));
        }
        view.setLayerType(2, null);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$animView = view;
        anonymousClass2.val$canBeDismissed = zCanChildBeDismissed;
        VarHandle.storeStoreFence();
        Animator viewTranslationAnimator = getViewTranslationAnimator(view, totalTranslationLength, anonymousClass2);
        callback.onMagneticInteractionEnd(view, f, true);
        if (viewTranslationAnimator == null) {
            Log.d("NotificationSwipeHelper", "[onDismissChildWithAnimationFinished] clearCurrentMenuRow");
            ((NotificationSwipeHelper) this).setCurrentMenuRow(null);
            InteractionJankMonitor.getInstance().end(4);
            return;
        }
        if (z) {
            viewTranslationAnimator.setInterpolator(Interpolators.FAST_OUT_LINEAR_IN);
            viewTranslationAnimator.setDuration(200L);
            animator = viewTranslationAnimator;
        } else {
            float f2 = totalTranslationLength;
            animator = viewTranslationAnimator;
            this.mFlingAnimationUtils.applyDismissing(animator, getTranslation(view), f2, f, view.getMeasuredWidth());
        }
        if (j > j3) {
            animator.setStartDelay(j);
        }
        final Animator animator2 = animator;
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.SwipeHelper.3
            public boolean mCancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator3) {
                this.mCancelled = true;
                SwipeHelper.this.getSwipeHelperEx().cancelParallelDismissAlphaAnimation(view);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onAnimationEnd(android.animation.Animator r5) {
                /*
                    r4 = this;
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    com.oplus.systemui.notification.row.OplusSwipeHelperEx r5 = r5.getSwipeHelperEx()
                    android.view.View r0 = r2
                    r5.endParallelDismissAlphaAnimation(r0)
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    android.view.View r0 = r2
                    boolean r1 = r4
                    float r2 = r5.getTranslation(r0)
                    r5.updateSwipeProgressFromOffset(r0, r2, r1)
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    android.util.ArrayMap r5 = r5.mDismissPendingMap
                    android.view.View r0 = r2
                    r5.remove(r0)
                    android.view.View r5 = r2
                    boolean r0 = r5 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
                    r1 = 0
                    if (r0 == 0) goto L3c
                    com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r5 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r5
                    android.view.ViewGroup r0 = r5.getTransientContainer()
                    if (r0 != 0) goto L3a
                    android.view.ViewParent r0 = r5.getParent()
                    if (r0 == 0) goto L3a
                    boolean r5 = r5.mRemoved
                    if (r5 == 0) goto L3c
                L3a:
                    r5 = 1
                    goto L3d
                L3c:
                    r5 = r1
                L3d:
                    com.android.systemui.SwipeHelper r0 = com.android.systemui.SwipeHelper.this
                    com.oplus.systemui.notification.row.OplusSwipeHelperEx r0 = r0.mSwipeHelperEx
                    android.view.View r2 = r2
                    boolean r0 = r0.isOplusCustomRow(r2)
                    if (r0 == 0) goto L53
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    com.oplus.systemui.notification.row.OplusSwipeHelperEx r5 = r5.mSwipeHelperEx
                    android.view.View r0 = r2
                    boolean r5 = r5.isRemoved(r0)
                L53:
                    boolean r0 = r4.mCancelled
                    if (r0 == 0) goto L64
                    if (r5 == 0) goto L5a
                    goto L64
                L5a:
                    com.android.systemui.SwipeHelper r2 = com.android.systemui.SwipeHelper.this
                    com.android.systemui.SwipeHelper$Callback r2 = r2.mCallback
                    android.view.View r3 = r2
                    r2.onChildNotDismissed(r3, r0, r5)
                    goto L7a
                L64:
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    com.android.systemui.SwipeHelper$Callback r5 = r5.mCallback
                    android.view.View r0 = r2
                    r5.onChildDismissed(r0)
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    android.view.View r0 = r2
                    android.view.View r2 = r5.getSwipedView()
                    if (r2 != r0) goto L7a
                    r5.resetSwipeStates(r1)
                L7a:
                    java.util.function.Consumer r5 = r5
                    if (r5 == 0) goto L87
                    boolean r0 = r4.mCancelled
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    r5.accept(r0)
                L87:
                    android.view.View r5 = r2
                    r0 = 0
                    r5.setLayerType(r1, r0)
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper r5 = (com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper) r5
                    java.lang.String r1 = "NotificationSwipeHelper"
                    java.lang.String r2 = "[onDismissChildWithAnimationFinished] clearCurrentMenuRow"
                    android.util.Log.d(r1, r2)
                    r5.setCurrentMenuRow(r0)
                    com.android.internal.jank.InteractionJankMonitor r5 = com.android.internal.jank.InteractionJankMonitor.getInstance()
                    r0 = 4
                    r5.end(r0)
                    com.android.systemui.SwipeHelper r5 = com.android.systemui.SwipeHelper.this
                    com.oplus.systemui.notification.row.OplusSwipeHelperEx r5 = r5.mSwipeHelperEx
                    android.view.View r4 = r2
                    com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin r4 = r5.getProvider(r4)
                    if (r4 == 0) goto Lb2
                    r4.resetMenu()
                Lb2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.SwipeHelper.AnonymousClass3.onAnimationEnd(android.animation.Animator):void");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator3) {
                super.onAnimationStart(animator3);
                SwipeHelper.this.mCallback.onBeginDrag(view);
                SwipeHelper.this.mCallback.onSwipeOutAnimStart(view);
                SwipeHelper.this.mSwipeHelperEx.startMenuDismissAnimation(view);
                SwipeHelper.this.getSwipeHelperEx().startParallelDismissAlphaAnimation(view, animator2);
            }
        });
        NotificationSwipeHelper notificationSwipeHelper = (NotificationSwipeHelper) this;
        notificationSwipeHelper.mNotificationSwipeHelperEx.prepareDismissAnimationIfNeeded(view, animator);
        if ((view instanceof ExpandableNotificationRow) && notificationSwipeHelper.mNotificationRoundnessManager.mIsClearAllInProgress) {
            final ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            animator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.1
                public AnonymousClass1() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator3) {
                    expandableNotificationRow.requestRoundnessReset(NotificationSwipeHelper.SWIPE_DISMISS);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator3) {
                    expandableNotificationRow.requestRoundnessReset(NotificationSwipeHelper.SWIPE_DISMISS);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator3) {
                    expandableNotificationRow.requestRoundness(1.0f, 1.0f, NotificationSwipeHelper.SWIPE_DISMISS);
                }
            });
        }
        this.mDismissPendingMap.put(view, animator);
        animator.start();
    }

    public final void forceResetSwipeState(View view) {
        if (view.getTranslationX() == 0.0f && view.getAlpha() == 1.0f && !getSwipeHelperEx().shouldSwipeStates(view)) {
            return;
        }
        setTranslation(0.0f, view);
        updateSwipeProgressFromOffset(view, 0.0f, true);
    }

    public float getCurrentVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, getMaxVelocity());
        return this.mVelocityTracker.getXVelocity();
    }

    public float getEscapeVelocity() {
        return getUnscaledEscapeVelocity() * this.mDensityScale;
    }

    public long getMaxEscapeAnimDuration() {
        return 400L;
    }

    public float getSwipeAlpha(float f) {
        return this.mFadeDependingOnAmountSwiped ? Math.max(1.0f - f, 0.0f) : 1.0f - Math.max(0.0f, Math.min(1.0f, f / 0.6f));
    }

    public final OplusSwipeHelperEx getSwipeHelperEx() {
        NotificationSwipeHelper notificationSwipeHelper = (NotificationSwipeHelper) this;
        if (notificationSwipeHelper.mNotificationSwipeHelperEx == null) {
            NotificationSwipeHelperEx notificationSwipeHelperEx = (NotificationSwipeHelperEx) DependencyEx.sDependency.getDependency(NotificationSwipeHelperEx.class);
            notificationSwipeHelper.mNotificationSwipeHelperEx = notificationSwipeHelperEx;
            notificationSwipeHelperEx.setBase(notificationSwipeHelper);
        }
        NotificationSwipeHelperEx notificationSwipeHelperEx2 = notificationSwipeHelper.mNotificationSwipeHelperEx;
        this.mSwipeHelperEx = notificationSwipeHelperEx2;
        return notificationSwipeHelperEx2;
    }

    @Nullable
    public View getSwipedView() {
        if (this.mIsSwiping) {
            return this.mTouchedView;
        }
        return null;
    }

    public abstract float getTranslation(View view);

    public float getUnscaledEscapeVelocity() {
        return 500.0f;
    }

    public abstract Animator getViewTranslationAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener);

    public final boolean isDismissGesture(MotionEvent motionEvent) {
        float translation = getTranslation(this.mTouchedView);
        if (motionEvent.getActionMasked() == 1 && !this.mFalsingManager.isUnlockingDisabled() && (swipedFastEnough() || swipedFarEnough())) {
            return this.mCallback.canChildBeDismissedInDirection(this.mTouchedView, (translation > 0.0f ? 1 : (translation == 0.0f ? 0 : -1)) > 0);
        }
        return false;
    }

    public final boolean isFalseGesture() {
        return false;
    }

    public abstract void onChildSnappedBack(float f, View view);

    public abstract void onDownUpdate(View view);

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.SwipeHelper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.SwipeHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void resetSwipeStates(boolean z) {
        Animator animator;
        View view = this.mTouchedView;
        boolean z2 = this.mSnappingChild;
        boolean z3 = this.mIsSwiping;
        this.mTouchedView = null;
        this.mIsSwiping = false;
        boolean z4 = z | z3;
        if (z4) {
            this.mSnappingChild = false;
        }
        if (view == null) {
            return;
        }
        boolean z5 = z4 && z2;
        if (z5) {
            if ((view instanceof ExpandableNotificationRow) && (animator = ((ExpandableNotificationRow) view).mTranslateAnim) != null) {
                animator.cancel();
            }
            PhysicsAnimator.getInstance(view).cancel();
        }
        if (z4) {
            snapChildIfNeeded(view, false, 0.0f);
        }
        if (z3 || z5) {
            onChildSnappedBack(0.0f, view);
        }
    }

    public void setDensityScale(float f) {
        this.mDensityScale = f;
    }

    public void setPagingTouchSlop(float f) {
        this.mPagingTouchSlop = f;
    }

    public abstract void setTranslation(float f, View view);

    public abstract void snapChild(float f, float f2, View view);

    public final void snapChildIfNeeded(View view, boolean z, float f) {
        if ((this.mIsSwiping && this.mTouchedView == view) || this.mSnappingChild) {
            return;
        }
        if (this.mSwipeHelperEx.shouldSnapChildToDismiss(view, this.mTouchedView, f)) {
            f = 0.0f;
        }
        Animator animator = (Animator) this.mDismissPendingMap.get(view);
        if (animator != null) {
            animator.cancel();
        } else if (getTranslation(view) == 0.0f) {
            return;
        }
        if (z) {
            snapChild(f, 0.0f, view);
            return;
        }
        boolean zCanChildBeDismissed = this.mCallback.canChildBeDismissed(view);
        setTranslation(0.0f, view);
        updateSwipeProgressFromOffset(view, getTranslation(view), zCanChildBeDismissed);
    }

    public abstract boolean swipedFarEnough();

    public abstract boolean swipedFastEnough();

    public final void updateSwipeProgressFromOffset(View view, float f, boolean z) {
        float fMin = f == 0.0f ? 0.0f : Math.min(Math.max(0.0f, Math.abs(f / view.getMeasuredWidth())), 1.0f);
        if (!this.mCallback.updateSwipeProgress(view, fMin, z) && (z || f == 0.0f)) {
            if (fMin == 0.0f || fMin == 1.0f) {
                view.setLayerType(0, null);
            } else {
                view.setLayerType(2, null);
            }
            float swipeAlpha = getSwipeAlpha(fMin);
            if (!((NotificationSwipeHelper) this).getNotificationSwipeHelperEx().getHasOplusLogic() && (view instanceof ExpandableNotificationRow)) {
                ((ExpandableNotificationRow) view).setContentAlpha(swipeAlpha);
            }
        }
        Trace.beginSection("SwipeHelper.invalidateGlobalRegion");
        RectF rectF = new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        while (view.getParent() != null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
            view.getMatrix().mapRect(rectF);
            view.invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        Trace.endSection();
    }
}
