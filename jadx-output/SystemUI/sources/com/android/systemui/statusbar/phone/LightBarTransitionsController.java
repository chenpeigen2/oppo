package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.util.MathUtils;
import android.util.TimeUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LightBarTransitionsController implements Dumpable {
    public boolean isSplitScreenChange;
    public final DarkIntensityApplier mApplier;
    public final Callback mCallback;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public float mDarkIntensity;
    public boolean mDispatchDarkPending;
    public final int mDisplayId;
    public float mDozeAmount;
    public GestureNavigationSettingsObserver mGestureNavigationSettingsObserver;
    public final KeyguardStateController mKeyguardStateController;
    public final Handler mMainHandler;
    public boolean mNavigationButtonsForcedVisible;
    public float mNextDarkIntensity;
    public float mPendingDarkIntensity;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public ValueAnimator mTintAnimator;
    public boolean mTintChangePending;
    public boolean mTransitionDeferring;
    public final AnonymousClass2 mTransitionDeferringDoneRunnable;
    public long mTransitionDeferringDuration;
    public long mTransitionDeferringStartTime;
    public boolean mTransitionPending;
    public final AnonymousClass1 mWakefullnessLifeLifecycle;
    public WakefulnessLifecycle mWakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.LightBarTransitionsController$1, reason: invalid class name */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ LightBarTransitionsController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            LightBarTransitionsController lightBarTransitionsController = this.this$0;
            if (lightBarTransitionsController.mDispatchDarkPending) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_STATUSBAR, "LightBarTransitionsController", " onStartedWakingUp mDispatchDarkPending");
                }
                lightBarTransitionsController.dispatchDark();
                lightBarTransitionsController.mDispatchDarkPending = false;
                WakefulnessLifecycle wakefulnessLifecycle = lightBarTransitionsController.mWakefulnessLifecycle;
                if (wakefulnessLifecycle != null) {
                    wakefulnessLifecycle.removeObserver(lightBarTransitionsController.mWakefullnessLifeLifecycle);
                    lightBarTransitionsController.mWakefulnessLifecycle = null;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.LightBarTransitionsController$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ LightBarTransitionsController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mTransitionDeferring = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Callback implements CommandQueue.Callbacks, StatusBarStateController.StateListener {
        public WeakReference mSelf;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionCancelled(int i) throws IllegalArgumentException {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController == null || lightBarTransitionsController.mDisplayId != i) {
                return;
            }
            lightBarTransitionsController.checkForPendingTransitions();
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionFinished(int i) throws IllegalArgumentException {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController == null || lightBarTransitionsController.mDisplayId != i) {
                return;
            }
            lightBarTransitionsController.checkForPendingTransitions();
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionPending(int i, boolean z) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController == null || lightBarTransitionsController.mDisplayId != i) {
                return;
            }
            if (!((KeyguardStateControllerImpl) lightBarTransitionsController.mKeyguardStateController).mKeyguardGoingAway || z) {
                lightBarTransitionsController.mTransitionPending = true;
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionStarting(int i, long j, long j2, boolean z) throws IllegalArgumentException {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController != null) {
                AnonymousClass2 anonymousClass2 = lightBarTransitionsController.mTransitionDeferringDoneRunnable;
                Handler handler = lightBarTransitionsController.mMainHandler;
                if (lightBarTransitionsController.mDisplayId == i) {
                    if (!((KeyguardStateControllerImpl) lightBarTransitionsController.mKeyguardStateController).mKeyguardGoingAway || z) {
                        boolean z2 = lightBarTransitionsController.mTransitionPending;
                        if (z2 && lightBarTransitionsController.mTintChangePending) {
                            lightBarTransitionsController.mTintChangePending = false;
                            float f = lightBarTransitionsController.mPendingDarkIntensity;
                            ((SystemClockImpl) lightBarTransitionsController.mSystemClock).getClass();
                            lightBarTransitionsController.animateIconTint(Math.max(0L, j - android.os.SystemClock.uptimeMillis()), j2, f);
                        } else if (z2) {
                            lightBarTransitionsController.mTransitionDeferring = true;
                            lightBarTransitionsController.mTransitionDeferringStartTime = j;
                            lightBarTransitionsController.mTransitionDeferringDuration = j2;
                            handler.removeCallbacks(anonymousClass2);
                            handler.postAtTime(anonymousClass2, j);
                        }
                        lightBarTransitionsController.mTransitionPending = false;
                    }
                }
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            LightBarTransitionsController lightBarTransitionsController = (LightBarTransitionsController) this.mSelf.get();
            if (lightBarTransitionsController != null) {
                lightBarTransitionsController.mDozeAmount = f2;
                lightBarTransitionsController.dispatchDark();
            }
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
            super.setBiometricContextListener(iBiometricContextListener);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
            super.setQsTiles(strArr);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
            super.setSplitscreenFocus(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
            super.setTopAppHidesStatusBar(z);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
            super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface DarkIntensityApplier {
        void applyDarkIntensity(float f);

        int getTintAnimationDuration();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Factory {
        LightBarTransitionsController create(DarkIntensityApplier darkIntensityApplier);
    }

    public LightBarTransitionsController(Context context, Handler handler, Handler handler2, DarkIntensityApplier darkIntensityApplier, SystemClock systemClock, CommandQueue commandQueue, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefullnessLifeLifecycle = anonymousClass1;
        this.mDispatchDarkPending = false;
        this.isSplitScreenChange = false;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTransitionDeferringDoneRunnable = anonymousClass2;
        this.mApplier = darkIntensityApplier;
        this.mMainHandler = handler;
        this.mSystemClock = systemClock;
        this.mKeyguardStateController = keyguardStateController;
        this.mStatusBarStateController = statusBarStateController;
        this.mCommandQueue = commandQueue;
        Callback callback = new Callback();
        callback.mSelf = new WeakReference(this);
        VarHandle.storeStoreFence();
        this.mCallback = callback;
        commandQueue.addCallback((CommandQueue.Callbacks) callback);
        statusBarStateController.addCallback(callback);
        this.mDozeAmount = statusBarStateController.getDozeAmount();
        this.mContext = context;
        this.mDisplayId = context.getDisplayId();
        LightBarTransitionsController$$ExternalSyntheticLambda1 lightBarTransitionsController$$ExternalSyntheticLambda1 = new LightBarTransitionsController$$ExternalSyntheticLambda1();
        lightBarTransitionsController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        GestureNavigationSettingsObserver gestureNavigationSettingsObserver = new GestureNavigationSettingsObserver(handler, handler2, context, lightBarTransitionsController$$ExternalSyntheticLambda1);
        this.mGestureNavigationSettingsObserver = gestureNavigationSettingsObserver;
        gestureNavigationSettingsObserver.register();
        this.mNavigationButtonsForcedVisible = this.mGestureNavigationSettingsObserver.areNavigationButtonForcedVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIconTintInternal(float f) {
        this.mDarkIntensity = f;
        dispatchDark();
    }

    public final void animateIconTint(long j, long j2, float f) throws IllegalArgumentException {
        if (this.mNextDarkIntensity != f || this.isSplitScreenChange) {
            this.isSplitScreenChange = false;
            ValueAnimator valueAnimator = this.mTintAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.mNextDarkIntensity = f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mDarkIntensity, f);
            this.mTintAnimator = valueAnimatorOfFloat;
            LightBarTransitionsController$$ExternalSyntheticLambda0 lightBarTransitionsController$$ExternalSyntheticLambda0 = new LightBarTransitionsController$$ExternalSyntheticLambda0();
            lightBarTransitionsController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(lightBarTransitionsController$$ExternalSyntheticLambda0);
            this.mTintAnimator.setDuration(j2);
            this.mTintAnimator.setStartDelay(j);
            this.mTintAnimator.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
            final int threadPriority = Process.getThreadPriority(Process.myTid());
            this.mTintAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.phone.LightBarTransitionsController.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) throws SecurityException, IllegalArgumentException {
                    Process.setThreadPriority(threadPriority);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) throws SecurityException, IllegalArgumentException {
                    Process.setThreadPriority(-10);
                }
            });
            this.mTintAnimator.start();
        }
    }

    public final void checkForPendingTransitions() throws IllegalArgumentException {
        LightBarTransitionsController lightBarTransitionsController;
        if (this.mTransitionPending && this.mTintChangePending) {
            this.mTintChangePending = false;
            lightBarTransitionsController = this;
            lightBarTransitionsController.animateIconTint(0L, this.mApplier.getTintAnimationDuration(), this.mPendingDarkIntensity);
        } else {
            lightBarTransitionsController = this;
        }
        lightBarTransitionsController.mTransitionPending = false;
    }

    public final void destroy() {
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.removeObserver(this.mWakefullnessLifeLifecycle);
            this.mWakefulnessLifecycle = null;
        }
        CommandQueue commandQueue = this.mCommandQueue;
        Callback callback = this.mCallback;
        commandQueue.removeCallback((CommandQueue.Callbacks) callback);
        this.mStatusBarStateController.removeCallback(callback);
        this.mGestureNavigationSettingsObserver.unregister();
    }

    public final void dispatchDark() {
        if (this.mKeyguardStateController.getEx().isDeviceInteractive()) {
            this.mApplier.applyDarkIntensity(MathUtils.lerp(this.mDarkIntensity, 0.0f, this.mDozeAmount));
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "LightBarTransitionsController", "dispatchDark return, isDeviceInteractive false");
        }
        this.mDispatchDarkPending = true;
        if (this.mWakefulnessLifecycle == null) {
            WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class);
            this.mWakefulnessLifecycle = wakefulnessLifecycle;
            wakefulnessLifecycle.mObservers.add(this.mWakefullnessLifeLifecycle);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mTransitionDeferring=");
        printWriter.print(this.mTransitionDeferring);
        if (this.mTransitionDeferring) {
            printWriter.println();
            printWriter.print("   mTransitionDeferringStartTime=");
            printWriter.println(TimeUtils.formatUptime(this.mTransitionDeferringStartTime));
            printWriter.print("   mTransitionDeferringDuration=");
            TimeUtils.formatDuration(this.mTransitionDeferringDuration, printWriter);
            printWriter.println();
        }
        printWriter.print("  mTransitionPending=");
        printWriter.print(this.mTransitionPending);
        printWriter.print(" mTintChangePending=");
        printWriter.println(this.mTintChangePending);
        printWriter.print("  mDispatchDarkPending=");
        printWriter.print(this.mDispatchDarkPending);
        printWriter.print("  mPendingDarkIntensity=");
        printWriter.print(this.mPendingDarkIntensity);
        printWriter.print(" mDarkIntensity=");
        printWriter.print(this.mDarkIntensity);
        printWriter.print(" mNextDarkIntensity=");
        printWriter.println(this.mNextDarkIntensity);
        printWriter.print(" mAreNavigationButtonForcedVisible=");
        printWriter.println(this.mNavigationButtonsForcedVisible);
    }

    public float getCurrentDarkIntensity() {
        return this.mDarkIntensity;
    }

    public final void restoreState(Bundle bundle) {
        setIconTintInternal(bundle.getFloat("dark_intensity", 0.0f));
        this.mNextDarkIntensity = this.mDarkIntensity;
    }

    public final void setIconsDark(boolean z, boolean z2) {
        Context context;
        float f = z ? 1.0f : 0.0f;
        if (z2) {
            DarkIntensityApplier darkIntensityApplier = this.mApplier;
            boolean zIsBAnimLevel = false;
            if (darkIntensityApplier != null && (context = this.mContext) != null) {
                if (darkIntensityApplier instanceof NavigationBarTransitions) {
                    zIsBAnimLevel = ScrimUtil.isBAnimLevel(false);
                } else if ((darkIntensityApplier instanceof DarkIconDispatcherImpl) && (ScrimUtil.isLowGaussianLevel(context, false) || ScrimUtil.isC3AnimLevel())) {
                    zIsBAnimLevel = true;
                }
            }
            if (!zIsBAnimLevel) {
                if (this.mTransitionPending) {
                    if (this.mTintChangePending && f == this.mPendingDarkIntensity) {
                        return;
                    }
                    this.mTintChangePending = true;
                    this.mPendingDarkIntensity = f;
                    return;
                }
                if (!this.mTransitionDeferring) {
                    animateIconTint(0L, darkIntensityApplier.getTintAnimationDuration(), f);
                    return;
                }
                long j = this.mTransitionDeferringStartTime;
                ((SystemClockImpl) this.mSystemClock).getClass();
                animateIconTint(Math.max(0L, j - android.os.SystemClock.uptimeMillis()), this.mTransitionDeferringDuration, f);
                return;
            }
        }
        ValueAnimator valueAnimator = this.mTintAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mTintAnimator.cancel();
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "LightBarTransitionsController", " setIconsDark: cancel tintAnimator");
            }
        }
        setIconTintInternal(f);
        this.mNextDarkIntensity = f;
    }

    public void setNavigationSettingsObserver(GestureNavigationSettingsObserver gestureNavigationSettingsObserver) {
        this.mGestureNavigationSettingsObserver = gestureNavigationSettingsObserver;
        this.mNavigationButtonsForcedVisible = gestureNavigationSettingsObserver.areNavigationButtonForcedVisible();
    }

    public void setSplitScreenChange(boolean z) {
        this.isSplitScreenChange = z;
    }
}
