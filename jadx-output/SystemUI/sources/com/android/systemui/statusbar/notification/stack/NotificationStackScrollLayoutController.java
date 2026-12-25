package com.android.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.util.Property;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.R;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.NotificationSwipeActionHelper;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.QSHeaderBoundsProvider;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.DragDownHelper;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProvider;
import com.android.systemui.statusbar.notification.collection.provider.VisibilityLocationProviderDelegator;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpNotificationViewControllerEmptyImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.row.NotificationSnooze;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationListViewBinder;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.Assert;
import com.android.systemui.util.settings.SecureSettings;
import com.oplus.systemui.notification.NotificationExtFlag;
import com.oplus.systemui.notification.headsup.OplusHeadsUp;
import com.oplus.systemui.statusbar.notification.stack.NotificationRoundnessManagerExtImp;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationStackScrollLayoutController implements Dumpable {
    public static final boolean DEBUG = Log.isLoggable("StackScrollerController", 3);
    public static final AnonymousClass2 HIDE_ALPHA_PROPERTY;
    public static final AnonymousClass2 HIDE_DURING_REBINDING_PROPERTY;
    public final ActivityStarter mActivityStarter;
    public final boolean mAllowLongPress;
    public int mBarState;
    public final ColorUpdateLogger mColorUpdateLogger;
    public final ConfigurationController mConfigurationController;

    @VisibleForTesting
    final ConfigurationController.ConfigurationListener mConfigurationListener;
    public final NotificationDismissibilityProvider mDismissibilityProvider;
    public final DynamicPrivacyController mDynamicPrivacyController;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final GroupExpansionManager mGroupExpansionManager;
    public HeadsUpAppearanceController mHeadsUpAppearanceController;
    public final HeadsUpManager mHeadsUpManager;
    public ObjectAnimator mHideAlphaAnimator;
    public Boolean mIsDownInSideEmptyArea = Boolean.FALSE;
    public final InteractionJankMonitor mJankMonitor;
    public final KeyguardMediaController mKeyguardMediaController;
    public final NotificationStackScrollLayoutController$$ExternalSyntheticLambda0 mLockscreenModeChangedListener;
    public final OplusLockscreenShadeTransitionControllerEx mLockscreenNotificationTransitionController;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final AnonymousClass7 mLockscreenUserChangeListener;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final NotificationStackScrollLogger mLogger;
    public View mLongPressedView;
    public final MagneticNotificationRowManager mMagneticNotificationRowManager;
    public final AnonymousClass9 mMagneticSwipeInfoProvider;
    public float mMaxAlphaForGlanceableHub;
    public float mMaxAlphaForKeyguard;
    public String mMaxAlphaForKeyguardSource;
    public float mMaxAlphaForRebind;
    public float mMaxAlphaForUnhide;
    public float mMaxAlphaFromLightOSCapsule;
    public float mMaxAlphaFromView;
    public final AnonymousClass8 mMenuEventListener;
    public final MetricsLogger mMetricsLogger;
    public final NotifCollection mNotifCollection;
    public final NotifPipeline mNotifPipeline;

    @VisibleForTesting
    final NotificationSwipeHelper.NotificationCallback mNotificationCallback;
    public final NotificationGutsManager mNotificationGutsManager;
    public final NotificationListContainer mNotificationListContainer;
    public final NotificationRoundnessManager mNotificationRoundnessManager;
    public final Provider mNotificationStackScrollLayoutControllerExt;
    public final NotificationStackSizeCalculator mNotificationStackSizeCalculator;
    public final NotificationTargetsHelper mNotificationTargetsHelper;
    public final NotificationsController mNotificationsController;

    @VisibleForTesting
    final View.OnAttachStateChangeListener mOnAttachStateChangeListener;
    public final AnonymousClass11 mOnHeadsUpChangedListener;
    public final PowerInteractor mPowerInteractor;
    public ObjectAnimator mRebindAlphaAnimator;
    public final NotificationSectionsManager mSectionsManager;
    public final SensitiveNotificationProtectionController mSensitiveNotificationProtectionController;
    public final AnonymousClass4 mSensitiveStateChangedListener;
    public final ShadeController mShadeController;
    public final AnonymousClass6 mStateListener;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public final NotificationSwipeHelper mSwipeHelper;
    public final TouchHandler mTouchHandler;
    public final UiEventLogger mUiEventLogger;
    public final NotificationStackScrollLayout mView;
    public final NotificationVisibilityProvider mVisibilityProvider;
    public Map mVisibleStatusBarNotificationChips;
    public final Provider mWindowRootView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.mColorUpdateLogger.logTriggerEvent("NSSLC.onViewAttachedToWindow()");
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mConfigurationController.addCallback(notificationStackScrollLayoutController.mConfigurationListener);
            int state = this.this$0.mStatusBarStateController.getState();
            NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.this$0;
            if (state != notificationStackScrollLayoutController2.mBarState) {
                notificationStackScrollLayoutController2.mStateListener.onStateChanged(state);
                this.this$0.mStateListener.onStatePostChange();
            }
            NotificationStackScrollLayoutController notificationStackScrollLayoutController3 = this.this$0;
            ((StatusBarStateControllerImpl) notificationStackScrollLayoutController3.mStatusBarStateController).addCallback(notificationStackScrollLayoutController3.mStateListener, 2);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.mColorUpdateLogger.logTriggerEvent("NSSLC.onViewDetachedFromWindow()");
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mConfigurationController.removeCallback(notificationStackScrollLayoutController.mConfigurationListener);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.this$0;
            notificationStackScrollLayoutController2.mStatusBarStateController.removeCallback(notificationStackScrollLayoutController2.mStateListener);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$10, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass10 implements NotificationSwipeHelper.NotificationCallback {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.SwipeHelper.Callback
        public final boolean canChildBeDismissed(View view) {
            Provider provider = this.this$0.mNotificationStackScrollLayoutControllerExt;
            if (((NotificationStackScrollLayoutControllerExt) provider.get()).isOplusCustomRow(view)) {
                return ((NotificationStackScrollLayoutControllerExt) provider.get()).canOplusCustomRowBeDismiss(view);
            }
            int i = NotificationStackScrollLayout.$r8$clinit;
            if (view instanceof ExpandableNotificationRow) {
                return ((ExpandableNotificationRow) view).canExpandableViewBeDismissed();
            }
            return false;
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final boolean canChildBeDismissedInDirection(View view, boolean z) {
            Provider provider = this.this$0.mNotificationStackScrollLayoutControllerExt;
            return ((NotificationStackScrollLayoutControllerExt) provider.get()).getHasOplusLogic() ? ((NotificationStackScrollLayoutControllerExt) provider.get()).canChildBeDismissedInDirectionOverride(view, z) : canChildBeDismissed(view);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final View getChildAtPosition(MotionEvent motionEvent) {
            ExpandableNotificationRow notificationParent;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            ExpandableView childAtPosition = notificationStackScrollLayoutController.mView.getChildAtPosition(motionEvent.getX(), true, false, motionEvent.getY());
            if (!(childAtPosition instanceof NotificationShelf) || NotificationSwipeHelper.isTouchInView(motionEvent, (NotificationShelf) childAtPosition)) {
                return ((childAtPosition instanceof ExpandableNotificationRow) && (notificationParent = ((ExpandableNotificationRow) childAtPosition).getNotificationParent()) != null && notificationParent.mChildrenExpanded && (notificationParent.areGutsExposed() || notificationStackScrollLayoutController.mSwipeHelper.getExposedMenuView() == notificationParent)) ? notificationParent : childAtPosition;
            }
            return null;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
        public int getConstrainSwipeStartPosition() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            Provider provider = notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt;
            NotificationMenuRowPlugin currentMenuRow = notificationStackScrollLayoutController.mSwipeHelper.getCurrentMenuRow();
            if (currentMenuRow != null) {
                return ((NotificationStackScrollLayoutControllerExt) provider.get()).getHasOplusLogic() ? ((NotificationStackScrollLayoutControllerExt) provider.get()).getConstrainSwipeStartPosition(currentMenuRow) : Math.abs(currentMenuRow.getMenuSnapTarget());
            }
            return 0;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
        public float getFalsingThresholdFactor() {
            return ShadeViewController.getFalsingThresholdFactor((WakefulnessModel) this.this$0.mPowerInteractor.getDetailedWakefulness().getValue());
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final ExpandableNotificationRow getSwipeTarget(ExpandableNotificationRow expandableNotificationRow) {
            ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
            return (notificationParent != null && notificationParent.mChildrenExpanded && notificationParent.getAttachedChildren().size() == 1 && this.this$0.mDismissibilityProvider.isDismissable(notificationParent.getKey())) ? getSwipeTarget(notificationParent) : expandableNotificationRow;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final float getTotalTranslationLength(View view) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            if (!notificationStackScrollLayout.mDismissUsingRowTranslationX) {
                return view.getMeasuredWidth();
            }
            float measuredWidth = view.getMeasuredWidth();
            float measuredWidth2 = notificationStackScrollLayout.getMeasuredWidth();
            return measuredWidth2 - ((measuredWidth2 - measuredWidth) / 2.0f);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final void handleChildViewDismissed(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            Provider provider = notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayoutController.mMagneticNotificationRowManager.resetRoundness();
            NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayoutController.mLogger;
            if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
                notificationStackScrollLogger.logOnSwipeEnd(((ExpandableNotificationRow) view).getLoggingKey(), "handleChildViewDismissed", notificationStackScrollLayout.getClearAllInProgress());
            }
            notificationStackScrollLayout.updateFirstAndLastBackgroundViews();
            NotificationRoundnessManager notificationRoundnessManager = notificationStackScrollLayout.mController.getNotificationRoundnessManager();
            NotificationRoundnessManagerExt notificationRoundnessManagerExt = notificationRoundnessManager.mExt;
            notificationRoundnessManagerExt.getClass();
            if (!(notificationRoundnessManagerExt instanceof NotificationRoundnessManagerExtImp)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(null);
                arrayList.add(null);
                arrayList.add(null);
                notificationRoundnessManager.setViewsAffectedBySwipe(arrayList);
            }
            notificationStackScrollLayout.mShelf.updateAppearance();
            if (notificationStackScrollLayout.getClearAllInProgress()) {
                return;
            }
            boolean z = view instanceof ExpandableNotificationRow;
            if (z) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mIsHeadsUp) {
                    notificationStackScrollLayoutController.mHeadsUpManager.addSwipedOutNotification(expandableNotificationRow.getKey());
                }
                expandableNotificationRow.performDismiss(false);
            }
            if (((NotificationStackScrollLayoutControllerExt) provider.get()).isOplusCustomRow(view)) {
                ((NotificationStackScrollLayoutControllerExt) provider.get()).dismissOplusCustomRow(view);
            }
            NotificationStackScrollLogger notificationStackScrollLogger2 = notificationStackScrollLayout.mLogger;
            if (notificationStackScrollLogger2 != null && z) {
                notificationStackScrollLogger2.logAddSwipedOutView(((ExpandableNotificationRow) view).getLoggingKey(), notificationStackScrollLayout.mClearAllInProgress);
            }
            notificationStackScrollLayout.mSwipedOutViews.add(view);
            notificationStackScrollLayoutController.mFalsingCollector.getClass();
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final boolean handleSwipeableViewTranslation(SwipeableView swipeableView, float f) {
            if (!(swipeableView instanceof ExpandableNotificationRow)) {
                return false;
            }
            return this.this$0.mMagneticNotificationRowManager.setMagneticRowTranslation((ExpandableNotificationRow) swipeableView, f);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final boolean isAntiFalsingNeeded() {
            return this.this$0.mView.onKeyguard();
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onBeginDrag(View view) {
            this.this$0.mView.onSwipeBegin(view);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onChildDismissed(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            Provider provider = notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt;
            if (((NotificationStackScrollLayoutControllerExt) provider.get()).isOplusCustomRow(view)) {
                ((NotificationStackScrollLayoutControllerExt) provider.get()).removeFromTransientContainer(view);
            }
            NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayoutController.mLogger;
            if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
                notificationStackScrollLogger.logOnChildDismissed(((ExpandableNotificationRow) view).getLoggingKey(), notificationStackScrollLayoutController.mView.getClearAllInProgress());
            }
            if (view instanceof ActivatableNotificationView) {
                ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) view;
                if (!activatableNotificationView.mDismissed) {
                    handleChildViewDismissed(view);
                }
                activatableNotificationView.removeFromTransientContainer();
                if (activatableNotificationView instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) activatableNotificationView).removeChildrenWithKeepInParent();
                }
            }
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onChildNotDismissed(View view, boolean z, boolean z2) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayoutController.mLogger;
            if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
                notificationStackScrollLogger.logOnChildNotDismissed(((ExpandableNotificationRow) view).getLoggingKey(), z, z2);
            }
            if (z2) {
                return;
            }
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            NotificationStackScrollLogger notificationStackScrollLogger2 = notificationStackScrollLayout.mLogger;
            if (notificationStackScrollLogger2 != null && (view instanceof ExpandableNotificationRow)) {
                notificationStackScrollLogger2.logRemoveSwipedOutView(((ExpandableNotificationRow) view).getLoggingKey(), notificationStackScrollLayout.mClearAllInProgress);
            }
            notificationStackScrollLayout.mSwipedOutViews.remove(view);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onChildSnapBackOvershoots() {
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onChildSnappedBack(float f, View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.updateFirstAndLastBackgroundViews();
            NotificationRoundnessManager notificationRoundnessManager = notificationStackScrollLayout.mController.getNotificationRoundnessManager();
            NotificationRoundnessManagerExt notificationRoundnessManagerExt = notificationRoundnessManager.mExt;
            notificationRoundnessManagerExt.getClass();
            if (!(notificationRoundnessManagerExt instanceof NotificationRoundnessManagerExtImp)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(null);
                arrayList.add(null);
                arrayList.add(null);
                notificationRoundnessManager.setViewsAffectedBySwipe(arrayList);
            }
            notificationStackScrollLayout.mShelf.updateAppearance();
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                boolean zIsFullScreenCapable = expandableNotificationRow.getEntryAdapter().isFullScreenCapable();
                if (!expandableNotificationRow.mPinnedStatus.isPinned() || canChildBeDismissed(expandableNotificationRow) || zIsFullScreenCapable || expandableNotificationRow.areGutsExposed()) {
                    return;
                }
                notificationStackScrollLayoutController.mHeadsUpManager.removeNotification(expandableNotificationRow.getKey(), true, "onChildSnappedBack");
            }
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onDensityScaleChange(float f) {
            this.this$0.mMagneticNotificationRowManager.onDensityChange(f);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final void onDismiss() {
            this.this$0.mNotificationGutsManager.closeAndSaveGuts(true, false, false, false);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onDragCancelled(View view) {
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onLongPressSent(View view) {
            this.this$0.mLongPressedView = view;
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onMagneticInteractionEnd(View view, float f, boolean z) {
            if (view instanceof ExpandableNotificationRow) {
                this.this$0.mMagneticNotificationRowManager.onMagneticInteractionEnd((ExpandableNotificationRow) view, z, Float.valueOf(f));
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final void onSnooze(StatusBarNotification statusBarNotification, NotificationSwipeActionHelper.SnoozeOption snoozeOption) {
            this.this$0.mNotificationsController.setNotificationSnoozed(statusBarNotification, snoozeOption);
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final void onSwipeOutAnimStart(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLogger notificationStackScrollLogger = notificationStackScrollLayoutController.mLogger;
            if (notificationStackScrollLogger == null || !(view instanceof ExpandableNotificationRow)) {
                return;
            }
            notificationStackScrollLogger.logOnSwipeBegin(((ExpandableNotificationRow) view).getLoggingKey(), "onSwipeOutAnimStart", notificationStackScrollLayoutController.mView.getClearAllInProgress());
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final void resetMagneticStates() {
            this.this$0.mMagneticNotificationRowManager.reset();
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback, com.android.systemui.SwipeHelper.Callback
        public void setMagneticAndRoundableTargets(View view) {
            if (view instanceof ExpandableNotificationRow) {
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
                notificationStackScrollLayoutController.mMagneticNotificationRowManager.setMagneticAndRoundableTargets((ExpandableNotificationRow) view, notificationStackScrollLayoutController.mView, notificationStackScrollLayoutController.mSectionsManager);
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper.NotificationCallback
        public final boolean shouldDismissQuickly() {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            return notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAmbientState.mDozeAmount == 0.0f;
        }

        @Override // com.android.systemui.SwipeHelper.Callback
        public final boolean updateSwipeProgress(View view, float f, boolean z) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$11, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass11 implements OnHeadsUpChangedListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            this.this$0.mView.setInHeadsUpPinnedMode(z);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationEntry topEntry = notificationStackScrollLayoutController.mHeadsUpManager.getTopEntry();
            notificationStackScrollLayoutController.mView.setTopHeadsUpRow(topEntry != null ? topEntry.getRow() : null);
            notificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$12, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass12 implements NotifCollectionListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
            notificationStackScrollLayout.getClass();
            if (!notificationEntry.rowExists() || notificationEntry.getSbn().isClearable() || notificationStackScrollLayout.mExt.canViewBeDismissed(notificationEntry)) {
                return;
            }
            ExpandableNotificationRow row = notificationEntry.getRow();
            boolean z = notificationStackScrollLayout.mIsExpanded || NotificationStackScrollLayout.isPinnedHeadsUp(row);
            if (row.getProvider() != null) {
                notificationStackScrollLayout.mSwipeHelper.snapChildIfNeeded(row, z, row.getProvider().isMenuVisible() ? row.getTranslation() : 0.0f);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends Property {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Class cls, String str, int i) {
            super(cls, str);
            this.$r8$classId = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    return Float.valueOf(((NotificationStackScrollLayoutController) obj).mMaxAlphaForUnhide);
                default:
                    return Float.valueOf(((NotificationStackScrollLayoutController) obj).mMaxAlphaForRebind);
            }
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    ((NotificationStackScrollLayoutController) obj).setMaxAlphaForUnhide(((Float) obj2).floatValue());
                    break;
                default:
                    ((NotificationStackScrollLayoutController) obj).setMaxAlphaForRebind(((Float) obj2).floatValue());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            boolean z = NotificationStackScrollLayoutController.DEBUG;
            notificationStackScrollLayoutController.updateSensitivenessWithAnimation(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$5, reason: invalid class name */
    public final class AnonymousClass5 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            boolean z = NotificationStackScrollLayoutController.DEBUG;
            notificationStackScrollLayoutController.mNotificationStackSizeCalculator.updateResources();
            notificationStackScrollLayoutController.mView.mSectionsManager.reinflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.mView.mSectionsManager.reinflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onFontChanged(Configuration configuration) {
            onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() throws Resources.NotFoundException {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mColorUpdateLogger.logTriggerEvent("NSSLC.onThemeChanged()", "mode=" + notificationStackScrollLayoutController.mConfigurationController.getNightModeName());
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            int dimensionPixelSize = notificationStackScrollLayout.getResources().getDimensionPixelSize(R.dimen.notification_corner_radius);
            if (notificationStackScrollLayout.mCornerRadius != dimensionPixelSize) {
                notificationStackScrollLayout.mCornerRadius = dimensionPixelSize;
                notificationStackScrollLayout.invalidate();
            }
            for (int i = 0; i < notificationStackScrollLayout.getChildCount(); i++) {
                View childAt = notificationStackScrollLayout.getChildAt(i);
                if (childAt instanceof ActivatableNotificationView) {
                    ((ActivatableNotificationView) childAt).updateBackgroundColors();
                }
            }
            notificationStackScrollLayout.updateDecorViews();
            notificationStackScrollLayout.mSectionsManager.reinflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mColorUpdateLogger.logTriggerEvent("NSSLC.onUiModeChanged()", "mode=" + notificationStackScrollLayoutController.mConfigurationController.getNightModeName());
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            for (int i = 0; i < notificationStackScrollLayout.getChildCount(); i++) {
                View childAt = notificationStackScrollLayout.getChildAt(i);
                if (childAt instanceof ActivatableNotificationView) {
                    ((ActivatableNotificationView) childAt).updateBackgroundColors();
                }
            }
            notificationStackScrollLayout.updateDecorViews();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$6, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass6 implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            notificationStackScrollLayoutController.mBarState = i;
            notificationStackScrollLayoutController.mView.setStatusBarState(i);
            if (i == 1) {
                ((GroupExpansionManagerImpl) notificationStackScrollLayoutController.mGroupExpansionManager).collapseGroups();
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStatePostChange() {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            SysuiStatusBarStateController sysuiStatusBarStateController = notificationStackScrollLayoutController.mStatusBarStateController;
            StatusBarStateControllerImpl statusBarStateControllerImpl = (StatusBarStateControllerImpl) sysuiStatusBarStateController;
            int i = 1;
            notificationStackScrollLayoutController.updateSensitivenessWithAnimation(statusBarStateControllerImpl.getState() == 0 && statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide);
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            ((StatusBarStateControllerImpl) sysuiStatusBarStateController).getClass();
            notificationStackScrollLayout.mExt.setExpandingEnabled(!notificationStackScrollLayout.onKeyguard());
            notificationStackScrollLayout.requestChildrenUpdate$1();
            FooterView footerView = notificationStackScrollLayout.mFooterView;
            if (footerView != null && notificationStackScrollLayout.indexOfChild(footerView) != -1) {
                notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mFooterView, notificationStackScrollLayout.getChildCount() - 1);
                i = 2;
            }
            notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mEmptyShadeView, notificationStackScrollLayout.getChildCount() - i);
            notificationStackScrollLayout.changeViewPosition(notificationStackScrollLayout.mShelf, notificationStackScrollLayout.getChildCount() - (i + 1));
            notificationStackScrollLayout.updateVisibility$10();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStatePreChange(int i, int i2) {
            if (i == 2 && i2 == 1) {
                NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.mView;
                if (notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAnimationsEnabled) {
                    notificationStackScrollLayout.mEverythingNeedsAnimation = true;
                    notificationStackScrollLayout.mNeedsAnimation = true;
                    notificationStackScrollLayout.requestChildrenUpdate$1();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            boolean z = NotificationStackScrollLayoutController.DEBUG;
            notificationStackScrollLayoutController.updateSensitivenessWithAnimation(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$8, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass8 implements NotificationMenuRowPlugin.OnMenuEventListener {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuClicked(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
            StatusBarNotification sbn;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            Provider provider = notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt;
            if (notificationStackScrollLayoutController.mAllowLongPress) {
                if ((view instanceof ExpandableNotificationRow) && (sbn = ((ExpandableNotificationRow) view).getEntryAdapter().getSbn()) != null) {
                    notificationStackScrollLayoutController.mMetricsLogger.write(sbn.getLogMaker().setCategory(333).setType(4));
                }
                if (((NotificationStackScrollLayoutControllerExt) provider.get()).isOplusCustomRow(view) && (menuItem.getGutsContent() instanceof NotificationGuts.GutsContent)) {
                    ((NotificationStackScrollLayoutControllerExt) provider.get()).oplusCustomMenuOnClick(view, notificationStackScrollLayoutController.mSwipeHelper, menuItem);
                }
                if (((NotificationStackScrollLayoutControllerExt) provider.get()).onMenuClicked(view, i, i2, menuItem, notificationStackScrollLayoutController.mSwipeHelper)) {
                    return;
                }
                notificationStackScrollLayoutController.mNotificationGutsManager.openGuts(view, i, i2, menuItem);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuReset(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            View translatingParentView = notificationStackScrollLayoutController.mSwipeHelper.getTranslatingParentView();
            if (translatingParentView != null && view == translatingParentView && notificationStackScrollLayoutController.getExt().canMenuReset(view, notificationStackScrollLayoutController.mSwipeHelper)) {
                notificationStackScrollLayoutController.mSwipeHelper.clearExposedMenuView("onMenuReset");
                notificationStackScrollLayoutController.mSwipeHelper.setTranslatingParentView(null);
            }
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.OnMenuEventListener
        public void onMenuShown(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            Provider provider = notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt;
            NotificationGutsManager notificationGutsManager = notificationStackScrollLayoutController.mNotificationGutsManager;
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
                if (sbn != null) {
                    notificationStackScrollLayoutController.mMetricsLogger.write(sbn.getLogMaker().setCategory(332).setType(4));
                }
                notificationStackScrollLayoutController.mSwipeHelper.onMenuShown(view);
                notificationGutsManager.closeAndSaveGuts(true, false, false, false);
                NotificationMenuRowPlugin provider2 = expandableNotificationRow.getProvider();
                if (provider2.shouldShowGutsOnSnapOpen()) {
                    NotificationMenuRowPlugin.MenuItem menuItemMenuItemToExposeOnSnap = provider2.menuItemToExposeOnSnap();
                    if (menuItemMenuItemToExposeOnSnap != null) {
                        Point revealAnimationOrigin = provider2.getRevealAnimationOrigin();
                        notificationGutsManager.openGuts(view, revealAnimationOrigin.x, revealAnimationOrigin.y, menuItemMenuItemToExposeOnSnap);
                    } else {
                        Log.e("StackScrollerController", "Provider has shouldShowGutsOnSnapOpen, but provided no menu item in menuItemtoExposeOnSnap. Skipping.");
                    }
                    notificationStackScrollLayoutController.mSwipeHelper.resetExposedMenuView(false, true);
                }
            }
            if (((NotificationStackScrollLayoutControllerExt) provider.get()).isOplusCustomRow(view)) {
                notificationStackScrollLayoutController.mSwipeHelper.onMenuShown(view);
            }
            ((NotificationStackScrollLayoutControllerExt) provider.get()).onMenuShown(view, notificationStackScrollLayoutController.mSwipeHelper);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$9, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass9 implements MagneticNotificationRowManager.SwipeInfoProvider {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        @Override // com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManager.SwipeInfoProvider
        public float getCurrentSwipeVelocity() {
            return this.this$0.mSwipeHelper.getCurrentVelocity();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotificationListContainerImpl implements NotificationListContainer, PipelineDumpable {
        public NotificationListContainerImpl() {
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void addContainerView(View view) {
            NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayoutController.this.mView;
            notificationStackScrollLayout.getClass();
            Assert.isMainThread();
            notificationStackScrollLayout.addView(view);
            notificationStackScrollLayout.mSpeedBumpIndexDirty = true;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void addContainerViewAt(View view, int i) {
            NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayoutController.this.mView;
            notificationStackScrollLayout.getClass();
            Assert.isMainThread();
            if (view.getParent() != null && (view instanceof ExpandableView)) {
                ((ExpandableView) view).removeFromTransientContainerForAdditionTo(notificationStackScrollLayout);
            }
            notificationStackScrollLayout.addView(view, i);
            notificationStackScrollLayout.mSpeedBumpIndexDirty = true;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void applyLaunchAnimationParams(LaunchAnimationParameters launchAnimationParameters) {
            NotificationStackScrollLayoutController.this.mView.applyLaunchAnimationParams(launchAnimationParameters);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void bindRow(ExpandableNotificationRow expandableNotificationRow) {
            NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 = new NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0();
            notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0.f$0 = this;
            notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            expandableNotificationRow.setHeadsUpAnimatingAwayListener(notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void changeViewPosition(ExpandableView expandableView, int i) {
            NotificationStackScrollLayoutController.this.mView.changeViewPosition(expandableView, i);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void cleanUpViewStateForEntry(NotificationEntry notificationEntry) {
            NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayoutController.this.mView;
            notificationStackScrollLayout.getClass();
            if (notificationEntry.getRow() == notificationStackScrollLayout.mSwipeHelper.getTranslatingParentView()) {
                notificationStackScrollLayout.mSwipeHelper.setTranslatingParentView(null);
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
        public final void dumpPipeline(PipelineDumper pipelineDumper) {
            pipelineDumper.dump("NotificationStackScrollLayoutController.this", NotificationStackScrollLayoutController.this);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final View getContainerChildAt(int i) {
            return NotificationStackScrollLayoutController.this.mView.getChildAt(i);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public int getContainerChildCount() {
            return NotificationStackScrollLayoutController.this.mView.getContainerChildCount();
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public NotificationSwipeActionHelper getSwipeActionHelper() {
            return NotificationStackScrollLayoutController.this.mSwipeHelper;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public int getTopClippingStartLocation() {
            return NotificationStackScrollLayoutController.this.mView.getTopClippingStartLocation();
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public ViewGroup getViewParentForNotification() {
            return NotificationStackScrollLayoutController.this.mView.getViewParentForNotification();
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final boolean hasPulsingNotifications() {
            return NotificationStackScrollLayoutController.this.mView.mPulsing;
        }

        @Override // com.android.systemui.statusbar.notification.VisibilityLocationProvider
        public final boolean isInVisibleLocation(NotificationEntry notificationEntry) {
            boolean z = NotificationStackScrollLayoutController.DEBUG;
            return NotificationStackScrollLayoutController.this.isInVisibleLocation$1(notificationEntry);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void notifyGroupChildAdded(ExpandableView expandableView) {
            NotificationStackScrollLayoutController.this.mView.onViewAddedInternal(expandableView);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void notifyGroupChildRemoved(ExpandableView expandableView, ViewGroup viewGroup) {
            NotificationStackScrollLayoutController.this.mView.onViewRemovedInternal(expandableView, viewGroup);
        }

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onHeightChanged(ExpandableView expandableView, boolean z, String str) {
            NotificationStackScrollLayoutController.this.mView.onChildHeightChanged(expandableView, z);
        }

        @Override // com.android.systemui.statusbar.notification.row.ExpandableView.OnHeightChangedListener
        public final void onReset(ExpandableView expandableView) {
            NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayoutController.this.mView;
            boolean z = (notificationStackScrollLayout.mAnimationsEnabled || notificationStackScrollLayout.mPulsing) && (notificationStackScrollLayout.mIsExpanded || NotificationStackScrollLayout.isPinnedHeadsUp(expandableView));
            boolean z2 = expandableView instanceof ExpandableNotificationRow;
            if (z2) {
                ((ExpandableNotificationRow) expandableView).setAnimationRunning(z);
            }
            if (z2) {
                ((ExpandableNotificationRow) expandableView).setChronometerRunning(notificationStackScrollLayout.mIsExpanded);
            }
            if (notificationStackScrollLayout.mTopHeadsUpRow == expandableView) {
                Iterator<Object> it = notificationStackScrollLayout.mHeadsUpHeightChangedListeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void removeContainerView(View view) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = NotificationStackScrollLayoutController.this;
            ((NotificationStackScrollLayoutControllerExt) notificationStackScrollLayoutController.mNotificationStackScrollLayoutControllerExt.get()).removeViewGroupChangeAllowed(view);
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.getClass();
            Assert.isMainThread();
            notificationStackScrollLayout.removeView(view);
            notificationStackScrollLayout.mSpeedBumpIndexDirty = true;
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public final void resetExposedMenuView(boolean z, boolean z2) {
            NotificationStackScrollLayoutController.this.mSwipeHelper.resetExposedMenuView(false, true);
            ((OplusNotificationSectionsManagerEx) DependencyEx.sDependency.getDependency(OplusNotificationSectionsManagerEx.class)).resetMenuView(null);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public void setChildTransferInProgress(boolean z) {
            NotificationStackScrollLayoutController.this.mView.setChildTransferInProgress(z);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public void setExpandingNotification(ExpandableNotificationRow expandableNotificationRow) {
            NotificationStackScrollLayoutController.this.mView.setExpandingNotification(expandableNotificationRow);
        }

        @Override // com.android.systemui.statusbar.notification.stack.NotificationListContainer
        public void setMaxDisplayedNotifications(int i) {
            NotificationStackScrollLayoutController.this.mView.setMaxDisplayedNotifications(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    enum NotificationPanelEvent implements UiEventLogger.UiEventEnum {
        INVALID(0),
        DISMISS_ALL_NOTIFICATIONS_PANEL(312),
        DISMISS_SILENT_NOTIFICATIONS_PANEL(314);

        private final int mId;

        NotificationPanelEvent(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TouchHandler implements Gefingerpoken {
        public /* synthetic */ NotificationStackScrollLayoutController this$0;

        private DragDownHelper getLockscreenExpandTouchHelper() {
            return this.this$0.mLockscreenShadeTransitionController.getTouchHelper();
        }

        public static String motionEventToDebugString(MotionEvent motionEvent) {
            String str;
            StringBuilder sb = new StringBuilder("Action: ");
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                str = "DOWN";
            } else if (actionMasked == 1) {
                str = "UP";
            } else if (actionMasked == 2) {
                str = "MOVE";
            } else if (actionMasked == 3) {
                str = "CANCEL";
            } else if (actionMasked == 5) {
                str = "POINTER_DOWN";
            } else if (actionMasked != 6) {
                str = "OTHER: " + motionEvent.getActionMasked();
            } else {
                str = "POINTER_UP";
            }
            sb.append(str);
            sb.append(", pointerIdx: ");
            sb.append(motionEvent.getActionIndex());
            return sb.toString();
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationGutsManager notificationGutsManager = notificationStackScrollLayoutController.mNotificationGutsManager;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.getClass();
            if (motionEvent.getAction() == 0) {
                notificationStackScrollLayout.mExpandedInThisMotion = false;
                notificationStackScrollLayout.mOnlyScrollingInThisMotion = !notificationStackScrollLayout.mScroller.isFinished();
                notificationStackScrollLayout.mDisallowScrollingInThisMotion = false;
                notificationStackScrollLayout.mDisallowTableScrollingInThisMotion = false;
                notificationStackScrollLayout.mDisallowDismissInThisMotion = false;
                notificationStackScrollLayout.mTouchIsClick = true;
                notificationStackScrollLayout.mInitialTouchX = motionEvent.getX();
                notificationStackScrollLayout.mInitialTouchY = motionEvent.getY();
            }
            notificationStackScrollLayout.handleEmptySpaceClick$1(motionEvent);
            if (motionEvent.getActionMasked() == 0) {
                notificationStackScrollLayoutController.mIsDownInSideEmptyArea = Boolean.valueOf(notificationStackScrollLayoutController.getExt() != null && notificationStackScrollLayoutController.getExt().isTouchInSideEmptyArea(notificationStackScrollLayout, motionEvent));
                if (notificationStackScrollLayoutController.getExt() != null) {
                    notificationStackScrollLayoutController.getExt().setSwipeFromSideEmpty(false);
                }
            }
            if (notificationStackScrollLayoutController.getExt() == null || !notificationStackScrollLayoutController.getExt().handleNsslAlphaAreaDownEvent(motionEvent)) {
                NotificationGuts exposedGuts = notificationGutsManager.getExposedGuts();
                boolean z = notificationStackScrollLayoutController.mLongPressedView != null && notificationStackScrollLayoutController.mSwipeHelper.onInterceptTouchEvent(motionEvent);
                boolean z2 = notificationStackScrollLayoutController.mLongPressedView == null && !notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping && !notificationStackScrollLayout.getOnlyScrollingInThisMotion() && exposedGuts == null && notificationStackScrollLayout.getExpandHelper().onInterceptTouchEvent(motionEvent);
                boolean z3 = notificationStackScrollLayoutController.mLongPressedView == null && !notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping && !notificationStackScrollLayout.mExpandingNotification && notificationStackScrollLayout.onInterceptTouchEventScroll(motionEvent);
                boolean z4 = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayout.mIsBeingDragged || notificationStackScrollLayout.mExpandingNotification || notificationStackScrollLayout.getExpandedInThisMotion() || notificationStackScrollLayout.getOnlyScrollingInThisMotion() || notificationStackScrollLayout.getDisallowDismissInThisMotion() || !notificationStackScrollLayoutController.mSwipeHelper.onInterceptTouchEvent(motionEvent)) ? false : true;
                boolean z5 = motionEvent.getActionMasked() == 1;
                if (!NotificationSwipeHelper.isTouchInView(motionEvent, exposedGuts) && z5 && !z4 && !z2 && !z3) {
                    notificationStackScrollLayout.setCheckForLeaveBehind(false);
                    notificationGutsManager.closeAndSaveGuts(true, false, false, false);
                }
                if (motionEvent.getActionMasked() == 1) {
                    notificationStackScrollLayout.setCheckForLeaveBehind(true);
                }
                if (notificationStackScrollLayoutController.mJankMonitor != null && z3 && motionEvent.getActionMasked() != 0) {
                    notificationStackScrollLayoutController.mJankMonitor.begin(notificationStackScrollLayout, 2);
                    if (notificationStackScrollLayoutController.getExt() != null) {
                        notificationStackScrollLayoutController.getExt().startScrollNotificationList();
                    }
                }
                if (motionEvent.getActionMasked() == 0) {
                    LogUtil.i(LogUtil.TAG_NOTIFICATION, "StackScrollerController", "onInterceptTouchEvent down, mIsDownInSideEmptyArea: " + notificationStackScrollLayoutController.mIsDownInSideEmptyArea);
                    if (notificationStackScrollLayoutController.mIsDownInSideEmptyArea.booleanValue()) {
                        notificationStackScrollLayoutController.mSwipeHelper.cancelLongPress();
                    }
                }
                NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2 notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2 = new NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2();
                notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2.f$1 = motionEvent;
                notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2.f$2 = z4;
                notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2.f$3 = z3;
                notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2.f$4 = z2;
                notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2.f$5 = z;
                VarHandle.storeStoreFence();
                NotificationStackScrollLayoutController.debugLog(notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2);
                if (!z4 && !z3 && !z2 && !z) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean zOnTouchEvent;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.this$0;
            NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
            boolean z = true;
            if (motionEvent.getActionMasked() != 0 || !notificationStackScrollLayoutController.mIsDownInSideEmptyArea.booleanValue()) {
                if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                    notificationStackScrollLayoutController.mIsDownInSideEmptyArea = Boolean.FALSE;
                    if (notificationStackScrollLayoutController.getExt() != null) {
                        notificationStackScrollLayoutController.getExt().setSwipeFromSideEmpty(false);
                    }
                }
                NotificationGuts exposedGuts = notificationStackScrollLayoutController.mNotificationGutsManager.getExposedGuts();
                boolean z2 = motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1;
                notificationStackScrollLayout.handleEmptySpaceClick$1(motionEvent);
                boolean z3 = (exposedGuts == null || notificationStackScrollLayoutController.mLongPressedView == null || !notificationStackScrollLayoutController.mSwipeHelper.onTouchEvent(motionEvent)) ? false : true;
                boolean onlyScrollingInThisMotion = notificationStackScrollLayout.getOnlyScrollingInThisMotion();
                boolean z4 = notificationStackScrollLayout.mExpandingNotification;
                if (notificationStackScrollLayoutController.mLongPressedView == null && notificationStackScrollLayout.getIsExpanded() && !notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping && !onlyScrollingInThisMotion && exposedGuts == null) {
                    ExpandHelper expandHelper = notificationStackScrollLayout.getExpandHelper();
                    if (z2) {
                        expandHelper.mOnlyMovements = false;
                    }
                    zOnTouchEvent = expandHelper.onTouchEvent(motionEvent);
                    boolean z5 = notificationStackScrollLayout.mExpandingNotification;
                    if (notificationStackScrollLayout.getExpandedInThisMotion() && !z5 && z4 && !notificationStackScrollLayout.getDisallowScrollingInThisMotion()) {
                        NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0 notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0 = new NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0();
                        notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0.f$0 = this;
                        notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0.f$1 = motionEvent;
                        VarHandle.storeStoreFence();
                        NotificationStackScrollLayoutController.debugLog(notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0);
                        notificationStackScrollLayout.getClass();
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        motionEventObtain.setAction(0);
                        notificationStackScrollLayout.onScrollTouch(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    z4 = z5;
                } else {
                    zOnTouchEvent = false;
                }
                boolean z6 = (notificationStackScrollLayoutController.mLongPressedView != null || notificationStackScrollLayout.mIsBeingDragged || z4 || notificationStackScrollLayout.getExpandedInThisMotion() || onlyScrollingInThisMotion || notificationStackScrollLayout.getDisallowDismissInThisMotion() || !notificationStackScrollLayoutController.mSwipeHelper.onTouchEvent(motionEvent)) ? false : true;
                boolean z7 = notificationStackScrollLayoutController.mLongPressedView == null && notificationStackScrollLayout.mIsExpanded && !notificationStackScrollLayoutController.mSwipeHelper.mIsSwiping && !z4 && !notificationStackScrollLayout.getDisallowScrollingInThisMotion() && notificationStackScrollLayout.onScrollTouch(motionEvent);
                if (exposedGuts != null && !NotificationSwipeHelper.isTouchInView(motionEvent, exposedGuts)) {
                    NotificationGuts.GutsContent gutsContent = exposedGuts.getGutsContent();
                    if ((gutsContent instanceof NotificationSnooze) && ((((NotificationSnooze) gutsContent).mExpanded && z2) || (!z6 && z7))) {
                        notificationStackScrollLayoutController.checkSnoozeLeavebehind();
                    }
                }
                if (motionEvent.getActionMasked() == 1) {
                    if (!z6) {
                        notificationStackScrollLayoutController.mFalsingManager.isFalseTouch(11);
                    }
                    notificationStackScrollLayout.setCheckForLeaveBehind(true);
                }
                int actionMasked = motionEvent.getActionMasked();
                InteractionJankMonitor interactionJankMonitor = notificationStackScrollLayoutController.mJankMonitor;
                if (interactionJankMonitor == null) {
                    Log.w("StackScrollerController", "traceJankOnTouchEvent, mJankMonitor is null");
                } else if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        if (z7 && !notificationStackScrollLayout.mFlingAfterUpEvent) {
                            interactionJankMonitor.end(2);
                        }
                        if (notificationStackScrollLayoutController.getExt() != null && !notificationStackScrollLayout.mFlingAfterUpEvent) {
                            notificationStackScrollLayoutController.getExt().endScrollNotificationList(z7);
                        }
                    } else if (actionMasked == 3) {
                        if (z7) {
                            interactionJankMonitor.cancel(2);
                        }
                        if (notificationStackScrollLayoutController.getExt() != null) {
                            notificationStackScrollLayoutController.getExt().endScrollNotificationList(z7);
                        }
                    }
                } else if (z7) {
                    interactionJankMonitor.begin(notificationStackScrollLayout, 2);
                    if (notificationStackScrollLayoutController.getExt() != null) {
                        notificationStackScrollLayoutController.getExt().startScrollNotificationList();
                    }
                }
                if (notificationStackScrollLayoutController.mIsDownInSideEmptyArea.booleanValue() && z6 && !z7 && !zOnTouchEvent) {
                    if (notificationStackScrollLayoutController.getExt() != null) {
                        notificationStackScrollLayoutController.getExt().setSwipeFromSideEmpty(true);
                    }
                    LogUtil.i(LogUtil.TAG_NOTIFICATION, "StackScrollerController", "onTouchEvent, set swipeFromSideEmpty true");
                    notificationStackScrollLayout.requestDisallowInterceptTouchEvent(false);
                    return false;
                }
                if (notificationStackScrollLayoutController.getExt() == null || !notificationStackScrollLayoutController.getExt().handleNsslAlphaAreaTouchEvent(motionEvent)) {
                    if (!z6 && !z7 && !zOnTouchEvent && !z3) {
                        z = false;
                    }
                    NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1 notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1 = new NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1();
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$0 = this;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$1 = motionEvent;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$2 = z6;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$3 = z7;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$4 = zOnTouchEvent;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$5 = z4;
                    notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1.f$6 = z3;
                    VarHandle.storeStoreFence();
                    NotificationStackScrollLayoutController.debugLog(notificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda1);
                    return z;
                }
            }
            return true;
        }
    }

    static {
        Class<Float> cls = Float.class;
        HIDE_ALPHA_PROPERTY = new AnonymousClass2(cls, "HideNotificationsAlpha", 0);
        HIDE_DURING_REBINDING_PROPERTY = new AnonymousClass2(cls, "HideNotificationsAlphaDuringRebind", 1);
    }

    public NotificationStackScrollLayoutController(NotificationStackScrollLayout notificationStackScrollLayout, boolean z, NotificationGutsManager notificationGutsManager, NotificationsController notificationsController, NotificationVisibilityProvider notificationVisibilityProvider, NotificationWakeUpCoordinator notificationWakeUpCoordinator, HeadsUpManager headsUpManager, Provider provider, NotificationRoundnessManager notificationRoundnessManager, TunerService tunerService, DynamicPrivacyController dynamicPrivacyController, ConfigurationController configurationController, SysuiStatusBarStateController sysuiStatusBarStateController, KeyguardMediaController keyguardMediaController, KeyguardBypassController keyguardBypassController, PowerInteractor powerInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, MetricsLogger metricsLogger, ColorUpdateLogger colorUpdateLogger, DumpManager dumpManager, FalsingCollector falsingCollector, FalsingManager falsingManager, NotificationSwipeHelper.Builder builder, GroupExpansionManager groupExpansionManager, NotifPipeline notifPipeline, NotifCollection notifCollection, LockscreenShadeTransitionController lockscreenShadeTransitionController, UiEventLogger uiEventLogger, VisibilityLocationProviderDelegator visibilityLocationProviderDelegator, NotificationListViewBinder notificationListViewBinder, ShadeController shadeController, Provider provider2, InteractionJankMonitor interactionJankMonitor, StackStateLogger stackStateLogger, NotificationStackScrollLogger notificationStackScrollLogger, NotificationStackSizeCalculator notificationStackSizeCalculator, NotificationTargetsHelper notificationTargetsHelper, SecureSettings secureSettings, NotificationDismissibilityProvider notificationDismissibilityProvider, ActivityStarter activityStarter, Provider provider3, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, SplitShadeStateController splitShadeStateController, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, MagneticNotificationRowManager magneticNotificationRowManager, NotificationSectionsManager notificationSectionsManager) throws Resources.NotFoundException {
        Class cls;
        NotificationListContainer notificationListContainerImpl;
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        boolean z2 = NotificationExtFlag.OPLUS_HEADSUP;
        if (z2) {
            cls = OplusHeadsUp.class;
            notificationListContainerImpl = ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).createNsslNotificationListContainer(new NotificationListContainerImpl());
        } else {
            cls = OplusHeadsUp.class;
            notificationListContainerImpl = new NotificationListContainerImpl();
        }
        this.mNotificationListContainer = notificationListContainerImpl;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnAttachStateChangeListener = anonymousClass1;
        this.mHideAlphaAnimator = null;
        this.mRebindAlphaAnimator = null;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSensitiveStateChangedListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass5;
        this.mMaxAlphaForKeyguard = 1.0f;
        this.mMaxAlphaForKeyguardSource = "constructor";
        this.mMaxAlphaForUnhide = 1.0f;
        this.mMaxAlphaForRebind = 1.0f;
        this.mMaxAlphaFromView = 1.0f;
        this.mMaxAlphaFromLightOSCapsule = 1.0f;
        this.mMaxAlphaForGlanceableHub = 1.0f;
        this.mVisibleStatusBarNotificationChips = new HashMap();
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLockscreenUserChangeListener = anonymousClass7;
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda0 notificationStackScrollLayoutController$$ExternalSyntheticLambda0 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda0();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLockscreenModeChangedListener = notificationStackScrollLayoutController$$ExternalSyntheticLambda0;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMenuEventListener = anonymousClass8;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMagneticSwipeInfoProvider = anonymousClass9;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mNotificationCallback = anonymousClass10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnHeadsUpChangedListener = anonymousClass11;
        this.mView = notificationStackScrollLayout;
        this.mLogger = notificationStackScrollLogger;
        this.mAllowLongPress = z;
        this.mNotificationGutsManager = notificationGutsManager;
        this.mNotificationsController = notificationsController;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mHeadsUpManager = headsUpManager;
        this.mNotificationRoundnessManager = notificationRoundnessManager;
        this.mDynamicPrivacyController = dynamicPrivacyController;
        this.mConfigurationController = configurationController;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mKeyguardMediaController = keyguardMediaController;
        this.mPowerInteractor = powerInteractor;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mMetricsLogger = metricsLogger;
        this.mColorUpdateLogger = colorUpdateLogger;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mLockscreenNotificationTransitionController = oplusLockscreenShadeTransitionControllerEx;
        this.mFalsingCollector = falsingCollector;
        this.mFalsingManager = falsingManager;
        this.mJankMonitor = interactionJankMonitor;
        this.mNotificationStackSizeCalculator = notificationStackSizeCalculator;
        this.mGroupExpansionManager = groupExpansionManager;
        this.mNotifPipeline = notifPipeline;
        this.mNotifCollection = notifCollection;
        this.mUiEventLogger = uiEventLogger;
        this.mShadeController = shadeController;
        this.mWindowRootView = provider2;
        this.mNotificationTargetsHelper = notificationTargetsHelper;
        this.mDismissibilityProvider = notificationDismissibilityProvider;
        this.mActivityStarter = activityStarter;
        this.mSensitiveNotificationProtectionController = sensitiveNotificationProtectionController;
        notificationStackScrollLayout.mSplitShadeStateController = splitShadeStateController;
        notificationStackScrollLayout.updateSplitNotificationShade();
        this.mMagneticNotificationRowManager = magneticNotificationRowManager;
        this.mSectionsManager = notificationSectionsManager;
        dumpManager.registerDumpable(this);
        this.mNotificationStackScrollLayoutControllerExt = provider3;
        notificationStackSizeCalculator.updateResources();
        notificationStackScrollLayout.setStackStateLogger(stackStateLogger);
        notificationStackScrollLayout.setController(this);
        notificationStackScrollLayout.setLogger(notificationStackScrollLogger);
        TouchHandler touchHandler = new TouchHandler();
        touchHandler.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTouchHandler = touchHandler;
        notificationStackScrollLayout.setTouchHandler(touchHandler);
        Objects.requireNonNull(notificationsController);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda8 notificationStackScrollLayoutController$$ExternalSyntheticLambda8 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda8(2);
        notificationStackScrollLayoutController$$ExternalSyntheticLambda8.f$0 = notificationsController;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.setResetUserExpandedStatesRunnable(notificationStackScrollLayoutController$$ExternalSyntheticLambda8);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 notificationStackScrollLayoutController$$ExternalSyntheticLambda6 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda6();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.setClearAllAnimationListener(notificationStackScrollLayoutController$$ExternalSyntheticLambda6);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 notificationStackScrollLayoutController$$ExternalSyntheticLambda62 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda6();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.setClearAllListener(notificationStackScrollLayoutController$$ExternalSyntheticLambda62);
        notificationStackScrollLayout.setShadeController(shadeController);
        int i = 0;
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda8 notificationStackScrollLayoutController$$ExternalSyntheticLambda82 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda8(i);
        notificationStackScrollLayoutController$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.setClearAllFinishedWhilePanelExpandedRunnable(notificationStackScrollLayoutController$$ExternalSyntheticLambda82);
        dumpManager.registerDumpable(notificationStackScrollLayout);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda9 notificationStackScrollLayoutController$$ExternalSyntheticLambda9 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda9(i);
        notificationStackScrollLayoutController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardBypassController.registerOnBypassStateChangedListener(notificationStackScrollLayoutController$$ExternalSyntheticLambda9);
        int i2 = 1;
        notificationRoundnessManager.setShouldRoundPulsingViews(!keyguardBypassController.getBypassEnabled());
        this.mSwipeHelper = builder.setNotificationCallback(anonymousClass10).setOnMenuEventListener(anonymousClass8).build();
        magneticNotificationRowManager.setInfoProvider(anonymousClass9);
        if (z2) {
            ((OplusHeadsUp) DependencyEx.sDependency.getDependency(cls)).reuseSwipeHelper(builder, anonymousClass10, anonymousClass8);
        }
        AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass12);
        notificationStackScrollLayout.initView(notificationStackScrollLayout.getContext(), this.mSwipeHelper, notificationStackSizeCalculator);
        notificationStackScrollLayout.setKeyguardBypassEnabled(keyguardBypassController.getBypassEnabled());
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda9 notificationStackScrollLayoutController$$ExternalSyntheticLambda92 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda9(i2);
        notificationStackScrollLayoutController$$ExternalSyntheticLambda92.f$0 = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        keyguardBypassController.registerOnBypassStateChangedListener(notificationStackScrollLayoutController$$ExternalSyntheticLambda92);
        if (!z2) {
            headsUpManager.addListener(anonymousClass11);
        }
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 notificationStackScrollLayoutController$$ExternalSyntheticLambda63 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda6();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda63.f$0 = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        headsUpManager.setAnimationStateHandler(notificationStackScrollLayoutController$$ExternalSyntheticLambda63);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 notificationStackScrollLayoutController$$ExternalSyntheticLambda64 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda6();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda64.f$0 = notificationStackScrollLayout;
        VarHandle.storeStoreFence();
        headsUpManager.setAnimationStateHandler(notificationStackScrollLayoutController$$ExternalSyntheticLambda64);
        lockscreenShadeTransitionController.setStackScroller(this);
        oplusLockscreenShadeTransitionControllerEx.setStackScroller(this);
        ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).addUserChangedListener(anonymousClass7);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda12 notificationStackScrollLayoutController$$ExternalSyntheticLambda12 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda12();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        visibilityLocationProviderDelegator.setDelegate(notificationStackScrollLayoutController$$ExternalSyntheticLambda12);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda13 notificationStackScrollLayoutController$$ExternalSyntheticLambda13 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda13();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        tunerService.addTunable(notificationStackScrollLayoutController$$ExternalSyntheticLambda13, "high_priority", "notification_history_enabled");
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda4 notificationStackScrollLayoutController$$ExternalSyntheticLambda4 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda4();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardMediaController.setVisibilityChangedListener(notificationStackScrollLayoutController$$ExternalSyntheticLambda4);
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).registerSensitiveStateListener(anonymousClass4);
        if (notificationStackScrollLayout.isAttachedToWindow()) {
            onAttachStateChangeListener = anonymousClass1;
            onAttachStateChangeListener.onViewAttachedToWindow(notificationStackScrollLayout);
        } else {
            onAttachStateChangeListener = anonymousClass1;
        }
        notificationStackScrollLayout.addOnAttachStateChangeListener(onAttachStateChangeListener);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 notificationStackScrollLayoutController$$ExternalSyntheticLambda5 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda5();
        notificationStackScrollLayoutController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        ((GroupExpansionManagerImpl) groupExpansionManager).mOnGroupChangeListeners.add(notificationStackScrollLayoutController$$ExternalSyntheticLambda5);
        notificationListViewBinder.bindWhileAttached(notificationStackScrollLayout, this);
        ((NotificationStackScrollLayoutControllerExt) provider3.get()).attach(notificationStackScrollLayout, this, this.mSwipeHelper);
    }

    public static void debugLog(Supplier supplier) {
        if (DEBUG) {
            Log.d("StackScrollerController", (String) supplier.get());
        }
    }

    private View getGutsView() {
        NotificationGuts exposedGuts = this.mNotificationGutsManager.getExposedGuts();
        NotificationSwipeHelper notificationSwipeHelper = this.mSwipeHelper;
        NotificationMenuRowPlugin currentMenuRow = notificationSwipeHelper.getCurrentMenuRow();
        View translatingParentView = notificationSwipeHelper.getTranslatingParentView();
        if (exposedGuts != null && !exposedGuts.getGutsContent().isLeavebehind()) {
            return exposedGuts;
        }
        if (currentMenuRow == null || !currentMenuRow.isMenuVisible() || translatingParentView == null) {
            return null;
        }
        return translatingParentView;
    }

    private HeadsUpTouchHelper.HeadsUpNotificationViewController getHeadsUpNotificationViewController() {
        return new HeadsUpNotificationViewControllerEmptyImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxAlphaForUnhide(float f) {
        this.mMaxAlphaForUnhide = f;
        updateAlpha$2();
    }

    public final void checkSnoozeLeavebehind() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (notificationStackScrollLayout.getCheckSnoozeLeaveBehind()) {
            this.mNotificationGutsManager.closeAndSaveGuts(true, false, false, false);
            notificationStackScrollLayout.setCheckForLeaveBehind(false);
        }
    }

    public final void closeControlsIfOutsideTouch(MotionEvent motionEvent) {
        View gutsView = getGutsView();
        ((OplusNotificationSectionsManagerEx) DependencyEx.sDependency.getDependency(OplusNotificationSectionsManagerEx.class)).resetMenuView(motionEvent);
        if (gutsView == null || NotificationSwipeHelper.isTouchInView(motionEvent, gutsView)) {
            return;
        }
        this.mNotificationGutsManager.closeAndSaveGuts(false, false, true, false);
        this.mSwipeHelper.resetExposedMenuView(true, true);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("mMaxAlphaFromView="), this.mMaxAlphaFromView, printWriter, "mMaxAlphaForUnhide="), this.mMaxAlphaForUnhide, printWriter, "mMaxAlphaForRebind="), this.mMaxAlphaForRebind, printWriter, "mMaxAlphaForGlanceableHub="), this.mMaxAlphaForGlanceableHub, printWriter, "mMaxAlphaForKeyguard="), this.mMaxAlphaForKeyguard, printWriter, "mMaxAlphaFromLightOSCapsule="), this.mMaxAlphaFromLightOSCapsule, printWriter, "mMaxAlphaForKeyguardSource=");
        sbM.append(this.mMaxAlphaForKeyguardSource);
        printWriter.println(sbM.toString());
    }

    public final void generateHeadsUpAnimation(NotificationEntry notificationEntry, boolean z) {
        RectF rectF = (RectF) this.mVisibleStatusBarNotificationChips.getOrDefault(notificationEntry.getKey(), null);
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        notificationStackScrollLayout.getClass();
        notificationStackScrollLayout.generateHeadsUpAnimation(notificationEntry.getHeadsUpAnimationView(), z, rectF);
    }

    public float getAlpha() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (notificationStackScrollLayout != null) {
            return notificationStackScrollLayout.getAlpha();
        }
        return 1.0f;
    }

    public float getAppearFraction() {
        return this.mView.getAppearFraction();
    }

    public int getBottom() {
        return this.mView.getBottom();
    }

    public float getBottomMostNotificationBottom() {
        return this.mView.getBottomMostNotificationBottom();
    }

    public int getChildCount() {
        return this.mView.getChildCount();
    }

    public Display getDisplay() {
        return this.mView.getDisplay();
    }

    public int getEmptyBottomMargin() {
        return this.mView.getEmptyBottomMargin();
    }

    public float getEmptyShadeViewHeight() {
        return this.mView.getEmptyShadeViewHeight();
    }

    public ExpandHelper.Callback getExpandHelperCallback() {
        return this.mView.getExpandHelperCallback();
    }

    public float getExpandedHeight() {
        return this.mView.getExpandedHeight();
    }

    public NotificationStackScrollLayoutControllerExt getExt() {
        return (NotificationStackScrollLayoutControllerExt) this.mNotificationStackScrollLayoutControllerExt.get();
    }

    public ExpandableView getFirstChildNotGone() {
        return this.mView.getFirstChildNotGone();
    }

    public int getFullShadeTransitionInset() {
        MediaContainerView singlePaneContainer = this.mKeyguardMediaController.getSinglePaneContainer();
        if (singlePaneContainer == null || singlePaneContainer.getHeight() == 0 || this.mStatusBarStateController.getState() != 1) {
            return 0;
        }
        return this.mView.getPaddingAfterMedia() + singlePaneContainer.getHeight();
    }

    public HeadsUpTouchHelper.Callback getHeadsUpCallback() {
        return this.mView.getHeadsUpCallback();
    }

    public int getHeight() {
        return this.mView.getHeight();
    }

    public int getIntrinsicContentHeight() {
        return (int) this.mView.getIntrinsicContentHeight();
    }

    public float getIntrinsicPadding() {
        return this.mView.getIntrinsicPadding();
    }

    public float getLayoutMinHeight() {
        return this.mView.getLayoutMinHeight();
    }

    public ViewGroup.LayoutParams getLayoutParams() {
        return this.mView.getLayoutParams();
    }

    public int getLeft() {
        return this.mView.getLeft();
    }

    public OplusLockscreenShadeTransitionControllerEx getLockscreenNotificationTransitionController() {
        return this.mLockscreenNotificationTransitionController;
    }

    public int getMinExpansionHeight() {
        return this.mView.getMinExpansionHeight();
    }

    public int getNotGoneChildCount() {
        return this.mView.getNotGoneChildCount();
    }

    public NotificationListContainer getNotificationListContainer() {
        return this.mNotificationListContainer;
    }

    public NotificationRoundnessManager getNotificationRoundnessManager() {
        return this.mNotificationRoundnessManager;
    }

    public float getNotificationSquishinessFraction() {
        return this.mView.getNotificationSquishinessFraction();
    }

    public NotificationTargetsHelper getNotificationTargetsHelper() {
        return this.mNotificationTargetsHelper;
    }

    public float getOpeningHeight() {
        return this.mView.getOpeningHeight();
    }

    public int getRight() {
        return this.mView.getRight();
    }

    public WindowInsets getRootWindowInsets() {
        return this.mView.getRootWindowInsets();
    }

    public int getShelfHeight() {
        ExpandableView shelf = this.mView.getShelf();
        if (shelf == null) {
            return 0;
        }
        return shelf.getIntrinsicHeight();
    }

    public int getSpeedBumpIndex() {
        return this.mView.getSpeedBumpIndex();
    }

    public int getTop() {
        return this.mView.getTop();
    }

    public int getTopPadding() {
        return this.mView.getTopPadding();
    }

    public float getTopPaddingOverflow() {
        return this.mView.getTopPaddingOverflow();
    }

    @VisibleForTesting
    public TouchHandler getTouchHandler() {
        return this.mTouchHandler;
    }

    public int getTransientViewCount() {
        return this.mView.getTransientViewCount();
    }

    public float getTranslationX() {
        return this.mView.getTranslationX();
    }

    public NotificationStackScrollLayout getView() {
        return this.mView;
    }

    public float getWidth() {
        return this.mView.getWidth();
    }

    public float getX() {
        return this.mView.getX();
    }

    public final boolean isInLockedDownShade() {
        DynamicPrivacyController dynamicPrivacyController = this.mDynamicPrivacyController;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) dynamicPrivacyController.mKeyguardStateController;
        if (!keyguardStateControllerImpl.mShowing || !keyguardStateControllerImpl.mSecure) {
            return false;
        }
        int state = dynamicPrivacyController.mStateController.getState();
        return (state == 0 || state == 2) && dynamicPrivacyController.isDynamicPrivacyEnabled() && !dynamicPrivacyController.isDynamicallyUnlocked();
    }

    public final boolean isInVisibleLocation$1(NotificationEntry notificationEntry) {
        ExpandableNotificationRow row = notificationEntry.getRow();
        if (row == null) {
            return false;
        }
        if (NotificationExtFlag.OPLUS_HEADSUP && this.mHeadsUpManager.getTopEntry() == notificationEntry) {
            return true;
        }
        return (row.getViewState().location & 5) != 0 && row.getVisibility() == 0;
    }

    @VisibleForTesting
    public boolean isOnLockscreen() {
        this.mView.getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        return false;
    }

    public final void runAfterAnimationFinished$1(Runnable runnable) {
        this.mView.runAfterAnimationFinished$1(runnable);
    }

    public void setAnimationsEnabled(boolean z) {
        boolean zNeedForceEnableAnimations = ((NotificationStackScrollLayoutControllerExt) this.mNotificationStackScrollLayoutControllerExt.get()).needForceEnableAnimations(z);
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (zNeedForceEnableAnimations) {
            notificationStackScrollLayout.setAnimationsEnabled(true);
        } else {
            notificationStackScrollLayout.setAnimationsEnabled(z);
        }
    }

    public void setApplyHunTranslation(boolean z) {
        this.mView.setApplyHunTranslation(z);
    }

    public void setBlurRadius(float f) {
        NotificationStackScrollLayoutControllerExt ext = getExt();
        if (ext == null || !ext.getHasOplusLogic()) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
            if (f <= 0.0f) {
                debugLog(new NotificationStackScrollLayoutController$$ExternalSyntheticLambda2());
                notificationStackScrollLayout.setRenderEffect(null);
                return;
            }
            NotificationStackScrollLayoutController$$ExternalSyntheticLambda1 notificationStackScrollLayoutController$$ExternalSyntheticLambda1 = new NotificationStackScrollLayoutController$$ExternalSyntheticLambda1();
            notificationStackScrollLayoutController$$ExternalSyntheticLambda1.f$0 = f;
            VarHandle.storeStoreFence();
            debugLog(notificationStackScrollLayoutController$$ExternalSyntheticLambda1);
            notificationStackScrollLayout.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
        }
    }

    public void setDozeAmount(float f) {
        this.mView.setDozeAmount(f);
    }

    public void setExpandedHeight(float f) {
        this.mView.setExpandedHeight(f);
    }

    public void setExpandingVelocity(float f) {
        this.mView.setExpandingVelocity(f);
    }

    public void setHeadsUpAnimatingAway(boolean z) {
        this.mView.setHeadsUpAnimatingAway(z);
    }

    public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
        this.mHeadsUpAppearanceController = headsUpAppearanceController;
        this.mView.setHeadsUpAppearanceController(headsUpAppearanceController);
    }

    public void setIntrinsicPadding(int i) {
        this.mView.setIntrinsicPadding(i);
    }

    public void setIsFullWidth(boolean z) {
        this.mView.setIsFullWidth(z);
    }

    public void setKeyguardBottomPaddingForDebug(float f) {
        this.mView.setKeyguardBottomPadding(f);
    }

    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        this.mView.setLayoutParams(layoutParams);
    }

    public void setMaxAlphaForGlanceableHub(float f) {
        this.mMaxAlphaForGlanceableHub = f;
        updateAlpha$2();
    }

    public final void setMaxAlphaForKeyguard(float f, String str) {
        this.mMaxAlphaForKeyguard = f;
        this.mMaxAlphaForKeyguardSource = str;
        updateAlpha$2();
        if (DEBUG) {
            Log.d("StackScrollerController", "setMaxAlphaForKeyguard=" + f + " --- from: " + str);
        }
    }

    public void setMaxAlphaForRebind(float f) {
        this.mMaxAlphaForRebind = f;
        updateAlpha$2();
    }

    public void setMaxAlphaFromLightOSCapsule(float f) {
        this.mMaxAlphaFromLightOSCapsule = f;
        updateAlpha$2();
    }

    public void setMaxAlphaFromView(float f) {
        this.mMaxAlphaFromView = f;
        updateAlpha$2();
    }

    public void setMaxDisplayedNotifications(int i) {
        this.mNotificationListContainer.setMaxDisplayedNotifications(i);
    }

    public void setMaxTopPadding(int i) {
        this.mView.setMaxTopPadding(i);
    }

    public void setNotificationPanelController(NotificationPanelViewController notificationPanelViewController) {
        this.mView.setNotificationPanelController(notificationPanelViewController);
    }

    public void setOnEmptySpaceClickListener(NotificationStackScrollLayout.OnEmptySpaceClickListener onEmptySpaceClickListener) {
        this.mView.setOnEmptySpaceClickListener(onEmptySpaceClickListener);
    }

    public void setOnHeightChangedListener(ExpandableView.OnHeightChangedListener onHeightChangedListener) {
        this.mView.setOnHeightChangedListener(onHeightChangedListener);
    }

    public void setOnHeightChangedRunnable(Runnable runnable) {
        this.mView.setOnHeightChangedRunnable(runnable);
    }

    public void setOnKeyguardTopLevelNotificationRemovedRunnable(Runnable runnable) {
        this.mView.setOnKeyguardTopLevelNotificationRemovedRunnable(runnable);
    }

    public void setOnPulseHeightChangedListener(Runnable runnable) {
        this.mView.setOnPulseHeightChangedListener(runnable);
    }

    public void setOnScrollListener(Consumer<Integer> consumer) {
        this.mView.setOnScrollListener(consumer);
    }

    public void setOnStackYChanged(Consumer<Boolean> consumer) {
        this.mView.setOnStackYChanged(consumer);
    }

    public void setOverExpansion(float f) {
        this.mView.setOverExpansion(f);
    }

    public void setOverScrollAmount(int i) {
        this.mView.setExtraTopInsetForFullShadeTransition(i);
    }

    public void setOverscrollTopChangedListener(NotificationStackScrollLayout.OnOverscrollTopChangedListener onOverscrollTopChangedListener) {
        this.mView.setOverscrollTopChangedListener(onOverscrollTopChangedListener);
    }

    public void setPanelFlinging(boolean z) {
        this.mView.setPanelFlinging(z);
    }

    public float setPulseHeight(float f) {
        return this.mView.setPulseHeight(f);
    }

    public void setQsExpansionFraction(float f) {
        this.mView.setQsExpansionFraction(f);
    }

    public void setQsFullScreen(boolean z) {
        this.mView.setQsFullScreen(z);
    }

    public void setQsHeaderBoundsProvider(QSHeaderBoundsProvider qSHeaderBoundsProvider) {
        this.mView.setQsHeaderBoundsProvider(qSHeaderBoundsProvider);
    }

    public void setScrollingEnabled(boolean z) {
        this.mView.setScrollingEnabled(z);
    }

    public void setShelf(NotificationShelf notificationShelf) {
        this.mView.setShelf(notificationShelf);
    }

    public void setShouldShowShelfOnly(boolean z) {
        this.mView.setShouldShowShelfOnly(z);
    }

    public void setSuppressChildrenMeasureAndLayout(boolean z) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        notificationStackScrollLayout.mSuppressChildrenMeasureAndLayout = z;
        if (z) {
            return;
        }
        notificationStackScrollLayout.requestLayout();
    }

    public void setTransitionToFullShadeAmount(float f) {
        this.mView.setFractionToShade(f);
    }

    public void setTranslationX(float f) {
        this.mView.setTranslationX(f);
    }

    public void setTranslationY(float f) {
        this.mView.setTranslationY(f);
    }

    public void setWillExpand(boolean z) {
        this.mView.setWillExpand(z);
    }

    public final void updateAlpha$2() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (notificationStackScrollLayout != null) {
            float fMin = Math.min(Math.min(Math.min(Math.min(Math.min(this.mMaxAlphaFromView, this.mMaxAlphaForUnhide), this.mMaxAlphaForRebind), this.mMaxAlphaForGlanceableHub), this.mMaxAlphaForKeyguard), this.mMaxAlphaFromLightOSCapsule);
            notificationStackScrollLayout.setAlpha(fMin);
            if (getExt() != null) {
                getExt().syncVisibilityForKeyguardQsCoverAlpha(notificationStackScrollLayout, fMin, this.mMaxAlphaForKeyguard, this.mBarState);
            }
        }
    }

    public final void updateNotificationsContainerVisibility(boolean z, boolean z2) {
        ObjectAnimator objectAnimator = this.mHideAlphaAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        AnonymousClass2 anonymousClass2 = HIDE_ALPHA_PROPERTY;
        if (!z2) {
            anonymousClass2.set(this, Float.valueOf(f));
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, anonymousClass2, f);
        objectAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
        objectAnimatorOfFloat.setDuration(360L);
        this.mHideAlphaAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    public final void updateSensitivenessWithAnimation(boolean z) {
        Trace.beginSection("NSSLC.updateSensitivenessWithAnimation");
        boolean zIsAnyProfilePublicMode = ((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).isAnyProfilePublicMode();
        boolean zIsSensitiveStateActive = ((SensitiveNotificationProtectionControllerImpl) this.mSensitiveNotificationProtectionController).isSensitiveStateActive();
        boolean z2 = zIsAnyProfilePublicMode || zIsSensitiveStateActive;
        boolean z3 = z && !zIsSensitiveStateActive;
        this.mLogger.logUpdateSensitivenessWithAnimation(z3, z2, zIsSensitiveStateActive, zIsAnyProfilePublicMode);
        NotificationStackScrollLayout notificationStackScrollLayout = this.mView;
        if (z2 != notificationStackScrollLayout.mAmbientState.mHideSensitive) {
            int childCount = notificationStackScrollLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ((ExpandableView) notificationStackScrollLayout.getChildAt(i)).setHideSensitiveForIntrinsicHeight(z2);
            }
            notificationStackScrollLayout.mAmbientState.setHideSensitive(z2);
            if (z3 && notificationStackScrollLayout.mAnimationsEnabled) {
                notificationStackScrollLayout.mHideSensitiveNeedsAnimation = true;
                notificationStackScrollLayout.mNeedsAnimation = true;
            }
            notificationStackScrollLayout.updateContentHeight();
            notificationStackScrollLayout.requestChildrenUpdate$1();
        }
        ((OplusHeadsUp) DependencyEx.sDependency.getDependency(OplusHeadsUp.class)).updateSensitiveness(z3, z2);
        Trace.endSection();
    }
}
