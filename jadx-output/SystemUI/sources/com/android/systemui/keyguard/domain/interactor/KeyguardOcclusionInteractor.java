package com.android.systemui.keyguard.domain.interactor;

import android.app.ActivityManager;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository;
import com.android.systemui.keyguard.domain.model.OcclusionStateModel;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardOcclusionInteractor {
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final StateFlow isGoneOrAsleep;
    private final StateFlow isKeyguardOccluded;
    private final StateFlow isShowWhenLockedActivityOnTop;
    private final StateFlow occludingActivityWillDismissKeyguard;
    private final StateFlow occlusionState;
    private final PowerInteractor powerInteractor;
    private final KeyguardOcclusionRepository repository;
    private final Lazy sceneInteractor;
    private final StateFlow showWhenLockedActivityInfo;
    private final StateFlow showWhenLockedActivityLaunchedFromPowerGesture;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor$isKeyguardOccluded$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = KeyguardOcclusionInteractor.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardOcclusionInteractor.this.getClass();
            return Boxing.boxBoolean(z && !z2);
        }
    }

    public KeyguardOcclusionInteractor(CoroutineScope coroutineScope, KeyguardOcclusionRepository keyguardOcclusionRepository, PowerInteractor powerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryInteractor deviceEntryInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, Lazy lazy, Lazy lazy2) {
        this.repository = keyguardOcclusionRepository;
        this.powerInteractor = powerInteractor;
        this.transitionInteractor = keyguardTransitionInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.sceneInteractor = lazy2;
        StateFlow showWhenLockedActivityInfo = keyguardOcclusionRepository.getShowWhenLockedActivityInfo();
        this.showWhenLockedActivityInfo = showWhenLockedActivityInfo;
        boolean z = false;
        z = false;
        KeyguardOcclusionInteractor$special$$inlined$map$1 keyguardOcclusionInteractor$special$$inlined$map$1 = new KeyguardOcclusionInteractor$special$$inlined$map$1(z ? 1 : 0);
        keyguardOcclusionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = showWhenLockedActivityInfo;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(keyguardOcclusionInteractor$special$$inlined$map$1, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.isShowWhenLockedActivityOnTop = stateFlowStateIn;
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(powerInteractor.getDetailedWakefulness(), keyguardTransitionInteractor.isFinishedIn(Scenes.Gone, KeyguardState.GONE), KeyguardOcclusionInteractor$showWhenLockedActivityLaunchedFromPowerGesture$3.INSTANCE);
        KeyguardOcclusionInteractor$special$$inlined$map$2 keyguardOcclusionInteractor$special$$inlined$map$2 = new KeyguardOcclusionInteractor$special$$inlined$map$2(z ? 1 : 0);
        keyguardOcclusionInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        int i = 1;
        KeyguardOcclusionInteractor$special$$inlined$map$1 keyguardOcclusionInteractor$special$$inlined$map$12 = new KeyguardOcclusionInteractor$special$$inlined$map$1(i);
        keyguardOcclusionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        KeyguardOcclusionInteractor$special$$inlined$map$2 keyguardOcclusionInteractor$special$$inlined$map$22 = new KeyguardOcclusionInteractor$special$$inlined$map$2(i);
        keyguardOcclusionInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = keyguardOcclusionInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.showWhenLockedActivityLaunchedFromPowerGesture = FlowKt.stateIn(FlowKt.merge(keyguardOcclusionInteractor$special$$inlined$map$2, keyguardOcclusionInteractor$special$$inlined$map$22), coroutineScope, companion.getEagerly(), bool);
        this.occludingActivityWillDismissKeyguard = FlowKt.stateIn(keyguardInteractor.isKeyguardDismissible(), coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(BooleanFlowOperators.anyOf(FlowKt.onStart(powerInteractor.isAsleep(), new KeyguardOcclusionInteractor$isGoneOrAsleep$1(this, null)), deviceEntryInteractor.isDeviceEntered()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isGoneOrAsleep = stateFlowStateIn2;
        Flow flowCombine = FlowKt.combine(stateFlowStateIn, stateFlowStateIn2, new AnonymousClass1(null));
        SharingStarted sharingStartedWhileSubscribed$default2 = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        boolean zBooleanValue = ((Boolean) stateFlowStateIn.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) stateFlowStateIn2.getValue()).booleanValue();
        if (zBooleanValue && !zBooleanValue2) {
            z = true;
        }
        this.isKeyguardOccluded = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default2, Boolean.valueOf(z));
        this.occlusionState = FlowKt.stateIn(FlowKt.combine(showWhenLockedActivityInfo, stateFlowStateIn2, new KeyguardOcclusionInteractor$occlusionState$1(3, this, KeyguardOcclusionInteractor.class, "calculateOcclusionState", "calculateOcclusionState(Lcom/android/systemui/keyguard/data/model/ShowWhenLockedActivityInfoModel;Z)Lcom/android/systemui/keyguard/domain/model/OcclusionStateModel;", 4)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), (!((ShowWhenLockedActivityInfoModel) showWhenLockedActivityInfo.getValue()).isOnTop || ((Boolean) stateFlowStateIn2.getValue()).booleanValue()) ? OcclusionStateModel.NONE : OcclusionStateModel.LEGACY_OCCLUDED_GENERIC);
    }

    public final StateFlow getOccludingActivityWillDismissKeyguard() {
        return this.occludingActivityWillDismissKeyguard;
    }

    public final StateFlow getOcclusionState() {
        return this.occlusionState;
    }

    public final StateFlow getShowWhenLockedActivityInfo() {
        return this.showWhenLockedActivityInfo;
    }

    public final StateFlow getShowWhenLockedActivityLaunchedFromPowerGesture() {
        return this.showWhenLockedActivityLaunchedFromPowerGesture;
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        Object objCollect = FlowKt.collect(DiffableExtensionsKt.logDiffsForTable(this.occlusionState, tableLogBuffer, "", OcclusionStateModel.NONE), continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final StateFlow isKeyguardOccluded() {
        return this.isKeyguardOccluded;
    }

    public final StateFlow isShowWhenLockedActivityOnTop() {
        return this.isShowWhenLockedActivityOnTop;
    }

    public final void setOccludedFromRemoteAnimation(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.repository.setOccludedFromRemoteAnimation(z, runningTaskInfo);
    }

    public final void setOccludedFromWm(boolean z) {
        this.repository.setOccludedFromWm(z);
    }

    public final boolean shouldTransitionFromPowerButtonGesture() {
        return ((WakefulnessModel) this.powerInteractor.getDetailedWakefulness().getValue()).getPowerButtonLaunchGestureTriggered() && KeyguardState.Companion.deviceIsAsleepInState(this.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo(), null);
    }
}
