package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class CommunalHubKt$ObserveScrollEffect$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BaseCommunalViewModel $communalViewModel;
    final /* synthetic */ LazyGridState $gridState;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.CommunalHubKt$ObserveScrollEffect$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ BaseCommunalViewModel $communalViewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            Pair pair = (Pair) obj;
            this.$communalViewModel.onScrollPositionUpdated(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalHubKt$ObserveScrollEffect$1$1(LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Continuation continuation) {
        super(2, continuation);
        this.$gridState = lazyGridState;
        this.$communalViewModel = baseCommunalViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunalHubKt$ObserveScrollEffect$1$1(this.$gridState, this.$communalViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommunalHubKt$ObserveScrollEffect$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyGridState lazyGridState = this.$gridState;
            CommunalHubKt$$ExternalSyntheticLambda36 communalHubKt$$ExternalSyntheticLambda36 = new CommunalHubKt$$ExternalSyntheticLambda36(2);
            communalHubKt$$ExternalSyntheticLambda36.f$0 = lazyGridState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(communalHubKt$$ExternalSyntheticLambda36);
            BaseCommunalViewModel baseCommunalViewModel = this.$communalViewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$communalViewModel = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowSnapshotFlow.collect(anonymousClass2, this) == coroutine_suspended) {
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
