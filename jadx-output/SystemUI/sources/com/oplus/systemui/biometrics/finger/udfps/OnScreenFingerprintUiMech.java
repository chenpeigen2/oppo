package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.OplusPowerManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.OplusBiometricAuthControllerEx;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.theme.ThemeOverlayControllerEx;
import com.android.wm.shell.transition.Transitions;
import com.coe.syseffect.COESysEffect;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$$ExternalSyntheticLambda0;
import com.oplus.systemui.keyguard.clockstyle.OplusKeyguardStyleBaseUIControllerImpl;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplus.systemui.keyguard.helper.ScreenSizeHelper;
import com.oplus.systemui.keyguard.view.OplusAnimationDrawable;
import com.oplus.systemui.keyguard.view.OplusHyWaterAnimationDrawable;
import com.oplus.systemui.keyguard.view.OplusWaterRippleAnimationDrawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.notification.lockscreen.statemanager.NotificationDisplayRectCallback;
import com.oplus.systemui.notification.lockscreen.statemanager.NotificationDisplayRectCallbackWrapper;
import com.oplus.systemui.utils.NotificationConstants;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OnScreenFingerprintUiMech implements Dumpable {
    private static final String TAG = "OnScreenFingerprintUiMech";
    private final Lazy bottomAreaControllerLazy;
    public boolean bouncerShowing;
    public int colorOverride;
    private final ConfigurationController configurationController;
    private final ConfigurationController.ConfigurationListener configurationListener;
    private Context context;
    public int currentFpIconColor;
    private ImageView dimLayer;
    private final DisplayManager.DisplayListener displayListener;
    private DisplayManager displayMgr;
    private final Runnable dreamingRunnable;
    private final DumpManager dumpManager;
    private volatile AlphaAnimation fadeInAlphaAnimation;
    private volatile Animation.AnimationListener fadeInAlphaAnimationListener;
    private OplusAnimationDrawable fadeInAnimDrawable;
    private final OplusAnimationDrawable.OnAnimationDrawableListener fadeInAnimationDrawableListener;
    private volatile AlphaAnimation fadeOutAlphaAnimation;
    private OplusAnimationDrawable fadeOutAnimDrawable;
    private final OplusAnimationDrawable.OnAnimationDrawableListener fadeOutAnimationDrawableListener;
    public boolean fadeOutFlag;
    private AnimatorSet fingerPrintAnimator;
    private Animator fingerPrintColorAnimator;
    private COUISpringAnimation fpAlphaSpringAnimation;
    public int fpColorForOtherAppNoDimLayer;
    private OnScreenFingerprintIcon fpIcon;
    public int fpIconColor;
    private FrameLayout fpIconLayout;
    private ImageView fpIconShadow;
    private Drawable fpIconShadowDrawable;
    private Drawable fpIconShadowDrawableOther;
    private ImageView fpIconShadowOther;
    private volatile int[] fpLocation;
    public volatile int fpShowReason;
    private final CopyOnWriteArrayList<OplusBiometricAuthControllerEx.IFpSizeCallback> fpSizeCallback;
    public boolean hasHideIconByQs;
    public boolean hasInitFp;
    private final Runnable hideFingerprintIconRunnable;
    public volatile boolean hideImmediately;
    private OnScreenHighLightControl highLightControl;
    private Drawable imMobileDrawable;
    private Drawable imMobileDrawableHY;
    public boolean isFingerprintIconShow;
    public volatile boolean isGoingToSleep;
    public boolean isServiceRequest;
    public boolean isShowFpWhenBouncer;
    public boolean isTPDisable;
    public boolean isTouchDownNow;
    private final KeyguardStateController.Callback keyguardStateCallback;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy lockScreenExtStateControllerLazy;
    private final Lazy lockScreenNotificationExtStateManagerLazy;
    public boolean mAdjustmentBrightness;
    private String mCurBrightness;
    public int mFingerprintFailCode;
    private OplusBiometricAuthControllerEx.IFingerprintTouchListener mFingerprintTouchListener;
    public volatile boolean needDoFadeInAnimation;
    public volatile float notificationDisplayBottom;
    private final NotificationDisplayRectCallback notificationDisplayRectCallback;
    public volatile float notificationDisplayTop;
    private final Lazy notificationStackScrollLayoutControllerLazy;
    public boolean onDozeState;
    public boolean onDreamingStart;
    private final OplusBiometricAuthController oplusBiometricAuthController;
    private final Lazy oplusKeyguardStyleBaseUIControllerLazy;
    private Handler opticalUiUpdateHandler;
    private OnScreenFingerOverlayUtils overlayUtils;
    public boolean panelExpanded;
    public boolean pendingHide;
    private final PictorialMediator pictorialMediator;
    public int platformAnimationLevel;
    private OplusAnimationDrawable pressedAnimDrawable;
    private OplusAnimationDrawable pressedAnimDrawableTmp;
    private final OplusAnimationDrawable.OnAnimationDrawableListener pressedAnimationDrawableListener;
    private ImageView pressedIcon;
    private Runnable realHideRunnable;
    private final ScreenLifecycle screenLifecycle;
    private OnScreenFingerprintUiMech$screenObserver$1 screenObserver;
    public boolean screenTurnedOff;
    private final ShadeExpansionListener shadeExpansionListener;
    private final ShadeExpansionStateManager shadeExpansionStateManager;
    public int showFingerprintIconDelayedCount;
    private String showFingerprintIconReason;
    private final Runnable showFingerprintIconRunnable;
    public boolean showForEnroll;
    public int showInAOD;
    public int suggestColor;
    private OnScreenFpSwitchHelper switchHelper;
    private volatile Runnable talkToSurfaceFlingerRunable;
    private final ThemeOverlayControllerEx themeOverlayController;
    private Runnable touchRunnable;
    public boolean touchable;
    private final Runnable updateFpIconAlphaRunnable;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    private final CopyOnWriteArrayList<OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener> visibilityListeners;
    private volatile Runnable visibilityRunnable;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final OnScreenFingerprintUiMech$wakefulnessObserver$1 wakefulnessObserver;
    private final OnScreenFingerprintUiMech$wallpaperColorManagerCallback$1 wallpaperColorManagerCallback;
    public final long windowHideDelayDuration;
    private WindowManager windowManager;
    private Handler workerHandler;
    public static final Companion Companion = new Companion();
    private static final String PERSIST_KEY_BLOCK_FINGERPRINT = "persist.sys.block.fingerprint";
    public static final boolean FINGERPRINT_BLOCK_POLICY_ENABLED = SystemProperties.getBoolean(PERSIST_KEY_BLOCK_FINGERPRINT, false);
    private static final AtomicBoolean shouldResetDisplayPowerOnAuthFailure = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException, NumberFormatException {
            Animator animator;
            Animator animator2;
            AnimatorSet animatorSet;
            AnimatorSet animatorSet2;
            OnScreenFpSwitchHelper onScreenFpSwitchHelper;
            OplusAnimationDrawable oplusAnimationDrawable;
            OnScreenFingerprintIcon onScreenFingerprintIcon;
            float height;
            boolean z = false;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.keyguardUpdateMonitor.registerCallback(this.this$0.updateMonitorCallback);
                    break;
                case 1:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "cancelFpPendingColorAnimator");
                    if (this.this$0.fingerPrintColorAnimator != null && (animator = this.this$0.fingerPrintColorAnimator) != null && animator.isRunning() && (animator2 = this.this$0.fingerPrintColorAnimator) != null) {
                        animator2.cancel();
                        break;
                    }
                    break;
                case 2:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "cancelFingerprintAnimator");
                    if (this.this$0.fingerPrintAnimator != null && (animatorSet = this.this$0.fingerPrintAnimator) != null && animatorSet.isRunning() && (animatorSet2 = this.this$0.fingerPrintAnimator) != null) {
                        animatorSet2.cancel();
                        break;
                    }
                    break;
                case 3:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
                    Companion companion = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech.updateFingerIconOrientation(true);
                    break;
                case 4:
                    this.this$0.loadAnimDrawables();
                    break;
                case 5:
                    this.this$0.loadAnimDrawables();
                    break;
                case 6:
                    OnScreenFingerprintUiMech.access$onDreamingStart(this.this$0);
                    break;
                case 7:
                    this.this$0.setPressedIconTouchable(-1);
                    break;
                case 8:
                    OnScreenHighLightControl onScreenHighLightControl = this.this$0.highLightControl;
                    if (onScreenHighLightControl != null) {
                        onScreenHighLightControl.updateHighlightState(this.this$0.context, "FS request hide");
                        break;
                    }
                    break;
                case 9:
                    OnScreenHighLightControl onScreenHighLightControl2 = this.this$0.highLightControl;
                    if (onScreenHighLightControl2 != null) {
                        onScreenHighLightControl2.updateHighlightState(this.this$0.context, "FS request show");
                        break;
                    }
                    break;
                case 10:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
                    Companion companion2 = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech2.updateFpIconSize();
                    break;
                case 11:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = this.this$0;
                    Companion companion3 = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech3.cancelRealHideRunnable();
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "realHide ");
                    this.this$0.setVisibilityInAOD(1);
                    break;
                case 12:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech4 = this.this$0;
                    onScreenFingerprintUiMech4.pendingHide = false;
                    onScreenFingerprintUiMech4.needDoFadeInAnimation = true;
                    this.this$0.visibilityRunnable = null;
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "hideFingerprintIcon");
                    this.this$0.stopPressedAnimation();
                    this.this$0.stopOpticalAnimation();
                    OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.this$0.fpIcon;
                    if (onScreenFingerprintIcon2 != null) {
                        onScreenFingerprintIcon2.setImageDrawable(null);
                    }
                    KeyguardFeatureOption.INSTANCE.getClass();
                    if (KeyguardFeatureOption.isSupportOpticalFps() && !KeyguardFeatureOption.isLocalHBM()) {
                        KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer("OnScreenFingerprintPressedIcon", false, "");
                    }
                    ImageView imageView = this.this$0.fpIconShadow;
                    if (imageView != null) {
                        imageView.setImageDrawable(null);
                    }
                    ImageView imageView2 = this.this$0.fpIconShadowOther;
                    if (imageView2 != null) {
                        imageView2.setImageDrawable(null);
                    }
                    OnScreenFingerprintUiMech.access$delayHide(this.this$0);
                    OnScreenFingerprintUiMech.access$updateScreenBrightness(this.this$0, false);
                    if (QuickLaunchManager.Companion.getInstance(this.this$0.context).isQuickLaunchAppEnable()) {
                        QuickLaunchManager.dismissQuickLaunchTips();
                    }
                    ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mHandler.sendEmptyMessage(5);
                    break;
                case 13:
                    if (this.this$0.fpIcon != null) {
                        if (!this.this$0.isPressAnimRunning() || (this.this$0.isPressAnimRunning() && OnScreenFingerprintUiMech.access$needInterruptAnim(this.this$0))) {
                            Trace.traceBegin(8L, "visibilityHide");
                            OplusAnimationDrawable oplusAnimationDrawable2 = this.this$0.pressedAnimDrawable;
                            OplusHyWaterAnimationDrawable oplusHyWaterAnimationDrawable = oplusAnimationDrawable2 instanceof OplusHyWaterAnimationDrawable ? (OplusHyWaterAnimationDrawable) oplusAnimationDrawable2 : null;
                            if (oplusHyWaterAnimationDrawable != null) {
                                try {
                                    if (LogUtil.getNormalDebug()) {
                                        KgdLogUtil.d("OplusHYWaterAnimationDrawable", "stopEffect");
                                    }
                                    COESysEffect cOESysEffect = oplusHyWaterAnimationDrawable.mCoeSysEffect;
                                    if (cOESysEffect != null) {
                                        cOESysEffect.stopAllAnim();
                                        oplusHyWaterAnimationDrawable.mCoeSysEffect.seekAnimToEnd("animator1");
                                    }
                                } catch (Exception e) {
                                    KgdLogUtil.e("OplusHYWaterAnimationDrawable", "stopEffect e:" + e.getMessage());
                                }
                            }
                            OnScreenFingerprintIcon onScreenFingerprintIcon3 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon3 != null) {
                                onScreenFingerprintIcon3.setVisibility(8, "mHideIconRunnable run");
                            }
                            ImageView imageView3 = this.this$0.fpIconShadow;
                            if (imageView3 != null) {
                                imageView3.setVisibility(8);
                            }
                            ImageView imageView4 = this.this$0.fpIconShadowOther;
                            if (imageView4 != null) {
                                imageView4.setVisibility(8);
                            }
                            ImageView imageView5 = this.this$0.pressedIcon;
                            if (imageView5 != null) {
                                imageView5.setVisibility(8);
                            }
                            Trace.traceEnd(8L);
                            break;
                        }
                    }
                    break;
                case 14:
                    OnScreenFingerprintIcon onScreenFingerprintIcon4 = this.this$0.fpIcon;
                    if (onScreenFingerprintIcon4 != null) {
                        onScreenFingerprintIcon4.getLocationOnScreen(this.this$0.fpLocation);
                        break;
                    }
                    break;
                case 15:
                    if (this.this$0.fpIcon != null) {
                        OnScreenFingerprintIcon onScreenFingerprintIcon5 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon5 != null) {
                            onScreenFingerprintIcon5.setImageDrawable(this.this$0.imMobileDrawable);
                        }
                        this.this$0.updateFpIconColor();
                        break;
                    }
                    break;
                case 16:
                    if (this.this$0.fpIcon != null && !this.this$0.getOnDreamingStart()) {
                        this.this$0.stopOpticalAnimation();
                        if (AODDisplayUtil.getInstance(this.this$0.context).isPanoramicProcessType()) {
                            KeyguardFeatureOption.INSTANCE.getClass();
                            if (!KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
                            }
                        }
                        OnScreenFingerprintIcon onScreenFingerprintIcon6 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon6 != null) {
                            onScreenFingerprintIcon6.setImageDrawable(null);
                            break;
                        }
                    }
                    break;
                case 17:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech5 = this.this$0;
                    Companion companion4 = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech5.stopFadeOutAnimation();
                    if (!this.this$0.getOnDreamingStart()) {
                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "onStartedWakingUp with screen on,just call onDreamingStopped ");
                        Handler handler = this.this$0.opticalUiUpdateHandler;
                        if (handler != null) {
                            handler.removeCallbacks(this.this$0.dreamingRunnable);
                        }
                        OnScreenFingerprintUiMech.access$onDreamingStopped(this.this$0);
                        break;
                    }
                    break;
                case 18:
                    if (this.this$0.fpIcon != null) {
                        Handler handler2 = this.this$0.opticalUiUpdateHandler;
                        if (handler2 != null) {
                            handler2.removeCallbacks(this.this$0.hideFingerprintIconRunnable);
                        }
                        this.this$0.stopOpticalAnimation();
                        ImageView imageView6 = this.this$0.pressedIcon;
                        if (imageView6 != null) {
                            imageView6.setVisibility(8);
                        }
                        ImageView imageView7 = this.this$0.pressedIcon;
                        if (imageView7 != null) {
                            imageView7.invalidate();
                        }
                        OnScreenFingerprintIcon onScreenFingerprintIcon7 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon7 != null) {
                            onScreenFingerprintIcon7.setVisibility(8, "setVisibilityInAOD");
                            break;
                        }
                    }
                    break;
                case 19:
                    OnScreenFingerprintUiMech.access$initWindow(this.this$0);
                    this.this$0.updateFingerIconOrientation(false);
                    this.this$0.visibilityRunnable = null;
                    this.this$0.showFingerprintIconAnimation(false);
                    QuickLaunchManager companion5 = QuickLaunchManager.Companion.getInstance(this.this$0.context);
                    if (companion5.isQuickLaunchAppEnable()) {
                        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(5);
                        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = companion5;
                        VarHandle.storeStoreFence();
                        companion5.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
                    }
                    ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).mHandler.sendEmptyMessage(5);
                    break;
                case 20:
                    boolean zIsEmpty = TextUtils.isEmpty(this.this$0.showFingerprintIconReason);
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech6 = this.this$0;
                    if (!zIsEmpty) {
                        onScreenFingerprintUiMech6.showFingerprintIconDelayedCount++;
                        onScreenFingerprintUiMech6.showFingerprintIconTemporarily(onScreenFingerprintUiMech6.showFingerprintIconReason);
                        break;
                    } else {
                        onScreenFingerprintUiMech6.showFingerprintIconDelayedCount = 0;
                        break;
                    }
                case 21:
                    QuickLaunchManager.Companion.getInstance(this.this$0.context).notifyFpTouchDown();
                    break;
                case 22:
                    boolean fadeInAnimState = this.this$0.getFadeInAnimState();
                    OnScreenFingerprintIcon onScreenFingerprintIcon8 = this.this$0.fpIcon;
                    boolean zAreEqual = Intrinsics.areEqual(onScreenFingerprintIcon8 != null ? onScreenFingerprintIcon8.getDrawable() : null, this.this$0.fadeInAnimDrawable);
                    if (this.this$0.fpIcon != null && (fadeInAnimState || !zAreEqual || ((onScreenFpSwitchHelper = this.this$0.switchHelper) != null && onScreenFpSwitchHelper.isCustomFpIcon))) {
                        this.this$0.fadeOutFlag = false;
                        AodFeatureOption.INSTANCE.getClass();
                        if (!AodFeatureOption.isSupportRamLessAod() && this.this$0.needDoFadeInAnimation) {
                            OnScreenFingerprintUiMech onScreenFingerprintUiMech7 = this.this$0;
                            if (!onScreenFingerprintUiMech7.isTouchDownNow) {
                                OnScreenFingerprintIcon onScreenFingerprintIcon9 = onScreenFingerprintUiMech7.fpIcon;
                                Object[] objArr = (onScreenFingerprintIcon9 != null ? onScreenFingerprintIcon9.getDrawable() : null) == this.this$0.imMobileDrawable;
                                Object[] objArr2 = AODDisplayUtil.getInstance(this.this$0.context).isPanoramicProcessType() && !AODDisplayUtil.getInstance(this.this$0.context).isNoneLocalHbmPanoramicTypeHasMask();
                                if (objArr == true && (!this.this$0.getOnDreamingStart() || objArr2 == true)) {
                                    KgdLogUtil.w(OnScreenFingerprintUiMech.TAG, "unnecessary to start fade in animation");
                                    OnScreenFingerprintIcon onScreenFingerprintIcon10 = this.this$0.fpIcon;
                                    if (onScreenFingerprintIcon10 != null) {
                                        onScreenFingerprintIcon10.setImageDrawable(this.this$0.imMobileDrawable);
                                    }
                                    this.this$0.needDoFadeInAnimation = false;
                                    break;
                                } else {
                                    OplusLockIconView$$ExternalSyntheticOutline0.m5137m("startFadeInAnimation,mOnDreamingStart:", OnScreenFingerprintUiMech.TAG, this.this$0.getOnDreamingStart());
                                    OplusSysUiSchedMgr.Companion.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_DIMLAYER);
                                    OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.this$0.switchHelper;
                                    if (onScreenFpSwitchHelper2 == null || !onScreenFpSwitchHelper2.isCustomFpIcon) {
                                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "startFadeInAnimation, setFadeInAnimDrawable");
                                        OnScreenFingerprintIcon onScreenFingerprintIcon11 = this.this$0.fpIcon;
                                        if (onScreenFingerprintIcon11 != null) {
                                            onScreenFingerprintIcon11.setImageDrawable(this.this$0.fadeInAnimDrawable);
                                        }
                                        OplusAnimationDrawable oplusAnimationDrawable3 = this.this$0.fadeInAnimDrawable;
                                        if (oplusAnimationDrawable3 != null) {
                                            oplusAnimationDrawable3.setOnAnimationDrawableListener(this.this$0.fadeInAnimationDrawableListener);
                                        }
                                        OplusAnimationDrawable oplusAnimationDrawable4 = this.this$0.fadeInAnimDrawable;
                                        if (oplusAnimationDrawable4 != null) {
                                            oplusAnimationDrawable4.start();
                                        }
                                    } else {
                                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "startFadeInAnimation, setFadeInAlphaAnimation");
                                        OnScreenFingerprintIcon onScreenFingerprintIcon12 = this.this$0.fpIcon;
                                        if (onScreenFingerprintIcon12 != null) {
                                            onScreenFingerprintIcon12.setImageDrawable(this.this$0.imMobileDrawable);
                                        }
                                        OnScreenFingerprintIcon onScreenFingerprintIcon13 = this.this$0.fpIcon;
                                        if (onScreenFingerprintIcon13 != null) {
                                            onScreenFingerprintIcon13.startAnimation(this.this$0.fadeInAlphaAnimation);
                                        }
                                    }
                                    if (this.this$0.getOnDreamingStart()) {
                                        this.this$0.needDoFadeInAnimation = false;
                                        break;
                                    }
                                }
                            }
                        }
                        if (!this.this$0.isTouchDownNow) {
                            KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "show last frame in FadeInAnimation ");
                            if (!this.this$0.getScreenTurnedOff() || !this.this$0.getOnDreamingStart()) {
                                this.this$0.needDoFadeInAnimation = true;
                            }
                            OnScreenFingerprintIcon onScreenFingerprintIcon14 = this.this$0.fpIcon;
                            if (onScreenFingerprintIcon14 != null) {
                                onScreenFingerprintIcon14.setImageDrawable(this.this$0.imMobileDrawable);
                            }
                            OnScreenFingerprintUiMech.updateFpIconAlpha$default(this.this$0);
                            break;
                        }
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("fadeInAnimState:", " isFpIconDrawable: ", "OnScreenFingerprintUiMech-->", fadeInAnimState, zAreEqual));
                        break;
                    }
                    break;
                case 23:
                    if (this.this$0.fadeOutAnimDrawable != null && ((oplusAnimationDrawable = this.this$0.fadeOutAnimDrawable) == null || !oplusAnimationDrawable.isRunning())) {
                        z = true;
                    }
                    if (this.this$0.fpIcon != null && z) {
                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "startFadeOutAnimation");
                        this.this$0.saveFpIconLog("startFadeOutAnimation");
                        this.this$0.fadeOutFlag = true;
                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "startFadeOutAnimation, setFadeOutAnimDrawable");
                        OnScreenFingerprintIcon onScreenFingerprintIcon15 = this.this$0.fpIcon;
                        if (onScreenFingerprintIcon15 != null) {
                            onScreenFingerprintIcon15.setImageDrawable(this.this$0.fadeOutAnimDrawable);
                        }
                        OplusAnimationDrawable oplusAnimationDrawable5 = this.this$0.fadeOutAnimDrawable;
                        if (oplusAnimationDrawable5 != null) {
                            oplusAnimationDrawable5.setOnAnimationDrawableListener(this.this$0.fadeOutAnimationDrawableListener);
                        }
                        OplusAnimationDrawable oplusAnimationDrawable6 = this.this$0.fadeOutAnimDrawable;
                        if (oplusAnimationDrawable6 != null) {
                            oplusAnimationDrawable6.start();
                            break;
                        }
                    }
                    break;
                case 24:
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech8 = this.this$0;
                    Companion companion6 = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech8.cancelFpPendingHideAnimator();
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech9 = this.this$0;
                    if (onScreenFingerprintUiMech9.pendingHide && (onScreenFingerprintIcon = onScreenFingerprintUiMech9.fpIcon) != null) {
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech10 = this.this$0;
                        Animator animatorOfFloat = ObjectAnimator.ofFloat(onScreenFingerprintIcon, "alpha", onScreenFingerprintIcon.getAlpha(), 0.0f);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(animatorOfFloat);
                        animatorSet3.setDuration(150L);
                        OnScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1 onScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1 = new OnScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1();
                        onScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1.this$0 = onScreenFingerprintUiMech10;
                        VarHandle.storeStoreFence();
                        animatorSet3.addListener(onScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1);
                        onScreenFingerprintUiMech10.fingerPrintAnimator = animatorSet3;
                        AnimatorSet animatorSet4 = onScreenFingerprintUiMech10.fingerPrintAnimator;
                        if (animatorSet4 != null) {
                            animatorSet4.start();
                            break;
                        }
                    }
                    break;
                case 25:
                    Handler handler3 = this.this$0.opticalUiUpdateHandler;
                    if (handler3 != null) {
                        handler3.removeCallbacks(this.this$0.hideFingerprintIconRunnable);
                    }
                    OnScreenFingerprintIcon onScreenFingerprintIcon16 = this.this$0.fpIcon;
                    if (onScreenFingerprintIcon16 != null) {
                        onScreenFingerprintIcon16.setVisibility(0, "startPressedAnimation");
                    }
                    ImageView imageView8 = this.this$0.pressedIcon;
                    if (imageView8 != null) {
                        imageView8.setVisibility(0);
                    }
                    boolean zCheckHasPressedAnimation = this.this$0.checkHasPressedAnimation();
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech11 = this.this$0;
                    if (!zCheckHasPressedAnimation) {
                        if (onScreenFingerprintUiMech11.fpIcon != null) {
                            OnScreenFingerprintUiMech onScreenFingerprintUiMech12 = this.this$0;
                            onScreenFingerprintUiMech12.fadeOutFlag = false;
                            OnScreenFingerprintIcon onScreenFingerprintIcon17 = onScreenFingerprintUiMech12.fpIcon;
                            if (onScreenFingerprintIcon17 != null) {
                                onScreenFingerprintIcon17.setImageDrawable(this.this$0.imMobileDrawable);
                                break;
                            }
                        }
                    } else if (onScreenFingerprintUiMech11.fpIcon != null && this.this$0.pressedAnimDrawable != null) {
                        OplusAnimationDrawable oplusAnimationDrawable7 = this.this$0.pressedAnimDrawable;
                        if (oplusAnimationDrawable7 == null || !oplusAnimationDrawable7.isRunning()) {
                            boolean z2 = this.this$0.pressedAnimDrawable instanceof OplusWaterRippleAnimationDrawable;
                            OnScreenFingerprintUiMech onScreenFingerprintUiMech13 = this.this$0;
                            if (z2) {
                                int[] iArr = new int[2];
                                ImageView imageView9 = onScreenFingerprintUiMech13.pressedIcon;
                                if (imageView9 != null) {
                                    imageView9.getLocationOnScreen(iArr);
                                }
                                KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, " start WaterRippleAnimation");
                                height = this.this$0.pressedIcon != null ? r2.getHeight() : 100.0f;
                                OplusWaterRippleAnimationDrawable oplusWaterRippleAnimationDrawable = (OplusWaterRippleAnimationDrawable) this.this$0.pressedAnimDrawable;
                                oplusWaterRippleAnimationDrawable.getClass();
                                if (height <= 0.0f) {
                                    KgdLogUtil.e("OplusWaterRippleAnimationDrawable", "invalid parameter in calculateVFXParameter");
                                } else {
                                    float[] fArr = oplusWaterRippleAnimationDrawable.mCenter;
                                    float f = height / 2.0f;
                                    fArr[0] = iArr[0] + f;
                                    fArr[1] = iArr[1] + f;
                                }
                            } else if (onScreenFingerprintUiMech13.pressedAnimDrawable instanceof OplusHyWaterAnimationDrawable) {
                                int[] iArr2 = new int[2];
                                ImageView imageView10 = this.this$0.pressedIcon;
                                if (imageView10 != null) {
                                    imageView10.getLocationOnScreen(iArr2);
                                }
                                KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, " start HY WaterRippleAnimation");
                                height = this.this$0.pressedIcon != null ? r2.getHeight() : 100.0f;
                                OplusHyWaterAnimationDrawable oplusHyWaterAnimationDrawable2 = (OplusHyWaterAnimationDrawable) this.this$0.pressedAnimDrawable;
                                ScreenSizeHelper.Companion companion7 = ScreenSizeHelper.Companion;
                                int baseDisplayWidthSize = companion7.getInstance(this.this$0.context).getBaseDisplayWidthSize();
                                int baseDisplayHeightSize = companion7.getInstance(this.this$0.context).getBaseDisplayHeightSize();
                                oplusHyWaterAnimationDrawable2.getClass();
                                if (height <= 0.0f) {
                                    KgdLogUtil.e("OplusHYWaterAnimationDrawable", "invalid parameter in calculateVFXParameter");
                                    float[] fArr2 = oplusHyWaterAnimationDrawable2.mCenter;
                                    fArr2[0] = 0.5f;
                                    fArr2[1] = 0.9f;
                                } else {
                                    float[] fArr3 = oplusHyWaterAnimationDrawable2.mCenter;
                                    float f2 = height / 2.0f;
                                    fArr3[0] = (iArr2[0] + f2) / baseDisplayWidthSize;
                                    fArr3[1] = (iArr2[1] + f2) / baseDisplayHeightSize;
                                    if (LogUtil.getNormalDebug()) {
                                        KgdLogUtil.d("OplusHYWaterAnimationDrawable", "calculateVFXParameter (" + oplusHyWaterAnimationDrawable2.mCenter[0] + "," + oplusHyWaterAnimationDrawable2.mCenter[1] + ")");
                                    }
                                }
                            }
                            this.this$0.saveFpIconLog("startPressedAnimation");
                            OnScreenFingerprintUiMech onScreenFingerprintUiMech14 = this.this$0;
                            onScreenFingerprintUiMech14.fadeOutFlag = false;
                            OnScreenFingerprintIcon onScreenFingerprintIcon18 = onScreenFingerprintUiMech14.fpIcon;
                            if (onScreenFingerprintIcon18 != null) {
                                onScreenFingerprintIcon18.setImageDrawable(this.this$0.pressedAnimDrawable);
                            }
                            OplusAnimationDrawable oplusAnimationDrawable8 = this.this$0.pressedAnimDrawable;
                            if (oplusAnimationDrawable8 != null) {
                                oplusAnimationDrawable8.start();
                                break;
                            }
                        }
                    }
                    break;
                case 26:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "stopFadeInAnimation");
                    OplusAnimationDrawable oplusAnimationDrawable9 = this.this$0.fadeInAnimDrawable;
                    if (oplusAnimationDrawable9 != null) {
                        oplusAnimationDrawable9.stop();
                        break;
                    }
                    break;
                case 27:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "stopFadeOutAnimation");
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech15 = this.this$0;
                    onScreenFingerprintUiMech15.fadeOutFlag = true;
                    OplusAnimationDrawable oplusAnimationDrawable10 = onScreenFingerprintUiMech15.fadeOutAnimDrawable;
                    if (oplusAnimationDrawable10 != null) {
                        oplusAnimationDrawable10.stop();
                        break;
                    }
                    break;
                case 28:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "stopPressedAnimation");
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech16 = this.this$0;
                    Companion companion8 = OnScreenFingerprintUiMech.Companion;
                    onScreenFingerprintUiMech16.cancelFpPendingHideAnimator();
                    OplusAnimationDrawable oplusAnimationDrawable11 = this.this$0.pressedAnimDrawable;
                    if (oplusAnimationDrawable11 != null) {
                        oplusAnimationDrawable11.stop();
                    }
                    OnScreenFingerprintIcon onScreenFingerprintIcon19 = this.this$0.fpIcon;
                    if (onScreenFingerprintIcon19 != null) {
                        onScreenFingerprintIcon19.setImageDrawable(this.this$0.imMobileDrawable);
                        break;
                    }
                    break;
                default:
                    KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "stopPressedAnimation, mPressedAnimDrawableTmp");
                    OplusAnimationDrawable oplusAnimationDrawable12 = this.this$0.pressedAnimDrawableTmp;
                    if (oplusAnimationDrawable12 != null) {
                        oplusAnimationDrawable12.stop();
                    }
                    this.this$0.pressedAnimDrawableTmp = null;
                    OnScreenFingerprintIcon onScreenFingerprintIcon20 = this.this$0.fpIcon;
                    if (onScreenFingerprintIcon20 != null) {
                        onScreenFingerprintIcon20.setImageDrawable(this.this$0.imMobileDrawable);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements Animation.AnimationListener {
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            OnScreenFingerprintUiMech.updateFpIconAlpha$default(this.this$0);
            OplusSysUiSchedMgr.Companion.getInstance().releaseSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_DIMLAYER);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getFINGERPRINT_BLOCK_POLICY_ENABLED() {
            return OnScreenFingerprintUiMech.FINGERPRINT_BLOCK_POLICY_ENABLED;
        }

        public final void resetDisplayPowerOnAuthFailureIfNeeded(Context context) {
            if (!OnScreenFingerprintUiMech.shouldResetDisplayPowerOnAuthFailure.compareAndSet(true, false)) {
                KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "resetDisplayPowerOnAuthFailureIfNeeded: skipped, flag is false");
                return;
            }
            if (SmoothTransitionController.Companion.getInstance(context).getUiState() != SmoothTransitionController.SmoothTransitionUiState.KEYGUARD) {
                KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "resetDisplayPowerOnAuthFailureIfNeeded: reset executed");
                KeyguardFingerprintUtils.runOnWorkThread(OnScreenFingerprintUiMech$Companion$resetDisplayPowerOnAuthFailureIfNeeded$1.INSTANCE);
            } else {
                KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "resetDisplayPowerOnAuthFailureIfNeeded: KEYGUARD state, skip DOZE request");
            }
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(12);
            onScreenFingerprintUiMech$touchEvent$2.this$0 = context;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$fpIconShow$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20222 implements Runnable {
        public /* synthetic */ int $reason;
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setPressedIconTouchable(this.$reason);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$hideFingerprintIcon$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 implements Runnable {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.FP_LAYER_NAME, false, "");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$highlightControl$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20231 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ boolean $enable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ String $reason;
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        public /* synthetic */ RunnableC20231(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OnScreenHighLightControl onScreenHighLightControl = this.this$0.highLightControl;
                    if (onScreenHighLightControl != null) {
                        onScreenHighLightControl.highlightControl(this.$context, this.$enable, this.$reason);
                        break;
                    }
                    break;
                default:
                    OnScreenHighLightControl onScreenHighLightControl2 = this.this$0.highLightControl;
                    if (onScreenHighLightControl2 != null) {
                        onScreenHighLightControl2.updateDisplayIRISAndColorMode(this.$context, this.$enable, this.$reason);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateFpColor$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ Object $filter;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = false;
            switch (this.$r8$classId) {
                case 0:
                    Drawable drawable = this.this$0.imMobileDrawable;
                    if (drawable != null) {
                        drawable.setColorFilter((ColorFilter) this.$filter);
                        break;
                    }
                    break;
                case 1:
                    float fraction = ((ShadeExpansionChangeEvent) this.$filter).getFraction();
                    boolean z2 = true;
                    if (((ShadeExpansionChangeEvent) this.$filter).getExpanded() && fraction > 0.0f) {
                        z = true;
                    }
                    boolean tracking = ((ShadeExpansionChangeEvent) this.$filter).getTracking();
                    if (fraction != 0.0f && fraction != 1.0f) {
                        z2 = tracking;
                    }
                    OnScreenFingerprintUiMech onScreenFingerprintUiMech = this.this$0;
                    if (onScreenFingerprintUiMech.panelExpanded != z && z2) {
                        onScreenFingerprintUiMech.panelExpanded = z;
                        if (!((KeyguardStateControllerImpl) onScreenFingerprintUiMech.keyguardStateController).mShowing) {
                            OnScreenFingerprintUiMech onScreenFingerprintUiMech2 = this.this$0;
                            if (!onScreenFingerprintUiMech2.panelExpanded) {
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_NOTIFICATION, LogUtil.TAG, "hasShowingDialog --> sDialogState = " + Integer.toHexString(NotificationConstants.sDialogState));
                                }
                                if (NotificationConstants.sDialogState == 0) {
                                    this.this$0.showFingerprintIconTemporarily("panel close");
                                    break;
                                }
                            } else {
                                onScreenFingerprintUiMech2.hideFingerprintIconTemporarily("panel expaned");
                                break;
                            }
                        }
                    }
                    break;
                default:
                    ImageView imageView = this.this$0.fpIconShadow;
                    if (imageView != null) {
                        String str = (String) this.$filter;
                        OnScreenFingerprintUiMech onScreenFingerprintUiMech3 = this.this$0;
                        KgdLogUtil.i(OnScreenFingerprintUiMech.TAG, "updateFpIconShadow reason:".concat(str));
                        if (!OnScreenFingerprintUiMech.access$shouldShowFpIconShadow(onScreenFingerprintUiMech3)) {
                            imageView.setVisibility(8);
                            break;
                        } else {
                            imageView.setImageDrawable(onScreenFingerprintUiMech3.fpIconShadowDrawable);
                            imageView.setVisibility(0);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateHighlightState$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20241 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ String $reason;
        public /* synthetic */ OnScreenFingerprintUiMech this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OnScreenHighLightControl onScreenHighLightControl = this.this$0.highLightControl;
            if (onScreenHighLightControl != null) {
                onScreenHighLightControl.updateHighlightState(this.$context, this.$reason);
            }
        }
    }

    public OnScreenFingerprintUiMech(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, WakefulnessLifecycle wakefulnessLifecycle, ScreenLifecycle screenLifecycle, ConfigurationController configurationController, KeyguardStateController keyguardStateController, OplusBiometricAuthController oplusBiometricAuthController, ShadeExpansionStateManager shadeExpansionStateManager, DumpManager dumpManager, ThemeOverlayControllerEx themeOverlayControllerEx, PictorialMediator pictorialMediator, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5) {
        this.context = context;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.screenLifecycle = screenLifecycle;
        this.configurationController = configurationController;
        this.keyguardStateController = keyguardStateController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        this.shadeExpansionStateManager = shadeExpansionStateManager;
        this.dumpManager = dumpManager;
        this.themeOverlayController = themeOverlayControllerEx;
        this.pictorialMediator = pictorialMediator;
        this.notificationStackScrollLayoutControllerLazy = lazy;
        this.bottomAreaControllerLazy = lazy2;
        this.oplusKeyguardStyleBaseUIControllerLazy = lazy3;
        this.lockScreenNotificationExtStateManagerLazy = lazy4;
        this.lockScreenExtStateControllerLazy = lazy5;
        int i = 0;
        this.windowHideDelayDuration = ScrimUtil.isLowGaussianLevel(context, false) ? 400L : 100L;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(13);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hideFingerprintIconRunnable = anonymousClass1;
        OnScreenFingerprintUiMech$shadeExpansionListener$1 onScreenFingerprintUiMech$shadeExpansionListener$1 = new OnScreenFingerprintUiMech$shadeExpansionListener$1();
        onScreenFingerprintUiMech$shadeExpansionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.shadeExpansionListener = onScreenFingerprintUiMech$shadeExpansionListener$1;
        OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(7);
        onScreenFingerprintUiMech$touchEvent$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateFpIconAlphaRunnable = onScreenFingerprintUiMech$touchEvent$2;
        this.needDoFadeInAnimation = true;
        this.suggestColor = -1;
        this.fpIconColor = -1;
        this.currentFpIconColor = -1;
        this.platformAnimationLevel = -1;
        this.mFingerprintFailCode = -1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(6);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.dreamingRunnable = anonymousClass12;
        this.fpSizeCallback = new CopyOnWriteArrayList<>();
        this.visibilityListeners = new CopyOnWriteArrayList<>();
        this.showInAOD = -1;
        this.fpLocation = new int[2];
        this.notificationDisplayTop = -1.0f;
        this.notificationDisplayBottom = -1.0f;
        OnScreenFingerprintUiMech$displayListener$1 onScreenFingerprintUiMech$displayListener$1 = new OnScreenFingerprintUiMech$displayListener$1();
        onScreenFingerprintUiMech$displayListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displayListener = onScreenFingerprintUiMech$displayListener$1;
        OnScreenFingerprintUiMech$configurationListener$1 onScreenFingerprintUiMech$configurationListener$1 = new OnScreenFingerprintUiMech$configurationListener$1();
        onScreenFingerprintUiMech$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = onScreenFingerprintUiMech$configurationListener$1;
        this.fpShowReason = -1;
        this.fpColorForOtherAppNoDimLayer = -1;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(20);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.showFingerprintIconRunnable = anonymousClass13;
        OnScreenFingerprintUiMech$keyguardStateCallback$1 onScreenFingerprintUiMech$keyguardStateCallback$1 = new OnScreenFingerprintUiMech$keyguardStateCallback$1();
        onScreenFingerprintUiMech$keyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStateCallback = onScreenFingerprintUiMech$keyguardStateCallback$1;
        OnScreenFingerprintUiMech$notificationDisplayRectCallback$1 onScreenFingerprintUiMech$notificationDisplayRectCallback$1 = new OnScreenFingerprintUiMech$notificationDisplayRectCallback$1();
        onScreenFingerprintUiMech$notificationDisplayRectCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.notificationDisplayRectCallback = onScreenFingerprintUiMech$notificationDisplayRectCallback$1;
        OnScreenFingerprintUiMech$updateMonitorCallback$1 onScreenFingerprintUiMech$updateMonitorCallback$1 = new OnScreenFingerprintUiMech$updateMonitorCallback$1();
        onScreenFingerprintUiMech$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = onScreenFingerprintUiMech$updateMonitorCallback$1;
        OnScreenFingerprintUiMech$wakefulnessObserver$1 onScreenFingerprintUiMech$wakefulnessObserver$1 = new OnScreenFingerprintUiMech$wakefulnessObserver$1();
        onScreenFingerprintUiMech$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = onScreenFingerprintUiMech$wakefulnessObserver$1;
        OnScreenFingerprintUiMech$screenObserver$1 onScreenFingerprintUiMech$screenObserver$1 = new OnScreenFingerprintUiMech$screenObserver$1();
        onScreenFingerprintUiMech$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = onScreenFingerprintUiMech$screenObserver$1;
        OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1 onScreenFingerprintUiMech$fadeInAnimationDrawableListener$1 = new OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1(2);
        onScreenFingerprintUiMech$fadeInAnimationDrawableListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.pressedAnimationDrawableListener = onScreenFingerprintUiMech$fadeInAnimationDrawableListener$1;
        OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1 onScreenFingerprintUiMech$fadeInAnimationDrawableListener$12 = new OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1(i);
        onScreenFingerprintUiMech$fadeInAnimationDrawableListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.fadeInAnimationDrawableListener = onScreenFingerprintUiMech$fadeInAnimationDrawableListener$12;
        OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1 onScreenFingerprintUiMech$fadeInAnimationDrawableListener$13 = new OnScreenFingerprintUiMech$fadeInAnimationDrawableListener$1(1);
        onScreenFingerprintUiMech$fadeInAnimationDrawableListener$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.fadeOutAnimationDrawableListener = onScreenFingerprintUiMech$fadeInAnimationDrawableListener$13;
        OnScreenFingerprintUiMech$wallpaperColorManagerCallback$1 onScreenFingerprintUiMech$wallpaperColorManagerCallback$1 = new OnScreenFingerprintUiMech$wallpaperColorManagerCallback$1();
        onScreenFingerprintUiMech$wallpaperColorManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperColorManagerCallback = onScreenFingerprintUiMech$wallpaperColorManagerCallback$1;
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        this.workerHandler = keyguardFingerprintUtils.getWorkHandler();
        this.opticalUiUpdateHandler = keyguardFingerprintUtils.getOpticalUiUpdateHandler();
        KeyguardFingerprintUtils.initFingerSizeProp();
        this.windowManager = (WindowManager) this.context.getSystemService("window");
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback((Object) onScreenFingerprintUiMech$keyguardStateCallback$1);
        this.highLightControl = new OnScreenHighLightControl(this.context, keyguardUpdateMonitor, this);
        this.switchHelper = OnScreenFpSwitchHelper.Companion.getInstance(this.context);
        PowerManager powerManager = (PowerManager) this.context.getSystemService("power");
        boolean zIsInteractive = powerManager.isInteractive();
        this.screenTurnedOff = !zIsInteractive;
        if (!zIsInteractive) {
            KgdLogUtil.i(TAG, "SystemUI reboot while screen off !!!");
            powerManager.wakeUp(SystemClock.uptimeMillis(), 11, this.context.getString(R.string.wakeup_details));
            powerManager.goToSleep(SystemClock.uptimeMillis(), 11, 0);
            if (FingerSwitchHelper.Companion.isFingerprintSwitchOn(this.context)) {
                this.onDreamingStart = true;
            }
        }
        KeyguardFingerprintUtils.initNavigationBarAdjust(this.context);
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(0);
        anonymousClass14.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass14);
        this.overlayUtils = new OnScreenFingerOverlayUtils(this.context, this, keyguardUpdateMonitor);
        wakefulnessLifecycle.addObserver(onScreenFingerprintUiMech$wakefulnessObserver$1);
        screenLifecycle.addObserver(this.screenObserver);
        configurationController.addCallback(onScreenFingerprintUiMech$configurationListener$1);
        shadeExpansionStateManager.addExpansionListener(onScreenFingerprintUiMech$shadeExpansionListener$1);
        OnScreenBrightnessUtils.Companion.getInstance(this.context).setOnScreenFingerprintUiMech(this);
        pictorialMediator.setOnScreenFingerprintUiMech(this);
        KeyguardFingerprintUtils.calculateFpIconSizeParams(this.context);
        dumpManager.registerDumpable(this);
        Object systemService = this.context.getSystemService("display");
        this.displayMgr = systemService instanceof DisplayManager ? (DisplayManager) systemService : null;
        this.fadeInAlphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.fadeInAlphaAnimationListener = anonymousClass2;
        AlphaAnimation alphaAnimation = this.fadeInAlphaAnimation;
        if (alphaAnimation != null) {
            alphaAnimation.setAnimationListener(this.fadeInAlphaAnimationListener);
        }
        AlphaAnimation alphaAnimation2 = this.fadeInAlphaAnimation;
        if (alphaAnimation2 != null) {
            alphaAnimation2.setDuration(750L);
        }
        this.fadeOutAlphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        AlphaAnimation alphaAnimation3 = this.fadeOutAlphaAnimation;
        if (alphaAnimation3 != null) {
            alphaAnimation3.setDuration(500L);
        }
    }

    public static final void access$addNotificationDisplayRectCallback(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        NotificationDisplayRectCallbackWrapper notificationDisplayRectCallbackWrapper = ((LockScreenNotificationExtStateManager) onScreenFingerprintUiMech.lockScreenNotificationExtStateManagerLazy.get()).getNotificationDisplayRectCallbackWrapper();
        NotificationDisplayRectCallback notificationDisplayRectCallback = onScreenFingerprintUiMech.notificationDisplayRectCallback;
        NotificationDisplayRectCallbackWrapper.Companion companion = NotificationDisplayRectCallbackWrapper.Companion;
        notificationDisplayRectCallbackWrapper.addNotificationDisplayRectCallback(notificationDisplayRectCallback, true);
    }

    public static final void access$delayHide(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        Handler handler = onScreenFingerprintUiMech.opticalUiUpdateHandler;
        if (handler != null) {
            handler.removeCallbacks(onScreenFingerprintUiMech.hideFingerprintIconRunnable);
        }
        Handler handler2 = onScreenFingerprintUiMech.opticalUiUpdateHandler;
        if (handler2 != null) {
            handler2.postDelayed(onScreenFingerprintUiMech.hideFingerprintIconRunnable, onScreenFingerprintUiMech.windowHideDelayDuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$initWindow(com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.access$initWindow(com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech):void");
    }

    public static final boolean access$needInterruptAnim(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        if (onScreenFingerprintUiMech.keyguardUpdateMonitor.isFingerprintAuthenticated() && KeyguardUtils.Companion.getANIM_LEVEL() == 1) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isLightOs()) {
                return false;
            }
        }
        return true;
    }

    public static final void access$onDreamingStart(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        DisplayManager displayManager;
        if (!onScreenFingerprintUiMech.keyguardUpdateMonitor.mIsDreaming) {
            KgdLogUtil.i(TAG, "onDreamingStart just call on dreaming state");
            return;
        }
        KgdLogUtil.i(TAG, "onDreamingStart()");
        onScreenFingerprintUiMech.isGoingToSleep = false;
        onScreenFingerprintUiMech.onDozeState = true;
        if (onScreenFingerprintUiMech.keyguardUpdateMonitor.isFingerprintDetectionRunning() && !onScreenFingerprintUiMech.oplusBiometricAuthController.isFpClientStop() && (!AODDisplayUtil.getInstance(onScreenFingerprintUiMech.context).isFpDelayUntilDozeAodProcessType() || !onScreenFingerprintUiMech.isShowInScreenOff())) {
            onScreenFingerprintUiMech.showFingerprintIconAnimation(false);
        }
        synchronized (onScreenFingerprintUiMech.displayListener) {
            Handler handler = onScreenFingerprintUiMech.opticalUiUpdateHandler;
            if (handler != null && (displayManager = onScreenFingerprintUiMech.displayMgr) != null) {
                displayManager.registerDisplayListener(onScreenFingerprintUiMech.displayListener, handler);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$onDreamingStopped(com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech r5) {
        /*
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper r0 = r5.switchHelper
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lb
            boolean r0 = r0.showInScreenOff
            if (r0 != r2) goto Lb
            goto L14
        Lb:
            com.oplusos.systemui.common.feature.KeyguardFeatureOption r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.KeyguardFeatureOption.isFpBlindUnlockEnabled
            if (r0 == 0) goto L42
        L14:
            java.lang.String r0 = "OnScreenFingerprintUiMech"
            java.lang.String r3 = "onDreamingStop()"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r3)
            r5.isGoingToSleep = r1
            r5.onDreamingStart = r1
            r5.onDozeState = r1
            r5.needDoFadeInAnimation = r2
            com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils$Companion r0 = com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils.Companion
            android.content.Context r3 = r5.context
            com.oplus.systemui.biometrics.finger.udfps.OnScreenBrightnessUtils r0 = r0.getInstance(r3)
            r0.updateFingerprintIconAlpha()
            android.hardware.display.DisplayManager$DisplayListener r0 = r5.displayListener
            monitor-enter(r0)
            android.hardware.display.DisplayManager r3 = r5.displayMgr     // Catch: java.lang.Throwable -> L3c
            if (r3 == 0) goto L3e
            android.hardware.display.DisplayManager$DisplayListener r4 = r5.displayListener     // Catch: java.lang.Throwable -> L3c
            r3.unregisterDisplayListener(r4)     // Catch: java.lang.Throwable -> L3c
            goto L3e
        L3c:
            r5 = move-exception
            goto L40
        L3e:
            monitor-exit(r0)
            goto L42
        L40:
            monitor-exit(r0)
            throw r5
        L42:
            com.android.keyguard.KeyguardUpdateMonitor r0 = r5.keyguardUpdateMonitor
            boolean r0 = r0.isFingerprintDetectionRunning()
            if (r0 == 0) goto L62
            com.oplus.systemui.biometrics.OplusBiometricAuthController r0 = r5.oplusBiometricAuthController
            boolean r0 = r0.isFpClientStop()
            if (r0 != 0) goto L62
            boolean r0 = r5.isTouchDownNow
            if (r0 != 0) goto L62
            com.android.keyguard.KeyguardUpdateMonitor r0 = r5.keyguardUpdateMonitor
            boolean r0 = r0.isKeyguardVisible$1()
            if (r0 == 0) goto L62
            r5.showFingerprintIconAnimation(r2)
            goto L75
        L62:
            java.lang.String r0 = "onDreamingStopped"
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateFpColor$3 r3 = new com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateFpColor$3
            r4 = 2
            r3.<init>(r4)
            r3.this$0 = r5
            r3.$filter = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils.updateOpticalUI(r3)
        L75:
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateFpIconAlpha$1 r0 = new com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$updateFpIconAlpha$1
            r0.<init>(r1)
            r0.this$0 = r5
            r0.$focus = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils.updateOpticalUI(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.access$onDreamingStopped(com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech):void");
    }

    public static final void access$onPressedAnimEnd(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onPressedAnimEnd paddingHide=", TAG, onScreenFingerprintUiMech.pendingHide);
        onScreenFingerprintUiMech.saveFpIconLog("onPressedAnimEnd paddingHide=" + onScreenFingerprintUiMech.pendingHide);
        if (onScreenFingerprintUiMech.pendingHide) {
            onScreenFingerprintUiMech.hideFingerprintIcon();
        }
    }

    public static final void access$onScreenTurnedOff(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        KgdLogUtil.i(TAG, "onScreenTurnedOff()");
        OnScreenBrightnessUtils.Companion.getInstance(onScreenFingerprintUiMech.context).updateFingerprintIconAlpha();
        if (!onScreenFingerprintUiMech.onDreamingStart) {
            onScreenFingerprintUiMech.stopOpticalAnimation();
        }
        if (!((KeyguardStateControllerImpl) onScreenFingerprintUiMech.keyguardStateController).mOccluded || onScreenFingerprintUiMech.keyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            return;
        }
        onScreenFingerprintUiMech.keyguardUpdateMonitor.updateFingerprintListeningState(2);
    }

    public static final void access$onScreenTurnedOn(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        OnScreenFingerprintIcon onScreenFingerprintIcon;
        if (!onScreenFingerprintUiMech.isFingerprintIconShow || onScreenFingerprintUiMech.onDreamingStart || onScreenFingerprintUiMech.isTouchDownNow || !onScreenFingerprintUiMech.keyguardUpdateMonitor.isKeyguardVisible$1() || ((onScreenFingerprintIcon = onScreenFingerprintUiMech.fpIcon) != null && onScreenFingerprintIcon.getVisibility() == 0)) {
            KgdLogUtil.i(TAG, "onScreenTurnedOn()");
        } else {
            KgdLogUtil.i(TAG, "onScreenTurnedOn, but fp icon not visible, check again.");
            onScreenFingerprintUiMech.showFingerprintIconAnimation(true);
        }
    }

    public static final void access$removeNotificationDisplayRectCallback(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        ((LockScreenNotificationExtStateManager) onScreenFingerprintUiMech.lockScreenNotificationExtStateManagerLazy.get()).getNotificationDisplayRectCallbackWrapper().removeNotificationDisplayRectCallback(onScreenFingerprintUiMech.notificationDisplayRectCallback);
        onScreenFingerprintUiMech.notificationDisplayTop = -1.0f;
        onScreenFingerprintUiMech.notificationDisplayBottom = -1.0f;
    }

    public static final boolean access$shouldShowFpIconShadow(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isLocalHBM() && !KeyguardFeatureOption.isSupportUltrasonicFps()) {
            return false;
        }
        OnScreenFingerprintIcon onScreenFingerprintIcon = onScreenFingerprintUiMech.fpIcon;
        if (onScreenFingerprintIcon != null && onScreenFingerprintIcon.getVisibility() == 0) {
            OnScreenFingerprintIcon onScreenFingerprintIcon2 = onScreenFingerprintUiMech.fpIcon;
            if ((onScreenFingerprintIcon2 != null ? onScreenFingerprintIcon2.getDrawable() : null) != null) {
                if (onScreenFingerprintUiMech.onDreamingStart) {
                    KgdLogUtil.i(TAG, "shouldShowFpIconShadow return false, mOnDreamingStart");
                    return false;
                }
                KeyguardWallpaperInfo currentWallpaperInfo = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController().getCurrentWallpaperInfo();
                if (onScreenFingerprintUiMech.keyguardUpdateMonitor.mKeyguardShowing && ((currentWallpaperInfo != null && currentWallpaperInfo.isPictorialType()) || ((currentWallpaperInfo != null && currentWallpaperInfo.isEngineType()) || onScreenFingerprintUiMech.oplusBiometricAuthController.isNeedNotificationOverlayFingerPrint()))) {
                    KgdLogUtil.i(TAG, "shouldShowFpIconShadow return true,  keyguardWallpaper Type is: " + (currentWallpaperInfo != null ? Integer.valueOf(currentWallpaperInfo.getMType()) : null));
                    return true;
                }
                KgdLogUtil.i(TAG, "shouldShowFpIconShadow,keyguardWallpaperInfo: " + currentWallpaperInfo + ", fpShowReason: " + onScreenFingerprintUiMech.fpShowReason);
                return false;
            }
        }
        KgdLogUtil.i(TAG, "shouldShowFpIconShadow return false, fpIcon invisible");
        return false;
    }

    public static final boolean access$shouldUseFpIconRect(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(onScreenFingerprintUiMech.context).isFingerprintUnlockEnable() && onScreenFingerprintUiMech.oplusBiometricAuthController.getUdfpsIconBottomPaddingStatic() < ((float) onScreenFingerprintUiMech.context.getResources().getDimensionPixelSize(R.dimen.base_ui_fp_height_threshold_high))) ? false : true;
    }

    public static final void access$updateScreenBrightness(OnScreenFingerprintUiMech onScreenFingerprintUiMech, boolean z) throws NumberFormatException {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isLocalHBM() && KeyguardFeatureOption.isSupportLocalHbmBrighten()) {
                if (!z) {
                    if (onScreenFingerprintUiMech.mCurBrightness == null || !onScreenFingerprintUiMech.mAdjustmentBrightness) {
                        return;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("restore mCurBrightness = ", onScreenFingerprintUiMech.mCurBrightness, "OnScreenFingerprintUiMech-->", "SystemUi--Keyguard");
                    }
                    onScreenFingerprintUiMech.setScreenBrightness(String.valueOf(onScreenFingerprintUiMech.mCurBrightness));
                    onScreenFingerprintUiMech.mCurBrightness = null;
                    onScreenFingerprintUiMech.mAdjustmentBrightness = false;
                    return;
                }
                if (onScreenFingerprintUiMech.isScreenOn()) {
                    if (onScreenFingerprintUiMech.fpShowReason == 3 || onScreenFingerprintUiMech.fpShowReason == 5) {
                        OplusPowerManager oplusPowerManager = new OplusPowerManager();
                        onScreenFingerprintUiMech.mCurBrightness = MultiUserContentHelper.Companion.getSystemStringValue(onScreenFingerprintUiMech.context, "screen_brightness", -2);
                        int brightnessByNit = OnScreenBrightnessUtils.Companion.getInstance(onScreenFingerprintUiMech.context).getBrightnessByNit(oplusPowerManager, 15.0f);
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "OnScreenFingerprintUiMech-->".concat("set 15nit brightness, mCurBrightness = " + onScreenFingerprintUiMech.mCurBrightness + ", BrightnessByNit = " + brightnessByNit));
                        }
                        try {
                            int i = Integer.parseInt(onScreenFingerprintUiMech.mCurBrightness);
                            if (onScreenFingerprintUiMech.mCurBrightness == null || brightnessByNit == -1 || i >= brightnessByNit) {
                                return;
                            }
                            onScreenFingerprintUiMech.setScreenBrightness(String.valueOf(brightnessByNit));
                            onScreenFingerprintUiMech.mAdjustmentBrightness = true;
                        } catch (NumberFormatException e) {
                            KgdLogUtil.e(TAG, "NumberFormatException : " + e);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getBottomAreaRect() {
        Resources resources = this.context.getResources();
        int i = resources.getDisplayMetrics().widthPixels;
        int i2 = resources.getDisplayMetrics().heightPixels;
        Rect rect = new Rect(0, i2 - ((int) ((this.oplusBiometricAuthController.getUdfpsIconPaddingStatic() + ((OplusKeyguardStyleBaseUIControllerImpl) this.oplusKeyguardStyleBaseUIControllerLazy.get()).getCapsuleFingerprintInterval()) + this.context.getResources().getDimensionPixelSize(R.dimen.capsule_item_height))), i, i2);
        KgdLogUtil.i(TAG, "fpIconRect use rect = " + rect);
        return rect;
    }

    private final int getFadeOutAnimTime() {
        OplusAnimationDrawable oplusAnimationDrawable = this.fadeOutAnimDrawable;
        if (oplusAnimationDrawable == null) {
            return 0;
        }
        return oplusAnimationDrawable.getDuration(0) * oplusAnimationDrawable.getNumberOfFrames();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getFpIconRect() {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        int realScreenWidth = companion.getRealScreenWidth() / 2;
        int realScreenHeight = companion.getRealScreenHeight() - KeyguardFingerprintUtils.INSTANCE.getIconMarginBottom();
        Rect rect = new Rect(realScreenWidth - 87, realScreenHeight - 87, realScreenWidth + 87, realScreenHeight + 87);
        KgdLogUtil.i(TAG, "getFpIconRect = " + rect);
        return rect;
    }

    private final float getScalePressedAnim() {
        OplusAnimationDrawable oplusAnimationDrawable;
        int[] drawableWH;
        int i;
        int i2;
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        KeyguardFeatureOption.INSTANCE.getClass();
        float fMax = 1.0f;
        if ((KeyguardFeatureOption.isSupportUdfps() && (i2 = KeyguardFingerprintUtils.iconMarginBottomProp) < KeyguardFingerprintUtils.gestureHotAreaHeight && i2 > 0) || ((oplusAnimationDrawable = this.pressedAnimDrawable) != null && (drawableWH = oplusAnimationDrawable.getDrawableWH()) != null && drawableWH[1] / 2 > KeyguardFingerprintUtils.INSTANCE.getIconMarginBottom())) {
            OplusAnimationDrawable oplusAnimationDrawable2 = this.pressedAnimDrawable;
            int[] drawableWH2 = oplusAnimationDrawable2 != null ? oplusAnimationDrawable2.getDrawableWH() : null;
            if (drawableWH2 != null && this.fpIcon != null && (i = drawableWH2[1]) > 0) {
                float iconMarginBottomProp = i / (KeyguardFingerprintUtils.INSTANCE.getIconMarginBottomProp() * 2);
                KgdLogUtil.i(TAG, "tryToScalePressedAnim, mPressedAnimScaleRate before = " + iconMarginBottomProp + " , drawableHeight=" + i);
                if (iconMarginBottomProp > 1.0f) {
                    fMax = Math.max(1.0f / iconMarginBottomProp, 0.8f);
                } else if (iconMarginBottomProp > 0.95f) {
                    fMax = 0.9f;
                } else if (iconMarginBottomProp > 0.5f) {
                    fMax = iconMarginBottomProp;
                }
                KgdLogUtil.i(TAG, "tryToScalePressedAnim, mPressedAnimScaleRate after = " + fMax);
            }
        }
        return fMax;
    }

    private final int getTextColorOnWallpaper() {
        if (this.context.getTheme() == null) {
            return -1;
        }
        TypedArray typedArrayObtainStyledAttributes = this.context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.wallpaperTextColor}, 0, 0);
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        int iArgb = Color.argb(255, Color.red(color), Color.green(color), Color.blue(color));
        typedArrayObtainStyledAttributes.recycle();
        return iArgb;
    }

    public static final void resetDisplayPowerOnAuthFailureIfNeeded(Context context) {
        Companion.resetDisplayPowerOnAuthFailureIfNeeded(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPressedIconTouchable(int i) {
        OnScreenFingerprintIcon onScreenFingerprintIcon;
        boolean z = (i == 4 || i == -1 || (onScreenFingerprintIcon = this.fpIcon) == null || onScreenFingerprintIcon.getVisibility() != 0) ? false : true;
        if (this.touchable == z) {
            return;
        }
        this.touchable = z;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("setTouchable touchable=", TAG, z);
        ImageView imageView = this.pressedIcon;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        boolean z2 = this.touchable;
        int i2 = layoutParams2.flags;
        if (z2) {
            layoutParams2.flags = i2 & (-17);
        } else {
            layoutParams2.flags = i2 | 16;
        }
        WindowManager windowManager = this.windowManager;
        if (windowManager != null) {
            windowManager.updateViewLayout(this.pressedIcon, layoutParams2);
        }
    }

    private final void setScreenBrightness(String str) {
        MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
        companion.setSystemStringValue(this.context, "screen_brightness", str);
        companion.setSystemStringValue(this.context, "screen_auto_brightness_adj", str);
    }

    private final void setTpStatus(int i) {
        if (this.isTPDisable || i != 1) {
            this.isTPDisable = i == 0;
            this.oplusBiometricAuthController.sendFingerprintCmd(-1, Transitions.TRANSIT_END_RECENTS_TRANSITION, new byte[]{(byte) i});
        }
    }

    public static void updateFpIconAlpha$default(OnScreenFingerprintUiMech onScreenFingerprintUiMech) {
        onScreenFingerprintUiMech.getClass();
        OnScreenFingerprintUiMech$updateFpIconAlpha$1 onScreenFingerprintUiMech$updateFpIconAlpha$1 = new OnScreenFingerprintUiMech$updateFpIconAlpha$1(0);
        onScreenFingerprintUiMech$updateFpIconAlpha$1.this$0 = onScreenFingerprintUiMech;
        onScreenFingerprintUiMech$updateFpIconAlpha$1.$focus = false;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$updateFpIconAlpha$1);
    }

    public final void addFpSizeCallback(OplusBiometricAuthControllerEx.IFpSizeCallback iFpSizeCallback) {
        if (iFpSizeCallback == null) {
            return;
        }
        if (this.fpSizeCallback.contains(iFpSizeCallback)) {
            KgdLogUtil.w(TAG, "add the same callback");
            return;
        }
        this.fpSizeCallback.add(iFpSizeCallback);
        QuickLaunchManager quickLaunchManager = (QuickLaunchManager) iFpSizeCallback;
        QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(0);
        quickLaunchManager$$ExternalSyntheticLambda0.f$0 = quickLaunchManager;
        VarHandle.storeStoreFence();
        quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
    }

    public final void addVisibilityListener(OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
        if (this.visibilityListeners.contains(onFingerprintVisibilityListener)) {
            return;
        }
        this.visibilityListeners.add(onFingerprintVisibilityListener);
    }

    public final void cancelFpPendingHideAnimator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }

    public final void cancelRealHideRunnable() {
        Handler handler;
        Runnable runnable = this.realHideRunnable;
        if (runnable != null && (handler = this.opticalUiUpdateHandler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.realHideRunnable = null;
    }

    public final boolean checkHasPressedAnimation() {
        OplusAnimationDrawable oplusAnimationDrawable = this.pressedAnimDrawable;
        if (oplusAnimationDrawable != null) {
            OplusAnimationDrawable.Options options = oplusAnimationDrawable != null ? oplusAnimationDrawable.getOptions() : null;
            if (options != null && options.getFrames() > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sb = new StringBuilder("  sIconMarginBottom: ");
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        sb.append(keyguardFingerprintUtils.getIconMarginBottom());
        sb.append("\n  sIconMarginBottomProp: ");
        sb.append(keyguardFingerprintUtils.getIconMarginBottomProp());
        sb.append("\n  sPressedIconSize: ");
        sb.append(keyguardFingerprintUtils.getPressedIconSize());
        sb.append("\n  sPressedIconSizeProp: ");
        sb.append(keyguardFingerprintUtils.getPressedIconSizeProp());
        sb.append("\n  sAnimIconSize: ");
        sb.append(keyguardFingerprintUtils.getAnimIconSize());
        sb.append("\n  mFpIcon scale: ");
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
        sb.append(onScreenFingerprintIcon != null ? Float.valueOf(onScreenFingerprintIcon.getScaleY()) : null);
        sb.append("\n  mFpIcon log: ");
        OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.fpIcon;
        sb.append(onScreenFingerprintIcon2 != null ? onScreenFingerprintIcon2.getLogStr() : null);
        sb.append("\n  stableDisplayWidth: ");
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        sb.append(companion.getInstance(this.context).getStableDisplayWidth());
        sb.append("\n  baseScreenWidth: ");
        sb.append(companion.getInstance(this.context).getBaseDisplayWidth());
        sb.append("\n  sGestureHotAreaHeight: ");
        sb.append(keyguardFingerprintUtils.getGestureHotAreaHeight());
        sb.append("\n  mFpType: ");
        sb.append(this.oplusBiometricAuthController.getFpType());
        sb.append(OplusKeyguardSimInputViewController.LINE_BREAKS);
        printWriter.println("\nDump optical fingerprint : ");
        printWriter.println(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fpIconHide(int r6) {
        /*
            r5 = this;
            java.lang.String r0 = "fpIconHide "
            java.lang.String r1 = "OnScreenFingerprintUiMech"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r6, r0, r1)
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintIcon r2 = r5.fpIcon
            if (r2 == 0) goto L1a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r6)
            java.lang.String r0 = r2.toString()
            r5.saveFpIconLog(r0)
        L1a:
            r0 = 0
            r5.isServiceRequest = r0
            boolean r2 = r5.hasHideIconByQs
            if (r2 == 0) goto L26
            r2 = 2
            if (r6 == r2) goto L26
            r5.hasHideIconByQs = r0
        L26:
            boolean r6 = r5.checkHasPressedAnimation()
            r2 = 1
            if (r6 == 0) goto L79
            boolean r6 = r5.showForEnroll
            if (r6 != 0) goto L79
            boolean r6 = r5.isTouchDownNow
            if (r6 == 0) goto L79
            boolean r6 = r5.hideImmediately
            if (r6 != 0) goto L79
            boolean r6 = r5.isPressAnimRunning()
            if (r6 != 0) goto L40
            goto L79
        L40:
            r5.pendingHide = r2
            java.lang.String r6 = "mPendingHide:true"
            r5.saveFpIconLog(r6)
            boolean r6 = r5.pendingHide
            java.lang.String r3 = "mPendingHide:"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m5137m(r3, r1, r6)
            com.oplus.keyguard.utils.KeyguardUtils$Companion r6 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            int r6 = r6.getANIM_LEVEL()
            if (r6 != r2) goto L63
            com.oplusos.systemui.common.feature.FeatureOption r6 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r6.getClass()
            boolean r6 = com.oplusos.systemui.common.feature.FeatureOption.isLightOs()
            if (r6 == 0) goto L88
        L63:
            java.lang.String r6 = "startFingerprintGradientsAnim"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r1, r6)
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1 r6 = new com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1
            r2 = 24
            r6.<init>(r2)
            r6.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils.updateOpticalUI(r6)
            goto L88
        L79:
            boolean r6 = r5.showForEnroll
            boolean r3 = r5.isTouchDownNow
            r2 = r2 ^ r3
            java.lang.String r3 = " mShowForEnroll:"
            java.lang.String r4 = ";!isTouchDownNow():"
            com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0.m(r3, r4, r1, r6, r2)
            r5.hideFingerprintIcon()
        L88:
            r5.showForEnroll = r0
            com.oplus.systemui.biometrics.OplusBiometricAuthController r6 = r5.oplusBiometricAuthController
            boolean r6 = r6.isFaceAuthStayOnKeyguard(r0)
            if (r6 == 0) goto La8
            com.android.keyguard.KeyguardUpdateMonitor r6 = r5.keyguardUpdateMonitor
            boolean r6 = r6.getIsFaceAuthenticated()
            if (r6 == 0) goto La8
            com.android.keyguard.KeyguardUpdateMonitor r6 = r5.keyguardUpdateMonitor
            boolean r6 = r6.isKeyguardVisible$1()
            if (r6 == 0) goto La8
            java.lang.String r5 = "don't cancel highlight when faceUnlock stayOn."
            com.oplusos.keyguard.utils.KgdLogUtil.w(r1, r5)
            return
        La8:
            android.os.Handler r6 = r5.opticalUiUpdateHandler
            if (r6 == 0) goto Lba
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1 r0 = new com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1
            r1 = 7
            r0.<init>(r1)
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.post(r0)
        Lba:
            android.os.Handler r6 = r5.workerHandler
            if (r6 == 0) goto Lcd
            com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1 r0 = new com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$1
            r1 = 8
            r0.<init>(r1)
            r0.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.post(r0)
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.fpIconHide(int):void");
    }

    public final void fpIconShow(int i, boolean z) {
        Handler handler;
        Handler handler2;
        KgdLogUtil.i(TAG, "fpIconShow " + i);
        saveFpIconLog("fpIconShow " + i);
        if (i == 4 && this.showInAOD == 1) {
            synchronized (this) {
                this.showInAOD = -1;
            }
        }
        setTpStatus(1);
        if (z) {
            this.showForEnroll = true;
        } else {
            if (this.pendingHide) {
                stopPressedAnimation();
            }
            cancelFpPendingHideAnimator();
            this.pendingHide = false;
            this.showForEnroll = false;
            this.isTouchDownNow = false;
        }
        boolean z2 = ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing || this.oplusBiometricAuthController.isBiometricPromptShowing();
        if (!this.hasHideIconByQs || z2) {
            this.isServiceRequest = true;
            Handler handler3 = this.opticalUiUpdateHandler;
            if (handler3 != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(9);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                handler3.post(anonymousClass1);
            }
            Runnable runnable = this.talkToSurfaceFlingerRunable;
            if (runnable != null && (handler2 = this.opticalUiUpdateHandler) != null) {
                handler2.removeCallbacks(runnable);
            }
            KeyguardRapidUnlockUtils.Companion companion = KeyguardRapidUnlockUtils.Companion;
            companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.FP_LAYER_NAME, true, "");
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportOpticalFps() && !KeyguardFeatureOption.isLocalHBM()) {
                companion.talkToSurfaceFlingerForLayer("OnScreenFingerprintPressedIcon", true, "");
            }
            if (this.isServiceRequest) {
                Runnable runnable2 = this.visibilityRunnable;
                if (runnable2 != null && (handler = this.opticalUiUpdateHandler) != null) {
                    handler.removeCallbacks(runnable2);
                }
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(19);
                anonymousClass12.this$0 = this;
                VarHandle.storeStoreFence();
                this.visibilityRunnable = anonymousClass12;
                this.isFingerprintIconShow = true;
                Runnable runnable3 = this.visibilityRunnable;
                if (runnable3 != null) {
                    KeyguardFingerprintUtils.updateOpticalUI(runnable3);
                }
            }
        } else {
            KgdLogUtil.i(TAG, "waiting for closing of status bar");
            saveFpIconLog("waiting for closing of status bar");
        }
        Handler handler4 = this.opticalUiUpdateHandler;
        if (handler4 != null) {
            RunnableC20222 runnableC20222 = new RunnableC20222();
            runnableC20222.this$0 = this;
            runnableC20222.$reason = i;
            VarHandle.storeStoreFence();
            handler4.post(runnableC20222);
        }
    }

    public final boolean getFadeInAnimState() {
        OplusAnimationDrawable oplusAnimationDrawable = this.fadeInAnimDrawable;
        if (oplusAnimationDrawable != null) {
            return oplusAnimationDrawable == null || !oplusAnimationDrawable.isRunning();
        }
        return false;
    }

    public final View getFingerprintIcon() {
        return this.fpIcon;
    }

    public final View getFingerprintPressedIcon() {
        return this.pressedIcon;
    }

    public final COUISpringAnimation getFpAlphaSpringAnimation() {
        return this.fpAlphaSpringAnimation;
    }

    public final boolean getHasInitFp() {
        return this.hasInitFp;
    }

    public final Drawable getImMobileDrawable(Resources resources) {
        return (!KeyguardUtils.Companion.getKeyguardUtils(this.context.getApplicationContext()).isFpGlobalThemeEnable || OplusDarkModeUtil.isNightMode(this.context.getApplicationContext())) ? loadDrawableFromBitmap(resources, R.drawable.kgd_osfingerprint_icon) : loadDrawableFromBitmap(resources, R.drawable.kgd_onscreen_fingerprint_global_icon);
    }

    public final boolean getOnDozeState() {
        return this.onDozeState;
    }

    public final boolean getOnDreamingStart() {
        return this.onDreamingStart;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x008c, code lost:
    
        if (r0 > 18) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        r4 = 2;
        r1 = r2;
        r2 = 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
    
        r4 = 2;
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bc, code lost:
    
        if (r0 > 18) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a A[PHI: r1
  0x007a: PHI (r1v19 java.lang.String) = (r1v13 java.lang.String), (r1v21 java.lang.String) binds: [B:33:0x00ab, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c A[PHI: r0 r1 r4
  0x007c: PHI (r0v7 int) = (r0v5 int), (r0v6 int), (r0v11 int) binds: [B:33:0x00ab, B:29:0x0092, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x007c: PHI (r1v16 java.lang.String) = (r1v13 java.lang.String), (r1v14 java.lang.String), (r1v21 java.lang.String) binds: [B:33:0x00ab, B:29:0x0092, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]
  0x007c: PHI (r4v6 int) = (r4v2 int), (r4v4 int), (r4v2 int) binds: [B:33:0x00ab, B:29:0x0092, B:23:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.keyguard.view.OplusAnimationDrawable.Options getOptions(int r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.getOptions(int):com.oplus.systemui.keyguard.view.OplusAnimationDrawable$Options");
    }

    public final OnScreenFingerOverlayUtils getOverlayUtils() {
        return this.overlayUtils;
    }

    public final boolean getPrimaryBouncerShowing() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mPrimaryBouncerShowing;
    }

    public final boolean getScreenTurnedOff() {
        return this.screenTurnedOff;
    }

    public final Boolean getSupportDarkDesResult() {
        OnScreenFingerOverlayUtils onScreenFingerOverlayUtils = this.overlayUtils;
        if (onScreenFingerOverlayUtils != null) {
            return Boolean.valueOf(onScreenFingerOverlayUtils.isSupportDarkRes());
        }
        return null;
    }

    public final float getUdfpsIconBottomPadding() {
        if (!hasUdfpsIconPadding()) {
            return 0.0f;
        }
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        return keyguardFingerprintUtils.getIconMarginBottom() - (keyguardFingerprintUtils.getPressedIconSize() * 0.5f);
    }

    public final float getUdfpsIconPadding() {
        if (!hasUdfpsIconPadding()) {
            return 0.0f;
        }
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        return (keyguardFingerprintUtils.getPressedIconSize() * 0.5f) + keyguardFingerprintUtils.getIconMarginBottom();
    }

    public final long getWindowHideDelayDuration() {
        return this.windowHideDelayDuration;
    }

    public final void handleResolutionChanged() {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        Context contextUpdateDisplayConfiguration$default = KeyguardUtils.Companion.updateDisplayConfiguration$default(companion, this.context, false, 6);
        if (contextUpdateDisplayConfiguration$default == null) {
            contextUpdateDisplayConfiguration$default = this.context;
        }
        this.context = contextUpdateDisplayConfiguration$default;
        companion.updateScreenWH(contextUpdateDisplayConfiguration$default);
        Handler handler = this.opticalUiUpdateHandler;
        if (handler != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(10);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
        }
    }

    public final boolean hasUdfpsIconPadding() {
        KeyguardFeatureOption.INSTANCE.getClass();
        boolean z = KeyguardFeatureOption.isSupportUdfps() && FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable();
        return this.oplusBiometricAuthController.getFpType(true) == 2 ? z : z && !this.keyguardUpdateMonitor.getUserHasTrust(KeyguardUpdateMonitor.getCurrentUser());
    }

    public final void hideFingerprintIcon() {
        Handler handler;
        Handler handler2;
        Handler handler3;
        Handler handler4;
        this.isFingerprintIconShow = false;
        if (this.fpIcon == null) {
            return;
        }
        Runnable runnable = this.visibilityRunnable;
        if (runnable != null && (handler4 = this.opticalUiUpdateHandler) != null) {
            handler4.removeCallbacks(runnable);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(12);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.visibilityRunnable = anonymousClass1;
        Runnable runnable2 = this.visibilityRunnable;
        if (runnable2 != null && (handler3 = this.opticalUiUpdateHandler) != null) {
            handler3.postAtFrontOfQueue(runnable2);
        }
        Runnable runnable3 = this.talkToSurfaceFlingerRunable;
        if (runnable3 != null && (handler2 = this.opticalUiUpdateHandler) != null) {
            handler2.removeCallbacks(runnable3);
        }
        this.talkToSurfaceFlingerRunable = AnonymousClass5.INSTANCE;
        Runnable runnable4 = this.talkToSurfaceFlingerRunable;
        if (runnable4 != null && (handler = this.opticalUiUpdateHandler) != null) {
            handler.postDelayed(runnable4, 20L);
        }
        this.isTouchDownNow = false;
    }

    public final void hideFingerprintIconTemporarily(String str) {
        boolean z = this.showForEnroll;
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("hideFingerprintIconTemporarily for reason: ", str, " ShowForEnroll ", z, " mPendingHide "), this.pendingHide);
        if (this.pendingHide) {
            hideFingerprintIcon();
            setTpStatus(0);
        } else {
            if (this.isFingerprintIconShow || this.showForEnroll) {
                fpIconHide(2);
                setTpStatus(0);
            }
            this.hasHideIconByQs = true;
        }
        Handler handler = this.opticalUiUpdateHandler;
        if (handler != null) {
            handler.removeCallbacks(this.showFingerprintIconRunnable);
        }
        this.showFingerprintIconReason = null;
        this.showFingerprintIconDelayedCount = 0;
    }

    public final void hideUdfpsOverlay$1() {
        this.fpShowReason = -1;
        fpIconHide(0);
        if (this.keyguardUpdateMonitor.isFingerprintDetectionRunning() || !this.oplusBiometricAuthController.isFpClientStop() || !this.isTouchDownNow || AodData.getInstance(this.context).mAodIsInShow) {
            return;
        }
        KgdLogUtil.i(TAG, "hideUdfpsOverlay onFpTouchUp");
        IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
        if (iDreamPolicy != null) {
            iDreamPolicy.onFpTouchUp();
        }
    }

    public final void highlightControl(Context context, boolean z, String str) {
        Handler handler = this.workerHandler;
        if (handler != null) {
            RunnableC20231 runnableC20231 = new RunnableC20231(0);
            runnableC20231.this$0 = this;
            runnableC20231.$context = context;
            runnableC20231.$enable = z;
            runnableC20231.$reason = str;
            VarHandle.storeStoreFence();
            handler.post(runnableC20231);
        }
    }

    public final boolean isFingerprintIconReallyVisible() {
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
        if (onScreenFingerprintIcon == null || onScreenFingerprintIcon == null || onScreenFingerprintIcon.getVisibility() != 0) {
            return false;
        }
        OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.fpIcon;
        return (onScreenFingerprintIcon2 != null ? onScreenFingerprintIcon2.getDrawable() : null) != null;
    }

    public final boolean isHighlightEnable() {
        boolean z;
        OnScreenHighLightControl onScreenHighLightControl = this.highLightControl;
        if (onScreenHighLightControl == null) {
            return false;
        }
        synchronized (onScreenHighLightControl) {
            z = onScreenHighLightControl.isHighlightEnable;
        }
        return z;
    }

    public final boolean isInFingerViewArea(int i, int i2) {
        final int i3 = 0;
        if (this.fpIcon == null || this.imMobileDrawable == null) {
            KgdLogUtil.i(TAG, KgdLogUtil.LIMIT_TYPE_FINGERPRINT_UI_MECH, 8, false, new Function0() { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i3) {
                        case 0:
                            OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
                            return "not in finger area icon is null";
                        default:
                            OnScreenFingerprintUiMech.Companion companion2 = OnScreenFingerprintUiMech.Companion;
                            return "not in finger area unlock unable";
                    }
                }
            });
            return false;
        }
        final int i4 = 1;
        if (!FingerSwitchHelper.Companion.getInstance(this.context).isFingerprintUnlockEnable()) {
            KgdLogUtil.i(TAG, KgdLogUtil.LIMIT_TYPE_FINGERPRINT_UI_MECH, 8, false, new Function0() { // from class: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i4) {
                        case 0:
                            OnScreenFingerprintUiMech.Companion companion = OnScreenFingerprintUiMech.Companion;
                            return "not in finger area icon is null";
                        default:
                            OnScreenFingerprintUiMech.Companion companion2 = OnScreenFingerprintUiMech.Companion;
                            return "not in finger area unlock unable";
                    }
                }
            });
            return false;
        }
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        if (((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing) {
            if (!this.isShowFpWhenBouncer) {
                KgdLogUtil.w(TAG, "not in finger area in bouncer");
                return false;
            }
        } else if (keyguardStateController.getEx().isKeyguardFpSuppressed()) {
            KgdLogUtil.w(TAG, "not in finger area with suppress finger showing");
            return false;
        }
        if (this.keyguardUpdateMonitor.getUserCanSkipBouncer(KeyguardUpdateMonitor.getCurrentUser()) && !isFingerprintIconReallyVisible()) {
            KgdLogUtil.w(TAG, "not in finger area can skip bouncer");
            return false;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        if (!keyguardUpdateMonitor.mKeyguardShowing) {
            KgdLogUtil.w(TAG, "not in finger area user unlock now in launcher");
            return false;
        }
        if (!keyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            KgdLogUtil.w(TAG, "not in finger area isFingerprintDetectionRunning is false");
            return false;
        }
        Rect rect = new Rect();
        int[] iArr = (int[]) this.fpLocation.clone();
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
        if (onScreenFingerprintIcon != null) {
            int measuredWidth = onScreenFingerprintIcon.getMeasuredWidth();
            int measuredHeight = onScreenFingerprintIcon.getMeasuredHeight();
            Drawable drawable = this.imMobileDrawable;
            if (drawable != null) {
                float intrinsicWidth = drawable.getIntrinsicWidth();
                KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
                int zoomOut = (int) (keyguardFingerprintUtils.getZoomOut() * intrinsicWidth);
                int zoomOut2 = (int) (keyguardFingerprintUtils.getZoomOut() * drawable.getIntrinsicHeight());
                int i5 = iArr[0];
                if (i5 < 0) {
                    iArr[1] = Math.abs(i5) + iArr[1];
                    iArr[0] = 0;
                }
                int i6 = ((measuredWidth / 2) - (zoomOut / 2)) + iArr[0];
                rect.left = i6;
                int i7 = ((measuredHeight / 2) - (zoomOut2 / 2)) + iArr[1];
                rect.top = i7;
                rect.right = i6 + zoomOut;
                rect.bottom = i7 + zoomOut2;
                boolean zContains = rect.contains(i, i2);
                if (zContains) {
                    KgdLogUtil.i(TAG, "isInFingerViewArea");
                }
                return zContains;
            }
        }
        return false;
    }

    public final boolean isNotificationOverlayFingerPrint() {
        if (((ILockScreenExtStateController.ExtStateEvent) ((LockScreenNotificationExtStateManager) this.lockScreenNotificationExtStateManagerLazy.get()).getExtStateEvent().getValue()).getNewState() == 1) {
            return false;
        }
        float f = this.notificationDisplayTop;
        float f2 = this.notificationDisplayBottom;
        if (f == -1.0f || f2 == -1.0f || f2 <= f) {
            return false;
        }
        int[] iArr = new int[2];
        ImageView imageView = this.pressedIcon;
        if (imageView != null) {
            imageView.getLocationOnScreen(iArr);
        }
        float height = this.pressedIcon != null ? r8.getHeight() : 100.0f;
        if (height <= 0.0f) {
            return false;
        }
        float f3 = iArr[1];
        float f4 = height + f3;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("isNotificationOverlayFingerPrint top=", f, ", bottom=", f2, ", fpIconTop="), f3, ", fpIconBottom=", f4, "OnScreenFingerprintUiMech-->"));
        }
        return f3 < f2 && f4 > f;
    }

    public final boolean isPressAnimRunning() {
        OplusAnimationDrawable oplusAnimationDrawable = this.pressedAnimDrawable;
        if (oplusAnimationDrawable != null) {
            return oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning();
        }
        OplusAnimationDrawable oplusAnimationDrawable2 = this.pressedAnimDrawableTmp;
        return (oplusAnimationDrawable2 == null || oplusAnimationDrawable2 == null || !oplusAnimationDrawable2.isRunning()) ? false : true;
    }

    public final boolean isScreenOn() {
        ScreenLifecycle screenLifecycle = this.screenLifecycle;
        return screenLifecycle != null && screenLifecycle.getScreenState() == 2;
    }

    public final boolean isShowInScreenOff() {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
        return onScreenFpSwitchHelper != null && onScreenFpSwitchHelper.showInScreenOff;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadAnimDrawables() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.loadAnimDrawables():void");
    }

    public final Drawable loadDrawableFromBitmap(Resources resources, int i) throws Resources.NotFoundException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = false;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, i, options);
        if (bitmapDecodeResource != null) {
            return new BitmapDrawable(resources, bitmapDecodeResource);
        }
        Drawable drawable = resources.getDrawable(i, null);
        drawable.getClass();
        return drawable;
    }

    public final void notifyFpVisibilityChange(boolean z) {
        Iterator<OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener> it = this.visibilityListeners.iterator();
        while (it.hasNext()) {
            OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener next = it.next();
            if (next != null) {
                next.onFingerprintVisibilityChange(z);
            }
        }
    }

    public final void notifyHideAodIcon() {
        Handler handler;
        OplusAnimationDrawable oplusAnimationDrawable;
        Handler handler2;
        if (this.fpIcon == null || this.showInAOD == 1) {
            KgdLogUtil.w(TAG, "no need to hide : fpIcon is null or not showing");
            return;
        }
        if (this.onDreamingStart) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
            if (onScreenFpSwitchHelper == null || !onScreenFpSwitchHelper.showInScreenOff) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (!KeyguardFeatureOption.isFpBlindUnlockEnabled) {
                    return;
                }
            }
            Runnable runnable = this.realHideRunnable;
            if (runnable != null && (handler2 = this.opticalUiUpdateHandler) != null) {
                handler2.removeCallbacks(runnable);
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(11);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.realHideRunnable = anonymousClass1;
            OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.switchHelper;
            long fadeOutAnimTime = (onScreenFpSwitchHelper2 == null || !onScreenFpSwitchHelper2.isCustomFpIcon) ? KeyguardFingerprintUtils.INSTANCE.getFadeOutAnimTime() : 500L;
            if (isFingerprintIconReallyVisible()) {
                AODDisplayUtil.getInstance(this.context).requestScreenState((View) this.fpIcon, 3, true);
                AODDisplayUtil.getInstance(this.context).requestScreenState(1, (int) fadeOutAnimTime, "FP-FadeOut");
            }
            AodFeatureOption.INSTANCE.getClass();
            if (!AodFeatureOption.isSupportRamLessAod() && ((oplusAnimationDrawable = this.pressedAnimDrawable) == null || !oplusAnimationDrawable.isRunning())) {
                OnScreenFpSwitchHelper onScreenFpSwitchHelper3 = this.switchHelper;
                AODDisplayUtil.getInstance(this.context).acquireWakeLockInWorkThread(7, (onScreenFpSwitchHelper3 == null || !onScreenFpSwitchHelper3.isCustomFpIcon) ? 500 + KeyguardFingerprintUtils.INSTANCE.getFadeOutAnimTime() : 1000L);
                OnScreenFpSwitchHelper onScreenFpSwitchHelper4 = this.switchHelper;
                if (onScreenFpSwitchHelper4 == null || !onScreenFpSwitchHelper4.isCustomFpIcon) {
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(23);
                    anonymousClass12.this$0 = this;
                    VarHandle.storeStoreFence();
                    KeyguardFingerprintUtils.updateOpticalUI(anonymousClass12);
                } else {
                    OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
                    if (onScreenFingerprintIcon != null) {
                        onScreenFingerprintIcon.startAnimation(this.fadeOutAlphaAnimation);
                    }
                }
            }
            Runnable runnable2 = this.realHideRunnable;
            if (runnable2 == null || (handler = this.opticalUiUpdateHandler) == null) {
                return;
            }
            handler.postDelayed(runnable2, fadeOutAnimTime);
        }
    }

    public final void notifyHighlightVisibleUpdate(boolean z) {
        ImageView imageView;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isDisableAppDimLayer() || (imageView = this.dimLayer) == null) {
            return;
        }
        imageView.setVisibility(z ? 0 : 8);
    }

    public final void notifyShowAodIcon() {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper;
        OnScreenFpSwitchHelper onScreenFpSwitchHelper2;
        if (this.fpIcon == null || (this.showInAOD == 0 && !this.fadeOutFlag && ((onScreenFpSwitchHelper2 = this.switchHelper) == null || !onScreenFpSwitchHelper2.continueUsingFp))) {
            KgdLogUtil.w(TAG, "no need to show : fpIcon is showing");
            return;
        }
        if (this.onDreamingStart && (onScreenFpSwitchHelper = this.switchHelper) != null && onScreenFpSwitchHelper.showInScreenOff) {
            KgdLogUtil.i(TAG, "show");
            cancelRealHideRunnable();
            stopFadeOutAnimation();
            setVisibilityInAOD(0);
        }
    }

    public final void onFpTouch(boolean z) {
        Handler handler;
        synchronized (this) {
            try {
                if (this.isFingerprintIconShow) {
                    if (this.fpIcon == null) {
                        return;
                    }
                    if (this.isTouchDownNow != z) {
                        KgdLogUtil.i(TAG, "touchEvent isDown " + z);
                        this.isTouchDownNow = z;
                        Runnable runnable = this.touchRunnable;
                        if (runnable != null && (handler = this.opticalUiUpdateHandler) != null) {
                            handler.removeCallbacks(runnable);
                        }
                        int i = 2;
                        if (!FINGERPRINT_BLOCK_POLICY_ENABLED && this.isTouchDownNow) {
                            int deviceDisplayState = AODDisplayUtil.getInstance(this.context).getDeviceDisplayState();
                            KgdLogUtil.i(TAG, "requestDisplayPower() in touchdown, deviceDisplayState:" + deviceDisplayState + ",  shouldResetDisplayPowerOnAuthFailure:" + shouldResetDisplayPowerOnAuthFailure.get());
                            if (this.onDreamingStart && AODDisplayUtil.getInstance(this.context).isDreaming() && deviceDisplayState != 2) {
                                OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(0);
                                onScreenFingerprintUiMech$touchEvent$2.this$0 = this;
                                VarHandle.storeStoreFence();
                                KeyguardFingerprintUtils.runOnWorkThread(onScreenFingerprintUiMech$touchEvent$2);
                            }
                        }
                        OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$22 = new OnScreenFingerprintUiMech$touchEvent$2(i);
                        onScreenFingerprintUiMech$touchEvent$22.this$0 = this;
                        VarHandle.storeStoreFence();
                        this.touchRunnable = onScreenFingerprintUiMech$touchEvent$22;
                        Handler handler2 = this.opticalUiUpdateHandler;
                        if (handler2 != null) {
                            handler2.post(onScreenFingerprintUiMech$touchEvent$22);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onKeyguardExitFinished(Context context) {
        if (this.fpIcon == null || this.pressedIcon == null || this.fpShowReason != 5 || this.keyguardUpdateMonitor.mKeyguardShowing || !this.isServiceRequest) {
            return;
        }
        updateHighlightState(context, "auth other before keyguard exit finished");
    }

    public final void removeFpSizeCallback(OplusBiometricAuthControllerEx.IFpSizeCallback iFpSizeCallback) {
        if (this.fpSizeCallback.contains(iFpSizeCallback)) {
            this.fpSizeCallback.remove(iFpSizeCallback);
        }
    }

    public final void removeVisibilityListener(OplusBiometricAuthControllerEx.OnFingerprintVisibilityListener onFingerprintVisibilityListener) {
        this.visibilityListeners.remove(onFingerprintVisibilityListener);
    }

    public final void restoreIconDrawable(boolean z) {
        if (!this.isTouchDownNow || this.showForEnroll) {
            OnScreenFingerprintUiMech$updateFpIconAlpha$1 onScreenFingerprintUiMech$updateFpIconAlpha$1 = new OnScreenFingerprintUiMech$updateFpIconAlpha$1(1);
            onScreenFingerprintUiMech$updateFpIconAlpha$1.this$0 = this;
            onScreenFingerprintUiMech$updateFpIconAlpha$1.$focus = z;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$updateFpIconAlpha$1);
        }
    }

    public final void saveFpIconLog(String str) {
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
        if (onScreenFingerprintIcon != null) {
            onScreenFingerprintIcon.saveLog(str);
        }
    }

    public final void setFingerprintIconShow(boolean z) {
        this.isFingerprintIconShow = z;
    }

    public final void setFingerprintTouchListener(OplusBiometricAuthControllerEx.IFingerprintTouchListener iFingerprintTouchListener) {
    }

    public final void setFpAlphaSpringAnimation(COUISpringAnimation cOUISpringAnimation) {
        this.fpAlphaSpringAnimation = cOUISpringAnimation;
    }

    public final void setIsOverlayReplacingValue(int i) {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
        if (onScreenFpSwitchHelper != null) {
            onScreenFpSwitchHelper.setIsOverlayReplacingValue(i);
        }
    }

    public final void setNeedDoFadeInAnimation(boolean z) {
        this.needDoFadeInAnimation = z;
    }

    public final void setOnDozeState(boolean z) {
        this.onDozeState = z;
    }

    public final void setOnDreamingStart(boolean z) {
        this.onDreamingStart = z;
    }

    public final void setOverlayUtils(OnScreenFingerOverlayUtils onScreenFingerOverlayUtils) {
        this.overlayUtils = onScreenFingerOverlayUtils;
    }

    public final void setShowFpWhenBouncer(boolean z) {
        this.isShowFpWhenBouncer = z;
    }

    public final void setTouchDownNow(boolean z) {
        this.isTouchDownNow = z;
    }

    public final void setVisibilityInAOD(int i) {
        synchronized (this) {
            try {
                this.showInAOD = i;
                KgdLogUtil.i(TAG, "setVisibilityInAOD state=" + i);
                if (i == 0) {
                    if (this.keyguardUpdateMonitor.isFingerprintDetectionRunning() && !this.oplusBiometricAuthController.isFpClientStop()) {
                        restoreIconDrawable(false);
                    } else if (!isPressAnimRunning()) {
                        restoreIconDrawable(true);
                    }
                } else if (!this.isTouchDownNow) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(18);
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void showFingerprintIconAnimation(boolean z) {
        OnScreenFingerprintUiMech$updateFpIconAlpha$1 onScreenFingerprintUiMech$updateFpIconAlpha$1 = new OnScreenFingerprintUiMech$updateFpIconAlpha$1(2);
        onScreenFingerprintUiMech$updateFpIconAlpha$1.this$0 = this;
        onScreenFingerprintUiMech$updateFpIconAlpha$1.$focus = z;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$updateFpIconAlpha$1);
    }

    public final void showFingerprintIconTemporarily(String str) {
        int i;
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        if (companion.isSwitchUserDialogShow(this.context)) {
            return;
        }
        this.showFingerprintIconReason = str;
        Handler handler = this.opticalUiUpdateHandler;
        if (handler != null) {
            handler.removeCallbacks(this.showFingerprintIconRunnable);
        }
        if (companion.isDarkModeAnimPlaying(this.context) && (i = this.showFingerprintIconDelayedCount) <= 10) {
            OplusLockIconView$$ExternalSyntheticOutline0.m(i, "showFingerprintIconTemporarily postDelayed,isDarkModeAnimPlaying,delayedCount:", TAG);
            Handler handler2 = this.opticalUiUpdateHandler;
            if (handler2 != null) {
                handler2.postDelayed(this.showFingerprintIconRunnable, 300L);
                return;
            }
            return;
        }
        if (this.hasHideIconByQs) {
            this.hasHideIconByQs = false;
            KgdLogUtil.i(TAG, "showFingerprintIconTemporarily for reason: " + str + " fpShowReason: " + this.fpShowReason);
            if (this.fpShowReason != -1) {
                int i2 = this.fpShowReason;
                boolean z = true;
                if (i2 != 0 && i2 != 1 && i2 != 2) {
                    z = false;
                }
                fpIconShow(101, z);
            }
        }
        Handler handler3 = this.opticalUiUpdateHandler;
        if (handler3 != null) {
            handler3.removeCallbacks(this.showFingerprintIconRunnable);
        }
        this.showFingerprintIconReason = null;
        this.showFingerprintIconDelayedCount = 0;
    }

    public final void startToAnimInDream() {
        OnScreenFpSwitchHelper onScreenFpSwitchHelper;
        OnScreenFpSwitchHelper onScreenFpSwitchHelper2;
        if (AodManager.getInstance(this.context).isPortrait()) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper3 = this.switchHelper;
            if (onScreenFpSwitchHelper3 == null || !onScreenFpSwitchHelper3.showInScreenOff) {
                KeyguardFeatureOption.INSTANCE.getClass();
                if (!KeyguardFeatureOption.isFpBlindUnlockEnabled) {
                    return;
                }
            }
            int dreamingDelay = KeyguardFingerprintUtils.getDreamingDelay(this.context);
            OplusLockIconView$$ExternalSyntheticOutline0.m(dreamingDelay, "startToAnimInDream,delay:", TAG);
            this.onDreamingStart = true;
            this.needDoFadeInAnimation = !AODDisplayUtil.getInstance(this.context).isPanoramicProcessType() || ((onScreenFpSwitchHelper2 = this.switchHelper) != null && onScreenFpSwitchHelper2.isCustomFpIcon) || getFadeInAnimState();
            if (dreamingDelay <= 0 || (onScreenFpSwitchHelper = this.switchHelper) == null || !onScreenFpSwitchHelper.showInScreenOff) {
                this.dreamingRunnable.run();
                return;
            }
            OnScreenBrightnessUtils.Companion.getInstance(this.context).updateFingerprintIconAlpha();
            Handler handler = this.opticalUiUpdateHandler;
            if (handler != null) {
                handler.postDelayed(this.dreamingRunnable, dreamingDelay);
            }
        }
    }

    public final void stopFadeOutAnimation() {
        OplusAnimationDrawable oplusAnimationDrawable = this.fadeOutAnimDrawable;
        if (oplusAnimationDrawable == null || oplusAnimationDrawable == null || !oplusAnimationDrawable.isRunning()) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(27);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
    }

    public final void stopOpticalAnimation() {
        OplusAnimationDrawable oplusAnimationDrawable = this.fadeInAnimDrawable;
        if (oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(26);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
        }
        stopFadeOutAnimation();
    }

    public final void stopPressedAnimation() {
        this.fadeOutFlag = false;
        OplusAnimationDrawable oplusAnimationDrawable = this.pressedAnimDrawable;
        if (oplusAnimationDrawable != null && oplusAnimationDrawable != null && oplusAnimationDrawable.isRunning()) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(28);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(anonymousClass1);
        }
        OplusAnimationDrawable oplusAnimationDrawable2 = this.pressedAnimDrawableTmp;
        if (oplusAnimationDrawable2 == null || oplusAnimationDrawable2 == null || !oplusAnimationDrawable2.isRunning()) {
            return;
        }
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(29);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.updateOpticalUI(anonymousClass12);
    }

    public final void updateDisplayIRISAndColorMode(Context context, boolean z, String str) {
        Handler handler = this.workerHandler;
        if (handler != null) {
            RunnableC20231 runnableC20231 = new RunnableC20231(1);
            runnableC20231.this$0 = this;
            runnableC20231.$context = context;
            runnableC20231.$enable = z;
            runnableC20231.$reason = str;
            VarHandle.storeStoreFence();
            handler.post(runnableC20231);
        }
    }

    public final void updateFingerIconOrientation(boolean z) {
        FrameLayout frameLayout = this.fpIconLayout;
        if (frameLayout == null || this.pressedIcon == null) {
            return;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        int i = (!keyguardUpdateMonitor.mKeyguardShowing || keyguardUpdateMonitor.mKeyguardGoingAway || ((KeyguardStateControllerImpl) this.keyguardStateController).mOccluded) ? 1 : -1;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            if (layoutParams2.screenOrientation != i || z) {
                layoutParams2.screenOrientation = i;
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.updateViewLayout(this.fpIconLayout, layoutParams);
                }
            }
        }
        ImageView imageView = this.pressedIcon;
        ViewGroup.LayoutParams layoutParams3 = imageView != null ? imageView.getLayoutParams() : null;
        if (layoutParams3 instanceof WindowManager.LayoutParams) {
            WindowManager.LayoutParams layoutParams4 = (WindowManager.LayoutParams) layoutParams3;
            if (layoutParams4.screenOrientation != i) {
                layoutParams4.screenOrientation = i;
                WindowManager windowManager2 = this.windowManager;
                if (windowManager2 != null) {
                    windowManager2.updateViewLayout(this.pressedIcon, layoutParams3);
                }
            }
        }
    }

    public final void updateFpColor(int i) {
        OnScreenFingerOverlayUtils onScreenFingerOverlayUtils;
        FlavorOneFeatureOption.INSTANCE.getClass();
        boolean zIsFlavorOneDevice = FlavorOneFeatureOption.isFlavorOneDevice();
        OnScreenFpSwitchHelper onScreenFpSwitchHelper = this.switchHelper;
        if (zIsFlavorOneDevice) {
            if (onScreenFpSwitchHelper != null && onScreenFpSwitchHelper.isCustomFpIcon && !Intrinsics.areEqual(onScreenFpSwitchHelper.isCustomSystemFpIcon(), Boolean.TRUE)) {
                OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$2 = new OnScreenFingerprintUiMech$touchEvent$2(3);
                onScreenFingerprintUiMech$touchEvent$2.this$0 = this;
                VarHandle.storeStoreFence();
                KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$touchEvent$2);
                return;
            }
        } else if (onScreenFpSwitchHelper != null && onScreenFpSwitchHelper.isCustomFpIcon && !Intrinsics.areEqual(onScreenFpSwitchHelper.isCustomCharFpIcon(), Boolean.TRUE)) {
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$22 = new OnScreenFingerprintUiMech$touchEvent$2(4);
            onScreenFingerprintUiMech$touchEvent$22.this$0 = this;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$touchEvent$22);
            return;
        }
        if (i == -16777216) {
            i = -13421773;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        if (this.imMobileDrawable != null) {
            OnScreenFpSwitchHelper onScreenFpSwitchHelper2 = this.switchHelper;
            if ((onScreenFpSwitchHelper2 == null || !onScreenFpSwitchHelper2.isCustomFpIcon) && (onScreenFingerOverlayUtils = this.overlayUtils) != null && onScreenFingerOverlayUtils.isSupportDarkRes()) {
                OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$23 = new OnScreenFingerprintUiMech$touchEvent$2(5);
                onScreenFingerprintUiMech$touchEvent$23.this$0 = this;
                VarHandle.storeStoreFence();
                KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$touchEvent$23);
            } else {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(0);
                anonymousClass3.this$0 = this;
                anonymousClass3.$filter = porterDuffColorFilter;
                VarHandle.storeStoreFence();
                KeyguardFingerprintUtils.updateOpticalUI(anonymousClass3);
            }
        }
        OnScreenFingerOverlayUtils onScreenFingerOverlayUtils2 = this.overlayUtils;
        if (onScreenFingerOverlayUtils2 == null || !onScreenFingerOverlayUtils2.isSupportDarkRes()) {
            OplusAnimationDrawable oplusAnimationDrawable = this.fadeInAnimDrawable;
            if (oplusAnimationDrawable != null) {
                oplusAnimationDrawable.setColorFilter(porterDuffColorFilter);
            }
            OplusAnimationDrawable oplusAnimationDrawable2 = this.fadeOutAnimDrawable;
            if (oplusAnimationDrawable2 != null) {
                oplusAnimationDrawable2.setColorFilter(porterDuffColorFilter);
            }
        } else {
            OplusAnimationDrawable oplusAnimationDrawable3 = this.fadeInAnimDrawable;
            if (oplusAnimationDrawable3 != null) {
                oplusAnimationDrawable3.clearColorFilter();
            }
            OplusAnimationDrawable oplusAnimationDrawable4 = this.fadeOutAnimDrawable;
            if (oplusAnimationDrawable4 != null) {
                oplusAnimationDrawable4.clearColorFilter();
            }
        }
        if (this.fpIcon != null) {
            OnScreenFingerprintUiMech$touchEvent$2 onScreenFingerprintUiMech$touchEvent$24 = new OnScreenFingerprintUiMech$touchEvent$2(6);
            onScreenFingerprintUiMech$touchEvent$24.this$0 = this;
            VarHandle.storeStoreFence();
            KeyguardFingerprintUtils.updateOpticalUI(onScreenFingerprintUiMech$touchEvent$24);
        }
    }

    public final synchronized void updateFpColorForWhiteBackground() {
        if (this.fpIcon != null) {
            updateFpColor(this.fpColorForOtherAppNoDimLayer);
            this.currentFpIconColor = this.fpColorForOtherAppNoDimLayer;
        }
    }

    public final void updateFpIconAlphaDelay() {
        Handler handler;
        Handler handler2 = this.opticalUiUpdateHandler;
        if (handler2 != null && handler2.hasCallbacks(this.updateFpIconAlphaRunnable) && (handler = this.opticalUiUpdateHandler) != null) {
            handler.removeCallbacks(this.updateFpIconAlphaRunnable);
        }
        Handler handler3 = this.opticalUiUpdateHandler;
        if (handler3 != null) {
            handler3.postDelayed(this.updateFpIconAlphaRunnable, 3000L);
        }
    }

    public final void updateFpIconAlphaRunnable() {
        Handler handler;
        Handler handler2 = this.opticalUiUpdateHandler;
        if ((handler2 == null || !handler2.hasCallbacks(this.updateFpIconAlphaRunnable)) && (handler = this.opticalUiUpdateHandler) != null) {
            handler.post(this.updateFpIconAlphaRunnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateFpIconColor() {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.OnScreenFingerprintUiMech.updateFpIconColor():void");
    }

    public final void updateFpIconSize() {
        if (this.fpIconLayout == null) {
            return;
        }
        KgdLogUtil.i(TAG, "updateFpIconSize");
        KeyguardFingerprintUtils.calculateFpIconSizeParams(this.context);
        KeyguardFingerprintUtils keyguardFingerprintUtils = KeyguardFingerprintUtils.INSTANCE;
        float zoomOut = keyguardFingerprintUtils.getZoomOut();
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.fpIcon;
        if (onScreenFingerprintIcon != null) {
            onScreenFingerprintIcon.setScaleX(zoomOut);
        }
        OnScreenFingerprintIcon onScreenFingerprintIcon2 = this.fpIcon;
        if (onScreenFingerprintIcon2 != null) {
            onScreenFingerprintIcon2.setScaleY(zoomOut);
        }
        OnScreenFingerprintIcon onScreenFingerprintIcon3 = this.fpIcon;
        if (onScreenFingerprintIcon3 != null) {
            onScreenFingerprintIcon3.setScaleType(ImageView.ScaleType.CENTER);
        }
        ImageView imageView = this.fpIconShadow;
        if (imageView != null) {
            imageView.setScaleX(zoomOut);
        }
        ImageView imageView2 = this.fpIconShadow;
        if (imageView2 != null) {
            imageView2.setScaleY(zoomOut);
        }
        ImageView imageView3 = this.fpIconShadow;
        if (imageView3 != null) {
            imageView3.setScaleType(ImageView.ScaleType.CENTER);
        }
        ImageView imageView4 = this.fpIconShadowOther;
        if (imageView4 != null) {
            imageView4.setScaleX(zoomOut);
        }
        ImageView imageView5 = this.fpIconShadowOther;
        if (imageView5 != null) {
            imageView5.setScaleY(zoomOut);
        }
        ImageView imageView6 = this.fpIconShadowOther;
        if (imageView6 != null) {
            imageView6.setScaleType(ImageView.ScaleType.CENTER);
        }
        int iconMarginBottom = keyguardFingerprintUtils.getIconMarginBottom();
        FrameLayout frameLayout = this.fpIconLayout;
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        if (layoutParams instanceof WindowManager.LayoutParams) {
            int animIconSize = keyguardFingerprintUtils.getAnimIconSize();
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.width = animIconSize;
            layoutParams2.height = animIconSize;
            layoutParams2.y = iconMarginBottom - (animIconSize / 2);
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.updateViewLayout(this.fpIconLayout, layoutParams);
            }
        }
        ImageView imageView7 = this.pressedIcon;
        ViewGroup.LayoutParams layoutParams3 = imageView7 != null ? imageView7.getLayoutParams() : null;
        if (layoutParams3 instanceof WindowManager.LayoutParams) {
            int pressedIconSize = keyguardFingerprintUtils.getPressedIconSize();
            WindowManager.LayoutParams layoutParams4 = (WindowManager.LayoutParams) layoutParams3;
            layoutParams4.width = pressedIconSize;
            layoutParams4.height = pressedIconSize;
            layoutParams4.y = iconMarginBottom - (pressedIconSize / 2);
            WindowManager windowManager2 = this.windowManager;
            if (windowManager2 != null) {
                windowManager2.updateViewLayout(this.pressedIcon, layoutParams3);
            }
        }
        Iterator<OplusBiometricAuthControllerEx.IFpSizeCallback> it = this.fpSizeCallback.iterator();
        while (it.hasNext()) {
            OplusBiometricAuthControllerEx.IFpSizeCallback next = it.next();
            if (next != null) {
                QuickLaunchManager quickLaunchManager = (QuickLaunchManager) next;
                QuickLaunchManager$$ExternalSyntheticLambda0 quickLaunchManager$$ExternalSyntheticLambda0 = new QuickLaunchManager$$ExternalSyntheticLambda0(0);
                quickLaunchManager$$ExternalSyntheticLambda0.f$0 = quickLaunchManager;
                VarHandle.storeStoreFence();
                quickLaunchManager.runOnUIThread(quickLaunchManager$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void updateHighlightState(Context context, String str) {
        Handler handler = this.workerHandler;
        if (handler != null) {
            RunnableC20241 runnableC20241 = new RunnableC20241();
            runnableC20241.this$0 = this;
            runnableC20241.$context = context;
            runnableC20241.$reason = str;
            VarHandle.storeStoreFence();
            handler.post(runnableC20241);
        }
    }

    public final void updateIsShowFpWhenBouncer(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("updateIsShowFpWhenBouncer(), isShow=", TAG, z);
        if (!z || ((KeyguardStateControllerImpl) this.keyguardStateController).mPrimaryBouncerShowing) {
            this.isShowFpWhenBouncer = z;
            updateFpIconAlpha$default(this);
        } else {
            KgdLogUtil.w(TAG, "isShow true but bouncer not showing");
            this.isShowFpWhenBouncer = false;
        }
    }
}
