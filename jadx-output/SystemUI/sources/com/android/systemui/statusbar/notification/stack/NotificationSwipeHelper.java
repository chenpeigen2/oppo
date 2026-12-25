package com.android.systemui.statusbar.notification.stack;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.SwipeHelper;
import com.android.systemui.SwipeHelper$$ExternalSyntheticLambda0;
import com.android.systemui.SwipeHelper$$ExternalSyntheticLambda1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.oplus.systemui.notification.row.OplusSwipeHelperEx;
import com.oplus.systemui.notification.row.swipe.OplusSwipeHelperExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationSwipeHelper extends SwipeHelper implements NotificationSwipeActionHelper {

    @VisibleForTesting
    protected static final long COVER_MENU_DELAY = 4000;
    public static final SourceType SWIPE_DISMISS = SourceType.from("SwipeDismiss");
    public NotificationCallback mCallback;
    public WeakReference mCurrMenuRowRef;
    public NotificationSwipeHelper$$ExternalSyntheticLambda0 mFalsingCheck;
    public boolean mIsExpanded;
    public View mMenuExposedView;
    public NotificationMenuRowPlugin.OnMenuEventListener mMenuListener;
    public NotificationRoundnessManager mNotificationRoundnessManager;
    public NotificationSwipeHelperEx mNotificationSwipeHelperEx;
    public boolean mPulsing;
    public View mTranslatingParentView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class Builder {
        public final DumpManager mDumpManager;
        public final FalsingManager mFalsingManager;
        public final FeatureFlags mFeatureFlags;
        public NotificationCallback mNotificationCallback;
        public final NotificationRoundnessManager mNotificationRoundnessManager;
        public NotificationMenuRowPlugin.OnMenuEventListener mOnMenuEventListener;
        public final Resources mResources;
        public final ViewConfiguration mViewConfiguration;

        public Builder(Resources resources, ViewConfiguration viewConfiguration, DumpManager dumpManager, FalsingManager falsingManager, FeatureFlags featureFlags, NotificationRoundnessManager notificationRoundnessManager) {
            this.mResources = resources;
            this.mViewConfiguration = viewConfiguration;
            this.mDumpManager = dumpManager;
            this.mFalsingManager = falsingManager;
            this.mFeatureFlags = featureFlags;
            this.mNotificationRoundnessManager = notificationRoundnessManager;
        }

        public final NotificationSwipeHelper build() {
            Resources resources = this.mResources;
            ViewConfiguration viewConfiguration = this.mViewConfiguration;
            NotificationCallback notificationCallback = this.mNotificationCallback;
            NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener = this.mOnMenuEventListener;
            NotificationSwipeHelper notificationSwipeHelper = new NotificationSwipeHelper();
            notificationSwipeHelper.mTranslation = 0.0f;
            notificationSwipeHelper.mSwipeHelperEx = (OplusSwipeHelperEx) DependencyEx.sDependency.getDependency(OplusSwipeHelperEx.class);
            notificationSwipeHelper.mIsSnapBackAnimationRunning = false;
            notificationSwipeHelper.mDownLocation = new float[2];
            SwipeHelper.AnonymousClass1 anonymousClass1 = new SwipeHelper.AnonymousClass1();
            anonymousClass1.this$0 = notificationSwipeHelper;
            anonymousClass1.mViewOffset = new int[2];
            VarHandle.storeStoreFence();
            notificationSwipeHelper.mPerformLongPress = anonymousClass1;
            notificationSwipeHelper.mDismissPendingMap = new ArrayMap();
            notificationSwipeHelper.requestDisallowInterceptTouchEvent = true;
            notificationSwipeHelper.mSnapBackDirection = 0.0f;
            ((SwipeHelper) notificationSwipeHelper).mCallback = notificationCallback;
            notificationSwipeHelper.mHandler = new Handler();
            notificationSwipeHelper.mVelocityTracker = VelocityTracker.obtain();
            notificationSwipeHelper.mPagingTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
            notificationSwipeHelper.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
            notificationSwipeHelper.mTouchSlop = viewConfiguration.getScaledTouchSlop();
            notificationSwipeHelper.mTouchSlopMultiplier = ViewConfiguration.getAmbiguousGestureMultiplier();
            notificationSwipeHelper.mLongPressTimeout = (long) (ViewConfiguration.getLongPressTimeout() * 1.0f);
            float f = resources.getDisplayMetrics().density;
            notificationSwipeHelper.setDensityScale(f);
            notificationCallback.onDensityScaleChange(f);
            notificationSwipeHelper.mFalsingThreshold = resources.getDimensionPixelSize(R.dimen.swipe_helper_falsing_threshold);
            notificationSwipeHelper.mFadeDependingOnAmountSwiped = resources.getBoolean(R.bool.config_fadeDependingOnAmountSwiped);
            notificationSwipeHelper.mFalsingManager = this.mFalsingManager;
            notificationSwipeHelper.mFeatureFlags = this.mFeatureFlags;
            notificationSwipeHelper.mSnapBackSpringConfig = new PhysicsAnimator.SpringConfig(200.0f, 0.75f);
            notificationSwipeHelper.mFlingAnimationUtils = new FlingAnimationUtils(resources.getDisplayMetrics(), notificationSwipeHelper.getMaxEscapeAnimDuration() / 1000.0f);
            notificationSwipeHelper.mNotificationRoundnessManager = this.mNotificationRoundnessManager;
            notificationSwipeHelper.mMenuListener = onMenuEventListener;
            notificationSwipeHelper.mCallback = notificationCallback;
            NotificationSwipeHelper$$ExternalSyntheticLambda0 notificationSwipeHelper$$ExternalSyntheticLambda0 = new NotificationSwipeHelper$$ExternalSyntheticLambda0();
            notificationSwipeHelper$$ExternalSyntheticLambda0.f$0 = notificationSwipeHelper;
            VarHandle.storeStoreFence();
            notificationSwipeHelper.mFalsingCheck = notificationSwipeHelper$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.mDumpManager.registerDumpable(notificationSwipeHelper);
            return notificationSwipeHelper;
        }

        public Builder setNotificationCallback(NotificationCallback notificationCallback) {
            this.mNotificationCallback = notificationCallback;
            return this;
        }

        public Builder setOnMenuEventListener(NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener) {
            this.mOnMenuEventListener = onMenuEventListener;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface NotificationCallback extends SwipeHelper.Callback {
        @Override // com.android.systemui.SwipeHelper.Callback
        /* bridge */ /* synthetic */ default int getConstrainSwipeStartPosition() {
            return super.getConstrainSwipeStartPosition();
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        /* synthetic */ float getFalsingThresholdFactor();

        float getTotalTranslationLength(View view);

        void handleChildViewDismissed(View view);

        boolean handleSwipeableViewTranslation(SwipeableView swipeableView, float f);

        void onDismiss();

        void onSnooze(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption);

        void resetMagneticStates();

        @Override // com.android.systemui.SwipeHelper.Callback
        /* synthetic */ void setMagneticAndRoundableTargets(View view);

        boolean shouldDismissQuickly();
    }

    public static boolean isTouchInView(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        int actualHeight = view instanceof ExpandableView ? ((ExpandableView) view).getActualHeight() : view.getHeight();
        int actualWidth = view instanceof NotificationShelf ? ((NotificationShelf) view).getActualWidth() : view.getWidth();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        HeadsUpToZoomUtils.INSTANCE.getClass();
        if (HeadsUpToZoomUtils.isOneHandedEnable) {
            float rawX2 = motionEvent.getRawX() - motionEvent.getX();
            float rawY2 = motionEvent.getRawY() - motionEvent.getY();
            rawX = motionEvent.getRawX() - rawX2;
            rawY = motionEvent.getRawY() - rawY2;
        }
        int i = (int) rawX;
        int i2 = (int) rawY;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return new Rect(i3, i4, actualWidth + i3, actualHeight + i4).contains(i, i2);
    }

    public final void clearExposedMenuView(String str) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d("NotificationSwipeHelper", "clearExposedMenuView, reason: ".concat(str));
        }
        setExposedMenuView(null);
    }

    @VisibleForTesting
    public Animator createTranslationAnimation(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void dismiss(View view, float f) {
        superDismissChild(view, f, !swipedFastEnough());
        NotificationCallback notificationCallback = this.mCallback;
        if (notificationCallback.shouldDismissQuickly()) {
            notificationCallback.handleChildViewDismissed(view);
        }
        notificationCallback.onDismiss();
        handleMenuCoveredOrDismissed();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        getNotificationSwipeHelperEx().dump(printWriter, this.mMenuExposedView, this.mTranslatingParentView);
    }

    public NotificationMenuRowPlugin getCurrentMenuRow() {
        WeakReference weakReference = this.mCurrMenuRowRef;
        if (weakReference == null) {
            return null;
        }
        return (NotificationMenuRowPlugin) weakReference.get();
    }

    @Override // com.android.systemui.SwipeHelper
    @VisibleForTesting
    public float getEscapeVelocity() {
        return super.getEscapeVelocity();
    }

    public View getExposedMenuView() {
        return this.mMenuExposedView;
    }

    @VisibleForTesting
    public Runnable getFalsingCheck() {
        return this.mFalsingCheck;
    }

    @VisibleForTesting
    public Handler getHandler() {
        return this.mHandler;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public float getMinDismissVelocity() {
        return getEscapeVelocity();
    }

    public final NotificationSwipeHelperEx getNotificationSwipeHelperEx() {
        if (this.mNotificationSwipeHelperEx == null) {
            NotificationSwipeHelperEx notificationSwipeHelperEx = (NotificationSwipeHelperEx) DependencyEx.sDependency.getDependency(NotificationSwipeHelperEx.class);
            this.mNotificationSwipeHelperEx = notificationSwipeHelperEx;
            notificationSwipeHelperEx.setBase(this);
        }
        NotificationSwipeHelperEx notificationSwipeHelperEx2 = this.mNotificationSwipeHelperEx;
        this.mNotificationSwipeHelperEx = notificationSwipeHelperEx2;
        return notificationSwipeHelperEx2;
    }

    public View getTranslatingParentView() {
        return this.mTranslatingParentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.SwipeHelper
    public final float getTranslation(View view) {
        if (view instanceof SwipeableView) {
            return ((SwipeableView) view).getTranslation();
        }
        return 0.0f;
    }

    @Override // com.android.systemui.SwipeHelper
    @VisibleForTesting
    public Animator getViewTranslationAnimator(View view, float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (this.mNotificationSwipeHelperEx.isOplusCustomRow(view)) {
            return this.mNotificationSwipeHelperEx.getTranslateViewAnimator(view, f, animatorUpdateListener);
        }
        PhysicsAnimator.getInstance(view).cancel();
        return view instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) view).getTranslateViewAnimator(f, animatorUpdateListener) : this.mSwipeHelperEx.isOplusCustomRow(view) ? this.mSwipeHelperEx.getTranslateViewAnimator(view, f, animatorUpdateListener) : createTranslationAnimation(view, f, animatorUpdateListener);
    }

    @VisibleForTesting
    public void handleMenuCoveredOrDismissed() {
        View exposedMenuView = getExposedMenuView();
        if (exposedMenuView == null || exposedMenuView != this.mTranslatingParentView) {
            return;
        }
        clearExposedMenuView("handleMenuCoveredOrDismissed");
    }

    @VisibleForTesting
    public void handleMenuRowSwipe(MotionEvent motionEvent, View view, float f, NotificationMenuRowPlugin notificationMenuRowPlugin) {
        if (!notificationMenuRowPlugin.shouldShowMenu() || getNotificationSwipeHelperEx().shouldNotShowMenuExt(motionEvent, view, f, notificationMenuRowPlugin)) {
            if (isDismissGesture(motionEvent)) {
                dismiss(view, f);
                return;
            } else {
                snapClosed(view, f);
                notificationMenuRowPlugin.onSnapClosed();
                return;
            }
        }
        if (notificationMenuRowPlugin.isSnappedAndOnSameSide()) {
            boolean zIsDismissGesture = isDismissGesture(motionEvent);
            if (notificationMenuRowPlugin.isWithinSnapMenuThreshold() && !zIsDismissGesture) {
                notificationMenuRowPlugin.onSnapOpen();
                snapChild(notificationMenuRowPlugin.getMenuSnapTarget(), f, view);
                return;
            } else if (zIsDismissGesture && (!notificationMenuRowPlugin.shouldSnapBack() || swipedFastEnough() || swipedFarEnough())) {
                dismiss(view, f);
                notificationMenuRowPlugin.onDismiss();
                return;
            } else {
                snapClosed(view, f);
                notificationMenuRowPlugin.onSnapClosed();
                return;
            }
        }
        boolean zIsDismissGesture2 = isDismissGesture(motionEvent);
        boolean zIsTowardsMenu = notificationMenuRowPlugin.isTowardsMenu(f);
        boolean z = false;
        boolean z2 = getEscapeVelocity() <= Math.abs(f);
        boolean z3 = !notificationMenuRowPlugin.canBeDismissed() && ((double) (motionEvent.getEventTime() - motionEvent.getDownTime())) >= 200.0d;
        boolean z4 = zIsTowardsMenu && !zIsDismissGesture2;
        boolean z5 = !swipedFarEnough() && notificationMenuRowPlugin.isSwipedEnoughToShowMenu() && (!z2 || z3);
        boolean z6 = (!z2 || zIsTowardsMenu || zIsDismissGesture2) ? false : true;
        boolean z7 = notificationMenuRowPlugin.shouldShowGutsOnSnapOpen() || (this.mIsExpanded && !this.mPulsing);
        if (z5 || (z6 && z7)) {
            z = true;
        }
        int menuSnapTarget = notificationMenuRowPlugin.getMenuSnapTarget();
        if ((z4 || z) && menuSnapTarget != 0) {
            snapChild(menuSnapTarget, f, view);
            notificationMenuRowPlugin.onSnapOpen();
        } else if (zIsDismissGesture2 && (!zIsTowardsMenu || swipedFastEnough() || swipedFarEnough())) {
            dismiss(view, f);
            notificationMenuRowPlugin.onDismiss();
        } else {
            snapClosed(view, f);
            notificationMenuRowPlugin.onSnapClosed();
        }
    }

    @VisibleForTesting
    public void initializeRow(SwipeableView swipeableView) {
        if (swipeableView instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) swipeableView;
            if (expandableNotificationRow.isHeadsUpState() && expandableNotificationRow.mPinnedStatus.isPinned()) {
                return;
            }
        }
        if (swipeableView.hasFinishedInitialization()) {
            NotificationMenuRowPlugin notificationMenuRowPluginCreateMenu = swipeableView.createMenu();
            setCurrentMenuRow(notificationMenuRowPluginCreateMenu);
            if (notificationMenuRowPluginCreateMenu != null) {
                notificationMenuRowPluginCreateMenu.setMenuClickListener(this.mMenuListener);
                notificationMenuRowPluginCreateMenu.onTouchStart();
            }
        }
    }

    @Override // com.android.systemui.SwipeHelper
    public final void onChildSnappedBack(float f, View view) {
        super.mCallback.onChildSnappedBack(f, view);
        NotificationMenuRowPlugin currentMenuRow = getCurrentMenuRow();
        if (currentMenuRow != null && f == 0.0f) {
            getNotificationSwipeHelperEx().onChildSnappedBack(this, view, currentMenuRow);
        }
        InteractionJankMonitor.getInstance().end(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.SwipeHelper
    public final void onDownUpdate(View view) {
        this.mTranslatingParentView = view;
        NotificationMenuRowPlugin currentMenuRow = getCurrentMenuRow();
        if (currentMenuRow != null) {
            currentMenuRow.onTouchStart();
        }
        setCurrentMenuRow(null);
        getHandler().removeCallbacks(getFalsingCheck());
        resetExposedMenuView(true, false);
        if (view instanceof SwipeableView) {
            initializeRow((SwipeableView) view);
        }
    }

    @Override // com.android.systemui.SwipeHelper, com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.mIsSwiping;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        View swipedView = getSwipedView();
        if (!z && swipedView != null) {
            InteractionJankMonitor.getInstance().begin(swipedView, 4);
        }
        return zOnInterceptTouchEvent;
    }

    public final void onMenuShown(View view) {
        setExposedMenuView(getTranslatingParentView());
        NotificationCallback notificationCallback = this.mCallback;
        notificationCallback.onDragCancelled(view);
        Handler handler = getHandler();
        if (notificationCallback.isAntiFalsingNeeded()) {
            handler.removeCallbacks(getFalsingCheck());
            handler.postDelayed(getFalsingCheck(), COVER_MENU_DELAY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void resetExposedMenuView(boolean z, boolean z2) {
        if (!shouldResetMenu(z2)) {
            getNotificationSwipeHelperEx().snapBackTranslatingRowIfMenuExposedViewNull(this, this.mMenuExposedView, this.mTranslatingParentView, z);
            return;
        }
        View exposedMenuView = getExposedMenuView();
        if (z) {
            Animator viewTranslationAnimator = getViewTranslationAnimator(exposedMenuView, 0.0f, null);
            if (viewTranslationAnimator != null) {
                viewTranslationAnimator.start();
            }
        } else if (exposedMenuView instanceof SwipeableView) {
            SwipeableView swipeableView = (SwipeableView) exposedMenuView;
            if (!swipeableView.isRemoved()) {
                swipeableView.resetTranslation();
            }
        }
        clearExposedMenuView("resetExposedMenuView");
    }

    @VisibleForTesting
    public void setCurrentMenuRow(NotificationMenuRowPlugin notificationMenuRowPlugin) {
        this.mCurrMenuRowRef = notificationMenuRowPlugin != null ? new WeakReference(notificationMenuRowPlugin) : null;
    }

    public void setExposedMenuView(View view) {
        this.mMenuExposedView = view;
    }

    public void setIsExpanded(boolean z) {
        this.mIsExpanded = z;
    }

    public void setPulsing(boolean z) {
        this.mPulsing = z;
    }

    @VisibleForTesting
    public void setTranslatingParentView(View view) {
        this.mTranslatingParentView = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.SwipeHelper
    public final void setTranslation(float f, View view) {
        if (view instanceof SwipeableView) {
            SwipeableView swipeableView = (SwipeableView) view;
            if (this.mCallback.handleSwipeableViewTranslation(swipeableView, f)) {
                return;
            }
            swipeableView.setTranslation(f);
        }
    }

    @VisibleForTesting
    public boolean shouldResetMenu(boolean z) {
        View view = this.mMenuExposedView;
        if (view != null) {
            return z || view != this.mTranslatingParentView;
        }
        return false;
    }

    @Override // com.android.systemui.SwipeHelper
    public final void snapChild(float f, float f2, View view) {
        NotificationCallback notificationCallback = this.mCallback;
        if (view instanceof SwipeableView) {
            superSnapChild(view, f, f2);
        }
        notificationCallback.onMagneticInteractionEnd(view, f2, false);
        notificationCallback.onDragCancelled(view);
        if (f == 0.0f) {
            handleMenuCoveredOrDismissed();
        }
    }

    @VisibleForTesting
    public void snapClosed(View view, float f) {
        snapChild(0.0f, f, view);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void snapOpen(View view, int i, float f) {
        snapChild(i, f, view);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper
    public final void snooze(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
        this.mCallback.onSnooze(statusBarNotification, snoozeOption);
    }

    @VisibleForTesting
    public void superDismissChild(View view, float f, boolean z) {
        dismissChild(view, f, null, 0L, z, 0L, false);
    }

    @VisibleForTesting
    public void superSnapChild(View view, float f, float f2) {
        Animator animator;
        boolean zCanChildBeDismissed = super.mCallback.canChildBeDismissed(view);
        ((OplusSwipeHelperExImpl) getSwipeHelperEx()).isTouchDown = false;
        this.mSnapBackDirection = getTranslation(view) - f;
        boolean z = view instanceof ExpandableNotificationRow;
        if (z && (animator = ((ExpandableNotificationRow) view).mTranslateAnim) != null) {
            animator.cancel();
        }
        PhysicsAnimator.getInstance(view).cancel();
        PhysicsAnimator.SpringConfig springConfig = this.mSnapBackSpringConfig;
        PhysicsAnimator<View> physicsAnimatorSpring = z ? PhysicsAnimator.getInstance((ExpandableNotificationRow) view).spring(FloatPropertyCompat.createFloatPropertyCompat(ExpandableNotificationRow.TRANSLATE_CONTENT), f, f2, springConfig) : this.mSwipeHelperEx.isOplusCustomRow(view) ? PhysicsAnimator.getInstance(view).spring(FloatPropertyCompat.createFloatPropertyCompat(this.mSwipeHelperEx.getTranslateContent(view)), f, f2, springConfig) : PhysicsAnimator.getInstance(view).spring(DynamicAnimation.TRANSLATION_X, f, f2, springConfig);
        SwipeHelper$$ExternalSyntheticLambda0 swipeHelper$$ExternalSyntheticLambda0 = new SwipeHelper$$ExternalSyntheticLambda0();
        swipeHelper$$ExternalSyntheticLambda0.f$0 = this;
        swipeHelper$$ExternalSyntheticLambda0.f$1 = zCanChildBeDismissed;
        swipeHelper$$ExternalSyntheticLambda0.f$2 = f;
        VarHandle.storeStoreFence();
        physicsAnimatorSpring.addUpdateListener(swipeHelper$$ExternalSyntheticLambda0);
        SwipeHelper$$ExternalSyntheticLambda1 swipeHelper$$ExternalSyntheticLambda1 = new SwipeHelper$$ExternalSyntheticLambda1();
        swipeHelper$$ExternalSyntheticLambda1.f$0 = this;
        swipeHelper$$ExternalSyntheticLambda1.f$1 = view;
        swipeHelper$$ExternalSyntheticLambda1.f$2 = zCanChildBeDismissed;
        swipeHelper$$ExternalSyntheticLambda1.f$3 = f;
        VarHandle.storeStoreFence();
        physicsAnimatorSpring.addEndListener(swipeHelper$$ExternalSyntheticLambda1);
        this.mSnappingChild = true;
        this.mNotificationSwipeHelperEx.prepareSnapAnimationIfNeeded(view, physicsAnimatorSpring);
        physicsAnimatorSpring.start();
    }

    @Override // com.android.systemui.SwipeHelper
    @VisibleForTesting
    public boolean swipedFarEnough() {
        float translation = getTranslation(this.mTouchedView);
        float measuredWidth = this.mTouchedView.getMeasuredWidth();
        return Math.abs(translation) > ((OplusSwipeHelperExImpl) getSwipeHelperEx()).getSwipeFarEnoughFraction(measuredWidth) * measuredWidth;
    }

    @Override // com.android.systemui.SwipeHelper
    @VisibleForTesting
    public boolean swipedFastEnough() {
        float xVelocity = this.mVelocityTracker.getXVelocity();
        float translation = getTranslation(this.mTouchedView);
        if (Math.abs(xVelocity) > getEscapeVelocity()) {
            if ((xVelocity > 0.0f) == (translation > 0.0f)) {
                return true;
            }
        }
        return false;
    }
}
