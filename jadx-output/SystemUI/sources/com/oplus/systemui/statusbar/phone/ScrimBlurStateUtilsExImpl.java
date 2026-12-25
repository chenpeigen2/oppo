package com.oplus.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewGroup;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.security.verify.OplusKeyguardVerifyManagerEx;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimControllerEx;
import com.android.systemui.statusbar.phone.ScrimState;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.ScrimUtil;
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
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ScrimBlurStateUtilsExImpl extends ScrimBlurStateUtilEx {
    public static final Companion Companion = new Companion();
    private static final String REASON_CLEAR_FRONT_SCRIM_WHEN_UNLOCK = "clearFrontScrimWhenUnlock";
    private static final String REASON_IMMERSIVE_EXIT_DURING_BOUNCER = "immersiveExitDuringBouncer";
    private static final String REASON_SYSTEM_REBOOTED_DURING_BOUNCER = "systemRebootedDuringBouncer";
    private static final String TAG = "ScrimBlurStateUtils";
    private final Lazy context;
    private final CoroutineScope coroutineScope;
    public float currentFrontBlurAmount;
    private ScrimState currentState;
    private Boolean earlyFbeMode;
    public boolean frontScrimBlurAnimRunning;
    private final Lazy immersiveCardControl;
    private final Lazy immersiveViewManager;
    private final kotlin.Lazy isBAnimEnableBouncerWallpaperBlur$delegate;
    private final Lazy keyguardStateController;
    private final OplusKeyguardVerifyManagerExImpl keyguardVerifyManager;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy lockScreenNotificationExtStateManager;
    private final Lazy platformBlurManager;
    private final Lazy scrimController;
    private final Lazy scrimControllerExImp;
    private final Lazy separateNotificationAndQSExImpl;
    private final Lazy shadeSurface;
    private final Lazy wallpaperBlurManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements OplusKeyguardVerifyManagerEx.SystemRebootedStateChangedCallback {
        public /* synthetic */ ScrimBlurStateUtilsExImpl this$0;

        public final void onSystemRebootedStateChanged() {
            ScrimBlurStateUtilsExImpl scrimBlurStateUtilsExImpl = this.this$0;
            BuildersKt.launch$default(scrimBlurStateUtilsExImpl.coroutineScope, Dispatchers.getMain().getImmediate(), null, new ScrimBlurStateUtilsExImpl$1$onSystemRebootedStateChanged$1(scrimBlurStateUtilsExImpl, null), 2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl$2$1, reason: invalid class name */
        /* loaded from: classes.dex */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ ScrimBlurStateUtilsExImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) obj;
                ScrimBlurStateUtilsExImpl scrimBlurStateUtilsExImpl = this.this$0;
                if (extStateEvent.getOldState() == 2 && extStateEvent.getNewState() != 2 && scrimBlurStateUtilsExImpl.isBouncerActive()) {
                    ScrimBlurStateUtilsExImpl.access$refreshBlurAfterImmersiveExit(scrimBlurStateUtilsExImpl);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ScrimBlurStateUtilsExImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow extStateEvent = ((LockScreenNotificationExtStateManager) ScrimBlurStateUtilsExImpl.this.lockScreenNotificationExtStateManager.get()).getExtStateEvent();
                ScrimBlurStateUtilsExImpl scrimBlurStateUtilsExImpl = ScrimBlurStateUtilsExImpl.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = scrimBlurStateUtilsExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (extStateEvent.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl$startFrontScrimBlurAnim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C22781 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ ScrimBlurStateUtilsExImpl this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.this$0.setFrontScrimBlurAmount(fFloatValue, "FrontScrimBlurAnim");
            this.this$0.setKeyguardPanelAlpha(1.0f - fFloatValue);
        }
    }

    public ScrimBlurStateUtilsExImpl(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl, LockPatternUtils lockPatternUtils, Lazy lazy10, CoroutineScope coroutineScope, Lazy lazy11) {
        this.context = lazy;
        this.scrimControllerExImp = lazy2;
        this.separateNotificationAndQSExImpl = lazy3;
        this.scrimController = lazy4;
        this.shadeSurface = lazy5;
        this.lockScreenNotificationExtStateManager = lazy6;
        this.wallpaperBlurManager = lazy7;
        this.platformBlurManager = lazy8;
        this.keyguardStateController = lazy9;
        this.keyguardVerifyManager = oplusKeyguardVerifyManagerExImpl;
        this.lockPatternUtils = lockPatternUtils;
        this.immersiveViewManager = lazy10;
        this.coroutineScope = coroutineScope;
        this.immersiveCardControl = lazy11;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oplusKeyguardVerifyManagerExImpl.registerSystemRebootedStateChangedCallback(anonymousClass1);
        BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2);
        this.currentState = ScrimState.OFF;
        this.isBAnimEnableBouncerWallpaperBlur$delegate = LazyKt__LazyJVMKt.lazy(new ScrimBlurStateUtilsExImpl$$ExternalSyntheticLambda0());
    }

    public static final void access$refreshBlurAfterImmersiveExit(ScrimBlurStateUtilsExImpl scrimBlurStateUtilsExImpl) {
        KgdLogUtil.i(TAG, "refreshBlurAfterImmersiveExit: state=" + ((ScrimController) scrimBlurStateUtilsExImpl.scrimController.get()).getState());
        scrimBlurStateUtilsExImpl.setFrontScrimBlurAmount(scrimBlurStateUtilsExImpl.getCurrentFrontBlurAmount(), REASON_IMMERSIVE_EXIT_DURING_BOUNCER);
    }

    private final int getBouncerScrimMaxBlurRadius() {
        return 200;
    }

    private final ViewBlurProxy.BlurType getFrontScrimBlurTypeFallback() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isLightWeightOsLowLevel()) {
            return ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE;
        }
        if (KeyguardFeatureOption.isEnableBouncerWallpaperBlur && !ScrimUtil.isWallpaperBlurDisable() && !ScrimUtil.IS_4GB_DEVICE) {
            ScrimControllerEx.Companion.getClass();
            if (!ScrimControllerEx.isThirdTheme) {
                return ViewBlurProxy.BlurType.BlurTypeBlendWallpaper.INSTANCE;
            }
        }
        return ViewBlurProxy.BlurType.BlurTypeNon.INSTANCE;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public final boolean couldFrontScrimBlurAnim() {
        ScrimState state = ((ScrimController) this.scrimController.get()).getState();
        boolean z = false;
        ScrimState scrimState = ScrimState.BOUNCER_SCRIMMED;
        if (state == scrimState && ((ScrimControllerEx) this.scrimControllerExImp.get()).getOldState() == scrimState) {
            KgdLogUtil.i(TAG, "startFrontScrimBlurAnim but scrim_bouncered");
            return false;
        }
        KgdLogUtil.i(TAG, "state=" + ((ScrimController) this.scrimController.get()).getState() + " oldState=" + ((ScrimControllerEx) this.scrimControllerExImp.get()).getOldState());
        boolean z2 = ((ScrimControllerEx) this.scrimControllerExImp.get()).getScrimBehindBlurAmount() == 1.0f;
        boolean zIsLowGaussianLevel = ScrimUtil.isLowGaussianLevel((Context) this.context.get(), false);
        if (!z2 && !zIsLowGaussianLevel) {
            z = true;
        }
        if (!z) {
            KgdLogUtil.i(TAG, "startFrontScrimBlurAnim but could not");
            if (((ScrimController) this.scrimController.get()).getState() == scrimState && !((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardGoingAway) {
                setFrontScrimBlurAmount(1.0f, "couldNotFrontScrimBlurAnim");
                setKeyguardPanelAlpha(0.0f);
            }
        }
        return z;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void dump(PrintWriter printWriter, String[] strArr) {
        BlurConfig blurConfig;
        printWriter.println("ScrimBlurStateUtils scrimInFront.blurType = " + ((ScrimController) this.scrimController.get()).getScrimInFront().getExt().getBlurType());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("ScrimBlurStateUtils scrimInFront.targetAlpha = ", ((ScrimController) this.scrimController.get()).getScrimInFront().getExt().getTargetAlpha(), printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("ScrimBlurStateUtils scrimInFront.alpha = ", ((ScrimController) this.scrimController.get()).getScrimInFront().getAlpha(), printWriter);
        ViewBlurProxy viewBlurProxy = ((ScrimController) this.scrimController.get()).getScrimInFront().getExt().getViewBlurProxy();
        printWriter.println("ScrimBlurStateUtils scrimInFront.blurColor = " + ((viewBlurProxy == null || (blurConfig = viewBlurProxy.getBlurConfig()) == null) ? null : Integer.valueOf(blurConfig.getBlurColor())));
        printWriter.println("ScrimBlurStateUtils scrimInFront.viewAlpha = " + ((ScrimController) this.scrimController.get()).getScrimInFront().getViewAlpha());
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("ScrimBlurStateUtils currentFrontBlurAmount = ", getCurrentFrontBlurAmount(), printWriter);
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public float getControlCenterFraction() {
        return ((ScrimController) this.scrimController.get()).getQsExpansion();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public float getCurrentFrontBlurAmount() {
        return this.currentFrontBlurAmount;
    }

    public final ScrimState getCurrentState() {
        return ((ScrimController) this.scrimController.get()).getState();
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public boolean getFrontScrimBlurAnimRunning() {
        return this.frontScrimBlurAnimRunning;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.oplusos.systemui.common.blurability.ViewBlurProxy.BlurType getFrontScrimBlurType() {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl.getFrontScrimBlurType():com.oplusos.systemui.common.blurability.ViewBlurProxy$BlurType");
    }

    public final boolean hasImmersiveBgForFrontScrim() {
        ImmersiveCardControl immersiveCardControl = (ImmersiveCardControl) this.immersiveCardControl.get();
        if (immersiveCardControl.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue()) == null) {
            return false;
        }
        ImmersiveCardControl immersiveCardControl2 = (ImmersiveCardControl) this.immersiveCardControl.get();
        Integer numCurrImmersiveBgType = immersiveCardControl2.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl2.lockScreenExtStateController.get()).getExtStateEvent().getValue());
        return numCurrImmersiveBgType == null || numCurrImmersiveBgType.intValue() != 2;
    }

    public final boolean isBouncerActive() {
        ScrimState state = ((ScrimController) this.scrimController.get()).getState();
        return state == ScrimState.BOUNCER || state == ScrimState.BOUNCER_SCRIMMED || ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mPrimaryBouncerShowing || ((ScrimControllerEx) this.scrimControllerExImp.get()).isEnteringBouncer();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isFrontScrimFbeMode() {
        /*
            r3 = this;
            com.oplus.keyguard.utils.KeyguardUtils$Companion r0 = com.oplus.keyguard.utils.KeyguardUtils.Companion
            dagger.Lazy r1 = r3.context
            java.lang.Object r1 = r1.get()
            android.content.Context r1 = (android.content.Context) r1
            boolean r0 = r0.isSystemFbeMode(r1)
            r1 = 1
            if (r0 == 0) goto L12
            return r1
        L12:
            java.lang.Boolean r0 = r3.earlyFbeMode
            if (r0 == 0) goto L1b
            boolean r3 = r0.booleanValue()
            return r3
        L1b:
            int r0 = com.android.keyguard.KeyguardUpdateMonitor.getCurrentUser()
            boolean r2 = android.os.storage.StorageManager.isCeStorageUnlocked(r0)
            if (r2 != 0) goto L3f
            com.android.internal.widget.LockPatternUtils r2 = r3.lockPatternUtils
            boolean r0 = r2.isSecure(r0)
            if (r0 == 0) goto L3f
            com.oplus.systemui.keyguard.lockdead.LockDeadUtil r0 = com.oplus.systemui.keyguard.lockdead.LockDeadUtil.INSTANCE
            r0.getClass()
            boolean r0 = com.oplus.systemui.keyguard.lockdead.LockDeadUtil.isLockDeadState
            if (r0 != 0) goto L3f
            com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl r0 = r3.keyguardVerifyManager
            boolean r0 = r0.hasDisableFbeMode()
            if (r0 != 0) goto L3f
            goto L40
        L3f:
            r1 = 0
        L40:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r3.earlyFbeMode = r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl.isFrontScrimFbeMode():boolean");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void setControlCenterFraction(float f) {
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void setCurrentFrontBlurAmount(float f) {
        this.currentFrontBlurAmount = f;
    }

    public final void setCurrentState(ScrimState scrimState) {
        this.currentState = scrimState;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x02b6  */
    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setFrontScrimBlurAmount(float r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl.setFrontScrimBlurAmount(float, java.lang.String):void");
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void setFrontScrimBlurAnimRunning(boolean z) {
        this.frontScrimBlurAnimRunning = z;
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void setKeyguardPanelAlpha(float f) {
        if (((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSExImpl.get()).enableSeparateNotificationAndQS()) {
            ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSExImpl.get()).setPanelViewAlpha(f);
            return;
        }
        ViewGroup npv = ((ShadeSurface) this.shadeSurface.get()).getNpv();
        ((OplusSeparateNotificationAndQSEx) this.separateNotificationAndQSExImpl.get()).setPanelViewAlpha(1.0f);
        if (npv != null) {
            npv.setAlpha(f);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void setKeyguardPanelAlphaForFbe(float f) {
        if (KeyguardUtils.Companion.isSystemFbeMode((Context) this.context.get())) {
            setKeyguardPanelAlpha(f);
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScrimBlurStateUtilEx
    public void startFrontScrimBlurAnim(float f, long j, final ScrimBlurStateUtilEx.ScrimBlurAnimListener scrimBlurAnimListener) {
        if (getFrontScrimBlurAnimRunning()) {
            KgdLogUtil.i(TAG, "startFrontScrimBlurAnim but scrimFrontanim isRunning");
            return;
        }
        if (couldFrontScrimBlurAnim()) {
            setFrontScrimBlurAnimRunning(true);
            ((ScrimControllerEx) this.scrimControllerExImp.get()).getScrimFrontAlpha();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getCurrentFrontBlurAmount(), f);
            valueAnimatorOfFloat.setDuration(j);
            C22781 c22781 = new C22781();
            c22781.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(c22781);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.statusbar.phone.ScrimBlurStateUtilsExImpl.startFrontScrimBlurAnim.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    ScrimBlurStateUtilsExImpl.this.setFrontScrimBlurAnimRunning(false);
                    super.onAnimationCancel(animator);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ScrimBlurStateUtilsExImpl.this.setFrontScrimBlurAnimRunning(false);
                    ScrimBlurStateUtilEx.ScrimBlurAnimListener scrimBlurAnimListener2 = scrimBlurAnimListener;
                    if (scrimBlurAnimListener2 != null) {
                        scrimBlurAnimListener2.onAnimEnd();
                    }
                    ((ScrimControllerEx) ScrimBlurStateUtilsExImpl.this.scrimControllerExImp.get()).scheduleHiddenBouncerBlurCheck();
                }
            });
            valueAnimatorOfFloat.start();
            KgdLogUtil.i(TAG, "startFrontScrimBlurAnim-exit");
        }
    }
}
