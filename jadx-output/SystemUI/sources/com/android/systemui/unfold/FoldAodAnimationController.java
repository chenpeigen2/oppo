package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.ToAodFoldTransitionInteractor;
import com.android.systemui.shade.ShadeFoldAnimator;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.ScreenOffAnimation;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FoldAodAnimationController implements CallbackController, ScreenOffAnimation, WakefulnessLifecycle.Observer {
    public boolean alwaysOnEnabled;
    private Runnable cancelAnimation;
    private final Context context;
    private final DeviceStateManager deviceStateManager;
    private final FoldToAodLatencyTracker foldToAodLatencyTracker;
    private final Lazy foldTransitionInteractor;
    private final GlobalSettings globalSettings;
    public boolean isAnimationPlaying;
    public boolean isFolded;
    public boolean isScrimOpaque;
    private final Lazy keyguardInteractor;
    private final LatencyTracker latencyTracker;
    private final DelayableExecutor mainExecutor;
    private Runnable pendingScrimReadyCallback;
    public boolean shouldPlayAnimation;
    private final Runnable startAnimationRunnable;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    public boolean isFoldHandled = true;
    private final ArrayList<FoldAodAnimationStatus> statusListeners = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface FoldAodAnimationStatus {
        void onFoldToAodAnimationChanged();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class FoldListener extends DeviceStateManager.FoldStateListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.unfold.FoldAodAnimationController$FoldListener$1, reason: invalid class name */
        public final class AnonymousClass1 implements Consumer {
            public /* synthetic */ FoldAodAnimationController this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    this.this$0.isFoldHandled = false;
                }
                this.this$0.isFolded = bool.booleanValue();
                if (bool.booleanValue()) {
                    FoldAodAnimationController foldAodAnimationController = this.this$0.foldToAodLatencyTracker.this$0;
                    if (foldAodAnimationController.shouldStartAnimation()) {
                        foldAodAnimationController.latencyTracker.onActionStart(18);
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class FoldToAodLatencyTracker {
        public /* synthetic */ FoldAodAnimationController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldAodAnimationController$onScreenTurnedOn$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ FoldAodAnimationController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    FoldAodAnimationController foldAodAnimationController = this.this$0;
                    if (foldAodAnimationController.shouldPlayAnimation) {
                        Runnable runnable = foldAodAnimationController.cancelAnimation;
                        if (runnable != null) {
                            runnable.run();
                        }
                        FoldAodAnimationController foldAodAnimationController2 = this.this$0;
                        foldAodAnimationController2.cancelAnimation = foldAodAnimationController2.mainExecutor.executeDelayed(this.this$0.startAnimationRunnable, 0L);
                        this.this$0.shouldPlayAnimation = false;
                        break;
                    }
                    break;
                case 1:
                    this.this$0.foldToAodLatencyTracker.this$0.latencyTracker.onActionEnd(18);
                    break;
                case 2:
                    this.this$0.setAnimationState(false);
                    break;
                case 3:
                    this.this$0.setAnimationState(false);
                    break;
                default:
                    ShadeFoldAnimator shadeFoldAnimator = this.this$0.getShadeFoldAnimator();
                    FoldAodAnimationController foldAodAnimationController3 = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                    anonymousClass1.this$0 = foldAodAnimationController3;
                    VarHandle.storeStoreFence();
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(2);
                    anonymousClass12.this$0 = foldAodAnimationController3;
                    VarHandle.storeStoreFence();
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1(3);
                    anonymousClass13.this$0 = foldAodAnimationController3;
                    VarHandle.storeStoreFence();
                    shadeFoldAnimator.startFoldToAodAnimation(anonymousClass1, anonymousClass12, anonymousClass13);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldAodAnimationController$onScreenTurningOn$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    public final class RunnableC16921 implements Runnable {
        public /* synthetic */ Runnable $onReady;
        public /* synthetic */ FoldAodAnimationController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            FoldAodAnimationController foldAodAnimationController = this.this$0;
            if (foldAodAnimationController.shouldPlayAnimation) {
                boolean z = foldAodAnimationController.isScrimOpaque;
                Runnable runnable = this.$onReady;
                if (z) {
                    runnable.run();
                } else {
                    foldAodAnimationController.pendingScrimReadyCallback = runnable;
                }
            } else if (foldAodAnimationController.isFolded && !foldAodAnimationController.isFoldHandled && foldAodAnimationController.alwaysOnEnabled && ((Boolean) ((KeyguardInteractor) foldAodAnimationController.keyguardInteractor.get()).isDozing().getValue()).booleanValue()) {
                this.this$0.setAnimationState(true);
                this.this$0.getShadeFoldAnimator().prepareFoldToAodAnimation();
                this.$onReady.run();
            } else {
                this.$onReady.run();
            }
            FoldAodAnimationController foldAodAnimationController2 = this.this$0;
            if (foldAodAnimationController2.isFolded) {
                foldAodAnimationController2.isFoldHandled = true;
            }
        }
    }

    public FoldAodAnimationController(DelayableExecutor delayableExecutor, Context context, DeviceStateManager deviceStateManager, WakefulnessLifecycle wakefulnessLifecycle, GlobalSettings globalSettings, LatencyTracker latencyTracker, Lazy lazy, Lazy lazy2) {
        this.mainExecutor = delayableExecutor;
        this.context = context;
        this.deviceStateManager = deviceStateManager;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.globalSettings = globalSettings;
        this.latencyTracker = latencyTracker;
        this.keyguardInteractor = lazy;
        this.foldTransitionInteractor = lazy2;
        FoldToAodLatencyTracker foldToAodLatencyTracker = new FoldToAodLatencyTracker();
        foldToAodLatencyTracker.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldToAodLatencyTracker = foldToAodLatencyTracker;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.startAnimationRunnable = anonymousClass1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShadeFoldAnimator getShadeFoldAnimator() {
        return ((ToAodFoldTransitionInteractor) this.foldTransitionInteractor.get()).getFoldAnimator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnimationState(boolean z) {
        this.shouldPlayAnimation = z;
        this.isAnimationPlaying = z;
        ArrayList<FoldAodAnimationStatus> arrayList = this.statusListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            FoldAodAnimationStatus foldAodAnimationStatus = arrayList.get(i);
            i++;
            foldAodAnimationStatus.onFoldToAodAnimationChanged();
        }
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public void initialize(CentralSurfaces centralSurfaces, ShadeViewController shadeViewController, LightRevealScrim lightRevealScrim) {
        ((ToAodFoldTransitionInteractor) this.foldTransitionInteractor.get()).initialize(shadeViewController.getShadeFoldAnimator());
        DeviceStateManager deviceStateManager = this.deviceStateManager;
        DelayableExecutor delayableExecutor = this.mainExecutor;
        Context context = this.context;
        FoldListener.AnonymousClass1 anonymousClass1 = new FoldListener.AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(delayableExecutor, new FoldListener(context, anonymousClass1));
        this.wakefulnessLifecycle.mObservers.add(this);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isAnimationPlaying() {
        return this.isAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean isKeyguardHideDelayed() {
        return this.isAnimationPlaying;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void onAlwaysOnChanged(boolean z) {
        this.alwaysOnEnabled = z;
    }

    public final void onScreenTurnedOn() {
        DelayableExecutor delayableExecutor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    public final void onScreenTurningOn(Runnable runnable) {
        DelayableExecutor delayableExecutor = this.mainExecutor;
        RunnableC16921 runnableC16921 = new RunnableC16921();
        runnableC16921.this$0 = this;
        runnableC16921.$onReady = runnable;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(runnableC16921);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final void onScrimOpaqueChanged(boolean z) {
        this.isScrimOpaque = z;
        if (z) {
            Runnable runnable = this.pendingScrimReadyCallback;
            if (runnable != null) {
                runnable.run();
            }
            this.pendingScrimReadyCallback = null;
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        if (this.isAnimationPlaying) {
            this.foldToAodLatencyTracker.this$0.latencyTracker.onActionCancel(18);
            Runnable runnable = this.cancelAnimation;
            if (runnable != null) {
                runnable.run();
            }
            getShadeFoldAnimator().cancelFoldToAodAnimation();
        }
        setAnimationState(false);
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldAnimateDozingChange() {
        return !this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldDelayDisplayDozeTransition() {
        return this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldPlayAnimation() {
        return this.shouldPlayAnimation;
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean shouldShowAodIconsWhenShade() {
        return this.shouldPlayAnimation;
    }

    public final boolean shouldStartAnimation() {
        return this.alwaysOnEnabled && this.wakefulnessLifecycle.getLastSleepReason() == 13 && !Intrinsics.areEqual(this.globalSettings.getString(VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE), "0");
    }

    @Override // com.android.systemui.statusbar.phone.ScreenOffAnimation
    public final boolean startAnimation() {
        if (!shouldStartAnimation()) {
            setAnimationState(false);
            return false;
        }
        setAnimationState(true);
        getShadeFoldAnimator().prepareFoldToAodAnimation();
        return true;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void addCallback(FoldAodAnimationStatus foldAodAnimationStatus) {
        this.statusListeners.add(foldAodAnimationStatus);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public void removeCallback(FoldAodAnimationStatus foldAodAnimationStatus) {
        this.statusListeners.remove(foldAodAnimationStatus);
    }
}
