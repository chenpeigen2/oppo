package com.oplus.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.util.MathUtils;
import android.util.Pair;
import android.view.Choreographer;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.internal.graphics.ColorUtils;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.shared.model.ScrimAlpha;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.platformblur.PlatformBlurManager;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.scrim.ScrimViewEx;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.PanelType;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.ScrimState;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.scene.PanoramicAodGestureController;
import com.oplus.systemui.blur.GaussBlurUtils;
import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.blur.ViewBlurManager;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.scrim.NotificationBarDrawable;
import com.oplus.systemui.wallpaperblur.WallpaperBlurDrawable;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.BlurMixConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.screenshot.OplusScreenshotHelper;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.feature.NotificationFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.NotifiAndQsPlatformBlurExKt;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScrimControllerExImp extends ScrimControllerEx implements IObserverListener, ConfigurationController.ConfigurationListener {
    private static final String TAG = "ScrimControllerExImp";
    public static StaticBlurManager frontScrimBlurManager;
    public static StaticBlurManager notifiAndQsBlurManager;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final ScrimControllerExImp$deviceStateListener$1 deviceStateListener;
    public boolean hasHandleUnlockState;
    private final ScrimControllerExImp$hiddenBouncerBlurCallback$1 hiddenBouncerBlurCallback;
    public boolean hiddenBouncerBlurCallbackRegistered;
    public boolean hiddenBouncerBlurCheckPending;
    private final Lazy immersiveCardControl;
    private final kotlin.Lazy isBAnimEnableBouncerWallpaperBlur$delegate;
    public boolean isEditMode;
    public boolean isEnteringBouncer;
    public boolean isStartUnlockHintAnimationRunning;
    private final Lazy keyguardStateController;
    private final Lazy keyguardViewMediator;
    private final Lazy kgdTransitionAnimationController;
    private final LogBuffer logBuffer;
    private final Lazy notificationShadeWindowViewControllerLazy;
    private final ScrimControllerExImp$olockStateCallback$1 olockStateCallback;
    private final Lazy oplusKgdMaskInteractor;
    private final OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionController;
    private final PanelAnimationEx panelAnimationEx;
    private final Lazy panelViewControllerLazy;
    private final Lazy platformBlurManager;
    public boolean runnerUnlock;
    private final Lazy screenOffAnimationController;
    public float scrimBehindAlphaForCustomBlur;
    private final Lazy scrimBlurStateUtils;
    private final ScrimGlobalThemeTransitionHelper scrimTransitionHelper;
    private final Lazy separateNotificationAndQSEx;
    private final SysuiStatusBarStateController statusBarStateController;
    private final Lazy switchUserUtilLazy;
    private final ViewBlurManager viewBlurManager;
    private final Lazy wallpaperBlurManager;
    public static final Companion Companion = new Companion();
    public static boolean isBouncerPlatformBlurAllEnabled = SystemProperties.getBoolean("debug.lockscreen.blur.all.platform", true);
    public final boolean oplusLogic = true;
    public float scrimAlpha = -1.0f;
    public float lastCustomBlurRatio = -1.0f;
    private ScrimControllerEx.PanelScrimParams qsPanelScrimParams = new ScrimControllerEx.PanelScrimParams(PanelType.QS_PANEL, 0.0f, 0);
    private ScrimControllerEx.PanelScrimParams notificationPanelScrimParams = new ScrimControllerEx.PanelScrimParams(PanelType.NOTIFICATION_PANEL, 0.0f, 0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimControllerExImp$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Dumpable {
        public /* synthetic */ ScrimControllerExImp this$0;

        @Override // com.android.systemui.Dumpable
        public final void dump(PrintWriter printWriter, String[] strArr) {
            this.this$0.getLogBuffer().dump(printWriter, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StaticBlurManager getNotifiAndQsBlurManager(Context context) {
            if (ScrimControllerExImp.notifiAndQsBlurManager == null) {
                synchronized (StaticBlurManager.Companion) {
                    if (ScrimControllerExImp.notifiAndQsBlurManager == null) {
                        ScrimControllerExImp.notifiAndQsBlurManager = new StaticBlurManager(context.getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540));
                    }
                }
            }
            StaticBlurManager staticBlurManager = ScrimControllerExImp.notifiAndQsBlurManager;
            if (staticBlurManager == null) {
                return null;
            }
            return staticBlurManager;
        }

        public final StaticBlurManager getPwdPanelScrimBlurManager(Context context) {
            if (ScrimControllerExImp.frontScrimBlurManager == null) {
                synchronized (StaticBlurManager.Companion) {
                    if (ScrimControllerExImp.frontScrimBlurManager == null) {
                        ScrimControllerExImp.frontScrimBlurManager = new StaticBlurManager(context.getApplicationContext(), new StaticBlurManager.StaticBlurParams(0.05f, 540));
                    }
                }
            }
            StaticBlurManager staticBlurManager = ScrimControllerExImp.frontScrimBlurManager;
            if (staticBlurManager == null) {
                return null;
            }
            return staticBlurManager;
        }

        public final void setBouncerPlatformBlurAllEnabled(boolean z) {
            ScrimControllerExImp.isBouncerPlatformBlurAllEnabled = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimControllerExImp$bindController$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22801 extends SuspendLambda implements Function2 {
        int label;

        public C22801(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScrimControllerExImp.this.new C22801(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22801) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScrimControllerExImp scrimControllerExImp = ScrimControllerExImp.this;
                this.label = 1;
                if (ScrimControllerExImp.access$collectUseMotionBlur(scrimControllerExImp, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimControllerExImp$doBrightnessFade$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ float $alphaEnd;
        public /* synthetic */ float $alphaStart;
        public /* synthetic */ ValueAnimator $anim;
        public /* synthetic */ float $fractionEnd;
        public /* synthetic */ float $fractionStart;
        public /* synthetic */ int $initialScrimTint;
        public /* synthetic */ ScrimView $scrim;
        public /* synthetic */ boolean $syncBlurFraction;
        public /* synthetic */ ScrimControllerExImp this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fLerp = MathUtils.lerp(this.$alphaStart, this.$alphaEnd, fFloatValue);
            ScrimControllerExImp scrimControllerExImp = this.this$0;
            Companion companion = ScrimControllerExImp.Companion;
            this.this$0.getScrimController().updateScrimColor(this.$scrim, this.$initialScrimTint, ScrimControllerExImp.isNeedScrimFade(this.this$0.getScrimController().getPanelExpansionFraction(), scrimControllerExImp.getScrimController().getQsBottomVisible()) ? MathUtils.constrain(fLerp, 0.0f, 1.0f) : 0.0f);
            if (this.$scrim == this.this$0.getScrimController().getScrimBehind()) {
                NotificationFeatureOption.INSTANCE.getClass();
                if (!NotificationFeatureOption.isPanViewBlurDisabled) {
                    float fConstrain = ScrimControllerExImp.isNeedScrimFade(this.this$0.getScrimController().getPanelExpansionFraction(), this.this$0.getScrimController().getQsBottomVisible()) ? MathUtils.constrain(MathUtils.lerp(this.$fractionStart, this.$fractionEnd, fFloatValue), 0.0f, 1.0f) : 0.0f;
                    this.$scrim.getExt().setScaleAmount(fConstrain, "doBrightnessFade");
                    this.$scrim.getExt().setBlurAmount(fConstrain, "doBrightnessFade");
                    if (this.$syncBlurFraction) {
                        if (((OplusSeparateNotificationAndQSEx) this.this$0.separateNotificationAndQSEx.get()).isBlurFractionAnimationRunning()) {
                            LogUtil.i$default(LogUtil.TAG_STATUSBAR, ScrimControllerExImp.TAG, "blurFraction anim running, cancel brightness fade", null, 8);
                            this.this$0.cancelBrightnessFadeAnimation("isBlurFractionAnimationRunning");
                            this.$anim.cancel();
                            return;
                        }
                        ((OplusSeparateNotificationAndQSEx) this.this$0.separateNotificationAndQSEx.get()).syncBlurFractionFromExternal(fConstrain);
                    }
                }
            }
            if (ScrimControllerExImp.isNeedScrimFade(this.this$0.getScrimController().getPanelExpansionFraction(), this.this$0.getScrimController().getQsBottomVisible())) {
                return;
            }
            this.$anim.cancel();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimControllerExImp$handleGaussBlur$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 implements Choreographer.FrameCallback {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $scrimFrontProxy;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            switch (this.$r8$classId) {
                case 0:
                    ViewBlurProxy viewBlurProxy = (ViewBlurProxy) this.$scrimFrontProxy;
                    if (viewBlurProxy != null) {
                        viewBlurProxy.setNeedSyncWindowBlur(false);
                        break;
                    }
                    break;
                case 1:
                    ((ScrimControllerExImp$handleGaussBlur$runnable$1) this.$scrimFrontProxy).run();
                    break;
                default:
                    ScrimControllerExImp scrimControllerExImp = (ScrimControllerExImp) this.$scrimFrontProxy;
                    scrimControllerExImp.hiddenBouncerBlurCheckPending = false;
                    KeyguardStateController keyguardStateController = (KeyguardStateController) scrimControllerExImp.keyguardStateController.get();
                    if (((ScrimControllerExImp) this.$scrimFrontProxy).getScrimController().getState() == ScrimState.BOUNCER_SCRIMMED && ((KeyguardStateControllerImpl) keyguardStateController).mShowing) {
                        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
                        if (keyguardStateControllerImpl.mOccluded && !keyguardStateControllerImpl.mPrimaryBouncerShowing && !((ScrimControllerExImp) this.$scrimFrontProxy).getScrimController().mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit() && !keyguardStateControllerImpl.mKeyguardGoingAway && !keyguardStateControllerImpl.mKeyguardFadingAway && !((KeyguardViewMediator) ((ScrimControllerExImp) this.$scrimFrontProxy).keyguardViewMediator.get()).mHideAnimationRunning && !((KeyguardViewMediator) ((ScrimControllerExImp) this.$scrimFrontProxy).keyguardViewMediator.get()).mWakeAndUnlocking && !((ScrimControllerExImp) this.$scrimFrontProxy).getScrimController().mOccludeAnimationPlaying && !keyguardStateController.getEx().isUnOccludeAnimation() && !((ScrimBlurStateUtilsExImpl) ((ScrimControllerExImp) this.$scrimFrontProxy).scrimBlurStateUtils.get()).getFrontScrimBlurAnimRunning() && !((OplusSwitchUserUtil) ((ScrimControllerExImp) this.$scrimFrontProxy).switchUserUtilLazy.get()).mMultiUserBeginSwitch) {
                            if (((ScrimBlurStateUtilsExImpl) ((ScrimControllerExImp) this.$scrimFrontProxy).scrimBlurStateUtils.get()).getCurrentFrontBlurAmount() > 0.0f || ((ScrimControllerExImp) this.$scrimFrontProxy).getScrimController().getScrimInFront().getViewAlpha() > 0.0f) {
                                ((ScrimControllerExImp) this.$scrimFrontProxy).clearFrontScrimWhenUnlock("clearFrontScrimWhenUnlock-hiddenBouncerOccluded");
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public ScrimControllerExImp(Context context, SysuiColorExtractor sysuiColorExtractor, ViewBlurManager viewBlurManager, Lazy lazy, Lazy lazy2, PanelAnimationEx panelAnimationEx, SysuiStatusBarStateController sysuiStatusBarStateController, ConfigurationController configurationController, LogBuffer logBuffer, DumpManager dumpManager, Lazy lazy3, Lazy lazy4, CoroutineScope coroutineScope, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx, Lazy lazy5, Lazy lazy6, Lazy lazy7, ScrimGlobalThemeTransitionHelper scrimGlobalThemeTransitionHelper, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Lazy lazy13) {
        this.context = context;
        this.viewBlurManager = viewBlurManager;
        this.keyguardStateController = lazy;
        this.screenOffAnimationController = lazy2;
        this.panelAnimationEx = panelAnimationEx;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.logBuffer = logBuffer;
        this.separateNotificationAndQSEx = lazy3;
        this.platformBlurManager = lazy4;
        this.coroutineScope = coroutineScope;
        this.oplusLockscreenShadeTransitionController = oplusLockscreenShadeTransitionControllerEx;
        this.switchUserUtilLazy = lazy5;
        this.keyguardViewMediator = lazy6;
        this.oplusKgdMaskInteractor = lazy7;
        this.scrimTransitionHelper = scrimGlobalThemeTransitionHelper;
        this.notificationShadeWindowViewControllerLazy = lazy8;
        this.panelViewControllerLazy = lazy9;
        this.scrimBlurStateUtils = lazy10;
        this.wallpaperBlurManager = lazy11;
        this.immersiveCardControl = lazy12;
        this.kgdTransitionAnimationController = lazy13;
        ScrimControllerExImp$deviceStateListener$1 scrimControllerExImp$deviceStateListener$1 = new ScrimControllerExImp$deviceStateListener$1();
        this.deviceStateListener = scrimControllerExImp$deviceStateListener$1;
        ScrimControllerExImp$olockStateCallback$1 scrimControllerExImp$olockStateCallback$1 = new ScrimControllerExImp$olockStateCallback$1();
        scrimControllerExImp$olockStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.olockStateCallback = scrimControllerExImp$olockStateCallback$1;
        this.isBAnimEnableBouncerWallpaperBlur$delegate = LazyKt__LazyJVMKt.lazy(new ScrimControllerExImp$$ExternalSyntheticLambda0(0));
        setColorExtractor(sysuiColorExtractor);
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this);
        configurationController.addCallback(this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerNormalDumpable("OplusBlurLog", anonymousClass1);
        DeviceStateController.getInstance().addCallback(scrimControllerExImp$deviceStateListener$1);
        OlockStateUtil.registerCallback(scrimControllerExImp$olockStateCallback$1);
        ScrimControllerExImp$hiddenBouncerBlurCallback$1 scrimControllerExImp$hiddenBouncerBlurCallback$1 = new ScrimControllerExImp$hiddenBouncerBlurCallback$1();
        scrimControllerExImp$hiddenBouncerBlurCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hiddenBouncerBlurCallback = scrimControllerExImp$hiddenBouncerBlurCallback$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$collectUseMotionBlur(com.oplus.systemui.statusbar.phone.ScrimControllerExImp r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$1
            if (r0 == 0) goto L16
            r0 = r7
            com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$1 r0 = (com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$1 r0 = new com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L2f:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L56
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            dagger.Lazy r7 = r6.platformBlurManager
            java.lang.Object r7 = r7.get()
            com.android.systemui.panelanimation.platformblur.PlatformBlurManager r7 = (com.android.systemui.panelanimation.platformblur.PlatformBlurManager) r7
            kotlinx.coroutines.flow.StateFlow r7 = r7.getUseMotionBlur()
            com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$2 r2 = new com.oplus.systemui.statusbar.phone.ScrimControllerExImp$collectUseMotionBlur$2
            r5 = 0
            r2.<init>(r5)
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L56
            return r1
        L56:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.access$collectUseMotionBlur(com.oplus.systemui.statusbar.phone.ScrimControllerExImp, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final int getDisplayId() {
        FeatureOption.INSTANCE.getClass();
        return (FeatureOption.isFoldDevice() && SystemFoldModeObserver.Companion.getInstance().isFolding()) ? 1 : 0;
    }

    private final NotificationBarDrawable getNotificationBarDrawable() {
        ScrimView notificationsScrim = getScrimController().getNotificationsScrim();
        Drawable drawable = notificationsScrim != null ? notificationsScrim.getDrawable() : null;
        if (drawable instanceof NotificationBarDrawable) {
            return (NotificationBarDrawable) drawable;
        }
        return null;
    }

    private final BlurMixConfig getPanelPlatformMixConfig() {
        boolean zBooleanValue = ((Boolean) ((PlatformBlurManager) this.platformBlurManager.get()).getUseMotionBlur().getValue()).booleanValue();
        boolean z = this.isEnteringBouncer || getScrimController().getState() == ScrimState.BOUNCER;
        ScrimControllerEx.Companion.getClass();
        if (ScrimControllerEx.isThirdTheme && !this.isEditMode) {
            BlurMixConfig.OverlayColor overlayColor = BlurMixConfig.OverlayColor.INSTANCE;
            overlayColor.setAlphaWithBlurAmount(!zBooleanValue);
            return overlayColor;
        }
        if (z) {
            return NotifiAndQsPlatformBlurExKt.panelBouncerMixConfig(zBooleanValue);
        }
        Context context = this.context;
        String str = NotifiAndQsPlatformBlurExKt.TAG;
        return NotifiAndQsPlatformBlurExKt.panelPlatformMixConfig(context, zBooleanValue, context.getResources().getConfiguration().isNightModeActive());
    }

    public static boolean isNeedScrimFade(float f, boolean z) {
        return z && f > 0.0f;
    }

    public static void showBehindScrim$default(ScrimControllerExImp scrimControllerExImp, float f) {
        ScrimViewEx ext;
        ScrimViewEx ext2;
        ScrimViewEx ext3;
        ViewBlurProxy viewBlurProxy;
        ScrimController scrimController = scrimControllerExImp.getScrimController();
        ScrimView scrimBehind = scrimController.getScrimBehind();
        if (scrimBehind != null && (ext3 = scrimBehind.getExt()) != null && (viewBlurProxy = ext3.getViewBlurProxy()) != null) {
            viewBlurProxy.setStaticBlurManager(Companion.getNotifiAndQsBlurManager(scrimControllerExImp.context));
        }
        scrimControllerExImp.adjudgeScrimBehindBlurType();
        scrimControllerExImp.shouldShowBehindScrim("showBehindScrim");
        ScrimView scrimBehind2 = scrimController.getScrimBehind();
        if (scrimBehind2 != null && (ext2 = scrimBehind2.getExt()) != null) {
            ext2.setScaleAmount(f, "showBehindScrim");
        }
        ScrimView scrimBehind3 = scrimController.getScrimBehind();
        if (scrimBehind3 == null || (ext = scrimBehind3.getExt()) == null) {
            return;
        }
        ext.setBlurAmount(f, "showBehindScrim");
    }

    public final void adjudgeScrimBehindBlurType() {
        ScrimViewEx ext;
        ViewBlurProxy viewBlurProxy;
        ViewBlurProxy.BlurType blurType;
        refreshBehindDrawable();
        updateBehindMixConfig();
        ScrimView scrimBehind = getScrimController().getScrimBehind();
        if (scrimBehind == null || (ext = scrimBehind.getExt()) == null || (viewBlurProxy = ext.getViewBlurProxy()) == null) {
            return;
        }
        ImmersiveCardControl immersiveCardControl = (ImmersiveCardControl) this.immersiveCardControl.get();
        Integer numCurrImmersiveBgType = immersiveCardControl.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue());
        ScrimState scrimState = ScrimState.BOUNCER;
        if (numCurrImmersiveBgType != null && (this.isEnteringBouncer || getScrimController().getState() == scrimState)) {
            viewBlurProxy.setBlurType(ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE);
            return;
        }
        if ((ScrimUtil.isLowGaussianLevel(this.context, false) && !ScrimUtil.isLightOsGaussianLevel()) || GaussBlurUtils.isGaussBlurDisabled()) {
            blurType = ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE;
        } else if (this.isEnteringBouncer || getScrimController().getState() == scrimState) {
            KeyguardFeatureOption.INSTANCE.getClass();
            blurType = KeyguardFeatureOption.isDisableBouncerBlurScrim ? ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE : isBouncerPlatformBlurAllEnabled ? ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE : ViewBlurProxy.BlurType.BlurTypeStatic.INSTANCE;
        } else {
            blurType = ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE;
        }
        viewBlurProxy.setBlurType(blurType);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean applyStateOverride() {
        ScrimState scrimState = ScrimState.DREAMING;
        ScrimState scrimState2 = ScrimState.SHADE_LOCKED;
        ScrimController scrimController = getScrimController();
        scrimController.mInFrontTint = scrimController.getState().getFrontTint();
        scrimController.mBehindTint = scrimController.getState().getBehindTint();
        scrimController.mNotificationsTint = scrimController.getState().getNotifTint();
        scrimController.mInFrontAlpha = scrimController.getState().getFrontAlpha();
        scrimController.mBehindAlpha = scrimController.getState().getBehindAlpha();
        scrimController.mNotificationsAlpha = scrimController.getState().getNotifAlpha();
        this.scrimAlpha = scrimController.getState().getExt().getScrimAlpha();
        this.scrimBehindAlphaForCustomBlur = scrimController.getInterpolatedFraction();
        scrimController.assertAlphasValid();
        if (!scrimController.mExpansionAffectsAlpha) {
            return true;
        }
        ScrimState state = scrimController.getState();
        ScrimState scrimState3 = ScrimState.UNLOCKED;
        if (state == scrimState3 || scrimController.getState() == scrimState) {
            boolean z = scrimController.mOccludeAnimationPlaying || scrimController.getState().mLaunchingAffordanceWithPreview;
            if (!((ScreenOffAnimationController) this.screenOffAnimationController.get()).shouldExpandNotifications() && !scrimController.mAnimatingPanelExpansionOnUnlock && !z) {
                if (scrimController.mTransparentScrimBackground) {
                    scrimController.mBehindAlpha = 0.0f;
                    scrimController.mNotificationsAlpha = 0.0f;
                } else if (scrimController.getClipQsScrim()) {
                    float fPow = ((float) Math.pow(scrimController.getInterpolatedFraction(), 0.8d)) * this.scrimAlpha;
                    scrimController.mBehindAlpha = fPow;
                    scrimController.mNotificationsAlpha = fPow;
                } else {
                    float fConstrainedMap = MathUtils.constrainedMap(0.0f, 1.0f, 0.0f, 0.3f, scrimController.getPanelExpansionFraction());
                    scrimController.getDefaultScrimAlpha();
                    scrimController.mBehindAlpha = this.scrimAlpha * fConstrainedMap;
                    MathUtils.constrainedMap(0.0f, 1.0f, 0.3f, 0.75f, scrimController.getPanelExpansionFraction());
                    scrimController.mNotificationsAlpha = fConstrainedMap * this.scrimAlpha;
                }
                scrimController.mInFrontAlpha = 0.0f;
            }
            OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = (OplusKgdTransitionAnimationControllerImpl) this.kgdTransitionAnimationController.get();
            if (oplusKgdTransitionAnimationControllerImpl.spruceOccludeAnim && oplusKgdTransitionAnimationControllerImpl.shortcutWakePendingFirstSpruce) {
                scrimController.mBehindAlpha = 0.0f;
                scrimController.mNotificationsAlpha = 0.0f;
            }
            if (scrimController.getState() == scrimState) {
                float f = scrimController.mBouncerHiddenFraction;
                if (f != 1.0f) {
                    float fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(f);
                    scrimController.mBehindAlpha = MathUtils.lerp(scrimController.getDefaultScrimAlpha(), scrimController.mBehindAlpha, fAboutToShowBouncerProgress);
                    scrimController.mBehindTint = ColorUtils.blendARGB(ScrimState.BOUNCER.getBehindTint(), scrimController.mBehindTint, fAboutToShowBouncerProgress);
                }
            }
        } else {
            ScrimState state2 = scrimController.getState();
            ScrimState scrimState4 = ScrimState.KEYGUARD;
            if (state2 == scrimState4 || scrimController.getState() == scrimState2 || scrimController.getState() == ScrimState.PULSING) {
                Pair pairCalculateBackStateForState = calculateBackStateForState(scrimController.getState());
                Integer numValueOf = (Integer) pairCalculateBackStateForState.first;
                Float fValueOf = (Float) pairCalculateBackStateForState.second;
                if (scrimController.mTransitionToFullShadeProgress > 0.0f) {
                    Pair pairCalculateBackStateForState2 = calculateBackStateForState(scrimState2);
                    fValueOf.getClass();
                    fValueOf = Float.valueOf(MathUtils.lerp(fValueOf.floatValue(), ((Number) pairCalculateBackStateForState2.second).floatValue(), scrimController.mTransitionToFullShadeProgress));
                    numValueOf.getClass();
                    numValueOf = Integer.valueOf(ColorUtils.blendARGB(numValueOf.intValue(), ((Number) pairCalculateBackStateForState2.first).intValue(), scrimController.mTransitionToFullShadeProgress));
                }
                scrimController.mInFrontAlpha = scrimController.getState().getFrontAlpha();
                if (scrimController.getClipQsScrim()) {
                    scrimController.mNotificationsAlpha = 0.0f;
                    numValueOf.getClass();
                    scrimController.mNotificationsTint = numValueOf.intValue();
                    if (scrimController.getState() == scrimState4) {
                        scrimController.mBehindAlpha = ((float) Math.pow(ShadeInterpolation.getNotificationScrimAlpha(scrimController.getQsExpansion()), 0.8d)) * this.scrimAlpha;
                    } else if (scrimController.getState() == scrimState2) {
                        float fPow2 = (float) Math.pow(ShadeInterpolation.getNotificationScrimAlpha(scrimController.getPanelExpansionFraction()), 0.8d);
                        scrimController.mBehindAlpha = this.scrimAlpha * fPow2;
                        scrimController.mNotificationsAlpha = scrimController.getDefaultScrimAlpha() * fPow2;
                    } else {
                        scrimController.mBehindAlpha = this.scrimAlpha;
                    }
                    scrimController.mBehindTint = numValueOf.intValue();
                } else {
                    if (isKgNotificationCenter()) {
                        scrimController.mNotificationsAlpha = 0.0f;
                        scrimController.mBehindAlpha = 0.0f;
                    } else {
                        float interpolatedFraction = 1.0f - scrimController.getInterpolatedFraction();
                        float qsExpansion = scrimController.getQsExpansion();
                        if (interpolatedFraction < qsExpansion) {
                            interpolatedFraction = qsExpansion;
                        }
                        scrimController.mNotificationsAlpha = interpolatedFraction;
                        fValueOf.getClass();
                        scrimController.mBehindAlpha = fValueOf.floatValue();
                    }
                    scrimController.mNotificationsTint = scrimController.getState().getNotifTint();
                    numValueOf.getClass();
                    scrimController.mBehindTint = numValueOf.intValue();
                }
                boolean z2 = scrimController.getState() == scrimState4 && scrimController.mTransitionToFullShadeProgress == 0.0f && scrimController.getQsExpansion() == 0.0f && !scrimController.getClipQsScrim();
                if (scrimController.mKeyguardOccluded || z2) {
                    scrimController.mNotificationsAlpha = 0.0f;
                }
            }
        }
        if (scrimController.getState() != scrimState3) {
            scrimController.mAnimatingPanelExpansionOnUnlock = false;
        }
        boolean z3 = (ScrimUtil.isLowGaussianLevel(this.context, false) && !ScrimUtil.isLightOsGaussianLevel()) || GaussBlurUtils.isGaussBlurDisabled();
        boolean z4 = this.isQsVisible && scrimController.getState() == scrimState3 && getOldState() == ScrimState.BOUNCER_SCRIMMED;
        if (z3 && z4 && !((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway) {
            scrimController.mBehindTint = this.context.getColor(R.color.notification_scrim_bg_mask_color_in_low_gauss_level);
            scrimController.mBehindAlpha = 1.0f;
        }
        scrimController.assertAlphasValid();
        handleGaussBlur(scrimController.getState(), false, 0.0f);
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void bindController(ScrimController scrimController) {
        super.bindController(scrimController);
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            PanelAnimationEx.ExpandedFraction panelExpandFraction = this.panelAnimationEx.getPanelExpandFraction();
            ScrimControllerExImp$addFractionCallback$1 scrimControllerExImp$addFractionCallback$1 = new ScrimControllerExImp$addFractionCallback$1();
            scrimControllerExImp$addFractionCallback$1.this$0 = this;
            VarHandle.storeStoreFence();
            panelExpandFraction.addCallback(scrimControllerExImp$addFractionCallback$1);
        }
        this.scrimTransitionHelper.bindScrimController(scrimController, this);
        BuildersKt.launch$default(this.coroutineScope, null, null, new C22801(null), 3);
    }

    public final Pair calculateBackStateForState(ScrimState scrimState) {
        float interpolatedFraction = getScrimController().getInterpolatedFraction();
        float fLerp = MathUtils.lerp(0.0f, getScrimController().getClipQsScrim() ? scrimState.getNotifAlpha() : scrimState.getBehindAlpha(), interpolatedFraction);
        boolean clipQsScrim = getScrimController().getClipQsScrim();
        ScrimState scrimState2 = ScrimState.KEYGUARD;
        ScrimState scrimState3 = ScrimState.BOUNCER;
        int iBlendARGB = clipQsScrim ? ColorUtils.blendARGB(scrimState3.getNotifTint(), scrimState.getNotifTint(), interpolatedFraction) : (scrimState != ScrimState.SHADE_LOCKED || ((!ScrimUtil.isLowGaussianLevel(this.context, false) || ScrimUtil.isLightOsGaussianLevel()) && !GaussBlurUtils.isGaussBlurDisabled())) ? ColorUtils.blendARGB(scrimState3.getBehindTint(), scrimState.getBehindTint(), interpolatedFraction) : ColorUtils.blendARGB(scrimState2.getBehindTint(), scrimState.getBehindTint(), ((Number) this.oplusLockscreenShadeTransitionController.getNotificationCenterAnimFraction().getValue()).floatValue());
        if (scrimState == scrimState2) {
            fLerp = MathUtils.lerp(0.0f, scrimState.getExt().getScrimAlpha(), getScrimController().getQsExpansion());
            iBlendARGB = scrimState.getBehindTint();
            if (getScrimController().mStatusBarKeyguardViewManager.mPrimaryBouncerInteractor.isInTransit()) {
                if (getScrimController().getQsExpansion() == 0.0f) {
                    fLerp = MathUtils.lerp(scrimState3.getBehindAlpha(), scrimState.getBehindAlpha(), ShadeInterpolation.getNotificationScrimAlpha(getScrimController().getPanelExpansionFraction()));
                    iBlendARGB = scrimState3.getBehindTint();
                } else if (getScrimController().getPanelExpansionFraction() > 0.5f) {
                    fLerp = MathUtils.lerp(0.0f, scrimState.getExt().getScrimAlpha(), (getScrimController().getPanelExpansionFraction() * 2.0f) - 1.0f);
                } else {
                    fLerp = MathUtils.lerp(scrimState3.getBehindAlpha(), scrimState.getBehindAlpha(), getScrimController().getPanelExpansionFraction() * 2.0f);
                    iBlendARGB = scrimState3.getBehindTint();
                }
            }
        }
        return new Pair(Integer.valueOf(iBlendARGB), Float.valueOf(((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway ? 0.0f : fLerp));
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void cancelBrightnessFadeAnimation(String str) {
        if (this.isBrightnessAnimating) {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, FileProvider$$ExternalSyntheticOutline0.m("cancelBrightnessFadeAnimation reason=", str), null, 8);
            ScrimView scrimBehind = getScrimController().getScrimBehind();
            Object tag = scrimBehind != null ? scrimBehind.getTag(ScrimController.TAG_KEY_ANIM) : null;
            ValueAnimator valueAnimator = tag instanceof ValueAnimator ? (ValueAnimator) tag : null;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                scrimBehind.setTag(ScrimController.TAG_KEY_ANIM, null);
            }
            ScrimView notificationsScrim = getScrimController().getNotificationsScrim();
            Object tag2 = notificationsScrim != null ? notificationsScrim.getTag(ScrimController.TAG_KEY_ANIM) : null;
            ValueAnimator valueAnimator2 = tag2 instanceof ValueAnimator ? (ValueAnimator) tag2 : null;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                notificationsScrim.setTag(ScrimController.TAG_KEY_ANIM, null);
            }
            setBrightnessAnimating(false);
        }
    }

    public final void clearFrontScrimWhenUnlock(String str) {
        ValueAnimator valueAnimator;
        ScrimView scrimView = getScrimController().mScrimInFront;
        if (scrimView == null) {
            valueAnimator = null;
        } else {
            int i = ScrimController.TAG_KEY_ANIM;
            ViewState.AnonymousClass1 anonymousClass1 = ViewState.NO_NEW_ANIMATIONS;
            valueAnimator = (ValueAnimator) scrimView.getTag(i);
        }
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).setFrontScrimBlurAmount(0.0f, str);
    }

    public final void clearFrontScrimWindowBgBlurOnUnlockIfNeeded(String str) {
        ScrimView scrimInFront;
        ScrimViewEx ext;
        ViewBlurProxy viewBlurProxy;
        if (KeyguardUtils.Companion.isSystemFbeMode(this.context) && getScrimController().getState() == ScrimState.BOUNCER_SCRIMMED && (scrimInFront = getScrimController().getScrimInFront()) != null && (ext = scrimInFront.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null && (viewBlurProxy.getBlurType() instanceof ViewBlurProxy.BlurType.BlurTypeWindowBg)) {
            if (((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).getCurrentFrontBlurAmount() > 0.0f || viewBlurProxy.getBlurEnabled()) {
                KeyguardVFXController$$ExternalSyntheticOutline0.m("clearFrontScrimWindowBgBlurOnUnlockIfNeeded reason=", str, TAG);
                ((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).setFrontScrimBlurAmount(0.0f, str);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public boolean consumeScrimAlphaOverride(ScrimAlpha scrimAlpha) {
        float behindAlpha;
        float frontAlpha;
        ScrimController scrimController = getScrimController();
        if (scrimController.getState() != ScrimState.UNLOCKED) {
            KgdLogUtil.i(TAG, "consumeScrimAlphaOverride return false,state:" + scrimController.getState());
            return false;
        }
        scrimController.mNotificationsAlpha = scrimAlpha.getNotificationsAlpha();
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway;
        ScrimState oldState = getOldState();
        ScrimState scrimState = ScrimState.BOUNCER;
        if (oldState == scrimState) {
            float behindAlpha2 = (scrimAlpha.getLeaveOpenOnKeyguard() || z) ? scrimState.getBehindAlpha() : 0.0f;
            scrimController.mBehindAlpha = behindAlpha2;
            scrimController.mInFrontAlpha = scrimState.getFrontAlpha() * scrimAlpha.getFrontAlpha();
        } else {
            ScrimState oldState2 = getOldState();
            ScrimState scrimState2 = ScrimState.BOUNCER_SCRIMMED;
            if (oldState2 == scrimState2) {
                scrimController.mBehindAlpha = scrimAlpha.getLeaveOpenOnKeyguard() ? scrimController.getState().getExt().getScrimAlphaWhenLeaveOpenOnKeyguard(this.isQsVisible) : scrimAlpha.getBehindAlpha() * scrimState2.getBehindAlpha();
                if (scrimAlpha.getLeaveOpenOnKeyguard()) {
                    behindAlpha = scrimAlpha.getFrontAlpha();
                    frontAlpha = scrimState2.getFrontAlpha();
                } else {
                    behindAlpha = scrimAlpha.getBehindAlpha();
                    frontAlpha = scrimState2.getFrontAlpha();
                }
                scrimController.mInFrontAlpha = frontAlpha * behindAlpha;
            }
        }
        boolean z2 = scrimController.mBehindAlpha == 1.0f || scrimController.mInFrontAlpha == 1.0f || scrimController.mNotificationsAlpha == 1.0f;
        ScrimControllerExImp$$ExternalSyntheticLambda1 scrimControllerExImp$$ExternalSyntheticLambda1 = new ScrimControllerExImp$$ExternalSyntheticLambda1();
        scrimControllerExImp$$ExternalSyntheticLambda1.f$0 = this;
        scrimControllerExImp$$ExternalSyntheticLambda1.f$1 = scrimAlpha;
        scrimControllerExImp$$ExternalSyntheticLambda1.f$2 = scrimController;
        scrimControllerExImp$$ExternalSyntheticLambda1.f$3 = z;
        VarHandle.storeStoreFence();
        KgdLogUtil.d$default(TAG, "alpha_consume", 0, z2, scrimControllerExImp$$ExternalSyntheticLambda1, 4);
        scrimController.getScrimInFront().setViewAlpha(scrimController.mInFrontAlpha);
        scrimController.getNotificationsScrim().setViewAlpha(scrimController.mNotificationsAlpha);
        scrimController.getScrimBehind().setViewAlpha(scrimController.mBehindAlpha);
        return true;
    }

    public final void doBrightnessFade(final ScrimView scrimView, float f, float f2, float f3, float f4, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            boolean z2 = scrimView == getScrimController().getScrimBehind();
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("do brightness fade: ", f, "-", f2, "-");
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, "-", f4, " isbehind:");
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(" syncBlurFraction:", "ScrimControllerExImp-->", sbM, z2, z));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        int tint = scrimView.getTint();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$alphaStart = f;
        anonymousClass2.$alphaEnd = f2;
        anonymousClass2.this$0 = this;
        anonymousClass2.$scrim = scrimView;
        anonymousClass2.$initialScrimTint = tint;
        anonymousClass2.$fractionStart = f3;
        anonymousClass2.$fractionEnd = f4;
        anonymousClass2.$syncBlurFraction = z;
        anonymousClass2.$anim = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass2);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.doBrightnessFade.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                ScrimControllerExImp scrimControllerExImp = ScrimControllerExImp.this;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Companion companion = ScrimControllerExImp.Companion;
                    boolean qsBottomVisible = scrimControllerExImp.getScrimController().getQsBottomVisible();
                    float rawPanelExpansionFraction = scrimControllerExImp.getScrimController().getRawPanelExpansionFraction();
                    Log.d("SystemUi--Statusbar", "ScrimControllerExImp-->".concat(SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("cancel brightness anim , mQsBottomVisible = [", qsBottomVisible, "] , mRawPanelExpansionFraction = [", rawPanelExpansionFraction, "] , mPanelScrimMinFraction = ["), scrimControllerExImp.getScrimController().getPanelScrimMinFraction(), "] , mPanelExpansionFraction = [", scrimControllerExImp.getScrimController().getPanelExpansionFraction(), "]")));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                scrimView.setTag(ScrimController.TAG_KEY_ANIM, null);
                ScrimControllerExImp.this.setBrightnessAnimating(false);
                ScrimControllerExImp scrimControllerExImp = ScrimControllerExImp.this;
                Companion companion = ScrimControllerExImp.Companion;
                scrimControllerExImp.getScrimController().dispatchScrimsVisible();
                ScrimControllerExImp scrimControllerExImp2 = ScrimControllerExImp.this;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    boolean qsBottomVisible = scrimControllerExImp2.getScrimController().getQsBottomVisible();
                    float rawPanelExpansionFraction = scrimControllerExImp2.getScrimController().getRawPanelExpansionFraction();
                    Log.d("SystemUi--Statusbar", "ScrimControllerExImp-->".concat(SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("end brightness anim , mQsBottomVisible = [", qsBottomVisible, "] , mRawPanelExpansionFraction = [", rawPanelExpansionFraction, "] , mPanelScrimMinFraction = ["), scrimControllerExImp2.getScrimController().getPanelScrimMinFraction(), "] , mPanelExpansionFraction = [", scrimControllerExImp2.getScrimController().getPanelExpansionFraction(), "]")));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                ScrimControllerExImp.this.setBrightnessAnimating(true);
                ScrimControllerExImp scrimControllerExImp = ScrimControllerExImp.this;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Companion companion = ScrimControllerExImp.Companion;
                    boolean qsBottomVisible = scrimControllerExImp.getScrimController().getQsBottomVisible();
                    float rawPanelExpansionFraction = scrimControllerExImp.getScrimController().getRawPanelExpansionFraction();
                    Log.d("SystemUi--Statusbar", "ScrimControllerExImp-->".concat(SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(NotificationPanelViewController$$ExternalSyntheticOutline0.m("start brightness anim , mQsBottomVisible = [", qsBottomVisible, "] , mRawPanelExpansionFraction = [", rawPanelExpansionFraction, "] , mPanelScrimMinFraction = ["), scrimControllerExImp.getScrimController().getPanelScrimMinFraction(), "] ,  mPanelExpansionFraction = [", scrimControllerExImp.getScrimController().getPanelExpansionFraction(), "]")));
                }
            }
        });
        valueAnimatorOfFloat.setInterpolator(ScrimControllerEx.PANEL_TRANSITION_INTERPOLATOR);
        valueAnimatorOfFloat.setDuration(200L);
        scrimView.setTag(ScrimController.TAG_START_ALPHA, Float.valueOf(f));
        scrimView.setTag(ScrimController.TAG_END_ALPHA, Float.valueOf(f2));
        valueAnimatorOfFloat.start();
        scrimView.setTag(ScrimController.TAG_KEY_ANIM, valueAnimatorOfFloat);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void dump(PrintWriter printWriter, String[] strArr) {
        ScrimViewEx ext;
        ViewBlurProxy viewBlurProxy;
        ScrimViewEx ext2;
        ViewBlurProxy viewBlurProxy2;
        ScrimView scrimBehind = getScrimController().getScrimBehind();
        if (scrimBehind != null && (ext2 = scrimBehind.getExt()) != null && (viewBlurProxy2 = ext2.getViewBlurProxy()) != null) {
            printWriter.println(viewBlurProxy2);
        }
        ScrimView scrimInFront = getScrimController().getScrimInFront();
        if (scrimInFront != null && (ext = scrimInFront.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null) {
            printWriter.println(viewBlurProxy);
        }
        this.viewBlurManager.dump(printWriter, strArr);
        OlockStateUtil.INSTANCE.dump(printWriter, strArr);
        ((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).dump(printWriter, strArr);
        ActionReceiver$$ExternalSyntheticOutline1.m("scrim bg color: ", Integer.toHexString(this.context.getColor(R.color.notification_scrim_bg_mask_color)), printWriter);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void forceResetScrimVisibility() {
        ScrimController scrimController = getScrimController();
        scrimController.mIsBouncerToGoneTransitionRunning = false;
        boolean z = true;
        scrimController.setExpansionAffectsAlpha(true);
        if (!scrimController.getQsBottomVisible() && scrimController.getQsExpansion() == 0.0f) {
            z = false;
        }
        if (z) {
            scrimController.setQsPosition(0.0f, 0);
        }
        if (scrimController.getPanelExpansionFraction() > 0.0f) {
            scrimController.setRawPanelExpansionFraction(0.0f);
        } else {
            if (z) {
                return;
            }
            scrimController.applyAndDispatchState();
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public boolean getAnimateChange(ScrimState scrimState) {
        if ((scrimState == ScrimState.UNLOCKED && KeyguardRapidUnlockUtils.Companion.getInstance().unlockWithoutTransition()) || KeyguardUtils.Companion.isSystemFbeMode(this.context)) {
            return false;
        }
        return scrimState.getAnimateChange();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public long getAnimationDuration(ScrimState scrimState) {
        if (scrimState == ScrimState.UNLOCKED && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway) {
            return scrimState.getAnimationDuration();
        }
        if (scrimState == ScrimState.AOD || scrimState == ScrimState.KEYGUARD || scrimState == ScrimState.BOUNCER_SCRIMMED) {
            return scrimState.getAnimationDuration();
        }
        return 0L;
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public int getNotificationScrimBgColor(Context context) {
        int color = context.getColor(R.color.notification_scrim_bg_mask_color);
        updateWhenThemeChange();
        if (color != -16777216 || (!ScrimUtil.isLowGaussianLevel(context, false) && !GaussBlurUtils.isGaussBlurDisabled())) {
            return color;
        }
        int color2 = context.getColor(R.color.notification_scrim_bg_mask_color_in_low_gauss_level);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("[getNotificationScrimBgColor] other ", Integer.toHexString(color2), "ScrimControllerExImp-->", "SystemUi--Notification");
        }
        return color2;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public boolean getOplusLogic() {
        return this.oplusLogic;
    }

    public final boolean getRunnerUnlock() {
        return this.runnerUnlock;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public float getScrimBehindBlurAmount() {
        ViewBlurProxy viewBlurProxy = getScrimController().getScrimBehind().getExt().getViewBlurProxy();
        if (viewBlurProxy != null) {
            return viewBlurProxy.getBlurAmount();
        }
        return 0.0f;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public float getScrimFrontAlpha() {
        return getScrimController().getScrimInFront().getViewAlpha();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public float getScrimFrontBlurAmount() {
        ViewBlurProxy viewBlurProxy = getScrimController().getScrimInFront().getExt().getViewBlurProxy();
        if (viewBlurProxy != null) {
            return viewBlurProxy.getBlurAmount();
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleGaussBlur(com.android.systemui.statusbar.phone.ScrimState r18, boolean r19, float r20) {
        /*
            Method dump skipped, instructions count: 1335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.handleGaussBlur(com.android.systemui.statusbar.phone.ScrimState, boolean, float):void");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public ColorExtractor.GradientColors initColors() {
        SysuiColorExtractor colorExtractor = getColorExtractor();
        colorExtractor.getClass();
        return colorExtractor.getNeutralColors();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean isDisableBouncerBlur() {
        if (GaussBlurUtils.isGaussBlurDisabled()) {
            return true;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return KeyguardFeatureOption.isDisableBouncerBlurScrim;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean isEnteringBouncer() {
        return this.isEnteringBouncer;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean isKgNotificationCenter() {
        return (getScrimController().getState() == ScrimState.SHADE_LOCKED) || (getScrimController().getState() == ScrimState.KEYGUARD && (getScrimController().getQsExpansion() > 0.0f ? 1 : (getScrimController().getQsExpansion() == 0.0f ? 0 : -1)) == 0 && this.oplusLockscreenShadeTransitionController.isAnimatingToExpand());
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean isNotNeedClearAlpha() {
        ViewGroup viewGroup;
        ImmersiveCardControl immersiveCardControl = (ImmersiveCardControl) this.immersiveCardControl.get();
        if (immersiveCardControl.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue()) != null && (getScrimController().getState() == ScrimState.BOUNCER || this.isEnteringBouncer || (getScrimController().getState() != ScrimState.BOUNCER_SCRIMMED && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mPrimaryBouncerShowing))) {
            return true;
        }
        boolean z = ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mMultiUserBeginSwitch;
        boolean z2 = ((KeyguardViewMediator) this.keyguardViewMediator.get()).mHideAnimationRunning;
        boolean z3 = false;
        if (!z || (((viewGroup = ((NotificationShadeWindowViewController) this.notificationShadeWindowViewControllerLazy.get()).mBouncerParentView) == null || viewGroup.getVisibility() != 0) && !z2)) {
            return false;
        }
        ViewGroup viewGroup2 = ((NotificationShadeWindowViewController) this.notificationShadeWindowViewControllerLazy.get()).mBouncerParentView;
        if (viewGroup2 != null && viewGroup2.getVisibility() == 0) {
            z3 = true;
        }
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("switchUserUtilLazyIsMultiUserBeginSwitch： ", "keyguardSecurityView?.visibility： ", "hideAnimationRunning: ", z, z3), z2);
        return true;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean isUseWallpaperBlurWhenLeaveOpen() {
        ScrimView scrimBehind = getScrimController().getScrimBehind();
        boolean z = (scrimBehind != null ? scrimBehind.getDrawable() : null) instanceof WallpaperBlurDrawable;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("isUseWallpaperBlurWhenLeaveOpen:", " , ", z, ((StatusBarStateControllerImpl) this.statusBarStateController).leaveOpenOnKeyguardHide()), null, 8);
        return z && ((StatusBarStateControllerImpl) this.statusBarStateController).leaveOpenOnKeyguardHide();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void logBufferAlpha(float f, float f2) {
        if (LogUtil.panicEnabled) {
            this.logBuffer.log(TAG, LogLevel.DEBUG, ListPopupWindow$$ExternalSyntheticOutline0.m("frontAlpha:", f, " behindAlpha:", f2, " clipsQsScrim:false"), (Throwable) null);
        }
    }

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("[onChange] superSaveMode is ", ",qsBottomVisible=", "ScrimControllerExImp-->", SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState, getScrimController().getQsBottomVisible()));
        }
        refreshBehindDrawable();
        ((PlatformBlurManager) this.platformBlurManager.get()).updatePlatformBlurState("onSuperSaveModeChange");
        adjudgeScrimBehindBlurType();
        if (GaussBlurUtils.isGaussBlurDisabled()) {
            ScrimController scrimController = getScrimController();
            if (!scrimController.getQsBottomVisible() || scrimController.getState() == ScrimState.UNINITIALIZED) {
                return;
            }
            scrimController.getState().prepare(getOldState());
            scrimController.applyAndDispatchState();
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void onOccludeAnimationPlayingChanged(boolean z) {
        ((OplusKgdTransitionAnimationControllerImpl) this.kgdTransitionAnimationController.get()).onOccludeAnimationPlayingChanged(z);
        if (z) {
            return;
        }
        scheduleHiddenBouncerBlurCheck();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void onQsBottomVisibleChanged(boolean z) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("[onQsBottomVisibleChanged] qsBottomVisible=", z), null, 8);
        ((PlatformBlurManager) this.platformBlurManager.get()).updatePlatformBlurState("updatePanelBlurState");
        ((PlatformBlurManager) this.platformBlurManager.get()).forceStopMotionBlurRefresh(false);
        ((PlatformBlurManager) this.platformBlurManager.get()).handleTimeoutPauseBlur(z);
        adjudgeScrimBehindBlurType();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void onStateChanged(ScrimState scrimState, ScrimState scrimState2) {
        super.onStateChanged(scrimState, scrimState2);
        if (scrimState != scrimState2 && scrimState2 == ScrimState.UNLOCKED) {
            OplusScreenshotHelper.INSTANCE.needCheckPureBlack(500L);
        }
        ((OplusKgdMaskInteractor) this.oplusKgdMaskInteractor.get()).onScrimStateChanged(scrimState, scrimState2);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        updateWhenThemeChange();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            ScrimControllerEx.Companion.getClass();
            OplusLockIconView$$ExternalSyntheticOutline0.m("[onThemeChanged] isThirdTheme = ", "ScrimControllerExImp-->", "SystemUi--Notification", ScrimControllerEx.isThirdTheme);
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ScrimController scrimController = getScrimController();
        if (!scrimController.getQsBottomVisible() || scrimController.getState() == ScrimState.UNINITIALIZED) {
            return;
        }
        scrimController.getState().prepare(getOldState());
        scrimController.applyAndDispatchState();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshBehindDrawable() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.refreshBehindDrawable():void");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void scheduleHiddenBouncerBlurCheck() {
        if (this.hiddenBouncerBlurCallbackRegistered && !this.hiddenBouncerBlurCheckPending && getScrimController().getState() == ScrimState.BOUNCER_SCRIMMED && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mOccluded) {
            if (((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).getCurrentFrontBlurAmount() == 0.0f && getScrimController().getScrimInFront().getViewAlpha() == 0.0f) {
                return;
            }
            this.hiddenBouncerBlurCheckPending = true;
            Choreographer choreographer = Choreographer.getInstance();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2);
            anonymousClass4.$scrimFrontProxy = this;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(anonymousClass4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010e  */
    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void scrimViewsInitted() {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.scrimViewsInitted():void");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setBrightnessMirrorVisible(boolean z) {
        NotificationBarDrawable notificationBarDrawable = getNotificationBarDrawable();
        if (notificationBarDrawable != null) {
            notificationBarDrawable.setBrightnessMirrorVisible(z);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void setExtraScrimState() {
        float blurFraction;
        ScrimViewEx ext;
        if (this.statusBarStateController.getState() != 0 || (this.isBrightnessAnimating || getScrimController().getState().equals(ScrimState.BRIGHTNESS_MIRROR)) || AodData.getInstance(this.context).mAodIsInShow || isNotNeedClearAlpha()) {
            return;
        }
        ScrimController scrimController = getScrimController();
        if (this.panelAnimationEx.getUseLayeredAnimation()) {
            if (LogUtil.panicEnabled) {
                this.logBuffer.log(TAG, LogLevel.DEBUG, "qsBlurFraction:" + ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).getBlurFraction() + " panelBlurFraction:" + this.panelAnimationEx.getPanelExpandFraction().getBlurFraction(), (Throwable) null);
            }
            blurFraction = this.panelAnimationEx.getPanelExpandFraction().getBlurFraction();
            float blurFraction2 = ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSEx.get()).getBlurFraction();
            if (blurFraction < blurFraction2) {
                blurFraction = blurFraction2;
            }
            getScrimController().mBehindAlpha = this.scrimAlpha * blurFraction;
        } else {
            blurFraction = this.scrimBehindAlphaForCustomBlur;
        }
        if (((Boolean) ((PlatformBlurManager) this.platformBlurManager.get()).getUseMotionBlur().getValue()).booleanValue() && this.lastCustomBlurRatio != blurFraction) {
            ((PlatformBlurManager) this.platformBlurManager.get()).updateMotionFrequency(blurFraction > 0.0f && blurFraction < 1.0f);
        }
        if (this.lastCustomBlurRatio != blurFraction || blurFraction == 0.0f || blurFraction == 1.0f) {
            ScrimView scrimBehind = scrimController.getScrimBehind();
            if (scrimBehind != null && (ext = scrimBehind.getExt()) != null) {
                ext.setBlurAndScaleAmount(blurFraction, "ScrimControllerExImp-setExtraScrimState");
            }
            this.lastCustomBlurRatio = blurFraction;
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setNotificationsAlpha(float f) {
        getScrimController().getNotificationsScrim().setAlpha(f);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setQsDialogVisible(boolean z) {
        NotificationBarDrawable notificationBarDrawable = getNotificationBarDrawable();
        if (notificationBarDrawable != null) {
            notificationBarDrawable.setQsDialogVisible(z);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setQsFullyExpanded(boolean z) {
        NotificationBarDrawable notificationBarDrawable = getNotificationBarDrawable();
        if (notificationBarDrawable != null) {
            notificationBarDrawable.setQsFullyExpanded(z);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setQsPosition(float f, int i, PanelType panelType, Function2 function2) {
        if (Float.isNaN(f)) {
            return;
        }
        int iOrdinal = panelType.ordinal();
        ScrimControllerEx.PanelScrimParams panelScrimParams = (iOrdinal == 0 || iOrdinal != 1) ? this.notificationPanelScrimParams : this.qsPanelScrimParams;
        panelScrimParams.setFraction(f);
        int iOrdinal2 = panelType.ordinal();
        ScrimControllerEx.PanelScrimParams panelScrimParams2 = (iOrdinal2 == 0 || iOrdinal2 != 1) ? this.notificationPanelScrimParams : this.qsPanelScrimParams;
        panelScrimParams2.setPanelBottom(i);
        float fraction = this.notificationPanelScrimParams.getFraction();
        float fraction2 = this.qsPanelScrimParams.getFraction();
        if (fraction < fraction2) {
            fraction = fraction2;
        }
        Float fValueOf = Float.valueOf(fraction);
        int panelBottom = this.notificationPanelScrimParams.getPanelBottom();
        int panelBottom2 = this.qsPanelScrimParams.getPanelBottom();
        if (panelBottom < panelBottom2) {
            panelBottom = panelBottom2;
        }
        function2.invoke(fValueOf, Integer.valueOf(panelBottom));
    }

    public final void setRunnerUnlock(boolean z) {
        this.runnerUnlock = z;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setScrimFrontAlpha(float f) {
        getScrimController().getScrimInFront().setViewAlpha(f);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setSplitEnableForNotificationScrim(boolean z) {
        NotificationBarDrawable notificationBarDrawable = getNotificationBarDrawable();
        if (notificationBarDrawable != null) {
            notificationBarDrawable.setSplitShadeEnabled(z);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public void setStartUnlockHintAnimationRunning(boolean z) {
        this.isStartUnlockHintAnimationRunning = z;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public boolean shouldForceFinish(ScrimState scrimState, ScrimState scrimState2, boolean z) {
        ScrimState scrimState3 = ScrimState.UNLOCKED;
        if (z && scrimState == scrimState3 && ((scrimState2 == ScrimState.KEYGUARD || scrimState2 == ScrimState.BOUNCER || scrimState2 == ScrimState.BOUNCER_SCRIMMED) && !((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mShowing)) {
            return true;
        }
        return scrimState == scrimState3 && scrimState2 == ScrimState.BRIGHTNESS_MIRROR && z;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final boolean shouldForceUpdate(boolean z) {
        if (z || !getLastRecordKeyGuardGoingAway()) {
            setLastRecordKeyGuardGoingAway(z);
            return false;
        }
        setLastRecordKeyGuardGoingAway(z);
        return true;
    }

    public final void shouldShowBehindScrim(String str) {
        PanoramicAodGestureController.Companion companion = PanoramicAodGestureController.Companion;
        if (companion.getRequestKeyguardByPanoramicSwipeUp().getAndSet(false)) {
            companion.setBlurGone(false);
        } else {
            ((ScrimBlurStateUtilsExImpl) this.scrimBlurStateUtils.get()).setFrontScrimBlurAmount(0.0f, str);
            companion.setBlurGone(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldStartBrightnessFadeAnimation(com.android.systemui.statusbar.phone.ScrimState r13) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimControllerExImp.shouldStartBrightnessFadeAnimation(com.android.systemui.statusbar.phone.ScrimState):boolean");
    }

    public final void updateBehindMixConfig() {
        ScrimViewEx ext;
        ViewBlurProxy viewBlurProxy;
        ScrimView scrimBehind = getScrimController().getScrimBehind();
        if (scrimBehind == null || (ext = scrimBehind.getExt()) == null || (viewBlurProxy = ext.getViewBlurProxy()) == null) {
            return;
        }
        ScrimControllerEx.Companion.getClass();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("updateBehindMixConfig: isThirdTheme=", ScrimControllerEx.isThirdTheme), null, 8);
        viewBlurProxy.getBlurConfig().setPlatformMixConfig(getPanelPlatformMixConfig());
        viewBlurProxy.getBlurConfig().setBlurRadius(NotifiAndQsPlatformBlurExKt.panelBlurRadius(this.context));
        viewBlurProxy.applyBlurConfig();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimControllerEx
    public final void updateEditMode(boolean z) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("updateEditMode() ", "=>", this.isEditMode, z), null, 8);
        this.isEditMode = z;
        this.scrimTransitionHelper.updateEditMode(z);
    }

    public final void updateWhenThemeChange() {
        ScrimControllerEx.Companion companion = ScrimControllerEx.Companion;
        companion.getClass();
        boolean z = ScrimControllerEx.isThirdTheme;
        companion.setThirdTheme(QsColorUtil.isGlobalThemeApplied(this.context));
        companion.getClass();
        if (ScrimControllerEx.isThirdTheme != z) {
            refreshBehindDrawable();
            updateBehindMixConfig();
        }
    }
}
