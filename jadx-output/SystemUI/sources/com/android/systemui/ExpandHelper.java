package com.android.systemui;

import android.content.Context;
import android.text.TextUtils;
import android.util.FloatProperty;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ObjectAnimator;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.notifications.ui.composable.SwipeToExpandCallback;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.ScrollAdapter;
import com.android.wm.shell.animation.FlingAnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ExpandHelper implements Gefingerpoken {
    public NotificationStackScrollLayout.AnonymousClass11 mCallback;
    public Context mContext;
    public float mCurrentHeight;
    public boolean mEnabled;
    public View mEventSource;
    public boolean mExpanding;
    public int mExpansionStyle;
    public OplusExpandHelperEx mExt;
    public FlingAnimationUtils mFlingAnimationUtils;
    public int mGravity;
    public boolean mHasPopped;
    public float mInitialTouchFocusY;
    public float mInitialTouchSpan;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public float mLastFocusY;
    public float mLastMotionY;
    public float mLastSpanY;
    public float mMinimumVelocity;
    public float mNaturalHeight;
    public float mOldHeight;
    public boolean mOnlyMovements;
    public int mPullDownKeepRowExpandDifferenceSize;
    public float mPullGestureMinXSpan;
    public ExpandableView mResizedView;
    public ScaleGestureDetector mSGD;
    public ObjectAnimator mScaleAnimation;
    public AnonymousClass2 mScaleGestureListener;
    public ViewScaler mScaler;
    public ScrollAdapter mScrollAdapter;
    public float mSlopMultiplier;
    public int mSmallSize;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public boolean mWatchingForPull;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ExpandHelper$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ViewScaler) obj).getHeight());
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((ViewScaler) obj).setHeight(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.ExpandHelper$3, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public boolean mCancelled;
        public /* synthetic */ ExpandHelper this$0;
        public /* synthetic */ boolean val$expand;
        public /* synthetic */ float val$finalVelocity;
        public /* synthetic */ View val$scaledView;
        public /* synthetic */ boolean val$wasClosed;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.mCancelled = true;
        }

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            boolean z = this.mCancelled;
            ExpandHelper expandHelper = this.this$0;
            NotificationStackScrollLayout.AnonymousClass11 anonymousClass11 = expandHelper.mCallback;
            if (z) {
                anonymousClass11.setExpansionCancelled(this.val$scaledView);
            } else {
                if (!expandHelper.mExpanding) {
                    expandHelper.mScaler.setView(null);
                }
                anonymousClass11.onFinishExpandFlingFollow(this.val$finalVelocity);
            }
            anonymousClass11.setUserSwipingToExpand(this.val$scaledView, false);
            expandHelper.mScaleAnimation.removeListener(this);
            if (this.val$wasClosed) {
                InteractionJankMonitor.getInstance().end(3);
            }
        }

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.this$0.mCallback.setUserExpandedChild(this.val$scaledView, this.val$expand);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback extends SwipeToExpandCallback {
        @Override // com.android.systemui.notifications.ui.composable.SwipeToExpandCallback
        void setExpansionCancelled(View view);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class ViewScaler {
        public ExpandableView mView;
        public /* synthetic */ ExpandHelper this$0;

        public float getHeight() {
            return this.mView.getActualHeight();
        }

        public int getNaturalHeight() {
            NotificationStackScrollLayout.AnonymousClass11 anonymousClass11 = this.this$0.mCallback;
            ExpandableView expandableView = this.mView;
            anonymousClass11.getClass();
            return expandableView.getMaxContentHeight();
        }

        public void setHeight(float f) {
            this.this$0.mCurrentHeight = f;
        }

        public void setView(ExpandableView expandableView) {
            this.mView = expandableView;
        }
    }

    static {
        new AnonymousClass1("ViewScalerHeight");
    }

    private float getCurrentVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000);
        return this.mVelocityTracker.getYVelocity();
    }

    public static boolean isFullyExpanded(ExpandableView expandableView) {
        if (expandableView.getIntrinsicHeight() == expandableView.getMaxContentHeight()) {
            return !expandableView.isSummaryWithChildren() || expandableView.areChildrenExpanded();
        }
        return false;
    }

    public final ExpandableView findView$1(float f, float f2) {
        NotificationStackScrollLayout.AnonymousClass11 anonymousClass11 = this.mCallback;
        View view = this.mEventSource;
        if (view == null) {
            NotificationStackScrollLayout notificationStackScrollLayout = anonymousClass11.this$0;
            int i = NotificationStackScrollLayout.$r8$clinit;
            return notificationStackScrollLayout.getChildAtPosition(f, true, true, f2);
        }
        view.getLocationOnScreen(new int[2]);
        return anonymousClass11.this$0.getChildAtRawPosition(f + r2[0], f2 + r2[1]);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void finishExpanding(float r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ExpandHelper.finishExpanding(float, boolean, boolean):void");
    }

    @VisibleForTesting
    public ObjectAnimator getScaleAnimation() {
        return this.mScaleAnimation;
    }

    public final boolean isInside(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        View view2 = this.mEventSource;
        if (view2 != null) {
            view2.getLocationOnScreen(new int[2]);
            f += r3[0];
            f2 += r3[1];
        }
        view.getLocationOnScreen(new int[2]);
        float f3 = f - r4[0];
        float f4 = f2 - r4[1];
        if (f3 > 0.0f && f4 > 0.0f) {
            if ((f3 < ((float) view.getWidth())) & (f4 < ((float) view.getHeight()))) {
                return true;
            }
        }
        return false;
    }

    public final void maybeRecycleVelocityTracker(MotionEvent motionEvent) {
        if (this.mVelocityTracker != null) {
            if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1) {
                this.mVelocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0100  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ExpandHelper.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0162  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.ExpandHelper.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setEnabled(boolean z) {
        this.mEnabled = z;
    }

    public void setEventSource(View view) {
        this.mEventSource = view;
    }

    public void setGravity(int i) {
        this.mGravity = i;
    }

    public void setScrollAdapter(ScrollAdapter scrollAdapter) {
        this.mScrollAdapter = scrollAdapter;
    }

    @VisibleForTesting
    public boolean startExpanding(ExpandableView expandableView, int i) {
        RemoteInputView.RemoteEditText remoteEditText;
        ViewScaler viewScaler = this.mScaler;
        NotificationStackScrollLayout.AnonymousClass11 anonymousClass11 = this.mCallback;
        if (!(expandableView instanceof ExpandableNotificationRow)) {
            return false;
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
        RemoteInputView expandedRemoteInput = expandableNotificationRow.getPrivateLayout().getExpandedRemoteInput();
        if (i == 2 && expandedRemoteInput != null && (remoteEditText = expandedRemoteInput.mEditText) != null && remoteEditText.hasFocus() && expandedRemoteInput.isActive() && !TextUtils.isEmpty(expandedRemoteInput.getText())) {
            Log.d("ExpandHelper", "expandedRemoteInput isActive return false");
            return false;
        }
        if (!expandableNotificationRow.isContentExpandable()) {
            Log.d("ExpandHelper", "isContentExpandable false, skip.");
            return false;
        }
        this.mExpansionStyle = i;
        if (this.mExpanding && expandableView == this.mResizedView) {
            return true;
        }
        this.mExpanding = true;
        anonymousClass11.this$0.setIsExpandingNotification(true);
        anonymousClass11.setUserSwipingToExpand(expandableView, false);
        viewScaler.setView(expandableView);
        float height = viewScaler.getHeight();
        this.mOldHeight = height;
        this.mCurrentHeight = height;
        if (anonymousClass11.canChildBeExpanded(expandableView)) {
            this.mNaturalHeight = viewScaler.getNaturalHeight();
            int collapsedHeight = expandableView.getCollapsedHeight();
            this.mSmallSize = collapsedHeight;
            float f = collapsedHeight;
            float f2 = this.mOldHeight;
            if (f > f2) {
                this.mSmallSize = (int) f2;
            }
        } else {
            this.mNaturalHeight = this.mOldHeight;
        }
        InteractionJankMonitor.getInstance().begin(expandableView, 3);
        return true;
    }

    public final void trackVelocity(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                return;
            }
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            return;
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    @VisibleForTesting
    public void updateExpansion() {
        float currentSpan = (this.mSGD.getCurrentSpan() - this.mInitialTouchSpan) * 1.0f;
        float focusY = (this.mSGD.getFocusY() - this.mInitialTouchFocusY) * 1.0f * (this.mGravity == 80 ? -1.0f : 1.0f);
        float fAbs = Math.abs(currentSpan) + Math.abs(focusY) + 1.0f;
        float fAbs2 = ((Math.abs(currentSpan) * currentSpan) / fAbs) + ((Math.abs(focusY) * focusY) / fAbs) + this.mOldHeight;
        float f = this.mSmallSize;
        if (fAbs2 < f) {
            fAbs2 = f;
        }
        float f2 = this.mNaturalHeight;
        if (fAbs2 > f2) {
            fAbs2 = f2;
        }
        this.mScaler.setHeight(fAbs2);
        this.mLastFocusY = this.mSGD.getFocusY();
        this.mLastSpanY = this.mSGD.getCurrentSpan();
    }

    @VisibleForTesting
    public void finishExpanding(boolean z, float f) {
        finishExpanding(f, z, true);
    }
}
