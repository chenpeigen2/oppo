package com.oplus.systemui.aod.aodclock.off;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.helper.NotificationMediaHelper;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryLayout;
import com.oplus.systemui.aod.aodclock.off.clock.ClockLayout;
import com.oplus.systemui.aod.aodclock.off.date.DateLayout;
import com.oplus.systemui.aod.aodclock.off.media.AodMediaLayout;
import com.oplus.systemui.aod.aodclock.off.notification.NotificationLayout;
import com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy;
import com.oplus.systemui.aod.aodclock.util.AodAnimationUtils;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.CalendarUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController;
import com.oplus.systemui.aod.controller.WorkshopAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.plugin.AODPluginManager;
import com.oplus.systemui.aod.plugin.AodPluginCallImpl;
import com.oplus.systemui.aod.receiver.BatteryChangeReceiver;
import com.oplus.systemui.aod.stealthmode.AodStealthModeManager;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplus.systemui.ext.BaseAodClockLayoutExt;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.systemui.statusbar.seeding.SeedlingPluginManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.aod.mediapanel.viewstate.AodMediaViewStateHolderExpanded;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ReflectionUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class AodClockLayout extends RelativeLayout implements IAodClockPolicy {
    private static final int AOD_TIME_UPDATE_DELAY_VSYNC_2 = 32;
    private static final int AOD_VIEW_NOTIFICATION_AREA_OFFSET = 26;
    private static final String CUSTOM_CLOCK_ID = "clock_layout";
    private static final String KEY_DES = "des";
    private static final String KEY_ICON = "icon";
    private static final String KEY_IS_MILESTONE = "is_milestone";
    private static final String KEY_PACKAGE_NAME = "package_name";
    private static final String KEY_SERVICE_ID = "service_id";
    private static final String KEY_SHOULD_SHOW = "should_show";
    public static final String KEY_SUB_AOD_CLOCK_CENTER_POSITION = "key_sub_aod_clock_center_position_y";
    private static final String KEY_TIMESTAMP = "timestamp";
    private static final String KEY_TITLE = "title";
    private static final String TAG = "AodClockLayout";
    private static final String TAG_SEEDLING = "panta-sugg-";
    private static final int sOverrideUpdateTime = SystemProperties.getInt("debug.aod.update.time", 0);
    private BaseAodClockLayoutController mAodController;
    private AodData mAodData;
    private View mAodGlobalThemeRootLayout;
    private AodMediaLayout mAodMediaLayout;
    private View mAodMediaView;
    public Object mAodPlugin;
    private AodPluginCallImpl mAodPluginCallImpl;
    private View mAodViewFromApk;
    private BatteryLayout mBatteryLayout;
    private volatile boolean mCancelAodByBouncer;
    private Integer[] mClearRamlessAodBatteryArea;
    private Integer[] mClearRamlessAodClockArea;
    private Integer[] mClearRamlessAodDateArea;
    private Integer[] mClearRamlessAodFingerprintArea;
    private Integer[] mClearRamlessAodNotificationArea;
    private ClockLayout mClockLayout;
    private ViewGroup mClockRootView;
    private DateLayout mDateLayout;
    private BaseAodClockLayoutExt mExt;
    private boolean mFirstShowFromDreamingReshow;
    private boolean mFirstShowFromHide;
    public boolean mFirstShowFromSleep;
    private Handler mHandler;
    public boolean mHiding;
    public boolean mIsAodInstalled;
    private boolean mIsFirstAppear;
    private boolean mIsFirstUpdateTime;
    private boolean mIsNeedQuickUpdate;
    private boolean mIsPositionUpdateWithAnimate;
    private boolean mIsSupportRamLessAod;
    private int mLastTopMargin;
    private boolean mNeedUpdateNextTime;
    private NotificationLayout mNotificationLayout;
    private Animator mRunningDisappearAnimator;
    private Animator mRunningSetupAnimator;
    private Animator mRunningUpdatePositionAnimator;
    private SeedlingPluginManager mSeedlingPluginManager;
    private Runnable mShowAodTask;
    private int mShowReasonForTablet;
    private int mStableAodViewHeight;
    private Runnable mUpdateAodClockRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.off.AodClockLayout$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AodClockLayout this$0;

        public /* synthetic */ AnonymousClass1(AodClockLayout aodClockLayout, int i) {
            this.$r8$classId = i;
            this.this$0 = aodClockLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mRunningSetupAnimator = null;
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, AodClockLayout.TAG, "setVisibleWithSetupAnimate Setup animate end");
                        break;
                    }
                    break;
                case 1:
                    this.this$0.mRunningDisappearAnimator = null;
                    this.this$0.setVisibility(8);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, AodClockLayout.TAG, "Disappear animate end");
                        break;
                    }
                    break;
                default:
                    this.this$0.mRunningDisappearAnimator = null;
                    this.this$0.setVisibility(8);
                    AodClockLayout aodClockLayout = this.this$0;
                    aodClockLayout.setAlpha(aodClockLayout.mAodData.getAodClockAlpha());
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, AodClockLayout.TAG, "Disappear animate end");
                        break;
                    }
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    if (SmoothTransitionController.getInstance(this.this$0.getContext()).isWorkShopAod()) {
                        this.this$0.mAodController.updateRootBgColor();
                    }
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, AodClockLayout.TAG, "setVisibleWithSetupAnimate Setup animate start");
                        break;
                    }
                    break;
                default:
                    super.onAnimationStart(animator);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AodClockLayout(android.content.Context r11, android.util.AttributeSet r12, int r13, com.oplus.systemui.aod.controller.BaseAodClockLayoutController r14, com.oplus.systemui.statusbar.seeding.SeedlingPluginManager r15) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.off.AodClockLayout.<init>(android.content.Context, android.util.AttributeSet, int, com.oplus.systemui.aod.controller.BaseAodClockLayoutController, com.oplus.systemui.statusbar.seeding.SeedlingPluginManager):void");
    }

    private void cancelRunningDisappearAnimator() {
        Animator animator = this.mRunningDisappearAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }

    private void cancelRunningPositionAnimator() {
        Animator animator = this.mRunningUpdatePositionAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }

    private int getUpdateAodAreaDelay() {
        return 50;
    }

    private boolean handleNextUpdatePositionForFlavor(boolean z) {
        int iHandleNextUpdatePosition = this.mExt.handleNextUpdatePosition(this.mIsAodInstalled, z, this.mAodPlugin);
        if (iHandleNextUpdatePosition == Integer.MAX_VALUE) {
            return false;
        }
        this.mFirstShowFromSleep = false;
        this.mFirstShowFromHide = false;
        updateNextPosition(iHandleNextUpdatePosition);
        this.mLastTopMargin = iHandleNextUpdatePosition;
        return true;
    }

    private void initAodData() {
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).resetAllUpdateCounter();
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).setShowClockFromAwake(false);
        this.mAodController.setUpdateCount(0);
    }

    private void initAodViewInfo() {
        if (isWorkShopAod()) {
            AodStealthModeManager.INSTANCE.getClass();
            if (!AodStealthModeManager.isStealthSecurityModeEnable()) {
                boolean zShouldWindowBeTransparent = SmoothTransitionController.getInstance(((RelativeLayout) this).mContext).shouldWindowBeTransparent();
                AodData.getInstance(((RelativeLayout) this).mContext).setAodWorkShopWallpaperHeight(((RelativeLayout) this).mContext);
                AodData.getInstance(((RelativeLayout) this).mContext).setWorkShopAodClockHeight(((RelativeLayout) this).mContext);
                int workShopAodWallpaperHeight = AodData.getInstance(((RelativeLayout) this).mContext).getWorkShopAodWallpaperHeight();
                if (zShouldWindowBeTransparent && workShopAodWallpaperHeight <= 0) {
                    LogUtil.w(LogUtil.TAG_AOD, TAG, "initAodViewInfo, abnormal wallpaperHeight <= 0, wallpaperHeight = " + workShopAodWallpaperHeight);
                }
                int workShopAodClockHeight = AodData.getInstance(((RelativeLayout) this).mContext).getWorkShopAodClockHeight();
                if (workShopAodClockHeight <= 0) {
                    LogUtil.w(LogUtil.TAG_AOD, TAG, "initAodViewInfo, abnormal clockHeight <= 0, clockHeight = " + workShopAodClockHeight);
                }
                StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("initAodViewInfo, shouldWindowBeTransparent:", workShopAodWallpaperHeight, " wallpaperHeight:", " clockHeight:", zShouldWindowBeTransparent);
                sbM.append(workShopAodClockHeight);
                sbM.append(" using Third-Party Theme: ");
                sbM.append(KeyguardUtils.Companion.isThirdThemeWithSmoothTransition(((RelativeLayout) this).mContext));
                LogUtil.i(LogUtil.TAG_AOD, TAG, sbM.toString());
                return;
            }
        }
        AodData aodData = this.mAodData;
        aodData.mAodWorkShopWallpaperHeight = 0;
        aodData.mAodWorkShopClockHeight = 0;
    }

    private void initForAodApk() {
        if (this.mAodPlugin == null) {
            return;
        }
        SeedlingPluginManager seedlingPluginManager = this.mSeedlingPluginManager;
        if (seedlingPluginManager != null) {
            seedlingPluginManager.onRegisterAOD();
        } else {
            LogUtil.i(LogUtil.TAG_AOD, TAG, "onRegisterAOD Failed, seedlingPluginManager = null");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mAodPluginCallImpl = new AodPluginCallImpl(((RelativeLayout) this).mContext);
        View view = (View) ReflectionUtils.methodInvoke(this.mAodPlugin, OplusSubDisplayUtils.Companion.getInstance(((RelativeLayout) this).mContext).getSubDisplayShow() ? "getAODViewForExternalScreen" : "getAODView", new Class[]{ViewGroup.class, Context.class, String.class, Object.class}, this, AODPluginManager.getInstance().getContext(), ((RelativeLayout) this).mContext.getFilesDir().getAbsolutePath(), this.mAodPluginCallImpl);
        this.mAodViewFromApk = view;
        if (view == null) {
            LogUtil.w(LogUtil.TAG_AOD, TAG, "aod view is null");
            return;
        }
        this.mAodMediaView = view.findViewWithTag("music");
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "initForAodApk() create mAodMediaView = " + this.mAodMediaView + " , mAodController = " + this.mAodController + " , mAodViewFromApk = " + this.mAodViewFromApk);
        }
        if (this.mAodController != null) {
            View view2 = this.mAodMediaView;
            if (view2 instanceof ViewGroup) {
                if (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) this.mAodMediaView.getLayoutParams()).setMarginStart(0);
                    ((ViewGroup.MarginLayoutParams) this.mAodMediaView.getLayoutParams()).setMarginEnd(0);
                    this.mAodMediaView.setVisibility(0);
                }
                this.mAodController.bindMediaWhenAodInit((ViewGroup) this.mAodMediaView, this.mAodPlugin);
            }
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "create aod view cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        }
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController != null) {
            baseAodClockLayoutController.bindSceneViewHolder(this.mAodPlugin, this.mAodViewFromApk.findViewWithTag("sceneView"));
        }
        Object objMethodInvoke = ReflectionUtils.methodInvoke(this.mAodViewFromApk, "hasFeature", new Class[]{Integer.TYPE}, 1001);
        if (objMethodInvoke instanceof Boolean ? ((Boolean) objMethodInvoke).booleanValue() : false) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "Full screen aod view");
            }
            addView(this.mAodViewFromApk, new ViewGroup.LayoutParams(-1, -1));
        } else {
            addView(this.mAodViewFromApk, this.mExt.getNormalClockLayoutParams(((RelativeLayout) this).mContext));
        }
        Object objMethodInvoke2 = ReflectionUtils.methodInvoke(this.mAodPlugin, "getSmartspaceContainer");
        ViewGroup viewGroup = objMethodInvoke2 instanceof ViewGroup ? (ViewGroup) objMethodInvoke2 : null;
        if (viewGroup == null) {
            LogUtil.w(LogUtil.TAG_AOD, TAG, "smart space container view is null");
        } else {
            this.mExt.initForCustomView(((RelativeLayout) this).mContext.getApplicationContext(), viewGroup);
        }
    }

    private void initGlobalThemeLayout() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.clock_root_view);
        this.mClockRootView = viewGroup;
        if (viewGroup == null || OplusSubDisplayUtils.Companion.getInstance(((RelativeLayout) this).mContext).getSubDisplayShow()) {
            return;
        }
        LayoutInflater.from(((RelativeLayout) this).mContext).inflate(R.layout.aod_clock_layout_global_theme, this.mClockRootView, true);
        View viewFindViewById = findViewById(R.id.aod_global_theme_layout);
        this.mAodGlobalThemeRootLayout = viewFindViewById;
        if (viewFindViewById == null) {
            return;
        }
        this.mClockLayout = (ClockLayout) viewFindViewById.findViewById(R.id.clock_layout);
        this.mDateLayout = (DateLayout) this.mAodGlobalThemeRootLayout.findViewById(R.id.date_layout);
        this.mAodMediaLayout = (AodMediaLayout) this.mAodGlobalThemeRootLayout.findViewById(R.id.media_layout);
        BatteryLayout batteryLayout = (BatteryLayout) this.mAodGlobalThemeRootLayout.findViewById(R.id.battery_layout);
        this.mBatteryLayout = batteryLayout;
        batteryLayout.mHasRegisterReceiver = true;
        BatteryChangeReceiver.getInstance().register(batteryLayout.mContext);
        BatteryChangeReceiver.getInstance().addListener(batteryLayout.mBatteryChangedReceiver);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "BatteryLayout", "registerAodBroadcast: with oplus safe permissions");
        }
        NotificationLayout notificationLayout = (NotificationLayout) this.mAodGlobalThemeRootLayout.findViewById(R.id.notification_layout);
        this.mNotificationLayout = notificationLayout;
        synchronized (notificationLayout) {
            try {
                Context context = notificationLayout.mContext;
                if (context != null && !notificationLayout.mIsRegister) {
                    NotificationManager notificationManager = NotificationManager.getInstance(context);
                    notificationManager.init();
                    notificationManager.addNotificationListener(notificationLayout);
                    notificationManager.registerNotification();
                    notificationLayout.mIsRegister = true;
                }
            } finally {
            }
        }
        notificationLayout.initData();
    }

    private boolean isFingerprintIconVisible() {
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFingerprintIconReallyVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isWorkShopAod() {
        return AodData.getInstance(((RelativeLayout) this).mContext).getAodType() == 1 && !OplusSubDisplayUtils.Companion.getInstance(((RelativeLayout) this).mContext).getSubDisplayShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        Object obj;
        View view = this.mAodViewFromApk;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.mIsSupportRamLessAod && this.mIsAodInstalled && (obj = this.mAodPlugin) != null) {
            ReflectionUtils.methodInvoke(obj, "updateRamlessArea");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$performAodUpdate$2(boolean z) {
        this.mHiding = false;
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).mCurrentDisplayTime += 60000;
        performLayoutUpdate(z);
        if (this.mIsAodInstalled && this.mAodPlugin != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("IS_IN_SHOW", this.mAodData.mAodIsInShow);
            ReflectionUtils.methodInvoke(this.mAodPlugin, "handleMessageFromAodViewManager", new Class[]{Integer.TYPE, Bundle.class}, 1003, bundle);
        }
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).mTotalUpdateCount.addAndGet(60);
    }

    private boolean noNeedShowAod() {
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "noNeedShowAod: mAodRecord is null and we shouldn't use new render method, return");
            }
            return true;
        }
        if (!baseAodClockLayoutController.needUpdateClock()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "noNeedShowAod: function needUpdateClock() false, return");
            }
            return true;
        }
        if (this.mHiding) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "noNeedShowAod: mHiding = ture, return");
            }
            return true;
        }
        if ((this.mBatteryLayout != null && this.mClockLayout != null && this.mDateLayout != null) || this.mAodData.shouldUseNewRenderMethod()) {
            return false;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "noNeedShowAod: mBatteryLayout, mClockLayout or mDateLayout is null and we shouldn't use new render method, return");
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void performLayoutUpdate(boolean r14) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.off.AodClockLayout.performLayoutUpdate(boolean):void");
    }

    private void printContentAndPositionLog() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "updateContentAndPosition, mUpdateCount:" + this.mAodController.getUpdateCount() + ", mNextUpdatePositionCount:" + this.mAodData.getAodUpdateIndex() + ", mAodPreventUpdateCount:" + AodUpdateManager.getInstance(((RelativeLayout) this).mContext).getPreventUpdateCount() + ", mTotalUpdateCount:" + AodUpdateManager.getInstance(((RelativeLayout) this).mContext).getTotalUpdateCount() + ", mFirstShowFromHide:" + this.mFirstShowFromHide + ", mFirstShowFromSleep:" + this.mFirstShowFromSleep + ", getEnergySavingMode:" + this.mAodData.mAodOptionsMgr.isCurrentEnergySavingOpen() + ", mAodEnableImmediate:" + this.mAodData.mAodOptionsMgr.isCurrentAodEnableImmediateOpen() + ", isAodEnableTimeOpen:" + this.mAodData.mAodOptionsMgr.isCurrentAodEnableTimeOpen() + ", getVisibility:" + getVisibility());
        }
    }

    private void setRootLayoutHideFlag() {
        OplusBiometricAuthControllerEx oplusBiometricAuthController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController();
        boolean z = oplusBiometricAuthController != null && oplusBiometricAuthController.isTouchDownNow() && isFingerprintIconVisible();
        if (z) {
            LogUtil.i(LogUtil.TAG_AOD, TAG, "setRootLayoutHideFlag: keep hide for fingerprint touch down");
        }
        if (getParent() instanceof AodRootLayout) {
            ((AodRootLayout) getParent()).hideAllViewOrNot(z);
        }
    }

    private void setVisibleWithSetupAnimate() {
        int i = 0;
        setVisibility(0);
        if (this.mIsFirstAppear && isWorkShopAod()) {
            this.mIsFirstAppear = false;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(400L);
            objectAnimatorOfFloat.start();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "setVisibleWithSetupAnimate workshopaod first appear");
                return;
            }
            return;
        }
        if (this.mRunningSetupAnimator == null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, i);
            View view = this.mAodViewFromApk;
            if (view != null) {
                Object objMethodInvoke = ReflectionUtils.methodInvoke(view, "getCustomAnimate", new Class[]{Integer.TYPE, Bundle.class}, 1, null);
                Animator animator = objMethodInvoke instanceof Animator ? (Animator) objMethodInvoke : null;
                if (animator != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, TAG, "setVisibleWithSetupAnimate Do custom setup animate");
                    }
                    this.mRunningSetupAnimator = animator;
                    animator.addListener(anonymousClass1);
                    this.mRunningSetupAnimator.start();
                    return;
                }
            }
            if (SmoothTransitionController.getInstance(getContext()).isWorkShopAod()) {
                Animator maskOutAnim = OplusAODMaskAnimController.getInstance(((RelativeLayout) this).mContext).getMaskOutAnim();
                if (maskOutAnim != null) {
                    this.mRunningSetupAnimator = maskOutAnim;
                    maskOutAnim.addListener(anonymousClass1);
                    this.mRunningSetupAnimator.start();
                    return;
                }
                return;
            }
            AodFeatureOption.INSTANCE.getClass();
            float aodClockAlpha = AodFeatureOption.isAodFullBrightnessWhileShow ? 1.0f : this.mAodData.getAodClockAlpha();
            AnimatorSet animatorSet = new AnimatorSet();
            OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
            if (companion.getInstance(getContext()).getSubDisplayShow()) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, "alpha", 0.0f, aodClockAlpha));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(this, "alpha", 0.0f, aodClockAlpha), ObjectAnimator.ofFloat(this, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.85f, 1.0f), ObjectAnimator.ofFloat(this, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.85f, 1.0f));
            }
            animatorSet.setInterpolator(companion.getInstance(getContext()).getSupportSubDisplay() ? new LinearInterpolator() : new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f));
            animatorSet.addListener(anonymousClass1);
            animatorSet.setDuration(1000L).start();
            this.mRunningSetupAnimator = animatorSet;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "setVisibleWithSetupAnimate Do default setup animate to " + aodClockAlpha);
            }
        }
    }

    private void updateLayout() {
        AodMediaLayout aodMediaLayout;
        DateLayout dateLayout;
        if (this.mAodData.shouldUseNewRenderMethod()) {
            View view = this.mAodGlobalThemeRootLayout;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        ClockLayout clockLayout = this.mClockLayout;
        if (clockLayout != null) {
            clockLayout.setVisibility(0);
        }
        if (this.mAodData.getAodEnableDateMode() != 2 && this.mAodData.getAodEnableClockOnly() == 0 && (dateLayout = this.mDateLayout) != null) {
            dateLayout.setVisibility(0);
        }
        if (this.mAodData.getAodEnableClockOnly() == 0) {
            BatteryLayout batteryLayout = this.mBatteryLayout;
            if (batteryLayout != null) {
                batteryLayout.setVisibility(0);
            }
            NotificationLayout notificationLayout = this.mNotificationLayout;
            if (notificationLayout != null) {
                notificationLayout.setVisibility(0);
            }
            if (this.mIsSupportRamLessAod || !NotificationMediaHelper.getInstance().hasMediaSessionNotification() || !AodData.getInstance(((RelativeLayout) this).mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() || (aodMediaLayout = this.mAodMediaLayout) == null) {
                return;
            }
            if (!aodMediaLayout.mHasAddMetadataCallBack) {
                aodMediaLayout.mHasAddMetadataCallBack = true;
                aodMediaLayout.mAodMediaDataListener.addListener(aodMediaLayout);
            }
            this.mAodMediaLayout.setMediaVisibleListener(this.mDateLayout);
            this.mAodMediaLayout.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean updateNextPosition(boolean r18) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.off.AodClockLayout.updateNextPosition(boolean):boolean");
    }

    private void updateNextPositionWithAnim(final int i) {
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "updateNextPositionWithAnim,topMargin:", LogUtil.TAG_AOD, TAG);
        }
        AODDisplayUtil.getInstance(((RelativeLayout) this).mContext).requestScreenState(1, ((int) AodAnimationUtils.getPositionUpdateAnimateDuration()) + 400, "updateNextPositionWithAnim");
        float alpha = getAlpha();
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.aodclock.off.AodClockLayout.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                AnimatorSet animatorSet;
                int i2 = AodClockLayout.this.mLastTopMargin;
                int i3 = i;
                if (i2 == i3) {
                    AodClockLayout.this.updateNextPosition(i3);
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, AodClockLayout.TAG, "updateNextPositionWithAnim, onAnimationEnd, changed topMargin:" + i + ", mLastTopMargin:" + AodClockLayout.this.mLastTopMargin);
                }
                final float aodClockAlpha = AodClockLayout.this.mAodData.getAodClockAlpha();
                if (AodClockLayout.this.isWorkShopAod()) {
                    aodClockAlpha = 1.0f;
                }
                AodClockLayout aodClockLayout = AodClockLayout.this;
                boolean zIsWorkShopAod = aodClockLayout.isWorkShopAod();
                boolean z = !zIsWorkShopAod;
                AnimatorListenerAdapter animatorListenerAdapter2 = new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.aodclock.off.AodClockLayout.5.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        AodClockLayout.this.setAlpha(aodClockAlpha);
                        AodClockLayout.this.mRunningUpdatePositionAnimator = null;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                    }
                };
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodAnimationUtils", "startFadeIn endAlpha:" + aodClockAlpha + ",withZoom:" + z);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aodClockLayout, MultiAnimViewDelegate.PROPERTY_SCALE_X, 0.9f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(aodClockLayout, MultiAnimViewDelegate.PROPERTY_SCALE_Y, 0.9f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(aodClockLayout, "alpha", 0.0f, aodClockAlpha);
                objectAnimatorOfFloat3.setInterpolator(AodAnimationUtils.PositionUpdateAnimate.FADE_IN_INTERPOLATOR);
                PathInterpolator pathInterpolator = AodAnimationUtils.PositionUpdateAnimate.ZOOM_INTERPOLATOR;
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
                if (zIsWorkShopAod) {
                    ObjectAnimator[] objectAnimatorArr = {objectAnimatorOfFloat3};
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(objectAnimatorArr);
                    animatorSet2.setDuration(1000L);
                    animatorSet2.addListener(animatorListenerAdapter2);
                    animatorSet2.start();
                    animatorSet = animatorSet2;
                } else {
                    animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.setDuration(1000L);
                    animatorSet.addListener(animatorListenerAdapter2);
                    animatorSet.start();
                }
                aodClockLayout.mRunningUpdatePositionAnimator = animatorSet;
            }
        };
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", alpha, 0.0f);
        objectAnimatorOfFloat.setInterpolator(AodAnimationUtils.PositionUpdateAnimate.FADE_OUT_INTERPOLATOR);
        objectAnimatorOfFloat.setDuration(667L);
        objectAnimatorOfFloat.addListener(animatorListenerAdapter);
        objectAnimatorOfFloat.start();
        this.mRunningUpdatePositionAnimator = objectAnimatorOfFloat;
    }

    public void cancelRunningSetupAnimator() {
        Animator animator = this.mRunningSetupAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void doCustomPositionUpdate(int i) {
        if (LogUtil.getNormalDebug()) {
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Do custom position update, margin: ", " need animate: "), this.mIsPositionUpdateWithAnimate);
        }
        if (this.mAodPlugin == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "Fail to do custom position update for null AodPlugin");
            }
        } else {
            Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "POSITION_MARGIN_TOP");
            bundleM.putBoolean("NEED_ANIMATE", this.mIsPositionUpdateWithAnimate);
            ReflectionUtils.methodInvoke(this.mAodPlugin, "handleMessageFromAodViewManager", new Class[]{Integer.TYPE, Bundle.class}, 1008, bundleM);
            if (OplusSubDisplayUtils.Companion.getInstance(((RelativeLayout) this).mContext).getSubDisplayShow()) {
                Settings.Secure.putInt(getContext().getContentResolver(), KEY_SUB_AOD_CLOCK_CENTER_POSITION, (getClockHeight() / 2) + i);
            }
            this.mIsPositionUpdateWithAnimate = false;
        }
    }

    public void dumpsys(PrintWriter printWriter) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("AodClockLayout: ", "    sOverrideUpdateTime= ", printWriter), sOverrideUpdateTime, printWriter);
    }

    public int getClockHeight() {
        View view;
        View view2;
        boolean zIsCustomPositionUpdate = isCustomPositionUpdate();
        if (!zIsCustomPositionUpdate || (view2 = this.mAodViewFromApk) == null) {
            view = this.mAodViewFromApk;
            if (view == null) {
                view = this;
            }
        } else {
            Object objMethodInvoke = ReflectionUtils.methodInvoke(view2, "findViewById", new Class[]{String.class}, CUSTOM_CLOCK_ID);
            view = objMethodInvoke instanceof View ? (View) objMethodInvoke : null;
        }
        int defaultClockHeight = this.mAodData.getDefaultClockHeight();
        if (view == null || view.getHeight() == 0) {
            LogUtil.w(LogUtil.TAG_AOD, TAG, "getClockHeight: view is null or no height");
        } else {
            defaultClockHeight = view.getHeight();
        }
        if (isWorkShopAod()) {
            defaultClockHeight += this.mAodData.getWorkShopAodClockHeight();
            if (SmoothTransitionController.getInstance(((RelativeLayout) this).mContext).shouldWindowBeTransparent()) {
                defaultClockHeight += this.mAodData.getWorkShopAodWallpaperHeight();
            }
        }
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("clock height: ", defaultClockHeight, " isCustom: ", " mAodViewFromApk: ", zIsCustomPositionUpdate);
        sbM.append(this.mAodViewFromApk != null);
        sbM.append(",aodType:");
        sbM.append(AodData.getInstance(((RelativeLayout) this).mContext).getAodType());
        sbM.append(",mAodWorkShopClockHeight:");
        sbM.append(this.mAodData.getWorkShopAodClockHeight());
        sbM.append(",mAodWorkShopWallpaperHeight:");
        sbM.append(this.mAodData.getWorkShopAodWallpaperHeight());
        sbM.append(",shouldWindowBeTransparent:");
        sbM.append(SmoothTransitionController.getInstance(((RelativeLayout) this).mContext).shouldWindowBeTransparent());
        LogUtil.i(LogUtil.TAG_AOD, TAG, sbM.toString());
        return defaultClockHeight;
    }

    public Animator getDreamingStopAnimate() {
        View view = this.mAodViewFromApk;
        if (view != null) {
            Object objMethodInvoke = ReflectionUtils.methodInvoke(view, "getCustomAnimate", new Class[]{Integer.TYPE, Bundle.class}, 3, null);
            if (objMethodInvoke instanceof Animator) {
                return (Animator) objMethodInvoke;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public long getTimeToAlarm() {
        int i = sOverrideUpdateTime;
        if (i <= 0) {
            return CalendarUtils.getNextRtcTime();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(13, i);
        return calendar.getTimeInMillis();
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public void hideClock(int i) {
        final Animator maskInAnim;
        int i2 = 1;
        if (i == 0) {
            AodUpdateManager aodUpdateManager = AodUpdateManager.getInstance(((RelativeLayout) this).mContext);
            PendingIntent pendingIntent = aodUpdateManager.mWakeupIntent;
            if (pendingIntent != null) {
                aodUpdateManager.mAlarmManager.cancel(pendingIntent);
            }
        } else if (i == 3) {
            this.mAodData.setHideFromReset(true);
        }
        if (!this.mAodData.mAodIsInShow) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "hideDisplay return because aod is not displayed");
                return;
            }
            return;
        }
        SmoothTransitionController.Companion.getClass();
        if (!SmoothTransitionController.isGoingToSleep && this.mAodController != null && this.mCancelAodByBouncer) {
            this.mCancelAodByBouncer = false;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "hideDisplay return because fingerprint failed to show bouncer");
                return;
            }
            return;
        }
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "hideClock, hideReason: ", LogUtil.TAG_AOD, TAG);
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController != null) {
            String tag = baseAodClockLayoutController.getTAG();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(tag, "-->Clear Aod State!", "SystemUi--Aod");
            }
            AodUpdateManager aodUpdateManager2 = AodUpdateManager.getInstance(baseAodClockLayoutController.getContext());
            aodUpdateManager2.getClass();
            AodUpdateManager$$ExternalSyntheticLambda0 aodUpdateManager$$ExternalSyntheticLambda0 = new AodUpdateManager$$ExternalSyntheticLambda0(i2);
            aodUpdateManager$$ExternalSyntheticLambda0.f$0 = aodUpdateManager2;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(aodUpdateManager$$ExternalSyntheticLambda0);
            baseAodClockLayoutController.updateCount = -1;
            baseAodClockLayoutController.getAodData().setAodIsInShow(false);
            baseAodClockLayoutController.getAodData().updateCurrentHideTime(false);
            baseAodClockLayoutController.getAodData().updateTodayDisplayTimeForUpload(false);
        }
        cancelRunningSetupAnimator();
        cancelRunningDisappearAnimator();
        cancelRunningPositionAnimator();
        this.mHiding = true;
        if (!this.mIsSupportRamLessAod) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (!KeyguardFeatureOption.isLihgtOsLowLevel() && i != 9) {
                View view = this.mAodViewFromApk;
                int i3 = 2;
                if (view != null) {
                    Object objMethodInvoke = ReflectionUtils.methodInvoke(view, "getCustomAnimate", new Class[]{Integer.TYPE, Bundle.class}, 2, null);
                    Animator animator = objMethodInvoke instanceof Animator ? (Animator) objMethodInvoke : null;
                    if (animator != null) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, TAG, "Do custom disappear animate");
                        }
                        animator.addListener(new AnonymousClass1(this, i2));
                        this.mRunningDisappearAnimator = animator;
                        animator.start();
                        return;
                    }
                }
                BaseAodClockLayoutController baseAodClockLayoutController2 = this.mAodController;
                if (baseAodClockLayoutController2 != null && (baseAodClockLayoutController2 instanceof WorkshopAodController) && (maskInAnim = OplusAODMaskAnimController.getInstance(getContext()).getMaskInAnim()) != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, TAG, "Do workShopAod disappear animate");
                    }
                    maskInAnim.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.aod.aodclock.off.AodClockLayout.3
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator2) {
                            AodClockLayout.this.mRunningDisappearAnimator = null;
                            AodClockLayout.this.setVisibility(8);
                            if (AodClockLayout.this.mAodController == null || !(AodClockLayout.this.mAodController instanceof WorkshopAodController)) {
                                return;
                            }
                            WorkshopAodController workshopAodController = (WorkshopAodController) AodClockLayout.this.mAodController;
                            if (workshopAodController.getRootLayout() == null || workshopAodController.getAodData().mAodIsInShow) {
                                String tag2 = workshopAodController.getTAG();
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                                    AodClockLayout$3$$ExternalSyntheticOutline0.m("updateRootBgColor, isAodIsInShow:", "SystemUi--Aod", Bundler$$ExternalSyntheticOutline0.m16m(tag2, LogUtil.SEPARATOR), workshopAodController.getAodData().mAodIsInShow);
                                    return;
                                }
                                return;
                            }
                            LogUtil.i$default(LogUtil.TAG_AOD, workshopAodController.getTAG(), "updateRootBgColor BlackForWorkShopAodHide:aod_clock_black", null, 8);
                            BaseRootLayout rootLayout = workshopAodController.getRootLayout();
                            if (rootLayout != null) {
                                rootLayout.setBackgroundColor(workshopAodController.getContext().getColor(R.color.aod_clock_black));
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator2) {
                            AodClockLayout.this.setVisibility(0);
                            AodClockLayout.this.mRunningDisappearAnimator = maskInAnim;
                        }
                    });
                    maskInAnim.start();
                    return;
                }
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, TAG, "Do default disappear animate");
                }
                float alpha = getAlpha();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, i3);
                setVisibility(0);
                PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", alpha, 0.0f);
                objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.addListener(anonymousClass1);
                objectAnimatorOfFloat.start();
                this.mRunningDisappearAnimator = objectAnimatorOfFloat;
                NotificationLayout notificationLayout = this.mNotificationLayout;
                if (notificationLayout != null) {
                    notificationLayout.clearNotificationView();
                    return;
                }
                return;
            }
        }
        setVisibility(8);
    }

    public boolean isCustomPositionUpdate() {
        View view = this.mAodViewFromApk;
        if (view == null) {
            return false;
        }
        Object objMethodInvoke = ReflectionUtils.methodInvoke(view, "hasFeature", new Class[]{Integer.TYPE}, 1002);
        if (Boolean.class.isInstance(objMethodInvoke)) {
            return ((Boolean) objMethodInvoke).booleanValue();
        }
        return false;
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public boolean needMediaPanel() {
        return this.mAodMediaView != null;
    }

    public void notifyBrightnessState(boolean z) {
        if (this.mAodPlugin != null) {
            ReflectionUtils.methodInvoke(this.mAodPlugin, "handleMessageFromAodViewManager", new Class[]{Integer.TYPE, Bundle.class}, 1007, MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("BRIGHTNESS_STATE", z));
        }
    }

    public void onAodClockLayoutDestroy() {
        LogUtil.i(LogUtil.TAG_AOD, TAG, "onAodClockLayoutDestroy");
        cancelRunningSetupAnimator();
        cancelRunningDisappearAnimator();
        cancelRunningPositionAnimator();
        removeAllViews();
        if (this.mAodViewFromApk != null && this.mAodPlugin != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ReflectionUtils.methodInvoke(this.mAodPlugin, "destoryRootView");
            LogUtil.i(LogUtil.TAG_AOD, TAG, "destroy aod view cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms , mAodViewFromApk = " + this.mAodViewFromApk);
        }
        SeedlingPluginManager seedlingPluginManager = this.mSeedlingPluginManager;
        if (seedlingPluginManager != null) {
            seedlingPluginManager.unRegisterAOD();
        } else {
            LogUtil.i(LogUtil.TAG_AOD, TAG, "unRegisterAOD Failed, seedlingPluginManager = null ");
        }
        AodClockHelper.getInstance().mAodClockPolicy = null;
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController != null) {
            baseAodClockLayoutController.releaseAodMedia();
        }
        this.mAodViewFromApk = null;
        this.mAodPlugin = null;
        BatteryLayout batteryLayout = this.mBatteryLayout;
        if (batteryLayout != null && batteryLayout.mHasRegisterReceiver) {
            BatteryChangeReceiver.getInstance().unregister(batteryLayout.mContext);
            BatteryChangeReceiver.getInstance().removeListener(batteryLayout.mBatteryChangedReceiver);
        }
        NotificationLayout notificationLayout = this.mNotificationLayout;
        if (notificationLayout != null) {
            synchronized (notificationLayout) {
                try {
                    Context context = notificationLayout.mContext;
                    if (context != null && notificationLayout.mIsRegister) {
                        NotificationManager notificationManager = NotificationManager.getInstance(context);
                        notificationManager.init();
                        notificationManager.removeNotificationListener(notificationLayout);
                        notificationLayout.mIsRegister = false;
                    }
                } finally {
                }
            }
        }
        AodMediaLayout aodMediaLayout = this.mAodMediaLayout;
        if (aodMediaLayout != null && aodMediaLayout.mHasAddMetadataCallBack) {
            aodMediaLayout.mHasAddMetadataCallBack = false;
            aodMediaLayout.mAodMediaDataListener.removeListener(aodMediaLayout);
        }
        resetAodController();
        this.mExt.getClass();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mExt.onAttachedToWindow(((RelativeLayout) this).mContext);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mIsSupportRamLessAod) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, this.mClearRamlessAodClockArea);
            Collections.addAll(arrayList, this.mClearRamlessAodDateArea);
            Collections.addAll(arrayList, this.mClearRamlessAodBatteryArea);
            Collections.addAll(arrayList, this.mClearRamlessAodNotificationArea);
            Collections.addAll(arrayList, this.mClearRamlessAodFingerprintArea);
            OplusOSAodManager.getInstance().updateAodArea(arrayList);
        }
        this.mExt.onDetachedFromWindow(((RelativeLayout) this).mContext);
    }

    public void performAodUpdate(boolean z) {
        invalidate();
        Handler handler = this.mHandler;
        AodClockLayout$$ExternalSyntheticLambda0 aodClockLayout$$ExternalSyntheticLambda0 = new AodClockLayout$$ExternalSyntheticLambda0();
        aodClockLayout$$ExternalSyntheticLambda0.f$0 = this;
        aodClockLayout$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        handler.postDelayed(aodClockLayout$$ExternalSyntheticLambda0, 32L);
    }

    public void removeAodCallbacks() {
        this.mHandler.removeCallbacks(this.mUpdateAodClockRunnable);
        this.mHandler.removeCallbacks(this.mShowAodTask);
    }

    public void resetAodController() {
        this.mAodController = null;
    }

    public void resetBurninPosition() {
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController != null && !baseAodClockLayoutController.needUpdateClock()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "resetBurninPosition: !needUpdateClock");
            }
        } else {
            if (!this.mAodData.mAodIsInShow) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, TAG, "resetBurninPosition: aod not show yet");
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mLastTopMargin, LogUtil.TAG_AOD, TAG, new StringBuilder("resetBurninPosition mLastTopMargin = "));
            }
            int i = this.mLastTopMargin;
            updateNextPosition(true);
            if (i != this.mLastTopMargin) {
                this.mHandler.postDelayed(this.mUpdateAodClockRunnable, getUpdateAodAreaDelay());
            }
        }
    }

    public void setCancelAodByBouncer(boolean z) {
        this.mCancelAodByBouncer = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.mRunningDisappearAnimator != null && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "setVisibility,mRunningDisappearAnimator.isRunning:" + this.mRunningDisappearAnimator.isRunning());
        }
        if (this.mRunningSetupAnimator != null && LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, TAG, "setVisibility,mRunningSetupAnimator.isRunning:" + this.mRunningSetupAnimator.isRunning());
        }
        if (i == 0 && this.mRunningDisappearAnimator != null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "Cancel disappear animate for visible change");
            }
            this.mRunningDisappearAnimator.cancel();
        }
        if (i != 0 && this.mRunningSetupAnimator != null) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "End setup animate with visibility ", LogUtil.TAG_AOD, TAG);
            }
            this.mRunningSetupAnimator.end();
        }
        super.setVisibility(i);
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(i, "Set visibility ", LogUtil.TAG_AOD, TAG);
        if (i == 0) {
            setRootLayoutHideFlag();
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
            return;
        }
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("setVisibility, isSupportAod:");
            AodFeatureOption.INSTANCE.getClass();
            sb.append(AodFeatureOption.isSupportAod());
            sb.append(", isOplusAlertSlider:");
            FeatureOption.INSTANCE.getClass();
            sb.append(FeatureOption.isOplusAlertSlider());
            sb.append(", isAodThreekeyIsInShow:");
            sb.append(this.mAodData.mAodThreekeyIsInShow);
            sb.append(", isAodIsInShow():");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_AOD, TAG, sb, this.mAodData.mAodIsInShow);
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod()) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider() && this.mAodData.mAodThreekeyIsInShow) {
                return;
            }
        }
        AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 1, true);
    }

    public void showClock(int i) {
        this.mCancelAodByBouncer = false;
        if (this.mAodData.mAodIsInShow) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, TAG, "showClock return because aod is already displayed");
                return;
            }
            return;
        }
        FeatureOption.INSTANCE.getClass();
        boolean z = FeatureOption.isTablet() && !AodManager.getInstance(((RelativeLayout) this).mContext).isPortraitWhilePowerOff() && AodData.getInstance(((RelativeLayout) this).mContext).getAodType() == 0;
        LogUtil.i(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("showClock, showReason: ", i, " isClassicTabletLandscape:", z));
        if (z && i == 4) {
            this.mHandler.removeCallbacks(this.mShowAodTask);
        }
        this.mAodData.showAodClock();
        this.mHiding = false;
        this.mAodData.updateCurrentHideTime(true);
        this.mAodData.updateTodayDisplayTimeForUpload(true);
        this.mFirstShowFromHide = true;
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).setIsHideBySpecialRule(false);
        BaseAodClockLayoutController baseAodClockLayoutController = this.mAodController;
        if (baseAodClockLayoutController != null) {
            baseAodClockLayoutController.updateRootBgColor();
        }
        this.mShowReasonForTablet = i;
        performLayoutUpdate(i == 9);
        NotificationLayout notificationLayout = this.mNotificationLayout;
        if (notificationLayout != null) {
            notificationLayout.updateCurrentNotification();
        }
    }

    public void startDelayShowAod() {
        this.mHandler.removeCallbacks(this.mShowAodTask);
        if (isWorkShopAod()) {
            lambda$new$1();
            return;
        }
        KeyguardVFXController.getInstance(((RelativeLayout) this).mContext).getClass();
        if (KeyguardVFXController.shouldDisableSOAVFX()) {
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isDisableAodAlwaysOnDisplayMode() && AodData.getInstance(((RelativeLayout) this).mContext).mIsAodInsightClockStyle) {
                this.mHandler.postDelayed(this.mShowAodTask, 700L);
                return;
            }
        }
        this.mHandler.postDelayed(this.mShowAodTask, 300L);
    }

    /* renamed from: startShowAod, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1() {
        LogUtil.i(LogUtil.TAG_AOD, TAG, "startShowAod");
        this.mAodData.setAodDelayState(false);
        AodData aodData = this.mAodData;
        if (aodData.mNeedUpdateAodSetting) {
            aodData.updateAodEnergyData();
            aodData.mNeedUpdateAodSetting = false;
        }
        AodData aodData2 = this.mAodData;
        aodData2.mCurrentDayTotalHideTime = aodData2.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).getLong("aod_current_day_hide_time", 0L);
        this.mAodData.updateCurrentAODDisplayKey();
        this.mAodData.updateCurrentDayDisplayTime();
        this.mAodData.updateTodayDisplayTimeForUpload(true);
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isDisableAodAlwaysOnDisplayMode() && this.mFirstShowFromSleep) {
            AodData aodData3 = this.mAodData;
            aodData3.getClass();
            aodData3.mAodFirstShowDisplayTime = System.currentTimeMillis();
        }
        if (this.mAodController == null) {
            return;
        }
        Object obj = this.mAodPlugin;
        if (obj != null) {
            Class cls = Integer.TYPE;
            ReflectionUtils.methodInvoke(obj, "handleMessageFromAodViewManager", new Class[]{cls, Bundle.class}, 1006, null);
            ReflectionUtils.methodInvoke(this.mAodPlugin, "setAodClockLayoutHeight", new Class[]{cls}, Integer.valueOf(AodMediaViewStateHolderExpanded.Companion.getContainerHeight(AodUtils.getFixContext(((RelativeLayout) this).mContext))));
        }
        if (AodManager.getInstance(((RelativeLayout) this).mContext).mCurrentNearState) {
            LogUtil.i(LogUtil.TAG_AOD, TAG, "startShowAod: return because aod is on near state");
            return;
        }
        if (!this.mAodController.needUpdateClock()) {
            LogUtil.i(LogUtil.TAG_AOD, TAG, "startShowAod: return because not need to update");
            return;
        }
        updateLayout();
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).setIsHideBySpecialRule(false);
        this.mHiding = false;
        this.mCancelAodByBouncer = false;
        this.mAodData.showAodClock();
        performLayoutUpdate(false);
        AodUpdateManager.getInstance(((RelativeLayout) this).mContext).resetAodAlwaysDisplayTime();
        NotificationLayout notificationLayout = this.mNotificationLayout;
        if (notificationLayout != null) {
            notificationLayout.updateCurrentNotification();
        }
        if (AodData.getInstance(((RelativeLayout) this).mContext).getAodType() == 0) {
            KeyguardVFXController.getInstance(((RelativeLayout) this).mContext).hideSOAVFXWhenDoze();
        }
    }

    public void updateNotificationIconData() {
        AodPluginCallImpl aodPluginCallImpl = this.mAodPluginCallImpl;
        if (aodPluginCallImpl != null) {
            aodPluginCallImpl.updateNotificationIconData();
        }
    }

    public AodClockLayout(Context context, AttributeSet attributeSet, BaseAodClockLayoutController baseAodClockLayoutController, SeedlingPluginManager seedlingPluginManager) {
        this(context, attributeSet, 0, baseAodClockLayoutController, seedlingPluginManager);
    }

    public AodClockLayout(Context context, BaseAodClockLayoutController baseAodClockLayoutController, SeedlingPluginManager seedlingPluginManager) {
        this(context, null, baseAodClockLayoutController, seedlingPluginManager);
    }

    private boolean updateNextPosition() {
        return updateNextPosition(false);
    }

    public void updateNextPosition(int i) {
        int workShopAodClockHeight;
        if (isWorkShopAod()) {
            workShopAodClockHeight = this.mAodData.getWorkShopAodClockHeight() + i;
            if (SmoothTransitionController.getInstance(((RelativeLayout) this).mContext).shouldWindowBeTransparent()) {
                workShopAodClockHeight += this.mAodData.getWorkShopAodWallpaperHeight();
            }
        } else {
            workShopAodClockHeight = i;
        }
        if (LogUtil.getNormalDebug()) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateNextPosition, newPosition is:", workShopAodClockHeight, i, " oldPosition:", " shouldWindowBeTransparent:");
            sbM.append(SmoothTransitionController.getInstance(((RelativeLayout) this).mContext).shouldWindowBeTransparent());
            sbM.append(" mAodWorkShopWallpaperHeight:");
            sbM.append(this.mAodData.getWorkShopAodWallpaperHeight());
            sbM.append(" mAodWorkShopClockHeight:");
            sbM.append(this.mAodData.getWorkShopAodClockHeight());
            LogUtil.d(LogUtil.TAG_AOD, TAG, sbM.toString());
        }
        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.updateNextPosition(workShopAodClockHeight);
        }
    }
}
