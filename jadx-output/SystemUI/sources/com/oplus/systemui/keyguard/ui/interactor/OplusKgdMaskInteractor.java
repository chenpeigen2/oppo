package com.oplus.systemui.keyguard.ui.interactor;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.DecelerateInterpolator;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusKgdMaskInteractorEx;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.scrim.ScrimViewEx;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ScrimState;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.ui.view.section.OplusKgdMaskSection;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdMaskInteractor implements OplusKgdMaskInteractorEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKgdMaskInteractor";
    private final MutableStateFlow backgroundAlpha = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
    private ValueAnimator backgroundMaskAnimator;
    private final Context context;
    private final Lazy immersiveCardControl;
    private final Lazy keyguardStyleClockControllerImpl;
    private final Lazy kgdMaskSection;
    private final Lazy mainHandler;
    private volatile MaskState maskState;
    private final OplusKgdMaskInteractor$onUiStateChangedRunnable$1 onUiStateChangedRunnable;
    private final Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusPanelKeyguardAnimControllerImpl;
    private final Lazy oplusWallpaperAnimControllerImpl;
    private volatile PanoramicMaskState panoramicMaskState;
    private final Lazy pictorialMediator;
    private final Lazy scrimController;
    private final WakefulnessLifecycle.Observer wakeUpObserver;
    private final Lazy wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MaskState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MaskState[] $VALUES;
        public static final MaskState KEYGUARD;
        public static final MaskState OCCLUDED;
        public static final MaskState PANORAMIC;
        public static final MaskState UNLOCK;
        public static final MaskState WORKSHOP_AOD;

        static {
            MaskState maskState = new MaskState("UNLOCK", 0);
            UNLOCK = maskState;
            MaskState maskState2 = new MaskState("KEYGUARD", 1);
            KEYGUARD = maskState2;
            MaskState maskState3 = new MaskState("PANORAMIC", 2);
            PANORAMIC = maskState3;
            MaskState maskState4 = new MaskState("WORKSHOP_AOD", 3);
            WORKSHOP_AOD = maskState4;
            MaskState maskState5 = new MaskState("OCCLUDED", 4);
            OCCLUDED = maskState5;
            MaskState[] maskStateArr = {maskState, maskState2, maskState3, maskState4, maskState5};
            $VALUES = maskStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(maskStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static MaskState valueOf(String str) {
            return (MaskState) Enum.valueOf(MaskState.class, str);
        }

        public static MaskState[] values() {
            return (MaskState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PanoramicMaskState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PanoramicMaskState[] $VALUES;
        public static final PanoramicMaskState IMMERSIVE;
        public static final PanoramicMaskState NONE;
        public static final PanoramicMaskState PANORAMIC;

        static {
            PanoramicMaskState panoramicMaskState = new PanoramicMaskState("NONE", 0);
            NONE = panoramicMaskState;
            PanoramicMaskState panoramicMaskState2 = new PanoramicMaskState("IMMERSIVE", 1);
            IMMERSIVE = panoramicMaskState2;
            PanoramicMaskState panoramicMaskState3 = new PanoramicMaskState("PANORAMIC", 2);
            PANORAMIC = panoramicMaskState3;
            PanoramicMaskState[] panoramicMaskStateArr = {panoramicMaskState, panoramicMaskState2, panoramicMaskState3};
            $VALUES = panoramicMaskStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(panoramicMaskStateArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static PanoramicMaskState valueOf(String str) {
            return (PanoramicMaskState) Enum.valueOf(PanoramicMaskState.class, str);
        }

        public static PanoramicMaskState[] values() {
            return (PanoramicMaskState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor$onScrimStateChanged$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Choreographer.FrameCallback {
        public /* synthetic */ ViewBlurProxy $scrimFrontProxy;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            ViewBlurProxy viewBlurProxy = this.$scrimFrontProxy;
            if (viewBlurProxy != null) {
                viewBlurProxy.setNeedSyncWindowBlur(false);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor$restorePanoramicMaskAfterImmersiveExit$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ OplusKgdMaskInteractor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.restorePanoramicMaskAfterImmersiveExit();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor$syncOpaqueBackgroundMaskIfWorkshopAod$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20781 implements Runnable {
        public /* synthetic */ String $reason;
        public /* synthetic */ OplusKgdMaskInteractor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.syncOpaqueBackgroundMaskIfWorkshopAod(this.$reason);
        }
    }

    public OplusKgdMaskInteractor(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10) {
        this.context = context;
        this.mainHandler = lazy;
        this.oplusLockScreenWallpaperController = lazy2;
        this.oplusPanelKeyguardAnimControllerImpl = lazy3;
        this.scrimController = lazy4;
        this.keyguardStyleClockControllerImpl = lazy5;
        this.oplusWallpaperAnimControllerImpl = lazy6;
        this.wakefulnessLifecycle = lazy7;
        this.immersiveCardControl = lazy8;
        this.pictorialMediator = lazy9;
        this.kgdMaskSection = lazy10;
        MaskState maskState = MaskState.UNLOCK;
        this.maskState = maskState;
        this.panoramicMaskState = PanoramicMaskState.NONE;
        OplusKgdMaskInteractor$onUiStateChangedRunnable$1 oplusKgdMaskInteractor$onUiStateChangedRunnable$1 = new OplusKgdMaskInteractor$onUiStateChangedRunnable$1();
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.this$0 = this;
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.curState = maskState;
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.reason = "";
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.anim = true;
        VarHandle.storeStoreFence();
        this.onUiStateChangedRunnable = oplusKgdMaskInteractor$onUiStateChangedRunnable$1;
        OplusKgdMaskInteractor$wakeUpObserver$1 oplusKgdMaskInteractor$wakeUpObserver$1 = new OplusKgdMaskInteractor$wakeUpObserver$1();
        oplusKgdMaskInteractor$wakeUpObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeUpObserver = oplusKgdMaskInteractor$wakeUpObserver$1;
    }

    public static void backgroundMaskAnimTo$default(OplusKgdMaskInteractor oplusKgdMaskInteractor, float f, TimeInterpolator timeInterpolator, long j, boolean z, int i) {
        float fFloatValue = ((Number) oplusKgdMaskInteractor.backgroundAlpha.getValue()).floatValue();
        if ((i & 16) != 0) {
            z = false;
        }
        oplusKgdMaskInteractor.getClass();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("backgroundMaskAnimTo animTo fromAlpha=", fFloatValue, " toAlpha=", f, " d=");
            sbM.append(j);
            sbM.append(" animHideWallpaper=");
            sbM.append(z);
            Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat(sbM.toString()));
        }
        ValueAnimator valueAnimator = oplusKgdMaskInteractor.backgroundMaskAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        oplusKgdMaskInteractor.backgroundMaskAnimator = null;
        if (fFloatValue == f || j == 0) {
            ((StateFlowImpl) oplusKgdMaskInteractor.backgroundAlpha).setValue(Float.valueOf(f));
            if (z) {
                oplusKgdMaskInteractor.updateLockscreenShownWallpaperAlpha(1.0f - f);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        OplusKgdMaskInteractor$backgroundMaskAnimTo$2$1 oplusKgdMaskInteractor$backgroundMaskAnimTo$2$1 = new OplusKgdMaskInteractor$backgroundMaskAnimTo$2$1();
        oplusKgdMaskInteractor$backgroundMaskAnimTo$2$1.this$0 = oplusKgdMaskInteractor;
        oplusKgdMaskInteractor$backgroundMaskAnimTo$2$1.$animHideWallpaper = z;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusKgdMaskInteractor$backgroundMaskAnimTo$2$1);
        valueAnimatorOfFloat.addListener(new OplusKgdMaskInteractor$backgroundMaskAnimTo$lambda$13$$inlined$addListener$default$1());
        valueAnimatorOfFloat.start();
        oplusKgdMaskInteractor.backgroundMaskAnimator = valueAnimatorOfFloat;
    }

    public static TimeInterpolator getInterpolator(MaskState maskState, MaskState maskState2) {
        if (maskState2 == MaskState.UNLOCK && maskState == MaskState.PANORAMIC) {
            return OplusKgdAnimParams.INSTANCE.toCOUIStiffnessSpring(OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_MASK_ALPHA_OSPRING_DATA_UNLOCK_TO_ADO());
        }
        MaskState maskState3 = MaskState.KEYGUARD;
        return (maskState2 == maskState3 && maskState == MaskState.WORKSHOP_AOD) ? new DecelerateInterpolator() : (maskState2 == MaskState.WORKSHOP_AOD && (maskState == maskState3 || maskState == MaskState.OCCLUDED)) ? new COUISpringInterpolator(0.99d, 0.0d) : OplusKgdAnimParams.INSTANCE.toCOUIStiffnessSpring(OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_ALPHA_OSPRING_DATA());
    }

    private final float getScreenOffAlphaInPanoramic() {
        if (((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isThirdLiveWallpaperForLockscreenScene()) {
            return 1.0f;
        }
        return OplusKgdAnimParams.PanelPanoramic.INSTANCE.getBACKGROUND_MASK_ALPHA_IN_PANORAMIC().get().floatValue();
    }

    public final void endAllMaskAnim() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.backgroundMaskAnimator;
        if (valueAnimator2 == null || !valueAnimator2.isRunning() || (valueAnimator = this.backgroundMaskAnimator) == null) {
            return;
        }
        valueAnimator.end();
    }

    public final MutableStateFlow getBackgroundAlpha() {
        return this.backgroundAlpha;
    }

    public final float getBackgroundMaskAlphaTo(MaskState maskState) {
        return maskState == MaskState.WORKSHOP_AOD ? SmoothTransitionController.Companion.getInstance(this.context).shouldWindowBeTransparent() ? 0.0f : 1.0f : OplusKgdAnimParams.PanelPanoramic.INSTANCE.getBACKGROUND_MASK_ALPHA_IN_PANORAMIC().get().floatValue();
    }

    public final long getDurationOfMaskBackgroundAlphaAnim(MaskState maskState, MaskState maskState2, boolean z) {
        int iIntValue;
        if (!z) {
            return 0L;
        }
        MaskState maskState3 = MaskState.WORKSHOP_AOD;
        if (maskState == maskState3) {
            if (!SmoothTransitionController.Companion.getInstance(this.context).shouldWindowBeTransparent() && AODDisplayUtil.getInstance(this.context).mKgShowingWhileGoingToSleep) {
                return (ScrimUtil.isLowGaussianLevel(this.context, false) && ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).isBaseClockShowing() && !AODDisplayUtil.getInstance(this.context).mWindowAlreadyShown) ? 280L : 400L;
            }
            return 0L;
        }
        MaskState maskState4 = MaskState.KEYGUARD;
        if (maskState == maskState4 && maskState2 == maskState3) {
            if (SmoothTransitionController.Companion.getInstance(this.context).shouldWindowBeTransparent()) {
                return 0L;
            }
            return (ScrimUtil.isLowGaussianLevel(this.context, false) && ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).isBaseClockShowing()) ? 525L : 750L;
        }
        MaskState maskState5 = MaskState.UNLOCK;
        if (maskState == maskState5 && maskState2 == maskState3) {
            return 0L;
        }
        MaskState maskState6 = MaskState.PANORAMIC;
        if (maskState == maskState6 && maskState2 == maskState5) {
            iIntValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getUNLOCK_TO_PANORAMIC_AOD_MASK_DURATION().get().intValue();
        } else {
            if (maskState2 == maskState6 && maskState == maskState5) {
                return 200L;
            }
            if (maskState == maskState6) {
                iIntValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getLOCKSCREEN_TO_PANORAMIC_AOD_DURATION().get().intValue();
            } else {
                if (maskState != maskState4 || maskState2 != maskState6) {
                    return 0L;
                }
                iIntValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getPANORAMIC_AOD_TO_LOCKSCREEN_DURATION().get().intValue();
            }
        }
        return iIntValue;
    }

    public final PanoramicMaskState getPanoramicMaskState() {
        return this.panoramicMaskState;
    }

    public final void init() {
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).addObserver(this.wakeUpObserver);
    }

    public final boolean isInWorkshopAodState() {
        return this.maskState == MaskState.WORKSHOP_AOD;
    }

    public final void keyguardGoneResetBackgroundMask() {
        MaskState maskState = this.maskState;
        MaskState maskState2 = MaskState.UNLOCK;
        if (maskState != maskState2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->keyguardGoneResetBackgroundMask");
            }
            updateMaskState(maskState2, "KeyguardGone", true);
        }
    }

    public final void onScrimStateChanged(ScrimState scrimState, ScrimState scrimState2) {
        ScrimViewEx ext;
        if (this.maskState == MaskState.PANORAMIC && scrimState == ScrimState.BOUNCER_SCRIMMED && scrimState2 == ScrimState.AOD) {
            ValueAnimator valueAnimator = this.backgroundMaskAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            boolean zShouldUseImmersiveMask = shouldUseImmersiveMask();
            float screenOffAlphaInPanoramic = zShouldUseImmersiveMask ? 0.0f : getScreenOffAlphaInPanoramic();
            if (!zShouldUseImmersiveMask) {
                setPanoramicMaskState(PanoramicMaskState.PANORAMIC);
            }
            ((StateFlowImpl) this.backgroundAlpha).setValue(Float.valueOf(screenOffAlphaInPanoramic));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat("set screen off alpha in bouncer scrim, immersive=" + zShouldUseImmersiveMask + ", alpha=" + screenOffAlphaInPanoramic));
            }
            ScrimView scrimInFront = ((ScrimController) this.scrimController.get()).getScrimInFront();
            ViewBlurProxy viewBlurProxy = (scrimInFront == null || (ext = scrimInFront.getExt()) == null) ? null : ext.getViewBlurProxy();
            if (viewBlurProxy != null) {
                viewBlurProxy.setNeedSyncWindowBlur(true);
            }
            Choreographer choreographer = Choreographer.getInstance();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$scrimFrontProxy = viewBlurProxy;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(anonymousClass2);
        }
        if (scrimState2 == ScrimState.UNLOCKED) {
            updateMaskState(MaskState.UNLOCK, "Scrim_UNLOCKED", true);
        }
    }

    public final void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat("onUiStateChanged=" + smoothTransitionUiState));
        }
        int iOrdinal = smoothTransitionUiState.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                updateMaskState(MaskState.KEYGUARD, LauncherMessenger.KEY_UI_STATE, z);
                return;
            }
            if (iOrdinal == 3) {
                updateMaskState(MaskState.WORKSHOP_AOD, LauncherMessenger.KEY_UI_STATE, z);
                return;
            }
            if (iOrdinal == 5) {
                if (this.maskState == MaskState.UNLOCK && AODDisplayUtil.getInstance(this.context).isOffWhileDreaming()) {
                    z = false;
                }
                updateMaskState(MaskState.PANORAMIC, LauncherMessenger.KEY_UI_STATE, z);
                return;
            }
            setPanoramicMaskState(PanoramicMaskState.NONE);
            ValueAnimator valueAnimator = this.backgroundMaskAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ((StateFlowImpl) this.backgroundAlpha).setValue(Float.valueOf(0.0f));
        }
    }

    public final void restorePanoramicMaskAfterImmersiveExit() {
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Handler handler = (Handler) this.mainHandler.get();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass1);
            return;
        }
        MaskState maskState = this.maskState;
        MaskState maskState2 = MaskState.PANORAMIC;
        if (maskState == maskState2 && SmoothTransitionController.Companion.getInstance(this.context).getCurrentUiState() == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD) {
            ImmersiveCardControl immersiveCardControl = (ImmersiveCardControl) this.immersiveCardControl.get();
            if (immersiveCardControl.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue()) == null) {
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getClass();
                if (KeyguardStyleClockControllerImpl.isLiveClockEnabled()) {
                    return;
                }
                KgdLogUtil.i(TAG, "restorePanoramicMaskAfterImmersiveExit");
                setPanoramicMaskState(PanoramicMaskState.PANORAMIC);
                backgroundMaskAnimTo$default(this, getBackgroundMaskAlphaTo(maskState2), getInterpolator(maskState2, maskState2), getDurationOfMaskBackgroundAlphaAnim(maskState2, maskState2, true), false, 17);
            }
        }
    }

    public final void setPanoramicMaskState(PanoramicMaskState panoramicMaskState) {
        this.panoramicMaskState = panoramicMaskState;
    }

    public final boolean shouldUseImmersiveMask() {
        if (getPanoramicMaskState() == PanoramicMaskState.IMMERSIVE) {
            return true;
        }
        ImmersiveCardControl immersiveCardControl = (ImmersiveCardControl) this.immersiveCardControl.get();
        return immersiveCardControl.currImmersiveBgType((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) immersiveCardControl.lockScreenExtStateController.get()).getExtStateEvent().getValue()) != null;
    }

    public final void syncOpaqueBackgroundMaskIfWorkshopAod(String str) {
        Companion.getClass();
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isFlavorOneDevice()) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isWhiteSwanFoldDevice()) {
                return;
            }
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            Handler handler = (Handler) this.mainHandler.get();
            RunnableC20781 runnableC20781 = new RunnableC20781();
            runnableC20781.this$0 = this;
            runnableC20781.$reason = str;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(runnableC20781);
            return;
        }
        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.context);
        SmoothTransitionController companion = SmoothTransitionController.Companion.getInstance(this.context);
        if (companion.shouldWindowBeTransparent() || aODDisplayUtil.mKgShowingWhileGoingToSleep) {
            return;
        }
        boolean z = false;
        boolean z2 = this.maskState == MaskState.WORKSHOP_AOD && companion.getUiState() == SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD;
        boolean zIsAppearAnimStarted = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardAppearAnimController().isAppearAnimStarted();
        if (!z2 && !zIsAppearAnimStarted && aODDisplayUtil.isWorkshopProcessType() && SmoothTransitionController.isGoingToSleep && (this.maskState == MaskState.UNLOCK || companion.getUiState() == SmoothTransitionController.SmoothTransitionUiState.UNLOCK)) {
            z = true;
        }
        if ((z2 || z) && ((OplusKgdMaskSection) this.kgdMaskSection.get()).setMaskViewAlphaIfNeeded(1.0f)) {
            ValueAnimator valueAnimator = this.backgroundMaskAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ((StateFlowImpl) this.backgroundAlpha).setValue(Float.valueOf(1.0f));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MaskState maskState = this.maskState;
                SmoothTransitionController.SmoothTransitionUiState uiState = companion.getUiState();
                StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("syncOpaqueBackgroundMask alpha=1 reason=", str, " alreadyWorkshop=", z2, " appearStarted=");
                sbM.append(zIsAppearAnimStarted);
                sbM.append(" maskState=");
                sbM.append(maskState);
                sbM.append(" uiState=");
                sbM.append(uiState);
                Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat(sbM.toString()));
            }
        }
    }

    public final void updateLockscreenShownWallpaperAlpha(float f) {
        ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).updateLockscreenShownWallpaperAlpha(f);
    }

    public final void updateMaskState(MaskState maskState, String str, boolean z) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            updateMaskStateInner(maskState, str, z);
            return;
        }
        if (((Handler) this.mainHandler.get()).hasCallbacks(this.onUiStateChangedRunnable)) {
            ((Handler) this.mainHandler.get()).removeCallbacks(this.onUiStateChangedRunnable);
        }
        OplusKgdMaskInteractor$onUiStateChangedRunnable$1 oplusKgdMaskInteractor$onUiStateChangedRunnable$1 = this.onUiStateChangedRunnable;
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.setCurState(maskState);
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.setReason(str);
        oplusKgdMaskInteractor$onUiStateChangedRunnable$1.setAnim(z);
        ((Handler) this.mainHandler.get()).postAtFrontOfQueue(this.onUiStateChangedRunnable);
    }

    public final void updateMaskStateInner(MaskState maskState, String str, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat("curState=" + this.maskState + " animTo=" + maskState + " reason=" + str + " anim=" + z));
        }
        if (this.maskState == maskState) {
            return;
        }
        MaskState maskState2 = this.maskState;
        this.maskState = maskState;
        MaskState maskState3 = MaskState.PANORAMIC;
        if (maskState != maskState3) {
            setPanoramicMaskState(PanoramicMaskState.NONE);
        }
        float backgroundMaskAlphaTo = getBackgroundMaskAlphaTo(maskState);
        long durationOfMaskBackgroundAlphaAnim = getDurationOfMaskBackgroundAlphaAnim(maskState, maskState2, z);
        TimeInterpolator interpolator = getInterpolator(maskState, maskState2);
        int iOrdinal = maskState.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                backgroundMaskAnimTo$default(this, 0.0f, interpolator, durationOfMaskBackgroundAlphaAnim, maskState2 == maskState3 && ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isThirdLiveWallpaperForLockscreenScene(), 1);
            } else if (iOrdinal == 2) {
                if (maskState2 == MaskState.KEYGUARD) {
                    if (!shouldUseImmersiveMask()) {
                        OplusPanelKeyguardAnimControllerImpl.SleepScene sleepScene = ((OplusPanelKeyguardAnimControllerImpl) this.oplusPanelKeyguardAnimControllerImpl.get()).getSleepScene();
                        if (sleepScene == OplusPanelKeyguardAnimControllerImpl.SleepScene.BOUNCER || sleepScene == OplusPanelKeyguardAnimControllerImpl.SleepScene.BOUNCER_SCRIM || sleepScene == OplusPanelKeyguardAnimControllerImpl.SleepScene.QS || sleepScene == OplusPanelKeyguardAnimControllerImpl.SleepScene.SHADE_LOCKED) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->".concat("setUpMaskInAdvanceIfInSpecialScene sleepScene=" + sleepScene));
                            }
                            float fFloatValue = OplusKgdAnimParams.PanelPanoramic.INSTANCE.getBACKGROUND_MASK_ALPHA_IN_PANORAMIC().get().floatValue();
                            setPanoramicMaskState(PanoramicMaskState.PANORAMIC);
                            ((StateFlowImpl) this.backgroundAlpha).setValue(Float.valueOf(fFloatValue));
                        }
                    } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKgdMaskInteractor-->setUpMaskInAdvanceIfInSpecialScene skip for immersive");
                    }
                }
                if (shouldUseImmersiveMask()) {
                    KgdLogUtil.i(TAG, "immersive show no mask_aod");
                    backgroundMaskAnimTo$default(this, 0.0f, interpolator, durationOfMaskBackgroundAlphaAnim, false, 17);
                } else {
                    ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getClass();
                    if (KeyguardStyleClockControllerImpl.isLiveClockEnabled() && !((PictorialMediator) this.pictorialMediator.get()).isAutoPlaySwitchOn()) {
                        KgdLogUtil.i(TAG, "Weather or Orbuculum clock enable, not show aod_bg_mask.");
                        backgroundMaskAnimTo$default(this, 0.0f, interpolator, durationOfMaskBackgroundAlphaAnim, false, 17);
                    } else if (((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isThirdLiveWallpaperForLockscreenScene()) {
                        setPanoramicMaskState(PanoramicMaskState.PANORAMIC);
                        backgroundMaskAnimTo$default(this, 1.0f, interpolator, durationOfMaskBackgroundAlphaAnim, true, 1);
                    } else {
                        setPanoramicMaskState(PanoramicMaskState.PANORAMIC);
                        backgroundMaskAnimTo$default(this, backgroundMaskAlphaTo, interpolator, durationOfMaskBackgroundAlphaAnim, false, 17);
                    }
                }
            } else {
                if (iOrdinal != 3 && iOrdinal != 4) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                backgroundMaskAnimTo$default(this, backgroundMaskAlphaTo, interpolator, durationOfMaskBackgroundAlphaAnim, false, 17);
            }
        } else {
            backgroundMaskAnimTo$default(this, 0.0f, interpolator, durationOfMaskBackgroundAlphaAnim, false, 17);
        }
        if ((maskState2 != maskState3 || maskState == MaskState.KEYGUARD) && (maskState2 == maskState3 || maskState != MaskState.UNLOCK)) {
            return;
        }
        updateLockscreenShownWallpaperAlpha(1.0f);
    }
}
