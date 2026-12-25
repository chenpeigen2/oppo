package com.android.systemui.communal;

import android.app.DreamManager;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.Utils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalDreamStartable implements CoreStartable {
    private final CoroutineScope bgScope;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final DreamManager dreamManager;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final PowerInteractor powerInteractor;
    private final Flow startDream;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.CommunalDreamStartable$start$4, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalDreamStartable.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass4) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            CommunalDreamStartable.this.dreamManager.startDream();
            return Unit.INSTANCE;
        }
    }

    public CommunalDreamStartable(PowerInteractor powerInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, DreamManager dreamManager, CommunalSceneInteractor communalSceneInteractor, CoroutineScope coroutineScope) {
        this.powerInteractor = powerInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.dreamManager = dreamManager;
        this.communalSceneInteractor = communalSceneInteractor;
        this.bgScope = coroutineScope;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(Scenes.Communal, KeyguardState.GLANCEABLE_HUB);
        CommunalDreamStartable$special$$inlined$map$1 communalDreamStartable$special$$inlined$map$1 = new CommunalDreamStartable$special$$inlined$map$1(0);
        communalDreamStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        Flow flowAllOf = BooleanFlowOperators.allOf(communalDreamStartable$special$$inlined$map$1, BooleanFlowOperators.not(keyguardInteractor.isDreamingAny()), keyguardInteractor.isKeyguardShowing(), BooleanFlowOperators.not(communalSceneInteractor.isLaunchingWidget()), BooleanFlowOperators.not(keyguardInteractor.isKeyguardOccluded()));
        CommunalDreamStartable$special$$inlined$map$1 communalDreamStartable$special$$inlined$map$12 = new CommunalDreamStartable$special$$inlined$map$1(1);
        communalDreamStartable$special$$inlined$map$12.$this_unsafeTransform$inlined = flowAllOf;
        VarHandle.storeStoreFence();
        this.startDream = communalDreamStartable$special$$inlined$map$12;
    }

    public final Flow getStartDream() {
        return this.startDream;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!this.communalSettingsInteractor.isCommunalFlagEnabled() || this.communalSettingsInteractor.isV2FlagEnabled()) {
            return;
        }
        Utils.Companion companion = Utils.Companion;
        Flow flow = this.startDream;
        Flow flowIsAwake = this.powerInteractor.isAwake();
        CommunalDreamStartable$$ExternalSyntheticLambda0 communalDreamStartable$$ExternalSyntheticLambda0 = new CommunalDreamStartable$$ExternalSyntheticLambda0();
        communalDreamStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(companion.sampleFilter(flow, flowIsAwake, communalDreamStartable$$ExternalSyntheticLambda0), new AnonymousClass4(null)), this.bgScope);
    }
}
