package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.pager.PagerState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.viewmodel.PaginatedGridViewModel;
import java.lang.invoke.VarHandle;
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
final class PaginatedGridLayout$TileGrid$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ PagerState $pagerState;
    final /* synthetic */ PaginatedGridViewModel $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout$TileGrid$2$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ PaginatedGridViewModel $viewModel;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$viewModel.setInFirstPage(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaginatedGridLayout$TileGrid$2$1(PagerState pagerState, PaginatedGridViewModel paginatedGridViewModel, Continuation continuation) {
        super(2, continuation);
        this.$pagerState = pagerState;
        this.$viewModel = paginatedGridViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PaginatedGridLayout$TileGrid$2$1(this.$pagerState, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PaginatedGridLayout$TileGrid$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PagerState pagerState = this.$pagerState;
            PaginatedGridLayout$$ExternalSyntheticLambda3 paginatedGridLayout$$ExternalSyntheticLambda3 = new PaginatedGridLayout$$ExternalSyntheticLambda3(2);
            paginatedGridLayout$$ExternalSyntheticLambda3.f$0 = pagerState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(paginatedGridLayout$$ExternalSyntheticLambda3);
            PaginatedGridViewModel paginatedGridViewModel = this.$viewModel;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$viewModel = paginatedGridViewModel;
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
