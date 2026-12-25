package com.android.systemui.power.domain.interactor;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.camera.CameraGestureHelper;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.data.repository.PowerRepository;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PowerInteractor {
    private static final String FSI_WAKE_WHY = "full_screen_intent";
    public static boolean emitDuplicateWakefulnessValue;
    private final Provider cameraGestureHelper;
    private final StateFlow detailedWakefulness;
    private final SharedFlow detailedWakefulnessEvents;
    private final Lazy deviceEntryInteractor;
    private final StateFlow dozeScreenState;
    private final FalsingCollector falsingCollector;
    private final Flow isAsleep;
    private final Flow isAwake;
    private final Flow isAwakeForAnimations;
    private final StateFlow isInteractive;
    private final Flow powerButtonLaunchEvents;
    private final PowerRepository repository;
    private final ScreenOffAnimationController screenOffAnimationController;
    private final StateFlow screenPowerState;
    private final StatusBarStateController statusBarStateController;
    public static final Companion Companion = new Companion();
    private static final Function2 checkEquivalentUnlessEmitDuplicatesUnderTest = new PowerInteractor$$ExternalSyntheticLambda0();

    public PowerInteractor(PowerRepository powerRepository, FalsingCollector falsingCollector, ScreenOffAnimationController screenOffAnimationController, StatusBarStateController statusBarStateController, Provider provider, Lazy lazy) {
        this.repository = powerRepository;
        this.falsingCollector = falsingCollector;
        this.screenOffAnimationController = screenOffAnimationController;
        this.statusBarStateController = statusBarStateController;
        this.cameraGestureHelper = provider;
        this.deviceEntryInteractor = lazy;
        this.isInteractive = powerRepository.isInteractive();
        this.detailedWakefulness = powerRepository.getWakefulness();
        this.detailedWakefulnessEvents = powerRepository.getWakefulnessEvents();
        StateFlow wakefulness = powerRepository.getWakefulness();
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$1 = new PowerInteractor$special$$inlined$map$1(0);
        powerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = wakefulness;
        VarHandle.storeStoreFence();
        Function2 function2 = checkEquivalentUnlessEmitDuplicatesUnderTest;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(powerInteractor$special$$inlined$map$1, function2);
        this.isAwake = flowDistinctUntilChanged;
        StateFlow wakefulness2 = powerRepository.getWakefulness();
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$12 = new PowerInteractor$special$$inlined$map$1(1);
        powerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = wakefulness2;
        VarHandle.storeStoreFence();
        this.isAwakeForAnimations = FlowKt.distinctUntilChanged(powerInteractor$special$$inlined$map$12, function2);
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$13 = new PowerInteractor$special$$inlined$map$1(2);
        powerInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.isAsleep = powerInteractor$special$$inlined$map$13;
        this.screenPowerState = powerRepository.getScreenPowerState();
        this.dozeScreenState = FlowKt.asStateFlow(powerRepository.getDozeScreenState());
        this.powerButtonLaunchEvents = FlowKt.onStart(powerRepository.getPowerButtonLaunchEvents(), new PowerInteractor$powerButtonLaunchEvents$1(2, null));
    }

    public final StateFlow getDetailedWakefulness() {
        return this.detailedWakefulness;
    }

    public final SharedFlow getDetailedWakefulnessEvents() {
        return this.detailedWakefulnessEvents;
    }

    public final StateFlow getDozeScreenState() {
        return this.dozeScreenState;
    }

    public final Flow getPowerButtonLaunchEvents() {
        return this.powerButtonLaunchEvents;
    }

    public final StateFlow getScreenPowerState() {
        return this.screenPowerState;
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        StateFlow stateFlow = this.detailedWakefulness;
        Object objCollect = FlowKt.collect(DiffableExtensionsKt.logDiffsForTable(stateFlow, tableLogBuffer, "", (Diffable) stateFlow.getValue()), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Flow isAsleep() {
        return this.isAsleep;
    }

    public final Flow isAwake() {
        return this.isAwake;
    }

    public final Flow isAwakeForAnimations() {
        return this.isAwakeForAnimations;
    }

    public final StateFlow isInteractive() {
        return this.isInteractive;
    }

    public final boolean isPowerButtonGestureSuppressed() {
        CameraGestureHelper cameraGestureHelper = (CameraGestureHelper) this.cameraGestureHelper.get();
        return (cameraGestureHelper == null || cameraGestureHelper.canCameraGestureBeLaunched(this.statusBarStateController.getState())) ? false : true;
    }

    public final void onCameraLaunchGestureDetected() {
        if (isPowerButtonGestureSuppressed()) {
            return;
        }
        PowerRepository.updateWakefulness$default(this.repository, null, null, WakeSleepReason.POWER_BUTTON, true, 19);
    }

    public final void onFinishedGoingToSleep(boolean z) {
        PowerRepository.updateWakefulness$default(this.repository, WakefulnessState.ASLEEP, null, null, !isPowerButtonGestureSuppressed() && (z || ((WakefulnessModel) this.repository.getWakefulness().getValue()).getPowerButtonLaunchGestureTriggered()), 22);
    }

    public final void onFinishedWakingUp() {
        PowerRepository.updateWakefulness$default(this.repository, WakefulnessState.AWAKE, null, null, false, 14);
    }

    public final void onScreenPowerStateUpdated(ScreenPowerState screenPowerState) {
        this.repository.setScreenPowerState(screenPowerState);
    }

    public final void onStartedGoingToSleep(int i) {
        PowerRepository.updateWakefulness$default(this.repository, WakefulnessState.STARTING_TO_SLEEP, null, WakeSleepReason.Companion.fromPowerManagerSleepReason(i), false, 2);
    }

    public final void onStartedWakingUp(int i, boolean z) {
        PowerRepository.updateWakefulness$default(this.repository, WakefulnessState.STARTING_TO_WAKE, WakeSleepReason.Companion.fromPowerManagerWakeReason(i), null, !isPowerButtonGestureSuppressed() && (z || ((WakefulnessModel) this.repository.getWakefulness().getValue()).getPowerButtonLaunchGestureTriggered()), 20);
    }

    public final void onWalletLaunchGestureDetected() {
        PowerRepository.updateWakefulness$default(this.repository, null, null, null, true, 23);
    }

    public final void wakeUpForFullScreenIntent(String str) {
        if (((WakefulnessModel) this.repository.getWakefulness().getValue()).isAsleep() || this.statusBarStateController.isDozing()) {
            this.repository.wakeUp((str == null || str.length() == 0) ? FSI_WAKE_WHY : FileProvider$$ExternalSyntheticOutline0.m("full_screen_intent%", str), 2);
        }
    }

    public final void wakeUpIfDozing(String str, int i) {
        if (this.statusBarStateController.isDozing() && this.screenOffAnimationController.allowWakeUpIfDozing()) {
            this.repository.wakeUp(str, i);
            this.falsingCollector.onScreenOnFromTouch();
        }
    }

    public final void wakeUpIfDreaming(String str, int i) {
        if (this.statusBarStateController.isDreaming()) {
            this.repository.wakeUp(str, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void setAsleepForTest$default(Companion companion, PowerInteractor powerInteractor, int i, boolean z, int i2) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            companion.setAsleepForTest(powerInteractor, i, z, false);
        }

        public static /* synthetic */ void setAwakeForTest$default(Companion companion, PowerInteractor powerInteractor, int i, boolean z, int i2) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            companion.setAwakeForTest(powerInteractor, i, z, false);
        }

        public final void setAsleepForTest(PowerInteractor powerInteractor, int i, boolean z, boolean z2) {
            PowerInteractor.emitDuplicateWakefulnessValue = z2;
            powerInteractor.onStartedGoingToSleep(i);
            powerInteractor.onFinishedGoingToSleep(z);
        }

        public final void setAwakeForTest(PowerInteractor powerInteractor, int i, boolean z, boolean z2) {
            PowerInteractor.emitDuplicateWakefulnessValue = z2;
            powerInteractor.onStartedWakingUp(i, z);
            powerInteractor.onFinishedWakingUp();
        }

        public final void setScreenPowerState(PowerInteractor powerInteractor, ScreenPowerState screenPowerState) {
            powerInteractor.onScreenPowerStateUpdated(screenPowerState);
        }

        public final void setAsleepForTest(PowerInteractor powerInteractor, int i) {
            setAsleepForTest$default(this, powerInteractor, i, false, 6);
        }

        public final void setAwakeForTest(PowerInteractor powerInteractor, int i) {
            setAwakeForTest$default(this, powerInteractor, i, false, 6);
        }

        public final void setAsleepForTest(PowerInteractor powerInteractor, int i, boolean z) {
            setAsleepForTest$default(this, powerInteractor, i, z, 4);
        }

        public final void setAwakeForTest(PowerInteractor powerInteractor, int i, boolean z) {
            setAwakeForTest$default(this, powerInteractor, i, z, 4);
        }

        public final void setAsleepForTest(PowerInteractor powerInteractor) {
            setAsleepForTest$default(this, powerInteractor, 0, false, 7);
        }

        public final void setAwakeForTest(PowerInteractor powerInteractor) {
            setAwakeForTest$default(this, powerInteractor, 0, false, 7);
        }
    }
}
