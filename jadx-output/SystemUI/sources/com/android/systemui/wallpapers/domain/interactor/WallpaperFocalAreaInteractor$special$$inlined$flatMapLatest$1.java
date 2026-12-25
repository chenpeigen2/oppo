package com.android.systemui.wallpapers.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WallpaperFocalAreaInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = wallpaperFocalAreaInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1 = new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return wallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowOnStart;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow startedKeyguardTransitionStep = this.this$0.keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
                WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 = new WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2(0);
                wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2);
                KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.keyguardTransitionInteractor;
                Edge.Companion companion = Edge.Companion;
                Flow flowTransition = keyguardTransitionInteractor.transition(companion.create((KeyguardState) null, Scenes.Lockscreen), Edge.Companion.create$default(companion, null, KeyguardState.LOCKSCREEN, 1));
                WallpaperFocalAreaInteractor$special$$inlined$filter$2 wallpaperFocalAreaInteractor$special$$inlined$filter$2 = new WallpaperFocalAreaInteractor$special$$inlined$filter$2(1);
                wallpaperFocalAreaInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flowTransition;
                VarHandle.storeStoreFence();
                WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2 wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22 = new WallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$2(1);
                wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22.$this_unsafeTransform$inlined = wallpaperFocalAreaInteractor$special$$inlined$filter$2;
                VarHandle.storeStoreFence();
                flowOnStart = FlowKt.onStart(FlowKt.merge(flowDistinctUntilChanged, wallpaperFocalAreaInteractor$shouldCollectFocalArea$lambda$4$$inlined$map$22), new WallpaperFocalAreaInteractor$shouldCollectFocalArea$1$5(2, null));
            } else {
                flowOnStart = FlowKt.flowOf(Boxing.boxBoolean(false));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutine_suspended) {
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
