package com.oplus.systemui.keyguard.gradientmask;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.ViewController;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController;
import com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView;
import com.oplus.systemui.keyguard.helper.OplusKeyguardBottomAreaColorHelper;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardGradientMaskController extends ViewController implements ConfigurationController.ConfigurationListener {
    public static final Companion Companion = new Companion();
    private static final String NOTIFICATION_UP_EVENT_TYPE_CAPSULE = "capsule";
    private static final String NOTIFICATION_UP_EVENT_TYPE_STACK = "stack";
    private static final String TAG = "OplusKeyguardGradientMaskController";
    private COUISpringAnimation animation;
    private final OplusKeyguardGradientMaskController$bottomColorChangeCallback$1 bottomColorChangeCallback;
    private final Lazy capsuleContainer;
    private final OplusKeyguardGradientMaskView capsuleMaskView;
    private final Lazy configurationController;
    private final Context context;
    private final IObserverListener defaultKeyguardInSettingsListener;
    private final Lazy defaultKeyguardInSettingsObserver;
    private final OplusKeyguardGradientMaskView immersedMaskView;
    private final Lazy immersiveCardControl;
    private final Lazy keyguardBottomAreaColorHelper;
    private final OplusKeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardPlugin keyguardPlugin;
    private final OplusKeyguardGradientMaskController$keyguardStyleServiceCallback$1 keyguardStyleServiceCallback;
    private final Lazy keyguardUpdateMonitor;
    public float lastestClockAlpha;
    private final LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager;
    private final kotlin.Lazy mainScope$delegate;
    private final Runnable maskViewFadeInTask;
    private final Lazy notificationCapsuleInteractor;
    private final Flow notificationTouchUpEventFlow;
    private final Lazy oplusLockScreenWallpaperController;
    private MaskState renderedMaskState;
    private final MaskState renderingMaskState;
    private final Lazy statusBarStateControllerImpl;
    private final OplusKeyguardGradientMaskController$updateMonitorCallback$1 updateMonitorCallback;
    private final UserFileManagerImpl userFileManagerImpl;
    private final OplusKeyguardGradientMaskController$wallpaperChangeCallback$1 wallpaperChangeCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        /* JADX INFO: Access modifiers changed from: private */
        public final int getDisplayId() {
            FeatureOption.INSTANCE.getClass();
            return (FeatureOption.isLargeScreenFolding() && SystemFoldModeObserver.Companion.getInstance().isFolding()) ? 1 : 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class NotificationTouchUpEvent {
        private final String type;
        public final long upTime;

        public NotificationTouchUpEvent(String str, long j) {
            this.type = str;
            this.upTime = j;
        }

        public final String component1() {
            return this.type;
        }

        public final NotificationTouchUpEvent copy(String str, long j) {
            return new NotificationTouchUpEvent(str, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NotificationTouchUpEvent)) {
                return false;
            }
            NotificationTouchUpEvent notificationTouchUpEvent = (NotificationTouchUpEvent) obj;
            return Intrinsics.areEqual(this.type, notificationTouchUpEvent.type) && this.upTime == notificationTouchUpEvent.upTime;
        }

        public final String getType() {
            return this.type;
        }

        public final long getUpTime() {
            return this.upTime;
        }

        public final int hashCode() {
            return Long.hashCode(this.upTime) + (this.type.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(this.upTime, "NotificationTouchUpEvent(type=", this.type, ", upTime=");
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$keyguardStyleServiceCallback$1] */
    public OplusKeyguardGradientMaskController(Context context, OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView, OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView2, Lazy lazy, Lazy lazy2, OplusKeyguardClockViewModel oplusKeyguardClockViewModel, Lazy lazy3, LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager, Lazy lazy4, Lazy lazy5, KeyguardPlugin keyguardPlugin, UserFileManagerImpl userFileManagerImpl, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9) {
        super(oplusKeyguardGradientMaskView);
        this.context = context;
        this.capsuleMaskView = oplusKeyguardGradientMaskView;
        this.immersedMaskView = oplusKeyguardGradientMaskView2;
        this.keyguardUpdateMonitor = lazy;
        this.configurationController = lazy2;
        this.keyguardClockViewModel = oplusKeyguardClockViewModel;
        this.oplusLockScreenWallpaperController = lazy3;
        this.lockScreenNotificationExtStateManager = lockScreenNotificationExtStateManager;
        this.capsuleContainer = lazy4;
        this.keyguardBottomAreaColorHelper = lazy5;
        this.keyguardPlugin = keyguardPlugin;
        this.userFileManagerImpl = userFileManagerImpl;
        this.notificationCapsuleInteractor = lazy6;
        this.defaultKeyguardInSettingsObserver = lazy7;
        this.statusBarStateControllerImpl = lazy8;
        this.immersiveCardControl = lazy9;
        MaskState maskState = new MaskState();
        maskState.setDefaultKeyguard(((DefaultKeyguardInSettingsObserver) lazy7.get()).isDefaultKeyguard);
        this.renderingMaskState = maskState;
        this.renderedMaskState = new MaskState();
        this.lastestClockAlpha = 1.0f;
        this.mainScope$delegate = LazyKt__LazyJVMKt.lazy(new OplusKeyguardGradientMaskController$$ExternalSyntheticLambda0());
        OplusKeyguardGradientMaskController$wallpaperChangeCallback$1 oplusKeyguardGradientMaskController$wallpaperChangeCallback$1 = new OplusKeyguardGradientMaskController$wallpaperChangeCallback$1();
        oplusKeyguardGradientMaskController$wallpaperChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperChangeCallback = oplusKeyguardGradientMaskController$wallpaperChangeCallback$1;
        OplusKeyguardGradientMaskController$updateMonitorCallback$1 oplusKeyguardGradientMaskController$updateMonitorCallback$1 = new OplusKeyguardGradientMaskController$updateMonitorCallback$1();
        oplusKeyguardGradientMaskController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oplusKeyguardGradientMaskController$updateMonitorCallback$1;
        this.keyguardStyleServiceCallback = new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.gradientmask.OplusKeyguardGradientMaskController$keyguardStyleServiceCallback$1
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                int iOrdinal;
                ImmersiveCardControl immersiveCardControl;
                Integer numCurrImmersiveBgType;
                int iOrdinal2 = smoothTransitionUiState.ordinal();
                int i = 0;
                if (iOrdinal2 == 0) {
                    iOrdinal = 0;
                } else if (iOrdinal2 == 1) {
                    iOrdinal = 1;
                } else if (iOrdinal2 != 2) {
                    iOrdinal = 3;
                    if (iOrdinal2 != 3) {
                        iOrdinal = 5;
                        if (iOrdinal2 != 5) {
                            iOrdinal = smoothTransitionUiState.ordinal();
                        }
                    }
                } else {
                    iOrdinal = 2;
                }
                this.this$0.renderingMaskState.setUiState(iOrdinal);
                ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.this$0.lockScreenNotificationExtStateManager.getExtStateEvent().getValue();
                OplusKeyguardGradientMaskController.MaskState maskState2 = this.this$0.renderingMaskState;
                int newState = extStateEvent.getNewState();
                if (newState != 1) {
                    if (newState == 2 && (numCurrImmersiveBgType = (immersiveCardControl = (ImmersiveCardControl) this.this$0.immersiveCardControl.get()).currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue())) != null && numCurrImmersiveBgType.intValue() == 1) {
                        i = 2;
                    }
                } else if (((Number) ((NotificationCapsuleContainer) this.this$0.capsuleContainer.get()).getChildCountFlow().getValue()).intValue() > 0) {
                    i = 1;
                }
                maskState2.setClockSize(i);
                this.this$0.updateMaskViewState("onUiStateChanged", true);
            }
        };
        OplusKeyguardGradientMaskController$bottomColorChangeCallback$1 oplusKeyguardGradientMaskController$bottomColorChangeCallback$1 = new OplusKeyguardGradientMaskController$bottomColorChangeCallback$1();
        oplusKeyguardGradientMaskController$bottomColorChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bottomColorChangeCallback = oplusKeyguardGradientMaskController$bottomColorChangeCallback$1;
        OplusKeyguardGradientMaskController$maskViewFadeInTask$1 oplusKeyguardGradientMaskController$maskViewFadeInTask$1 = new OplusKeyguardGradientMaskController$maskViewFadeInTask$1();
        oplusKeyguardGradientMaskController$maskViewFadeInTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.maskViewFadeInTask = oplusKeyguardGradientMaskController$maskViewFadeInTask$1;
        this.notificationTouchUpEventFlow = FlowKt.callbackFlow(new OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1(this, null));
        OplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1 oplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1 = new OplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1();
        oplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultKeyguardInSettingsListener = oplusKeyguardGradientMaskController$defaultKeyguardInSettingsListener$1;
        init();
    }

    public static final void access$refreshCapsuleMaskSuppression(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController) {
        boolean z = false;
        if (Intrinsics.areEqual(oplusKeyguardGradientMaskController.keyguardPlugin.getStyleDescriptor().getConfigPackageName(), SmoothTransitionController.KEYGUARD_GALLERY_CLOCK)) {
            PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
            if (!pictorialMediator.isAutoPlaySwitchOn() || !pictorialMediator.mPictorialExist) {
                z = true;
            }
        }
        if (oplusKeyguardGradientMaskController.renderingMaskState.getSuppressCapsuleMask() != z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("capsuleMaskSuppressed=", "OplusKeyguardGradientMaskController-->", "SystemUi--Keyguard", z);
            }
            oplusKeyguardGradientMaskController.renderingMaskState.setSuppressCapsuleMask(z);
        }
    }

    private final float getAlpha() {
        View childAt = this.capsuleMaskView.getChildAt(0);
        if (childAt != null) {
            return childAt.getAlpha();
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getMainScope() {
        return (CoroutineScope) this.mainScope$delegate.getValue();
    }

    private final int getVisibility() {
        return this.immersedMaskView.getVisibility() & this.capsuleMaskView.getVisibility();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlpha(float f) {
        View childAt = this.capsuleMaskView.getChildAt(0);
        if (childAt != null) {
            childAt.setAlpha(f);
        }
        View childAt2 = this.immersedMaskView.getChildAt(0);
        if (childAt2 != null) {
            childAt2.setAlpha(f);
        }
    }

    private final void setVisibility(int i) {
        this.capsuleMaskView.setVisibility(i);
        this.immersedMaskView.setVisibility(i);
    }

    public final void disableMask() {
        this.renderingMaskState.setMaskEnable(false);
        updateMaskViewState("disableMask", true);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void enableMask() {
        this.renderingMaskState.setMaskEnable(true);
        updateMaskViewState("enableMask", true);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onOrientationChanged(int i) {
        boolean z = this.renderedMaskState.getUiState() == 2;
        if (this.renderedMaskState.isOcclude || !z) {
            return;
        }
        this.renderingMaskState.setMaskAlpha(0.0f);
        updateMaskViewState("onOrientationChanged", true);
        this.capsuleMaskView.postDelayed(this.maskViewFadeInTask, 650L);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        OplusWallpaperColorManager.INSTANCE.addCallback(this.context, this.wallpaperChangeCallback);
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.updateMonitorCallback);
        ((ConfigurationController) this.configurationController.get()).addCallback(this);
        ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).addCallback(this.bottomColorChangeCallback);
        SmoothTransitionController.Companion.getInstance(this.context).registerSmoothTransitionCallback(this.keyguardStyleServiceCallback, false, true);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).addListener(this.defaultKeyguardInSettingsListener);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new OplusKeyguardGradientMaskController$startCollectingSignals$1(this, null), 3);
        this.renderingMaskState.setAttachedToWindow(true);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        OplusWallpaperColorManager.INSTANCE.removeCallback(this.wallpaperChangeCallback);
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).removeCallback(this.updateMonitorCallback);
        ((ConfigurationController) this.configurationController.get()).removeCallback(this);
        ((OplusKeyguardBottomAreaColorHelper) this.keyguardBottomAreaColorHelper.get()).removeCallback(this.bottomColorChangeCallback);
        SmoothTransitionController.Companion.getInstance(this.context).unregisterSmoothTransitionCallback(this.keyguardStyleServiceCallback);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).removeListener(this.defaultKeyguardInSettingsListener);
        this.renderingMaskState.setAttachedToWindow(false);
    }

    public final void updateMaskViewState(String str, boolean z) {
        int uiState;
        COUISpringAnimation cOUISpringAnimation;
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardSettingProvider$$ExternalSyntheticOutline0.m("updateMaskViewState, reason=", str, "OplusKeyguardGradientMaskController-->", "SystemUi--Keyguard");
        }
        if (Intrinsics.areEqual(this.renderedMaskState, this.renderingMaskState)) {
            return;
        }
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardGradientMaskController-->".concat("updateMaskViewState, renderedMaskState=" + this.renderedMaskState + " , renderingMaskState=" + this.renderingMaskState));
        }
        if (!this.renderingMaskState.isMaskEnable) {
            setVisibility(8);
            return;
        }
        boolean zEquals = str.equals("clockAlpha");
        if (this.renderingMaskState.isDefaultKeyguard) {
            setVisibility(0);
        } else {
            this.capsuleMaskView.setVisibility(8);
            this.immersedMaskView.setVisibility(0);
        }
        if (this.renderingMaskState.getMaskAlpha() != this.renderedMaskState.getMaskAlpha() && !str.equals("restoreWhenOrientationChanged")) {
            this.capsuleMaskView.removeCallbacks(this.maskViewFadeInTask);
        }
        float maskAlpha = this.renderingMaskState.getMaskAlpha();
        if (getVisibility() == 0 && ((cOUISpringAnimation = this.animation) == null || cOUISpringAnimation.mRunning || getAlpha() != maskAlpha)) {
            if (this.animation == null) {
                COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder());
                cOUISpringAnimation2.setSpring(new COUISpringForce().setDampingRatio(1.0f).setBounce(0.0f).setResponse(0.3f));
                cOUISpringAnimation2.setMinimumVisibleChange(0.01f);
                OplusKeyguardGradientMaskController$ensureAnimation$1$1 oplusKeyguardGradientMaskController$ensureAnimation$1$1 = new OplusKeyguardGradientMaskController$ensureAnimation$1$1();
                oplusKeyguardGradientMaskController$ensureAnimation$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                cOUISpringAnimation2.addUpdateListener(oplusKeyguardGradientMaskController$ensureAnimation$1$1);
                this.animation = cOUISpringAnimation2;
            }
            COUISpringAnimation cOUISpringAnimation3 = this.animation;
            if (zEquals) {
                if (cOUISpringAnimation3 != null) {
                    cOUISpringAnimation3.cancel();
                }
                setAlpha(maskAlpha);
            } else {
                if (cOUISpringAnimation3 != null) {
                }
                COUISpringAnimation cOUISpringAnimation4 = this.animation;
                if (cOUISpringAnimation4 != null) {
                    cOUISpringAnimation4.animateToFinalPosition(maskAlpha);
                }
            }
        }
        boolean z2 = true;
        boolean z3 = this.renderingMaskState.getClockSize() != this.renderedMaskState.getClockSize();
        boolean z4 = this.renderingMaskState.getUiState() != this.renderedMaskState.getUiState();
        boolean z5 = this.renderingMaskState.getCanShowMask() != this.renderedMaskState.getCanShowMask();
        boolean z6 = this.renderingMaskState.getSuppressCapsuleMask() != this.renderedMaskState.getSuppressCapsuleMask();
        if (z3 || z4 || z5 || z6) {
            if (this.renderingMaskState.getCanShowMask()) {
                boolean z7 = this.renderingMaskState.getUiState() != 1 && (this.renderingMaskState.getClockSize() != this.renderedMaskState.getClockSize());
                int clockSize = this.renderingMaskState.getClockSize();
                if (clockSize == 0) {
                    int uiState2 = this.renderedMaskState.getUiState();
                    if (uiState2 != 2 && (uiState2 != 5 || ((uiState = this.renderingMaskState.getUiState()) != 2 && uiState != 5))) {
                        z2 = false;
                    }
                    this.capsuleMaskView.updateColorMaskShowingState(z2);
                    this.capsuleMaskView.updateBlurMaskShowingState(z2);
                    this.immersedMaskView.updateBlurMaskShowingState(z2);
                } else if (clockSize != 1) {
                    OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = this.capsuleMaskView;
                    if (clockSize != 2) {
                        oplusKeyguardGradientMaskView.updateColorMaskShowingState(false);
                        this.capsuleMaskView.updateBlurMaskShowingState(false);
                        this.immersedMaskView.updateBlurMaskShowingState(false);
                    } else {
                        oplusKeyguardGradientMaskView.updateColorMaskShowingState(z7);
                        this.capsuleMaskView.updateBlurMaskShowingState(z7);
                        this.immersedMaskView.refreshMaskShowingStateInShowableClockSize(this.renderedMaskState.getUiState(), this.renderingMaskState.getUiState(), this.renderedMaskState.getClockSize());
                    }
                } else {
                    this.immersedMaskView.updateBlurMaskShowingState(z7);
                    this.capsuleMaskView.refreshMaskShowingStateInShowableClockSize(this.renderedMaskState.getUiState(), this.renderingMaskState.getUiState(), this.renderedMaskState.getClockSize());
                }
            } else {
                this.capsuleMaskView.updateColorMaskShowingState(false);
                this.capsuleMaskView.updateBlurMaskShowingState(false);
                this.immersedMaskView.updateBlurMaskShowingState(false);
            }
            View childAt = this.capsuleMaskView.getChildAt(0);
            if (childAt != null) {
                childAt.setVisibility(this.renderingMaskState.getSuppressCapsuleMask() ? 8 : 0);
            }
        }
        this.renderedMaskState = MaskState.copy$default(this.renderingMaskState);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class MaskState {
        public int clockSize;
        public boolean isAttachedToWindow;
        public boolean isDefaultKeyguard;
        public boolean isMaskEnable;
        public boolean isOcclude;
        public boolean isSuperPowerSave;
        public boolean isUserSwitching;
        public float maskAlpha;
        private NotificationTouchUpEvent notificationTouchUpEvent;
        public boolean suppressCapsuleMask;
        public int uiState;

        public MaskState(boolean z, boolean z2, boolean z3, boolean z4, int i, NotificationTouchUpEvent notificationTouchUpEvent, boolean z5, int i2, float f, boolean z6, boolean z7) {
            this.isAttachedToWindow = z;
            this.isOcclude = z2;
            this.isMaskEnable = z3;
            this.isDefaultKeyguard = z4;
            this.clockSize = i;
            this.notificationTouchUpEvent = notificationTouchUpEvent;
            this.isUserSwitching = z5;
            this.uiState = i2;
            this.maskAlpha = f;
            this.isSuperPowerSave = z6;
            this.suppressCapsuleMask = z7;
        }

        public static /* synthetic */ MaskState copy$default(MaskState maskState) {
            return maskState.copy(maskState.isAttachedToWindow, maskState.isOcclude, maskState.isMaskEnable, maskState.isDefaultKeyguard, maskState.clockSize, maskState.notificationTouchUpEvent, maskState.isUserSwitching, maskState.uiState, maskState.maskAlpha, maskState.isSuperPowerSave, maskState.suppressCapsuleMask);
        }

        public final NotificationTouchUpEvent component6() {
            return this.notificationTouchUpEvent;
        }

        public final MaskState copy(boolean z, boolean z2, boolean z3, boolean z4, int i, NotificationTouchUpEvent notificationTouchUpEvent, boolean z5, int i2, float f, boolean z6, boolean z7) {
            return new MaskState(z, z2, z3, z4, i, notificationTouchUpEvent, z5, i2, f, z6, z7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MaskState)) {
                return false;
            }
            MaskState maskState = (MaskState) obj;
            return this.isAttachedToWindow == maskState.isAttachedToWindow && this.isOcclude == maskState.isOcclude && this.isMaskEnable == maskState.isMaskEnable && this.isDefaultKeyguard == maskState.isDefaultKeyguard && this.clockSize == maskState.clockSize && Intrinsics.areEqual(this.notificationTouchUpEvent, maskState.notificationTouchUpEvent) && this.isUserSwitching == maskState.isUserSwitching && this.uiState == maskState.uiState && Float.compare(this.maskAlpha, maskState.maskAlpha) == 0 && this.isSuperPowerSave == maskState.isSuperPowerSave && this.suppressCapsuleMask == maskState.suppressCapsuleMask;
        }

        public final boolean getCanShowMask() {
            return this.isMaskEnable && this.isAttachedToWindow && !this.isSuperPowerSave && !this.isUserSwitching;
        }

        public final int getClockSize() {
            return this.clockSize;
        }

        public final float getMaskAlpha() {
            return this.maskAlpha;
        }

        public final NotificationTouchUpEvent getNotificationTouchUpEvent() {
            return this.notificationTouchUpEvent;
        }

        public final boolean getSuppressCapsuleMask() {
            return this.suppressCapsuleMask;
        }

        public final int getUiState() {
            return this.uiState;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.suppressCapsuleMask) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.maskAlpha, MonoSpline$$ExternalSyntheticOutline0.m(this.uiState, ChangeSize$$ExternalSyntheticOutline0.m((this.notificationTouchUpEvent.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.clockSize, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isAttachedToWindow) * 31, 31, this.isOcclude), 31, this.isMaskEnable), 31, this.isDefaultKeyguard), 31)) * 31, 31, this.isUserSwitching), 31), 31), 31, this.isSuperPowerSave);
        }

        public final void setAttachedToWindow(boolean z) {
            this.isAttachedToWindow = z;
        }

        public final void setClockSize(int i) {
            this.clockSize = i;
        }

        public final void setDefaultKeyguard(boolean z) {
            this.isDefaultKeyguard = z;
        }

        public final void setMaskAlpha(float f) {
            this.maskAlpha = f;
        }

        public final void setMaskEnable(boolean z) {
            this.isMaskEnable = z;
        }

        public final void setNotificationTouchUpEvent(NotificationTouchUpEvent notificationTouchUpEvent) {
            this.notificationTouchUpEvent = notificationTouchUpEvent;
        }

        public final void setOcclude(boolean z) {
            this.isOcclude = z;
        }

        public final void setSuperPowerSave(boolean z) {
            this.isSuperPowerSave = z;
        }

        public final void setSuppressCapsuleMask(boolean z) {
            this.suppressCapsuleMask = z;
        }

        public final void setUiState(int i) {
            this.uiState = i;
        }

        public final void setUserSwitching(boolean z) {
            this.isUserSwitching = z;
        }

        public String toString() {
            boolean z = this.isAttachedToWindow;
            boolean z2 = this.isOcclude;
            boolean z3 = this.isMaskEnable;
            boolean z4 = this.isDefaultKeyguard;
            int i = this.clockSize;
            NotificationTouchUpEvent notificationTouchUpEvent = this.notificationTouchUpEvent;
            boolean z5 = this.isUserSwitching;
            int i2 = this.uiState;
            float f = this.maskAlpha;
            boolean z6 = this.isSuperPowerSave;
            boolean z7 = this.suppressCapsuleMask;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("MaskState(isAttachedToWindow=", ", isOcclude=", ", isMaskEnable=", z, z2);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isDefaultKeyguard=", ", clockSize=", sbM, z3, z4);
            sbM.append(i);
            sbM.append(", notificationTouchUpEvent=");
            sbM.append(notificationTouchUpEvent);
            sbM.append(", isUserSwitching=");
            PromptIconState$$ExternalSyntheticOutline0.m(i2, ", uiState=", ", maskAlpha=", sbM, z5);
            sbM.append(f);
            sbM.append(", isSuperPowerSave=");
            sbM.append(z6);
            sbM.append(", suppressCapsuleMask=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z7);
        }

        public /* synthetic */ MaskState() {
            this(false, false, true, true, -1, new NotificationTouchUpEvent("", 0L), false, 0, 0.0f, false, false);
        }
    }
}
