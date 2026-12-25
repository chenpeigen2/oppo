package com.android.systemui.communal.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SceneInteractor $sceneInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, SceneInteractor sceneInteractor, CommunalInteractor communalInteractor) {
        super(3, continuation);
        this.$sceneInteractor$inlined = sceneInteractor;
        this.this$0 = communalInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalInteractor$special$$inlined$flatMapLatest$1 communalInteractor$special$$inlined$flatMapLatest$1 = new CommunalInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$sceneInteractor$inlined, this.this$0);
        communalInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$1;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow currentScene = this.$sceneInteractor$inlined.getCurrentScene();
                CommunalInteractor$isCommunalShowing$lambda$7$$inlined$map$1 communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1 = new CommunalInteractor$isCommunalShowing$lambda$7$$inlined$map$1(0);
                communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = currentScene;
                VarHandle.storeStoreFence();
                communalInteractor$special$$inlined$map$1 = communalInteractor$isCommunalShowing$lambda$7$$inlined$map$1;
            } else {
                Flow desiredScene = this.this$0.getDesiredScene();
                CommunalInteractor$special$$inlined$map$1 communalInteractor$special$$inlined$map$12 = new CommunalInteractor$special$$inlined$map$1(2);
                communalInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = desiredScene;
                VarHandle.storeStoreFence();
                communalInteractor$special$$inlined$map$1 = communalInteractor$special$$inlined$map$12;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, communalInteractor$special$$inlined$map$1, this) == coroutine_suspended) {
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
