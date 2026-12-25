package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.doze.util.BurnInHelperWrapper;
import com.android.systemui.keyguard.domain.interactor.BurnInInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardIndicationAreaViewModel {
    private final CoroutineDispatcher backgroundDispatcher;
    private final Flow burnIn;
    private final BurnInHelperWrapper burnInHelperWrapper;
    private final Flow configurationChange;
    private final Flow indicationAreaTranslationX;
    private final Flow isIndicationAreaPadded;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineDispatcher mainDispatcher;
    private final Flow visible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel$isIndicationAreaPadded$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (KeyguardQuickAffordanceViewModel) obj;
            anonymousClass1.L$1 = (KeyguardQuickAffordanceViewModel) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel = (KeyguardQuickAffordanceViewModel) this.L$0;
            KeyguardQuickAffordanceViewModel keyguardQuickAffordanceViewModel2 = (KeyguardQuickAffordanceViewModel) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(keyguardQuickAffordanceViewModel.isVisible || keyguardQuickAffordanceViewModel2.isVisible);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardIndicationAreaViewModel(KeyguardInteractor keyguardInteractor, BurnInHelperWrapper burnInHelperWrapper, BurnInInteractor burnInInteractor, KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, ConfigurationInteractor configurationInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalSceneInteractor communalSceneInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2) {
        this.keyguardInteractor = keyguardInteractor;
        this.burnInHelperWrapper = burnInHelperWrapper;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mainDispatcher = coroutineDispatcher2;
        this.configurationChange = configurationInteractor.getOnAnyConfigurationChange();
        StateFlow statusBarState = keyguardInteractor.getStatusBarState();
        KeyguardIndicationAreaViewModel$special$$inlined$map$2 keyguardIndicationAreaViewModel$special$$inlined$map$2 = new KeyguardIndicationAreaViewModel$special$$inlined$map$2(2);
        keyguardIndicationAreaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = statusBarState;
        VarHandle.storeStoreFence();
        this.visible = BooleanFlowOperators.anyOf(keyguardIndicationAreaViewModel$special$$inlined$map$2, communalSceneInteractor.isCommunalVisible());
        this.isIndicationAreaPadded = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardQuickAffordancesCombinedViewModel.getStartButton(), keyguardQuickAffordancesCombinedViewModel.getEndButton(), new AnonymousClass1(3, null)));
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.combine(burnInInteractor.burnIn(R.dimen.burn_in_prevention_offset_x, R.dimen.default_burn_in_prevention_offset), keyguardTransitionInteractor.transitionValue(KeyguardState.AOD), new KeyguardIndicationAreaViewModel$burnIn$1(3, null))), coroutineDispatcher);
        this.burnIn = flowFlowOn;
        KeyguardIndicationAreaViewModel$special$$inlined$map$2 keyguardIndicationAreaViewModel$special$$inlined$map$22 = new KeyguardIndicationAreaViewModel$special$$inlined$map$2(0);
        keyguardIndicationAreaViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.indicationAreaTranslationX = FlowKt.flowOn(keyguardIndicationAreaViewModel$special$$inlined$map$22, coroutineDispatcher2);
    }

    public final Flow getConfigurationChange() {
        return this.configurationChange;
    }

    public final Flow getIndicationAreaTranslationX() {
        return this.indicationAreaTranslationX;
    }

    public final Flow getVisible() {
        return this.visible;
    }

    public final Flow indicationAreaTranslationY(int i) {
        Flow flow = this.burnIn;
        KeyguardIndicationAreaViewModel$special$$inlined$map$2 keyguardIndicationAreaViewModel$special$$inlined$map$2 = new KeyguardIndicationAreaViewModel$special$$inlined$map$2(1);
        keyguardIndicationAreaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(keyguardIndicationAreaViewModel$special$$inlined$map$2, this.mainDispatcher);
    }

    public final Flow isIndicationAreaPadded() {
        return this.isIndicationAreaPadded;
    }
}
