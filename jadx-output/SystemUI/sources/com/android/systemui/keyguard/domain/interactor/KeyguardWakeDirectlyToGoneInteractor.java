package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardWakeDirectlyToGoneInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardWakeDirectlyToGoneInteractor";
    private final Lazy canWakeDirectlyToGone$delegate;
    private final DeviceProvisioningInteractor deviceProvisioningInteractor;
    private final dagger.Lazy deviceUnlockedInteractor;
    private final KeyguardRepository repository;
    private final dagger.Lazy sceneInteractor;
    private final CoroutineScope scope;
    private final StateFlow shouldSuppressKeyguard;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public static StateFlow $r8$lambda$bPXMie2QawOeiZtR4nI6308Rcos(KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor) {
        Flow[] flowArr = {keyguardWakeDirectlyToGoneInteractor.repository.isKeyguardEnabled(), keyguardWakeDirectlyToGoneInteractor.shouldSuppressKeyguard, keyguardWakeDirectlyToGoneInteractor.repository.getBiometricUnlockState(), keyguardWakeDirectlyToGoneInteractor.repository.getCanIgnoreAuthAndReturnToGone(), ((DeviceUnlockedInteractor) keyguardWakeDirectlyToGoneInteractor.deviceUnlockedInteractor.get()).getDeviceUnlockStatus(), ((SceneInteractor) keyguardWakeDirectlyToGoneInteractor.sceneInteractor.get()).getCurrentScene(), keyguardWakeDirectlyToGoneInteractor.deviceProvisioningInteractor.isDeviceProvisioned()};
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1(1);
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1, keyguardWakeDirectlyToGoneInteractor.scope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
    }

    public KeyguardWakeDirectlyToGoneInteractor(CoroutineScope coroutineScope, KeyguardRepository keyguardRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, dagger.Lazy lazy, dagger.Lazy lazy2, DeviceProvisioningInteractor deviceProvisioningInteractor) {
        this.scope = coroutineScope;
        this.repository = keyguardRepository;
        this.transitionInteractor = keyguardTransitionInteractor;
        this.sceneInteractor = lazy;
        this.deviceUnlockedInteractor = lazy2;
        this.deviceProvisioningInteractor = deviceProvisioningInteractor;
        Flow flowIsAwake = powerInteractor.isAwake();
        MutableSharedFlow showNowEvents = keyguardServiceShowLockscreenInteractor.getShowNowEvents();
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1(0);
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = showNowEvents;
        VarHandle.storeStoreFence();
        Flow flowMerge = FlowKt.merge(flowIsAwake, keyguardWakeDirectlyToGoneInteractor$special$$inlined$filter$1);
        KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1();
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowMerge;
        keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        this.shouldSuppressKeyguard = FlowKt.stateIn(keyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        KeyguardWakeDirectlyToGoneInteractor$$ExternalSyntheticLambda0 keyguardWakeDirectlyToGoneInteractor$$ExternalSyntheticLambda0 = new KeyguardWakeDirectlyToGoneInteractor$$ExternalSyntheticLambda0();
        keyguardWakeDirectlyToGoneInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.canWakeDirectlyToGone$delegate = LazyKt__LazyJVMKt.lazy(keyguardWakeDirectlyToGoneInteractor$$ExternalSyntheticLambda0);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new KeyguardWakeDirectlyToGoneInteractor$listenForLockAfterScreenTimeoutState$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new KeyguardWakeDirectlyToGoneInteractor$listenForWakeToClearCanIgnoreAuth$1(this, null), 7);
    }

    public final StateFlow getCanWakeDirectlyToGone() {
        return (StateFlow) this.canWakeDirectlyToGone$delegate.getValue();
    }

    public final StateFlow getShouldSuppressKeyguard() {
        return this.shouldSuppressKeyguard;
    }

    public final void setAwake(boolean z) {
    }
}
