package com.android.systemui.keyguard.ui.viewmodel;

import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.domain.interactor.BurnInInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.binder.KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AodBurnInViewModel {
    private final String TAG = "AodBurnInViewModel";
    private final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    private final CoroutineScope applicationScope;
    private final CoroutineScope bgScope;
    private final BurnInInteractor burnInInteractor;
    private final MutableStateFlow burnInParams;
    private final ConfigurationInteractor configurationInteractor;
    private final GoneToAodTransitionViewModel goneToAodTransitionViewModel;
    private final KeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel;
    private final StateFlow movement;
    private final OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel;

    public AodBurnInViewModel(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, BurnInInteractor burnInInteractor, ConfigurationInteractor configurationInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, GoneToAodTransitionViewModel goneToAodTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, KeyguardClockViewModel keyguardClockViewModel) {
        this.bgScope = coroutineScope;
        this.applicationScope = coroutineScope2;
        this.burnInInteractor = burnInInteractor;
        this.configurationInteractor = configurationInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.goneToAodTransitionViewModel = goneToAodTransitionViewModel;
        this.lockscreenToAodTransitionViewModel = lockscreenToAodTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.occludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.keyguardClockViewModel = keyguardClockViewModel;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new BurnInParameters());
        this.burnInParams = MutableStateFlow;
        this.movement = FlowKt.stateIn(FlowKt.transformLatest(MutableStateFlow, new AodBurnInViewModel$special$$inlined$flatMapLatest$1(this, null)), coroutineScope2, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new BurnInModel(0, 0, 0.0f, 15));
    }

    public static final Flow access$burnIn(AodBurnInViewModel aodBurnInViewModel, BurnInParameters burnInParameters) {
        KeyguardTransitionInteractor keyguardTransitionInteractor = aodBurnInViewModel.keyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(companion, null, keyguardState, 1));
        Flow flowTransition2 = aodBurnInViewModel.keyguardTransitionInteractor.transition(Edge.Companion.create$default(companion, keyguardState, null, 2));
        int i = 0;
        AodBurnInViewModel$burnIn$$inlined$map$1 aodBurnInViewModel$burnIn$$inlined$map$1 = new AodBurnInViewModel$burnIn$$inlined$map$1(i);
        aodBurnInViewModel$burnIn$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition2;
        VarHandle.storeStoreFence();
        Flow flowTransition3 = aodBurnInViewModel.keyguardTransitionInteractor.transition(Edge.Companion.create$default(companion, null, KeyguardState.LOCKSCREEN, 1));
        AodBurnInViewModel$burnIn$$inlined$map$1 aodBurnInViewModel$burnIn$$inlined$map$12 = new AodBurnInViewModel$burnIn$$inlined$map$1(1);
        aodBurnInViewModel$burnIn$$inlined$map$12.$this_unsafeTransform$inlined = flowTransition3;
        VarHandle.storeStoreFence();
        AodBurnInViewModel$burnIn$$inlined$map$2 aodBurnInViewModel$burnIn$$inlined$map$2 = new AodBurnInViewModel$burnIn$$inlined$map$2(i);
        aodBurnInViewModel$burnIn$$inlined$map$2.$this_unsafeTransform$inlined = aodBurnInViewModel$burnIn$$inlined$map$12;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(FlowKt.merge(flowTransition, aodBurnInViewModel$burnIn$$inlined$map$1, aodBurnInViewModel$burnIn$$inlined$map$2), new AodBurnInViewModel$burnIn$4(aodBurnInViewModel, null));
        AodBurnInViewModel$burnIn$$inlined$map$1 aodBurnInViewModel$burnIn$$inlined$map$13 = new AodBurnInViewModel$burnIn$$inlined$map$1(2);
        aodBurnInViewModel$burnIn$$inlined$map$13.$this_unsafeTransform$inlined = flowOnStart;
        VarHandle.storeStoreFence();
        return FlowKt.combine(aodBurnInViewModel$burnIn$$inlined$map$13, aodBurnInViewModel.burnInInteractor.burnIn(R.dimen.burn_in_prevention_offset_x, R.dimen.burn_in_prevention_offset_y), new AodBurnInViewModel$burnIn$6(aodBurnInViewModel, burnInParameters, null));
    }

    public final StateFlow getMovement() {
        return this.movement;
    }

    public final void updateBurnInParams(BurnInParameters burnInParameters) {
        MutableStateFlow mutableStateFlow = this.burnInParams;
        int iIntValue = ((Number) burnInParameters.getMinViewY().invoke()).intValue();
        int iIntValue2 = ((Number) burnInParameters.getTopInset().invoke()).intValue();
        if (iIntValue < iIntValue2) {
            Log.w(this.TAG, "minViewY is below topInset: " + burnInParameters + " minViewY=" + iIntValue + " topInset=" + iIntValue2);
            KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0 = new KeyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0();
            keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0.f$0 = iIntValue2;
            VarHandle.storeStoreFence();
            burnInParameters = BurnInParameters.copy$default(burnInParameters, null, keyguardRootViewBinder$OnLayoutChange$$ExternalSyntheticLambda0, null, null, 13);
        }
        mutableStateFlow.setValue(burnInParameters);
    }
}
