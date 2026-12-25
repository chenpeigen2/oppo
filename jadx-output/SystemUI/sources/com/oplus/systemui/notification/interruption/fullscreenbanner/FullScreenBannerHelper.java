package com.oplus.systemui.notification.interruption.fullscreenbanner;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Path;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserManager;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.widget.PeopleHelper;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.shade.OplusNotificationShadeWindowControllerEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.OplusAmbientStateEx;
import com.android.systemui.statusbar.phone.StatusBarTransitionAnimatorController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import com.android.systemui.util.HeadsUpToZoomUtils;
import com.android.systemui.util.LargeScreenUtils;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.common.receiver.ScreenStateReceiver;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplus.systemui.notification.aonaccess.AonAuthStarter;
import com.oplus.systemui.notification.base.OplusPanelViewInteractor;
import com.oplus.systemui.notification.base.radius.NotificationPath;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpCOUItouchMotionAnimator;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBackgroundView;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerAnimatorController;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerContainer;
import com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerTouchHandler;
import com.oplus.systemui.notification.material.HeadsUpShadowEdgeController;
import com.oplus.systemui.notification.material.NotificationSpotLightDelegate;
import com.oplus.systemui.notification.material.NotificationSpotLightParamsKind;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.utlils.NotificationZoomStartUtil;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;
import com.oplus.systemui.statusbar.notification.collection.inflation.NotifInflateDelayStrategyImpl;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguard;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnKeyguardImpl;
import com.oplus.systemui.statusbar.notification.helper.HeadsUpHelper;
import com.oplus.systemui.statusbar.notification.stack.HeadsUpAppearInterpolator;
import com.oplus.systemui.statusbar.notification.stack.OplusAmbientStateExImpl;
import com.oplus.systemui.statusbar.notification.util.OpNotificationUtils;
import com.oplus.systemui.statusbar.notification.util.RoundRectDrawableUtil;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.statusbar.util.NotificationStatisticUtil;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.util.ThreadManager;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class FullScreenBannerHelper implements OplusZoomWindowManager.OnConfigChangedListener {
    public static final Interpolator INTERPOLATOR_BANNER_MOVE = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    Lazy mActivityStarterEx;
    Lazy mActivityTransitionAnimator;
    Lazy mAmbientStateEx;
    Lazy mAonAuthStarter;
    public FullScreenBackgroundView mBackgroundNormal;
    public boolean mBannerCollpseAniming;
    public ValueAnimator mBannerExpandAnimator;
    public ValueAnimator mBannerMoveAnimator;
    public String mBannerOperator;
    public int mBannerRealHeight;
    public FrameLayout mBannerRootLayout;
    public final Object mBannerSwitchLock = new Object();
    public final Map mBannerSwitchMap;
    public final Region mBannerTouchRegion;
    public boolean mBannerZoom;
    Lazy mCentralSurfaces;
    Lazy mCommandQueue;
    public final Context mContext;
    public FullScreenBanner mFullScreenBanner;
    Lazy mFullScreenBannerColorController;
    public final BannerDisplayHander mHandler;
    public boolean mHasDialogNotification;
    public boolean mHasTouchableRegionListener;
    HeadsUpHelper mHeadsUpHelper;
    HeadsUpManager mHeadsUpManager;
    public float mIconRadiusRatio;
    public int mIconSize;
    public int mIconZoomSize;
    public boolean mIsBannerShowing;
    public boolean mIsFolded;
    public boolean mIsMoving;
    public boolean mIsStartFloatWindow;
    public NotificationEntry mLastNotificationEntry;
    public int mLastOrientation;
    public int mLastTargetY;
    Lazy mLockscreenUserManager;
    Lazy mNotifInflateDelayStrategy;
    Lazy mNotificationDependOnCommon;
    Lazy mNotificationDependOnKeyguard;
    Lazy mNotificationMaterialColorEx;
    Lazy mNotificationShadeWindowController;
    Lazy mNotificationShadeWindowControllerEx;
    Lazy mNotificationStackScrollLayoutController;
    public final AnonymousClass3 mOnComputeInternalInsetsListener;
    public final AnonymousClass2 mOnStartAnimationCallback;
    Lazy mPanelViewControllerEx;
    Lazy mPanelViewInteractor;
    public final LinkedList mPendingDialogNotificationEntrys;
    public PendingIntent mPendingIntent;
    public final LinkedList mPendingNotificationEntrys;
    public PeopleHelper mPeopleHelper;
    Lazy mPrivacyHelper;
    public RemoteInput mRemoteInput;
    public RemoteInput[] mRemoteInputs;
    public FullScreenBannerContainer mRootView;
    public final AnonymousClass1 mScreenStateListener;
    SeedlingPluginManager mSeedlingPluginManager;
    Lazy mShadeAnimationInteractor;
    Lazy mShadeController;
    Lazy mShadeSurface;
    public boolean mShouldDoCallBackInMidAnimation;
    public final AnonymousClass4 mSimpleBannerObserver;
    Lazy mStatusBarWindowControllerStore;
    public final AnonymousClass5 mStatusBarWindowStateListener;
    public List mSupportFreeformPkgs;
    public int mTargetY;
    public FullScreenBannerTouchHandler mTouchHandler;
    public HeadsUpCOUItouchMotionAnimator mTouchMotion;
    public final WindowManager mWindowManager;
    public Bundle mZoomBunld;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements IReceiverListener {
        public /* synthetic */ FullScreenBannerHelper this$0;

        @Override // com.oplusos.systemui.common.receiver.IReceiverListener
        public final void onReceive(Context context, Intent intent) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->receive action: " + intent.getAction() + " start");
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
                if (fullScreenBannerHelper.mFullScreenBanner != null) {
                    fullScreenBannerHelper.executeBannerCollpseAnim(false, false, new Runnable[0]);
                }
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->receive action: " + intent.getAction() + " end");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$11, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass11 implements Animator.AnimatorListener {
        public /* synthetic */ FullScreenBannerHelper this$0;
        public /* synthetic */ Runnable[] val$asyncAnimationEndCallBacks;
        public /* synthetic */ boolean val$dismiss;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            NotificationEntry notificationEntry;
            NotificationEntry notificationEntry2 = this.this$0.mLastNotificationEntry;
            if (notificationEntry2 != null && notificationEntry2.getEx() != null) {
                ((OplusNotificationEntryExImpl) notificationEntry2.getEx()).setHeadsUpEnd();
            }
            if (this.this$0.mShouldDoCallBackInMidAnimation) {
                Runnable[] runnableArr = this.val$asyncAnimationEndCallBacks;
                if (runnableArr.length != 0) {
                    for (Runnable runnable : runnableArr) {
                        ThreadManager.getInstance().getThreadHandler().post(runnable);
                    }
                }
                this.this$0.mShouldDoCallBackInMidAnimation = false;
            }
            this.this$0.mHandler.removeMessages(0);
            if (this.this$0.mBannerRootLayout.isAttachedToWindow()) {
                FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
                if (!fullScreenBannerHelper.mIsStartFloatWindow) {
                    FullScreenBannerColorController fullScreenBannerColorController = (FullScreenBannerColorController) fullScreenBannerHelper.mFullScreenBannerColorController.get();
                    if (fullScreenBannerColorController != null) {
                        fullScreenBannerColorController.unbind();
                    }
                    ((NotificationDependOnCommon) this.this$0.mNotificationDependOnCommon.get()).removeListener(this.this$0.mStatusBarWindowStateListener);
                    this.this$0.releaseTouchMotion();
                    FullScreenBannerHelper fullScreenBannerHelper2 = this.this$0;
                    fullScreenBannerHelper2.mWindowManager.removeView(fullScreenBannerHelper2.mBannerRootLayout);
                    FullScreenBannerHelper fullScreenBannerHelper3 = this.this$0;
                    fullScreenBannerHelper3.mBackgroundNormal = null;
                    fullScreenBannerHelper3.updateBannerTouchableRegion(false);
                    FullScreenBannerHelper fullScreenBannerHelper4 = this.this$0;
                    fullScreenBannerHelper4.mRootView = null;
                    fullScreenBannerHelper4.mFullScreenBanner = null;
                    fullScreenBannerHelper4.mTouchHandler = null;
                    ((AonAuthStarter) fullScreenBannerHelper4.mAonAuthStarter.get()).tryCloseAonCamera("banner collapsed fully");
                }
            }
            FullScreenBannerHelper fullScreenBannerHelper5 = this.this$0;
            fullScreenBannerHelper5.mIsBannerShowing = false;
            fullScreenBannerHelper5.mBannerCollpseAniming = false;
            if (this.val$dismiss && (notificationEntry = fullScreenBannerHelper5.mLastNotificationEntry) != null && notificationEntry.getRow() != null) {
                ((NotificationStackScrollLayoutController) this.this$0.mNotificationStackScrollLayoutController.get()).getNotificationListContainer().getSwipeActionHelper().dismiss(this.this$0.mLastNotificationEntry.getRow(), 0.0f);
            }
            FullScreenBannerHelper fullScreenBannerHelper6 = this.this$0;
            fullScreenBannerHelper6.mLastNotificationEntry = null;
            Object objPeek = fullScreenBannerHelper6.mPendingDialogNotificationEntrys.peek();
            FullScreenBannerHelper fullScreenBannerHelper7 = this.this$0;
            if (objPeek != null) {
                fullScreenBannerHelper7.showBanner((NotificationEntry) fullScreenBannerHelper7.mPendingDialogNotificationEntrys.poll());
            } else {
                fullScreenBannerHelper7.mHasDialogNotification = false;
            }
            if (this.this$0.mPendingNotificationEntrys.peek() != null) {
                FullScreenBannerHelper fullScreenBannerHelper8 = this.this$0;
                fullScreenBannerHelper8.showBanner((NotificationEntry) fullScreenBannerHelper8.mPendingNotificationEntrys.poll());
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            fullScreenBannerHelper.mBannerCollpseAniming = true;
            fullScreenBannerHelper.mShouldDoCallBackInMidAnimation = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FullScreenBannerHelper this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            FullScreenBanner fullScreenBanner;
            ViewBlurManager viewBlurManager;
            switch (this.$r8$classId) {
                case 0:
                    FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
                    FullScreenBannerContainer fullScreenBannerContainer = fullScreenBannerHelper.mRootView;
                    if (fullScreenBannerContainer != null && !fullScreenBannerHelper.mBannerCollpseAniming && (fullScreenBanner = fullScreenBannerContainer.mFullScreenBanner) != null && (viewBlurManager = fullScreenBannerContainer.mViewBlurManager) != null) {
                        viewBlurManager.releaseBlurProxyForView(fullScreenBanner, true, "");
                        fullScreenBannerContainer.mViewBlurProxy = null;
                        FullScreenBannerHelper fullScreenBannerHelper2 = this.this$0;
                        FullScreenBackgroundView fullScreenBackgroundView = fullScreenBannerHelper2.mBackgroundNormal;
                        if (fullScreenBackgroundView != null) {
                            FullScreenBanner fullScreenBanner2 = fullScreenBannerHelper2.mFullScreenBanner;
                            if (fullScreenBanner2 != null) {
                                int[] iArr = new int[2];
                                fullScreenBanner2.getLocationInWindow(iArr);
                                int i = iArr[0];
                                int i2 = iArr[1];
                                int width = fullScreenBanner2.getWidth();
                                int height = fullScreenBanner2.getHeight();
                                float dimension = fullScreenBackgroundView.mContext.getResources().getDimension(R.dimen.fullscreen_banner_corner_radius);
                                fullScreenBackgroundView.mRectF.set(i, i2, i + width, i2 + height);
                                fullScreenBackgroundView.updateIconRect();
                                fullScreenBackgroundView.invalidate();
                                fullScreenBackgroundView.setVisibility(0);
                                fullScreenBackgroundView.setCornerRadius(dimension);
                                break;
                            } else {
                                LogUtil.w("FullScreenBackgroundView", "syncWithBanner: banner is null");
                                break;
                            }
                        }
                    }
                    break;
                default:
                    FullScreenBannerHelper fullScreenBannerHelper3 = this.this$0;
                    Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
                    fullScreenBannerHelper3.hideBannerImmediately();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements ViewTreeObserver.OnComputeInternalInsetsListener {
        public /* synthetic */ FullScreenBannerHelper this$0;

        public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            if (fullScreenBannerHelper.mRootView == null || fullScreenBannerHelper.mFullScreenBanner == null) {
                return;
            }
            internalInsetsInfo.setTouchableInsets(3);
            internalInsetsInfo.touchableRegion.set(this.this$0.getBannerTouchableRegion());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements StatusBarWindowStateListener {
        public /* synthetic */ FullScreenBannerHelper this$0;

        @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
        public final void onStatusBarWindowStateChanged(int i) {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            if (fullScreenBannerHelper.mLastNotificationEntry == null || fullScreenBannerHelper.refreshTargetY(i) == fullScreenBannerHelper.mLastTargetY) {
                return;
            }
            ValueAnimator valueAnimator = fullScreenBannerHelper.mBannerExpandAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                fullScreenBannerHelper.mBannerExpandAnimator.cancel();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", " cancel mBannerExpandAnimator and startMoveAnimator");
                }
                FullScreenBannerHelper.m10301$$Nest$mstartMoveAnimator(fullScreenBannerHelper);
                return;
            }
            if (!fullScreenBannerHelper.mBannerCollpseAniming) {
                FullScreenBannerHelper.m10301$$Nest$mstartMoveAnimator(fullScreenBannerHelper);
            } else if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "executeBannerCollpseAnim mBannerCollpseAniming == true");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 implements Animator.AnimatorListener {
        public /* synthetic */ FullScreenBannerHelper this$0;

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "bannerMoveAnimator finish");
            }
            fullScreenBannerHelper.mIsMoving = false;
            FullScreenBannerHelper fullScreenBannerHelper2 = this.this$0;
            FullScreenBanner fullScreenBanner = fullScreenBannerHelper2.mFullScreenBanner;
            if (fullScreenBanner != null) {
                float translationY = fullScreenBanner.getTranslationY();
                HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = fullScreenBannerHelper2.mTouchMotion;
                if (headsUpCOUItouchMotionAnimator == null) {
                    return;
                }
                headsUpCOUItouchMotionAnimator.setBaseTranslationY(translationY);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "bannerMoveAnimator finish");
            }
            fullScreenBannerHelper.mIsMoving = false;
            FullScreenBannerHelper fullScreenBannerHelper2 = this.this$0;
            float f = fullScreenBannerHelper2.mTargetY;
            HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = fullScreenBannerHelper2.mTouchMotion;
            if (headsUpCOUItouchMotionAnimator == null) {
                return;
            }
            headsUpCOUItouchMotionAnimator.setBaseTranslationY(f);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            this.this$0.mIsMoving = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.this$0.mIsMoving = true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass7 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ FullScreenBannerHelper this$0;
        public /* synthetic */ Context val$context;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
            FullScreenBanner fullScreenBanner;
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            Interpolator interpolator = FullScreenBannerHelper.INTERPOLATOR_BANNER_MOVE;
            fullScreenBannerHelper.initResource();
            Resources resources = fullScreenBannerHelper.mContext.getResources();
            FeatureOption.INSTANCE.getClass();
            boolean z = FeatureOption.isFoldDevice() && DeviceUtil.shouldUseLargeFoldConfig(resources);
            int i = configuration.orientation;
            if (i != fullScreenBannerHelper.mLastOrientation || fullScreenBannerHelper.mIsFolded != z) {
                fullScreenBannerHelper.mLastOrientation = i;
                fullScreenBannerHelper.mIsFolded = z;
                if (fullScreenBannerHelper.mLastNotificationEntry != null) {
                    if (fullScreenBannerHelper.mFullScreenBanner == null || fullScreenBannerHelper.mBannerCollpseAniming || fullScreenBannerHelper.mIsStartFloatWindow) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "onConfigChanged not need updateViewLayout");
                            return;
                        }
                        return;
                    }
                    fullScreenBannerHelper.stopMoveAnimator();
                    ValueAnimator valueAnimator = fullScreenBannerHelper.mBannerExpandAnimator;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->BannerExpandAnimator cancel ");
                        }
                        fullScreenBannerHelper.mBannerExpandAnimator.cancel();
                    }
                    fullScreenBannerHelper.mHandler.removeMessages(0);
                    fullScreenBannerHelper.mFullScreenBanner.refreshResource(fullScreenBannerHelper.mContext);
                    fullScreenBannerHelper.mFullScreenBanner.updateBanner(fullScreenBannerHelper.buildNotification(this.val$context, fullScreenBannerHelper.mLastNotificationEntry));
                    int earScreenTranslationY = fullScreenBannerHelper.getEarScreenTranslationY();
                    float f = earScreenTranslationY;
                    fullScreenBannerHelper.mFullScreenBanner.setTranslationY(f);
                    HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = fullScreenBannerHelper.mTouchMotion;
                    if (headsUpCOUItouchMotionAnimator != null) {
                        headsUpCOUItouchMotionAnimator.setBaseTranslationY(f);
                    }
                    HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator2 = fullScreenBannerHelper.mTouchMotion;
                    if (headsUpCOUItouchMotionAnimator2 != null) {
                        headsUpCOUItouchMotionAnimator2.onConfigChanged();
                    }
                    fullScreenBannerHelper.setClipTop(earScreenTranslationY);
                    fullScreenBannerHelper.mHandler.sendEmptyMessageDelayed(0, fullScreenBannerHelper.mHasDialogNotification ? 10000L : 5000L);
                }
            }
            if (fullScreenBannerHelper.mRootView == null || (fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner) == null || !(fullScreenBanner.getParent() instanceof FullScreenBannerContainer)) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "not need updateViewLayout");
                }
            } else {
                FullScreenBannerContainer fullScreenBannerContainer = fullScreenBannerHelper.mRootView;
                FullScreenBanner fullScreenBanner2 = fullScreenBannerHelper.mFullScreenBanner;
                fullScreenBannerContainer.updateViewLayout(fullScreenBanner2, fullScreenBanner2.getLayoutParams());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$8, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass8 implements FullScreenBanner.Callback {
        public /* synthetic */ FullScreenBannerHelper this$0;
        public /* synthetic */ NotificationEntry val$entry;
        public /* synthetic */ Notification val$notification;

        public final void onBannerUpdate() {
            FullScreenBanner fullScreenBanner;
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            FullScreenBannerColorController fullScreenBannerColorController = (FullScreenBannerColorController) fullScreenBannerHelper.mFullScreenBannerColorController.get();
            if (fullScreenBannerColorController == null || (fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner) == null) {
                return;
            }
            fullScreenBannerColorController.updateColor(fullScreenBanner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$9, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass9 implements FullScreenBannerTouchHandler.Callback {
        public /* synthetic */ FullScreenBannerHelper this$0;
        public /* synthetic */ NotificationEntry val$entry;

        public final void hide() {
            FullScreenBannerHelper fullScreenBannerHelper = this.this$0;
            fullScreenBannerHelper.mBannerOperator = "2";
            boolean z = false;
            fullScreenBannerHelper.hideBanner(new Runnable[0]);
            if (!fullScreenBannerHelper.mIsStartFloatWindow && fullScreenBannerHelper.mFullScreenBanner != null) {
                z = true;
            }
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("fullBanner HeadsUpManager snooze is ", LogUtil.TAG_NOTIFICATION, "FullScreenHelper", z);
            }
            if (z) {
                fullScreenBannerHelper.mHeadsUpManager.snooze(this.val$entry.getSbn());
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class BannerDisplayHander extends Handler {
        public BannerDisplayHander(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            FullScreenBannerHelper fullScreenBannerHelper = FullScreenBannerHelper.this;
            if (i == 0) {
                fullScreenBannerHelper.hideBanner(new Runnable[0]);
            } else {
                if (i != 1) {
                    return;
                }
                fullScreenBannerHelper.showBanner(fullScreenBannerHelper.mLastNotificationEntry);
            }
        }
    }

    /* renamed from: -$$Nest$mstartMoveAnimator, reason: not valid java name */
    public static void m10301$$Nest$mstartMoveAnimator(FullScreenBannerHelper fullScreenBannerHelper) {
        fullScreenBannerHelper.stopMoveAnimator();
        FullScreenBanner fullScreenBanner = fullScreenBannerHelper.mFullScreenBanner;
        fullScreenBannerHelper.mBannerMoveAnimator = ObjectAnimator.ofFloat(fullScreenBanner, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fullScreenBanner.getTranslationY(), fullScreenBannerHelper.mTargetY);
        fullScreenBannerHelper.setClipTop(fullScreenBannerHelper.mTargetY);
        fullScreenBannerHelper.mBannerMoveAnimator.setDuration(200L);
        fullScreenBannerHelper.mBannerMoveAnimator.setInterpolator(INTERPOLATOR_BANNER_MOVE);
        ValueAnimator valueAnimator = fullScreenBannerHelper.mBannerMoveAnimator;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = fullScreenBannerHelper;
        VarHandle.storeStoreFence();
        valueAnimator.addListener(anonymousClass6);
        fullScreenBannerHelper.mBannerMoveAnimator.start();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper$4] */
    public FullScreenBannerHelper(Context context, ConfigurationController configurationController) throws Resources.NotFoundException {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenStateListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnStartAnimationCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnComputeInternalInsetsListener = anonymousClass3;
        new ArrayList();
        this.mBannerSwitchMap = new HashMap();
        this.mBannerOperator = "0";
        this.mBannerCollpseAniming = false;
        this.mShouldDoCallBackInMidAnimation = true;
        this.mBannerTouchRegion = new Region();
        this.mIconSize = 0;
        this.mIconRadiusRatio = 0.0f;
        this.mIconZoomSize = 0;
        this.mIsStartFloatWindow = false;
        this.mBannerZoom = false;
        this.mHasTouchableRegionListener = false;
        this.mTargetY = 0;
        this.mLastTargetY = 0;
        this.mIsMoving = false;
        this.mBannerMoveAnimator = null;
        this.mPeopleHelper = null;
        this.mIsFolded = false;
        this.mSimpleBannerObserver = new ContentObserver(new Handler()) { // from class: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper.4
            public final void onChange(boolean z, Collection collection, int i, int i2) {
                boolean z2 = Settings.System.getIntForUser(FullScreenBannerHelper.this.mContext.getContentResolver(), "simple_banner_switch_state", 1, i2) == 1;
                FullScreenBannerHelper.this.setBannerSwitchEnable(i2, z2);
                OplusNotificationLogger.logFullScreenBannerNotShow("simple banner changed, new value simpleBannerEnable = " + z2 + ", userId = " + i2);
            }
        };
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowStateListener = anonymousClass5;
        this.mZoomBunld = null;
        this.mContext = context;
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        this.mHandler = new BannerDisplayHander(context.getMainLooper());
        this.mPendingNotificationEntrys = new LinkedList();
        this.mPendingDialogNotificationEntrys = new LinkedList();
        initResource();
        Resources resources = context.getResources();
        FeatureOption.INSTANCE.getClass();
        this.mIsFolded = FeatureOption.isFoldDevice() && DeviceUtil.shouldUseLargeFoldConfig(resources);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        anonymousClass7.val$context = context;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass7);
        ContentResolver contentResolver = context.getContentResolver();
        for (UserInfo userInfo : UserManager.get(context).getUsers()) {
            setBannerSwitchEnable(userInfo.id, Settings.System.getIntForUser(contentResolver, "simple_banner_switch_state", 1, userInfo.id) == 1);
        }
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor("simple_banner_switch_state"), this.mSimpleBannerObserver, -1);
        OplusZoomWindowManager.getInstance().addOnConfigChangedListener(this);
        try {
            this.mSupportFreeformPkgs = OplusZoomWindowManager.getInstance().getZoomAppConfigList(3);
        } catch (Exception unused) {
        }
        ScreenStateReceiver.getInstance().register(context);
        ScreenStateReceiver.getInstance().addListener(this.mScreenStateListener);
    }

    private View.OnTouchListener getBannerOuterTouchListener() {
        FullScreenBannerHelper$$ExternalSyntheticLambda1 fullScreenBannerHelper$$ExternalSyntheticLambda1 = new FullScreenBannerHelper$$ExternalSyntheticLambda1();
        fullScreenBannerHelper$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return fullScreenBannerHelper$$ExternalSyntheticLambda1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Region getBannerTouchableRegion() {
        int[] iArr = new int[2];
        this.mFullScreenBanner.getLocationInWindow(iArr);
        Region region = this.mBannerTouchRegion;
        int i = iArr[0];
        region.set(i, iArr[1], this.mFullScreenBanner.getMeasuredWidth() + i, iArr[1] + this.mBannerRealHeight);
        return this.mBannerTouchRegion;
    }

    private WindowManager.LayoutParams getGestureLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, 8652072, -3);
        layoutParams.flags |= 16777216;
        layoutParams.gravity = 49;
        layoutParams.setTitle("Simple Banner Window");
        layoutParams.setFitInsetsTypes(0);
        return layoutParams;
    }

    private FrameLayout.LayoutParams getRootViewLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.gravity = 1;
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClipTop(int i) {
        FullScreenBannerContainer fullScreenBannerContainer = this.mRootView;
        if (fullScreenBannerContainer != null) {
            fullScreenBannerContainer.setClipTop(i);
        }
    }

    public static void startZoomWindow(StatusBarNotification statusBarNotification, PendingIntent pendingIntent, Context context) {
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.setPackage(statusBarNotification.getPackageName());
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.addFlags(268435456);
        List listQueryIntentActivitiesAsUser = context.getPackageManager().queryIntentActivitiesAsUser(intent, 0, statusBarNotification.getUserId());
        if ((listQueryIntentActivitiesAsUser == null || listQueryIntentActivitiesAsUser.size() == 0) && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER--> list is null or empty ");
        }
        Intent intent2 = statusBarNotification.getNotification().contentIntent.getIntent();
        if (pendingIntent != null && pendingIntent.getIntent() != null) {
            intent2 = pendingIntent.getIntent();
        }
        Intent intent3 = intent2;
        int userId = statusBarNotification.getUserId();
        if (userId == -1) {
            userId = ActivityManagerWrapper.getInstance().getCurrentUserId();
        }
        NotificationZoomStartUtil.startZoomFromNotification(intent3, statusBarNotification.getKey(), Integer.valueOf(userId), context.getPackageName(), 21, statusBarNotification.getOpPkg());
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f9 A[PHI: r7
  0x01f9: PHI (r7v6 java.lang.String) = (r7v3 java.lang.String), (r7v15 java.lang.String) binds: [B:74:0x0211, B:65:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner.Builder buildNotification(android.content.Context r21, com.android.systemui.statusbar.notification.collection.NotificationEntry r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper.buildNotification(android.content.Context, com.android.systemui.statusbar.notification.collection.NotificationEntry):com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBanner$Builder");
    }

    public final void closeRemoteInputs() {
        if (this.mFullScreenBanner == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->mFullScreenBanner is null");
                return;
            }
            return;
        }
        InputMethodManager.getInstance().hideSoftInputFromWindow(this.mRootView.getWindowToken(), 2);
        FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
        int i = fullScreenBanner.mOrientation;
        LinearLayout linearLayout = fullScreenBanner.mTopBtnLayout;
        if (i == 1) {
            linearLayout.setVisibility(8);
            fullScreenBanner.mBottomBtnLayout.setVisibility(0);
        } else {
            linearLayout.setVisibility(0);
            fullScreenBanner.mBottomBtnLayout.setVisibility(8);
        }
        fullScreenBanner.mReplyLayout.setVisibility(8);
        updateFullBanner(this.mContext, false);
    }

    public final StatusBarTransitionAnimatorController createStatusBarTransitionAnimatorController(FullScreenBannerAnimatorController fullScreenBannerAnimatorController, PendingIntent pendingIntent, NotificationEntry notificationEntry) {
        Bundle bundleCalculateFlexibleWindowBounds = HeadsUpToZoomUtils.calculateFlexibleWindowBounds(pendingIntent.getIntent(), this.mContext, notificationEntry.getSbn().getId());
        this.mZoomBunld = bundleCalculateFlexibleWindowBounds;
        return new StatusBarTransitionAnimatorController(fullScreenBannerAnimatorController, (ShadeAnimationInteractor) this.mShadeAnimationInteractor.get(), (ShadeController) this.mShadeController.get(), (NotificationShadeWindowController) this.mNotificationShadeWindowController.get(), (CommandQueue) this.mCommandQueue.get(), 0, true, Boolean.TRUE, bundleCalculateFlexibleWindowBounds, this.mBackgroundNormal);
    }

    public final void executeBannerCollpseAnim(boolean z, boolean z2, Runnable... runnableArr) {
        if (this.mFullScreenBanner == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "executeBannerCollpseAnim mFullScreenBanner == null");
                return;
            }
            return;
        }
        if (this.mBannerCollpseAniming) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "executeBannerCollpseAnim mBannerCollpseAniming == true");
                return;
            }
            return;
        }
        if (this.mIsStartFloatWindow) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "executeBannerCollpseAnim mIsStartFloatWindow == true");
                return;
            }
            return;
        }
        stopMoveAnimator();
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.mTouchMotion;
        if (headsUpCOUItouchMotionAnimator != null) {
            ((HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) headsUpCOUItouchMotionAnimator.getCouiMotionForwarder()).forwardCancel();
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "executeBannerCollpseAnim start");
        }
        this.mContext.getResources().getConfiguration();
        FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fullScreenBanner, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, fullScreenBanner.getTranslationY(), (-this.mBannerRealHeight) - 10);
        if (z) {
            objectAnimatorOfFloat.setDuration(600L);
        } else {
            objectAnimatorOfFloat.setDuration(0L);
        }
        objectAnimatorOfFloat.setInterpolator(new HeadsUpAppearInterpolator());
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        anonymousClass11.val$asyncAnimationEndCallBacks = runnableArr;
        anonymousClass11.val$dismiss = z2;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addListener(anonymousClass11);
        this.mFullScreenBanner.getBannerBoostFrameRateRateHandler().boostFrameRate(objectAnimatorOfFloat);
        NotificationEntry notificationEntry = this.mLastNotificationEntry;
        if (notificationEntry != null) {
            this.mSeedlingPluginManager.onHeadsUpPinnedOrUnPinned(false, notificationEntry);
        }
        FullScreenBannerHelper$$ExternalSyntheticLambda0 fullScreenBannerHelper$$ExternalSyntheticLambda0 = new FullScreenBannerHelper$$ExternalSyntheticLambda0();
        fullScreenBannerHelper$$ExternalSyntheticLambda0.f$0 = this;
        fullScreenBannerHelper$$ExternalSyntheticLambda0.f$1 = runnableArr;
        VarHandle.storeStoreFence();
        objectAnimatorOfFloat.addUpdateListener(fullScreenBannerHelper$$ExternalSyntheticLambda0);
        objectAnimatorOfFloat.start();
    }

    public int getEarScreenTranslationY() {
        return this.mHeadsUpHelper.getTopIsFullscreen() ? refreshTargetY(2) : refreshTargetY(0);
    }

    public final void hideBanner(Runnable... runnableArr) {
        if (this.mFullScreenBanner != null) {
            executeBannerCollpseAnim(true, false, runnableArr);
            if (this.mLastNotificationEntry != null) {
                if (LogUtil.getNormalDebug()) {
                    Log.i("FullScreenHelper", "hide simple banner! " + this.mLastNotificationEntry.getSbn().getPackageName());
                }
                Context context = this.mContext;
                String packageName = this.mLastNotificationEntry.getSbn().getPackageName();
                Set set = AppInfoUtil.BLACK_DND_PACKAGES;
                String str = this.mBannerOperator;
                Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
                HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("banner_package_name", packageName, "top_package_name", "");
                mapM.put("operator_type", str);
                OplusTrackProxyUtil.onCommon(context, "20082", "simple_full_banner_statistics", mapM);
            }
        }
    }

    public final void hideBannerImmediately() {
        if (this.mFullScreenBanner != null) {
            ValueAnimator valueAnimator = this.mBannerExpandAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mBannerExpandAnimator.cancel();
            }
            executeBannerCollpseAnim(false, false, new Runnable[0]);
            if (this.mLastNotificationEntry != null) {
                if (LogUtil.getNormalDebug()) {
                    Log.i("FullScreenHelper", "hide simple banner! " + this.mLastNotificationEntry.getSbn().getPackageName());
                }
                Context context = this.mContext;
                String packageName = this.mLastNotificationEntry.getSbn().getPackageName();
                Set set = AppInfoUtil.BLACK_DND_PACKAGES;
                String str = this.mBannerOperator;
                Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
                HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("banner_package_name", packageName, "top_package_name", "");
                mapM.put("operator_type", str);
                OplusTrackProxyUtil.onCommon(context, "20082", "simple_full_banner_statistics", mapM);
            }
        }
    }

    public final void initResource() throws Resources.NotFoundException {
        Resources resources = this.mContext.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_header_icon_size);
        this.mIconSize = dimensionPixelSize;
        this.mIconRadiusRatio = dimensionPixelSize != 0 ? resources.getDimension(R.dimen.fullscreen_banner_header_icon_radius) / this.mIconSize : 0.0f;
        this.mIconZoomSize = resources.getDimensionPixelSize(R.dimen.notification_round_rect_icon_zoom_size);
        resources.getDimensionPixelSize(R.dimen.notification_scrim_margin_end_with_quick_settings);
        resources.getDimensionPixelSize(R.dimen.quick_setting_container_horizontal_margin);
        LargeScreenUtils.shouldUseSplitNotificationShade(resources);
    }

    public final boolean isSimpleBannerEnable(NotificationEntry notificationEntry, Bundle bundle) {
        Object obj;
        Object obj2;
        boolean z;
        boolean zBooleanValue;
        Bundle bundle2;
        Bundle bundle3;
        if (bundle != null) {
            obj = bundle.get("android.title");
            obj2 = bundle.get("android.text");
            z = bundle.getBoolean("force_simple_banner", false);
        } else {
            obj = notificationEntry.getSbn().getNotification().extras.get("android.title");
            obj2 = notificationEntry.getSbn().getNotification().extras.get("android.text");
            z = false;
        }
        int currentUser = ((NotificationDependOnCommon) this.mNotificationDependOnCommon.get()).getCurrentUser();
        String strValueOf = String.valueOf(currentUser);
        synchronized (this.mBannerSwitchLock) {
            try {
                if (this.mBannerSwitchMap.containsKey(strValueOf)) {
                    OplusNotificationLogger.logFullScreenBannerNotShow("isBannerEnableForUser return " + ((Boolean) this.mBannerSwitchMap.get(strValueOf)).booleanValue() + " , uid = " + strValueOf + " , userId = " + currentUser);
                    zBooleanValue = ((Boolean) this.mBannerSwitchMap.get(strValueOf)).booleanValue();
                } else {
                    OplusNotificationLogger.logFullScreenBannerNotShow("isBannerEnableForUser default true , uid = " + strValueOf + " , userId = " + currentUser);
                    zBooleanValue = true;
                }
            } finally {
            }
        }
        HeadsUpHelper headsUpHelper = this.mHeadsUpHelper;
        Notification notification = notificationEntry.getSbn().getNotification();
        boolean z2 = notification != null && (bundle3 = notification.extras) != null && bundle3.getBoolean("in_full_screen_mode") && headsUpHelper.getTopIsFullscreen();
        Notification notification2 = notificationEntry.getSbn().getNotification();
        boolean z3 = (notification2 == null || (bundle2 = notification2.extras) == null || !bundle2.getBoolean("in_conference_scene_mode")) ? false : true;
        boolean z4 = OpNotificationUtils.isNormalScreen() && DeviceUtil.isLandscape(this.mContext);
        boolean z5 = zBooleanValue && this.mCentralSurfaces.get() != null && (z4 || z2 || z3 || z) && ((notificationEntry.getSbn().getNotification().fullScreenIntent == null || this.mHeadsUpHelper.isThirdPartInCallNotification(notificationEntry.getSbn())) && (((obj instanceof CharSequence) && !TextUtils.isEmpty((CharSequence) obj)) || ((obj2 instanceof CharSequence) && !TextUtils.isEmpty((CharSequence) obj2))));
        if (!z5 && LogUtil.getNormalDebug()) {
            StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("notShow : isSimpleBannerEnable = false. , isBannerEnableForCurrentUser = ", ", mStatusBar != null ? ", zBooleanValue);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", IsFullscreen = ", ", inConferenceSceneMode = ", sbM, this.mCentralSurfaces.get() != null, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isPhoneLandscape = ", ", isBlackScreenEnable = false, isCurrentAppForcingFullScreenBanner = ", sbM, z3, z4);
            sbM.append(z);
            sbM.append(", thirdPartyInCall = ");
            sbM.append(this.mHeadsUpHelper.isThirdPartInCallNotification(notificationEntry.getSbn()));
            sbM.append(", isFullScreenIntentnull = ");
            sbM.append(notificationEntry.getSbn().getNotification().fullScreenIntent == null);
            OplusNotificationLogger.logFullScreenBannerNotShow(sbM.toString());
        }
        return z5;
    }

    public final void onConfigSwitchChanged(boolean z) {
        try {
            this.mSupportFreeformPkgs = OplusZoomWindowManager.getInstance().getZoomAppConfigList(3);
        } catch (Exception unused) {
        }
    }

    public final void onConfigTypeChanged(int i) {
        try {
            this.mSupportFreeformPkgs = OplusZoomWindowManager.getInstance().getZoomAppConfigList(3);
        } catch (Exception unused) {
        }
    }

    public final void onStartFloatWindow(NotificationEntry notificationEntry) {
        if (!this.mBannerZoom) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "onStartFloatWindow: showZoom = false");
                return;
            }
            return;
        }
        if (notificationEntry == null || this.mFullScreenBanner == null || this.mBackgroundNormal == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "onStartFloatWindow: banner recycled, entry = " + notificationEntry + ", mFullScreenBanner = " + this.mFullScreenBanner + ", mBackgroundNormal = " + this.mBackgroundNormal);
                return;
            }
            return;
        }
        FullScreenBannerContainer fullScreenBannerContainer = this.mRootView;
        if (fullScreenBannerContainer != null) {
            NotificationSpotLightDelegate.suppressUntilPointerUp(fullScreenBannerContainer, false);
            FullScreenBannerContainer fullScreenBannerContainer2 = this.mRootView;
            HeadsUpShadowEdgeController headsUpShadowEdgeController = fullScreenBannerContainer2.mShadowEdgeController;
            if (headsUpShadowEdgeController != null) {
                headsUpShadowEdgeController.release();
                fullScreenBannerContainer2.mShadowEdgeController = null;
            }
        }
        try {
            HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.mTouchMotion;
            int i = 1;
            if (headsUpCOUItouchMotionAnimator != null && !headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal) {
                headsUpCOUItouchMotionAnimator.ignoredTouchMotionCallbackEnabledInternal = true;
            }
            FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            FullScreenBannerAnimatorController fullScreenBannerAnimatorController = new FullScreenBannerAnimatorController(this, fullScreenBanner, anonymousClass2, this.mOnStartAnimationCallback);
            Notification notification = notificationEntry.getSbn().getNotification();
            PendingIntent pendingIntent = notification.fullScreenIntent;
            if (pendingIntent == null) {
                pendingIntent = notification.contentIntent;
            }
            StatusBarTransitionAnimatorController statusBarTransitionAnimatorControllerCreateStatusBarTransitionAnimatorController = createStatusBarTransitionAnimatorController(fullScreenBannerAnimatorController, pendingIntent, notificationEntry);
            Intent intentPutExtra = TextUtils.isEmpty(notificationEntry.remoteInputText) ? null : new Intent().putExtra("android.remoteInputDraft", notificationEntry.remoteInputText.toString());
            ActivityTransitionAnimator activityTransitionAnimator = (ActivityTransitionAnimator) this.mActivityTransitionAnimator.get();
            String creatorPackage = pendingIntent.getCreatorPackage();
            FullScreenBannerHelper$$ExternalSyntheticLambda8 fullScreenBannerHelper$$ExternalSyntheticLambda8 = new FullScreenBannerHelper$$ExternalSyntheticLambda8();
            fullScreenBannerHelper$$ExternalSyntheticLambda8.f$0 = this;
            fullScreenBannerHelper$$ExternalSyntheticLambda8.f$1 = notificationEntry;
            fullScreenBannerHelper$$ExternalSyntheticLambda8.f$2 = pendingIntent;
            fullScreenBannerHelper$$ExternalSyntheticLambda8.f$3 = intentPutExtra;
            VarHandle.storeStoreFence();
            activityTransitionAnimator.startPendingIntentWithAnimation((ActivityTransitionAnimator.Controller) statusBarTransitionAnimatorControllerCreateStatusBarTransitionAnimatorController, true, creatorPackage, false, true, (ActivityTransitionAnimator.LegacyPendingIntentStarter) fullScreenBannerHelper$$ExternalSyntheticLambda8);
        } catch (PendingIntent.CanceledException e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "onStartFloatWindow failed: " + e.getMessage());
        }
    }

    public final void pipReply(StatusBarNotification statusBarNotification, PendingIntent pendingIntent) {
        if (statusBarNotification == null) {
            LogUtil.w(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Notification--pipReply: sbn is null");
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->Notification--pip reply for pkg: " + statusBarNotification.getPackageName() + " id: " + statusBarNotification.getId());
        }
        try {
            startZoomWindow(statusBarNotification, pendingIntent, this.mContext);
        } catch (Exception e) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->pipReply wrong", e);
        } catch (ExceptionInInitializerError e2) {
            LogUtil.e(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "FULL_SCREEN_BANNER-->pipReply ExceptionInInitializerError wrong", e2);
        }
        this.mHeadsUpManager.removeNotification(statusBarNotification.getKey(), true, "full screen pipReply");
        Context context = this.mContext;
        String packageName = statusBarNotification.getPackageName();
        boolean zIsOplusMultiAppUser = OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(statusBarNotification.getUserId()));
        Lock lock = NotificationStatisticUtil.NOTIFICATION_LOCK;
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m("package_name", packageName);
        mapM.put("clone_app", String.valueOf(zIsOplusMultiAppUser));
        mapM.put("sequence", String.valueOf(0));
        mapM.put("launch_result", "success");
        Set set = AppInfoUtil.BLACK_DND_PACKAGES;
        mapM.put("root_app_pkg", "");
        mapM.put("root_app_name", AppInfoUtil.getAppNameByPkgName(context, ""));
        mapM.put("entrance", "banner");
        OplusTrackProxyUtil.onCommon(context, "20082", "launch_freeform_app", mapM);
    }

    public final int refreshTargetY(int i) throws Resources.NotFoundException {
        this.mLastTargetY = this.mTargetY;
        Resources resources = this.mContext.getResources();
        int statusBarHeight = this.mStatusBarWindowControllerStore.get() != null ? ((StatusBarWindowControllerImpl) ((StatusBarWindowController) ((StatusBarWindowControllerStore) this.mStatusBarWindowControllerStore.get()).getDefaultDisplay())).getStatusBarHeight() : resources.getDimensionPixelOffset(17105798);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding);
        if (DeviceUtil.isLandscape(this.mContext) && (i == 2 || i == 1)) {
            this.mTargetY = dimensionPixelSize;
        } else {
            this.mTargetY = dimensionPixelSize + statusBarHeight;
        }
        return this.mTargetY;
    }

    public final void releaseTouchMotion() {
        FullScreenBannerTouchHandler fullScreenBannerTouchHandler = this.mTouchHandler;
        if (fullScreenBannerTouchHandler != null) {
            fullScreenBannerTouchHandler.setCouiMotionForwarder(null);
        }
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.mTouchMotion;
        if (headsUpCOUItouchMotionAnimator != null) {
            FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
            if (fullScreenBanner != null) {
                headsUpCOUItouchMotionAnimator.setBaseTranslationY(fullScreenBanner.getTranslationY());
            }
            this.mTouchMotion.detachView(this.mFullScreenBanner);
            this.mTouchMotion = null;
        }
    }

    public void setBannerDragTranslationY(float f) {
        FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
        if (fullScreenBanner == null) {
            return;
        }
        HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator = this.mTouchMotion;
        if (headsUpCOUItouchMotionAnimator != null) {
            headsUpCOUItouchMotionAnimator.setBaseTranslationY(f);
        } else {
            fullScreenBanner.setTranslationY(f);
        }
    }

    public void setBannerRealHeight(int i) {
        this.mBannerRealHeight = i;
    }

    public final void setBannerSwitchEnable(int i, boolean z) {
        String strValueOf = String.valueOf(i);
        synchronized (this.mBannerSwitchLock) {
            try {
                if (this.mBannerSwitchMap.containsKey(strValueOf)) {
                    if (((Boolean) this.mBannerSwitchMap.get(strValueOf)).booleanValue() == z) {
                        return;
                    } else {
                        this.mBannerSwitchMap.remove(strValueOf);
                    }
                }
                this.mBannerSwitchMap.put(strValueOf, Boolean.valueOf(z));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setBannerTranslationY(float f) {
        if (this.mBannerZoom) {
            setBannerDragTranslationY(f);
        }
    }

    public void setIsStartFloatWindow(boolean z) {
        this.mIsStartFloatWindow = z;
    }

    public void setPanelExpanded(boolean z) {
    }

    public final void showBanner(NotificationEntry notificationEntry) {
        if (!((ShadeSurface) this.mShadeSurface.get()).isFullyCollapsed() || ((OplusAmbientStateExImpl) ((OplusAmbientStateEx) this.mAmbientStateEx.get())).mIsShadeOpening) {
            OplusNotificationLogger.logFullScreenBannerNotShow("notShow : panel fullyCollapsed = false");
            return;
        }
        Context context = this.mContext;
        if (notificationEntry == null || ((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.mNotificationDependOnKeyguard.get())).isKeyguardShowing()) {
            OplusNotificationLogger.logFullScreenBannerNotShow("notShow : entry == " + notificationEntry + " , isKeyguardShowing = " + ((NotificationDependOnKeyguardImpl) ((NotificationDependOnKeyguard) this.mNotificationDependOnKeyguard.get())).isKeyguardShowing());
            return;
        }
        Bundle bundle = notificationEntry.getSbn().getNotification().extras;
        int i = 0;
        if (this.mHasDialogNotification && !bundle.getBoolean("simplebanner", false)) {
            OplusNotificationLogger.logFullScreenBannerNotShow("notShow : mHasDialogNotification = " + this.mHasDialogNotification + " , bundle get simplebanner = false");
            return;
        }
        if (!((NotificationLockscreenUserManagerImpl) ((NotificationLockscreenUserManager) this.mLockscreenUserManager.get())).isCurrentProfile(notificationEntry.getSbn().getUserId())) {
            OplusNotificationLogger.logFullScreenBannerNotShow("notShow : Does not match the current user, current entry user " + notificationEntry.getSbn().getUserId());
            return;
        }
        int i2 = 1;
        if (bundle.getBoolean("simplebanner", false)) {
            this.mHasDialogNotification = true;
        }
        String packageName = notificationEntry.getSbn().getPackageName();
        if (this.mHeadsUpHelper.suppressForGameSpaceOrSA(packageName, notificationEntry.getSbn()) && !bundle.getBoolean("force_show", false) && !packageName.equals(this.mHeadsUpHelper.getThirdPartTelAppPkg())) {
            OplusNotificationLogger.logFullScreenBannerNotShow("notShow : suppressForGameSpaceOrSA: pkg = " + packageName + ", entry = " + notificationEntry + " thirdPartTelApp = " + this.mHeadsUpHelper.getThirdPartTelAppPkg());
            return;
        }
        FullScreenBanner fullScreenBanner = this.mFullScreenBanner;
        if (fullScreenBanner != null) {
            if (fullScreenBanner.mReplyLayout.getVisibility() == 0) {
                OplusNotificationLogger.logFullScreenBannerNotShow("notShow : banner is RemoteInputActive");
                return;
            }
            this.mPendingNotificationEntrys.clear();
            this.mPendingDialogNotificationEntrys.clear();
            NotificationEntry notificationEntry2 = this.mLastNotificationEntry;
            if (notificationEntry2 != null && notificationEntry2.getSbn().getId() != notificationEntry.getSbn().getId()) {
                if (this.mHasDialogNotification) {
                    this.mPendingDialogNotificationEntrys.offer(notificationEntry);
                } else {
                    this.mPendingNotificationEntrys.offer(notificationEntry);
                }
                this.mHandler.removeMessages(0);
                hideBannerImmediately();
                return;
            }
            this.mFullScreenBanner.updateBanner(buildNotification(context, notificationEntry));
            this.mHandler.removeMessages(0);
            if (!this.mHeadsUpHelper.isThirdPartInCallNotification(notificationEntry.getSbn())) {
                this.mHandler.sendEmptyMessageDelayed(0, 5000L);
                return;
            } else {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "mHeadsUpHelper.isThirdPartInCallNotification==true");
                    return;
                }
                return;
            }
        }
        ((OplusNotificationShadeWindowControllerEx) this.mNotificationShadeWindowControllerEx.get()).adjustShadeUxFlag(this.mContext, true);
        FullScreenBannerTouchHandler fullScreenBannerTouchHandler = new FullScreenBannerTouchHandler();
        fullScreenBannerTouchHandler.mSwipeWantsIt = false;
        fullScreenBannerTouchHandler.mScrollWantsIt = false;
        fullScreenBannerTouchHandler.mInitialTranslationY = 0.0f;
        fullScreenBannerTouchHandler.mFloatWindowTriggered = false;
        fullScreenBannerTouchHandler.mVelocityTracker = VelocityTracker.obtain();
        this.mTouchHandler = fullScreenBannerTouchHandler;
        FullScreenBanner.Builder builderBuildNotification = buildNotification(context, notificationEntry);
        builderBuildNotification.getClass();
        FullScreenBanner fullScreenBanner2 = new FullScreenBanner(builderBuildNotification.mContext);
        fullScreenBanner2.setIcon(builderBuildNotification.mIcon, builderBuildNotification.mClonedApp, builderBuildNotification.mAvatarIcon, builderBuildNotification.mIsMessageStyle, builderBuildNotification.mLargeIconWithBadge);
        fullScreenBanner2.setLabel(builderBuildNotification.mLabel);
        fullScreenBanner2.setContent(builderBuildNotification.mContent);
        fullScreenBanner2.setButtonPosition(builderBuildNotification.mBtnMap);
        fullScreenBanner2.setCallback(builderBuildNotification.mCallback);
        fullScreenBanner2.setSendListener(builderBuildNotification.mSendListener);
        fullScreenBanner2.setBannerHelper(builderBuildNotification.mFullScreenBannerHelper);
        this.mFullScreenBanner = fullScreenBanner2;
        this.mTouchHandler.setFullscreenBannerHelper(this);
        this.mTouchHandler.setAnimView(this.mFullScreenBanner);
        FrameLayout frameLayout = new FrameLayout(this.mContext);
        this.mBannerRootLayout = frameLayout;
        this.mWindowManager.addView(frameLayout, getGestureLayoutParams());
        ((NotificationDependOnCommon) this.mNotificationDependOnCommon.get()).addListener(this.mStatusBarWindowStateListener);
        Context context2 = this.mContext;
        OplusNotificationShadeWindowControllerEx oplusNotificationShadeWindowControllerEx = (OplusNotificationShadeWindowControllerEx) this.mNotificationShadeWindowControllerEx.get();
        OplusPanelViewInteractor oplusPanelViewInteractor = (OplusPanelViewInteractor) this.mPanelViewInteractor.get();
        FullScreenBannerContainer fullScreenBannerContainer = new FullScreenBannerContainer(context2);
        Path path = new Path();
        fullScreenBannerContainer.mPath = path;
        fullScreenBannerContainer.mOplusPath = new NotificationPath(path);
        fullScreenBannerContainer.mClipTop = 0;
        fullScreenBannerContainer.mSpotLightRadius = 0;
        NotificationBlurMode blurModeForRow = NotificationBlurMode.UNINITIATED;
        fullScreenBannerContainer.mNotificationBlurMode = blurModeForRow;
        fullScreenBannerContainer.mHelper = this;
        fullScreenBannerContainer.mViewBlurManager = (ViewBlurManager) DependencyEx.sDependency.getDependency(ViewBlurManager.class);
        fullScreenBannerContainer.mNotificationShadeWindowControllerEx = oplusNotificationShadeWindowControllerEx;
        fullScreenBannerContainer.mPanelViewInteractor = oplusPanelViewInteractor;
        fullScreenBannerContainer.mSpotLightRadius = fullScreenBannerContainer.getContext().getResources().getDimensionPixelSize(R.dimen.fullscreen_banner_corner_radius);
        NotificationSpotLightDelegate.markLazyParamsKind(fullScreenBannerContainer, NotificationSpotLightParamsKind.FULLSCREEN_BANNER);
        VarHandle.storeStoreFence();
        this.mRootView = fullScreenBannerContainer;
        fullScreenBannerContainer.setTouchHandler(this.mTouchHandler);
        NotificationMaterialColorEx notificationMaterialColorEx = (NotificationMaterialColorEx) this.mNotificationMaterialColorEx.get();
        if (notificationMaterialColorEx != null) {
            blurModeForRow = notificationMaterialColorEx.getBlurModeForRow(notificationEntry.getRow(), true);
        }
        this.mRootView.setNotificationBlurMode(blurModeForRow);
        Context context3 = this.mContext;
        FullScreenBackgroundView fullScreenBackgroundView = new FullScreenBackgroundView(context3);
        this.mBackgroundNormal = fullScreenBackgroundView;
        fullScreenBackgroundView.setClickable(false);
        this.mBackgroundNormal.setFocusable(false);
        this.mBackgroundNormal.setFocusableInTouchMode(false);
        this.mBackgroundNormal.setEnabled(false);
        Notification notification = notificationEntry.getSbn().getNotification();
        Context fixContext = AodUtils.getFixContext(context3);
        FullScreenBackgroundView fullScreenBackgroundView2 = this.mBackgroundNormal;
        Drawable drawableLoadDrawable = notification.getSmallIcon().loadDrawable(fixContext);
        float f = this.mIconRadiusRatio;
        int i3 = this.mIconZoomSize;
        fullScreenBackgroundView2.setIcon(RoundRectDrawableUtil.getRoundRectDrawable(drawableLoadDrawable, f, i3, i3, this.mContext));
        FullScreenBackgroundView fullScreenBackgroundView3 = this.mBackgroundNormal;
        this.mBackgroundNormal = fullScreenBackgroundView3;
        this.mBannerRootLayout.addView(fullScreenBackgroundView3, -1, -1);
        this.mBannerRootLayout.addView(this.mRootView, getRootViewLayoutParams());
        this.mRootView.addView(this.mFullScreenBanner, -2, -2);
        this.mRootView.setOnTouchListener(getBannerOuterTouchListener());
        FullScreenBannerColorController fullScreenBannerColorController = (FullScreenBannerColorController) this.mFullScreenBannerColorController.get();
        if (fullScreenBannerColorController != null) {
            fullScreenBannerColorController.bind(this.mFullScreenBanner);
        }
        this.mBannerZoom = OpNotificationUtils.getSupportZoomBundle(this.mContext, notificationEntry, null, false, false) != null;
        releaseTouchMotion();
        if (this.mBannerZoom && this.mFullScreenBanner != null && this.mTouchHandler != null) {
            Context context4 = this.mContext;
            FullScreenBannerHelper$$ExternalSyntheticLambda5 fullScreenBannerHelper$$ExternalSyntheticLambda5 = new FullScreenBannerHelper$$ExternalSyntheticLambda5(i);
            fullScreenBannerHelper$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            FullScreenBannerHelper$$ExternalSyntheticLambda5 fullScreenBannerHelper$$ExternalSyntheticLambda52 = new FullScreenBannerHelper$$ExternalSyntheticLambda5(i2);
            fullScreenBannerHelper$$ExternalSyntheticLambda52.f$0 = this;
            VarHandle.storeStoreFence();
            this.mTouchMotion = HeadsUpCOUItouchMotionAnimator.create(context4, fullScreenBannerHelper$$ExternalSyntheticLambda5, fullScreenBannerHelper$$ExternalSyntheticLambda52, new FullScreenBannerHelper$$ExternalSyntheticLambda7());
        }
        if (this.mFullScreenBanner != null) {
            stopMoveAnimator();
            float f2 = -this.mBannerRealHeight;
            this.mBannerOperator = "0";
            final int earScreenTranslationY = getEarScreenTranslationY();
            setClipTop(earScreenTranslationY);
            updateBannerTouchableRegion(true);
            if (f2 == 0.0f) {
                f2 = -earScreenTranslationY;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mFullScreenBanner, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y, f2, earScreenTranslationY);
            this.mBannerExpandAnimator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(800L);
            this.mFullScreenBanner.getBannerBoostFrameRateRateHandler().boostFrameRate(this.mBannerExpandAnimator);
            this.mBannerExpandAnimator.setInterpolator(new HeadsUpAppearInterpolator());
            this.mBannerExpandAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper.10
                public boolean mCanceled;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.mCanceled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    HeadsUpCOUItouchMotionAnimator headsUpCOUItouchMotionAnimator;
                    ((NotifInflateDelayStrategyImpl) FullScreenBannerHelper.this.mNotifInflateDelayStrategy.get()).stopWaitAction(6, false);
                    if (this.mCanceled) {
                        return;
                    }
                    FullScreenBannerHelper fullScreenBannerHelper = FullScreenBannerHelper.this;
                    float f3 = earScreenTranslationY;
                    if (!fullScreenBannerHelper.mBannerZoom || (headsUpCOUItouchMotionAnimator = fullScreenBannerHelper.mTouchMotion) == null || fullScreenBannerHelper.mFullScreenBanner == null || fullScreenBannerHelper.mTouchHandler == null || !fullScreenBannerHelper.mRootView.mUseBlurBannerBg) {
                        return;
                    }
                    headsUpCOUItouchMotionAnimator.setBaseTranslationY(f3);
                    fullScreenBannerHelper.mTouchMotion.attachView(fullScreenBannerHelper.mFullScreenBanner);
                    fullScreenBannerHelper.mTouchHandler.setCouiMotionForwarder(fullScreenBannerHelper.mTouchMotion.getCouiMotionForwarder());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    this.mCanceled = false;
                    ((NotifInflateDelayStrategyImpl) FullScreenBannerHelper.this.mNotifInflateDelayStrategy.get()).startWaitAction(6);
                }
            });
            this.mBannerExpandAnimator.start();
            this.mIsBannerShowing = true;
        }
        ((AonAuthStarter) this.mAonAuthStarter.get()).openCamera("showBanner");
        this.mLastNotificationEntry = notificationEntry;
        this.mHandler.removeMessages(0);
        if (!this.mHeadsUpHelper.isThirdPartInCallNotification(notificationEntry.getSbn())) {
            this.mSeedlingPluginManager.onHeadsUpPinnedOrUnPinned(true, notificationEntry);
            this.mHandler.sendEmptyMessageDelayed(0, this.mHasDialogNotification ? 10000L : 5000L);
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "mHeadsUpHelper.isThirdPartInCallNotification==true");
        }
    }

    public final void stopMoveAnimator() {
        ValueAnimator valueAnimator = this.mBannerMoveAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.mBannerMoveAnimator.cancel();
    }

    public final void updateBannerTouchableRegion(boolean z) {
        if (this.mRootView == null || this.mFullScreenBanner == null) {
            return;
        }
        boolean z2 = this.mHasTouchableRegionListener;
        if (z) {
            if (z2) {
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "updateBannerTouchableRegion : addListener");
            }
            this.mRootView.getViewTreeObserver().addOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
            this.mHasTouchableRegionListener = true;
            return;
        }
        if (z2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "FullScreenHelper", "updateBannerTouchableRegion : removeListener");
            }
            this.mRootView.getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
            this.mHasTouchableRegionListener = false;
        }
    }

    public final void updateFullBanner(Context context, boolean z) {
        WindowManager.LayoutParams gestureLayoutParams = getGestureLayoutParams();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (z) {
            gestureLayoutParams.flags &= -131081;
            gestureLayoutParams.softInputMode = 48;
        } else {
            gestureLayoutParams.flags = (gestureLayoutParams.flags | 8) & (-131073);
        }
        windowManager.updateViewLayout(this.mBannerRootLayout, gestureLayoutParams);
    }
}
