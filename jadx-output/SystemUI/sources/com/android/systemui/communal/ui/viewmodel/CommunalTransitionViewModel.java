package com.android.systemui.communal.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.util.CommunalColors;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToGlanceableHubTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToGlanceableHubTransitionViewModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalTransitionViewModel {
    private final CommunalSceneInteractor communalSceneInteractor;
    private final Flow isUmoOnCommunal;
    private final Flow recentsBackgroundColor;
    private final Flow showCommunalFromOccluded;
    private final Flow showUmoFromGlanceableHubToOccluded;
    private final Flow showUmoFromOccludedToGlanceableHub;
    private final Flow transitionFromOccludedEnded;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel$isUmoOnCommunal$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public CommunalTransitionViewModel(CoroutineScope coroutineScope, CommunalColors communalColors, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, DreamingToGlanceableHubTransitionViewModel dreamingToGlanceableHubTransitionViewModel, GlanceableHubToDreamingTransitionViewModel glanceableHubToDreamingTransitionViewModel, CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor) {
        this.communalSceneInteractor = communalSceneInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.OCCLUDED;
        KeyguardState keyguardState2 = KeyguardState.GLANCEABLE_HUB;
        Flow flowTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, keyguardState2));
        int i = 0;
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$1 = new CommunalTransitionViewModel$special$$inlined$filter$1(i);
        communalTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        CommunalTransitionViewModel$special$$inlined$map$1 communalTransitionViewModel$special$$inlined$map$1 = new CommunalTransitionViewModel$special$$inlined$map$1(i);
        communalTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = communalTransitionViewModel$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.showUmoFromOccludedToGlanceableHub = communalTransitionViewModel$special$$inlined$map$1;
        Flow flowTransition2 = keyguardTransitionInteractor.transition(companion.create(Scenes.Communal, (KeyguardState) null), Edge.Companion.create$default(companion, keyguardState2, null, 2));
        int i2 = 1;
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$12 = new CommunalTransitionViewModel$special$$inlined$filter$1(i2);
        communalTransitionViewModel$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowTransition2;
        VarHandle.storeStoreFence();
        CommunalTransitionViewModel$special$$inlined$map$1 communalTransitionViewModel$special$$inlined$map$12 = new CommunalTransitionViewModel$special$$inlined$map$1(i2);
        communalTransitionViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = communalTransitionViewModel$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.showUmoFromGlanceableHubToOccluded = communalTransitionViewModel$special$$inlined$map$12;
        this.isUmoOnCommunal = FlowKt.stateIn(BooleanFlowOperators.anyOf(communalSceneInteractor.isIdleOnCommunal(), BooleanFlowOperators.allOf(communalSceneInteractor.isCommunalVisible(), FlowKt.onStart(FlowKt.merge(lockscreenToGlanceableHubTransitionViewModel.getShowUmo(), glanceableHubToLockscreenTransitionViewModel.getShowUmo(), dreamingToGlanceableHubTransitionViewModel.getShowUmo(), glanceableHubToDreamingTransitionViewModel.getShowUmo(), communalTransitionViewModel$special$$inlined$map$1, communalTransitionViewModel$special$$inlined$map$12), new AnonymousClass1(2, null)))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.FALSE);
        Flow showCommunalFromOccluded = communalInteractor.getShowCommunalFromOccluded();
        this.showCommunalFromOccluded = showCommunalFromOccluded;
        Flow flowTransition3 = keyguardTransitionInteractor.transition(Edge.Companion.create$default(companion, keyguardState, null, 2));
        CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$13 = new CommunalTransitionViewModel$special$$inlined$filter$1(2);
        communalTransitionViewModel$special$$inlined$filter$13.$this_unsafeTransform$inlined = flowTransition3;
        VarHandle.storeStoreFence();
        this.transitionFromOccludedEnded = communalTransitionViewModel$special$$inlined$filter$13;
        this.recentsBackgroundColor = FlowKt.distinctUntilChanged(FlowKt.combine(showCommunalFromOccluded, communalColors.getBackgroundColor(), communalSettingsInteractor.getCommunalBackground(), new CommunalTransitionViewModel$recentsBackgroundColor$1(4, null)));
    }

    @Deprecated
    public static /* synthetic */ void getShowCommunalFromOccluded$annotations() {
    }

    public final Flow getRecentsBackgroundColor() {
        return this.recentsBackgroundColor;
    }

    public final Flow getShowCommunalFromOccluded() {
        return this.showCommunalFromOccluded;
    }

    public final Flow getTransitionFromOccludedEnded() {
        return this.transitionFromOccludedEnded;
    }

    public final Flow isUmoOnCommunal() {
        return this.isUmoOnCommunal;
    }

    public final void snapToCommunal() {
        CommunalSceneInteractor.snapToScene$default(this.communalSceneInteractor, CommunalScenes.Communal, "transition view model", 0L, null, 12);
    }
}
