package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.WindowManager;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.DejankUtils;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.LiftReveal;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UnlockedScreenOffAnimationController implements WakefulnessLifecycle.Observer, ScreenOffAnimation {
    public float animatorDurationScale = 1.0f;
    private final UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1 animatorDurationScaleObserver;
    public CentralSurfaces centralSurfaces;
    private final Context context;
    private Boolean decidedToAnimateGoingToSleep;
    private final Lazy displayStateInteractorLazy;
    private final Lazy dozeParameters;
    private final GlobalSettings globalSettings;
    private final Handler handler;
    public boolean initialized;
    private final InteractionJankMonitor interactionJankMonitor;
    public boolean lightRevealAnimationPlaying;
    public final ValueAnimator lightRevealAnimator;
    public LightRevealScrim lightRevealScrim;
    private final Lazy notifShadeWindowControllerLazy;
    private final PowerManager powerManager;
    public LightRevealEffect revealEffect;
    private final Lazy shadeLockscreenInteractorLazy;
    public boolean shouldAnimateInKeyguard;
    private final Runnable startLightRevealCallback;
    private final StatusBarStateControllerImpl statusBarStateControllerImpl;
    private final WakefulnessLifecycle wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$startAnimation$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ UnlockedScreenOffAnimationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.powerManager.isInteractive(0)) {
                return;
            }
            UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
            if (unlockedScreenOffAnimationController.shouldAnimateInKeyguard) {
                ((ShadeLockscreenInteractor) unlockedScreenOffAnimationController.shadeLockscreenInteractorLazy.get()).showAodUi();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1] */
    public UnlockedScreenOffAnimationController(Context context, WakefulnessLifecycle wakefulnessLifecycle, StatusBarStateControllerImpl statusBarStateControllerImpl, Lazy lazy, GlobalSettings globalSettings, Lazy lazy2, InteractionJankMonitor interactionJankMonitor, PowerManager powerManager, Lazy lazy3, Lazy lazy4, Handler handler) {
        this.context = context;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.statusBarStateControllerImpl = statusBarStateControllerImpl;
        this.dozeParameters = lazy;
        this.globalSettings = globalSettings;
        this.notifShadeWindowControllerLazy = lazy2;
        this.interactionJankMonitor = interactionJankMonitor;
        this.powerManager = powerManager;
        this.shadeLockscreenInteractorLazy = lazy3;
        this.displayStateInteractorLazy = lazy4;
        this.handler = handler;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$lightRevealAnimator$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
                unlockedScreenOffAnimationController.lightRevealAnimationPlaying = false;
                unlockedScreenOffAnimationController.interactionJankMonitor.end(40);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                boolean zIsMinModeActive = ((DozeParameters) this.this$0.dozeParameters.get()).isMinModeActive();
                UnlockedScreenOffAnimationController unlockedScreenOffAnimationController = this.this$0;
                LightRevealScrim lightRevealScrim = unlockedScreenOffAnimationController.lightRevealScrim;
                if (zIsMinModeActive) {
                    if (lightRevealScrim == null) {
                        lightRevealScrim = null;
                    }
                    lightRevealScrim.setRevealEffect(LiftReveal.INSTANCE);
                } else {
                    if (lightRevealScrim == null) {
                        lightRevealScrim = null;
                    }
                    LightRevealEffect lightRevealEffect = unlockedScreenOffAnimationController.revealEffect;
                    lightRevealScrim.setRevealEffect(lightRevealEffect != null ? lightRevealEffect : null);
                }
                this.this$0.interactionJankMonitor.begin(((NotificationShadeWindowController) this.this$0.notifShadeWindowControllerLazy.get()).getWindowRootView(), 40);
            }
        });
        this.lightRevealAnimator = valueAnimatorOfFloat;
        UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1 = new UnlockedScreenOffAnimationController$special$$inlined$namedRunnable$1();
        unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startLightRevealCallback = unlockedScreenOffAnimationController$special$$inlined$namedRunnable$1;
        this.animatorDurationScaleObserver = new ContentObserver() { // from class: com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController$animatorDurationScaleObserver$1
            {
                super(null);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                this.this$0.updateAnimatorDurationScale();
            }
        };
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim) {
        this.initialized = true;
        this.lightRevealScrim = lightRevealScrim;
        this.revealEffect = lightRevealScrim.getRevealEffect();
        this.centralSurfaces = centralSurfaces;
        updateAnimatorDurationScale();
        this.globalSettings.registerContentObserverSync(Settings.Global.getUriFor(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE), false, (ContentObserver) this.animatorDurationScaleObserver);
        this.wakefulnessLifecycle.mObservers.add(this);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isAnimationPlaying() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isKeyguardShowDelayed() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        if (((DozeParameters) this.dozeParameters.get()).canControlUnlockedScreenOff()) {
            CentralSurfaces centralSurfaces = this.centralSurfaces;
            if (centralSurfaces == null) {
                centralSurfaces = null;
            }
            ((CentralSurfacesImpl) centralSurfaces).updateIsKeyguard(true);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        this.decidedToAnimateGoingToSleep = null;
        this.shouldAnimateInKeyguard = false;
        Runnable runnable = this.startLightRevealCallback;
        boolean z = DejankUtils.STRICT_MODE_ENABLED;
        Assert.isMainThread();
        DejankUtils.sPendingRunnables.remove(runnable);
        Handler handler = DejankUtils.sHandler;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
        this.lightRevealAnimator.cancel();
        this.handler.removeCallbacksAndMessages(null);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean overrideNotificationsDozeAmount() {
        return shouldPlayUnlockedScreenOffAnimation() && this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayDisplayDozeTransition() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayKeyguardShow() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldHideScrimOnWakeUp() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldPlayAnimation() {
        return shouldPlayUnlockedScreenOffAnimation();
    }

    public final boolean shouldPlayUnlockedScreenOffAnimation() {
        if (this.initialized && ((DozeParameters) this.dozeParameters.get()).canControlUnlockedScreenOff() && !Intrinsics.areEqual(this.decidedToAnimateGoingToSleep, Boolean.FALSE) && !Intrinsics.areEqual(Settings.Global.getString(this.context.getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE), "0")) {
            return (!(this.centralSurfaces == null || this.statusBarStateControllerImpl.mIsExpanded) || this.lightRevealAnimationPlaying) && this.statusBarStateControllerImpl.getState() == 0 && this.centralSurfaces != null && !((Boolean) ((DisplayStateInteractor) this.displayStateInteractorLazy.get()).isDefaultDisplayOff().getValue()).booleanValue();
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldShowAodIconsWhenShade() {
        return this.lightRevealAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean startAnimation() {
        if (!shouldPlayUnlockedScreenOffAnimation()) {
            this.decidedToAnimateGoingToSleep = Boolean.FALSE;
            return false;
        }
        this.decidedToAnimateGoingToSleep = Boolean.TRUE;
        boolean zIsMinModeActive = ((DozeParameters) this.dozeParameters.get()).isMinModeActive();
        this.shouldAnimateInKeyguard = !zIsMinModeActive;
        ValueAnimator valueAnimator = this.lightRevealAnimator;
        if (zIsMinModeActive) {
            valueAnimator.setDuration(100L);
        } else {
            valueAnimator.setDuration(500L);
        }
        DejankUtils.postAfterTraversal(this.startLightRevealCallback);
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, (long) (600.0f * this.animatorDurationScale));
        return true;
    }

    public final void updateAnimatorDurationScale() {
        this.animatorDurationScale = WindowManager.fixScale(this.globalSettings.getFloat(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f));
    }
}
