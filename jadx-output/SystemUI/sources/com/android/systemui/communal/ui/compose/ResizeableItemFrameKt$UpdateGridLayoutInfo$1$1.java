package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $currentSpan;
    final /* synthetic */ Density $density;
    final /* synthetic */ PaddingValues $gridContentPadding;
    final /* synthetic */ LazyGridState $gridState;
    final /* synthetic */ String $key;
    final /* synthetic */ int $maxHeightPx;
    final /* synthetic */ int $minHeightPx;
    final /* synthetic */ int $resizeMultiple;
    final /* synthetic */ Arrangement.Vertical $verticalArrangement;
    final /* synthetic */ ResizeableItemFrameViewModel $viewModel;
    float F$0;
    float F$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$6, reason: invalid class name */
    final /* synthetic */ class AnonymousClass6 extends AdaptedFunctionReference implements Function4 {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        public AnonymousClass6() {
            super(4, Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            return new Triple(Boxing.boxInt(iIntValue), Boxing.boxInt(iIntValue2), (LazyGridItemInfo) obj3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$7, reason: invalid class name */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $currentSpan;
        final /* synthetic */ int $maxHeightPx;
        final /* synthetic */ int $minHeightPx;
        final /* synthetic */ int $resizeMultiple;
        final /* synthetic */ float $verticalContentPaddingPx;
        final /* synthetic */ float $verticalItemSpacingPx;
        final /* synthetic */ ResizeableItemFrameViewModel $viewModel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(ResizeableItemFrameViewModel resizeableItemFrameViewModel, float f, int i, int i2, long j, int i3, float f2, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = resizeableItemFrameViewModel;
            this.$verticalItemSpacingPx = f;
            this.$maxHeightPx = i;
            this.$minHeightPx = i2;
            this.$currentSpan = j;
            this.$resizeMultiple = i3;
            this.$verticalContentPaddingPx = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$viewModel, this.$verticalItemSpacingPx, this.$maxHeightPx, this.$minHeightPx, this.$currentSpan, this.$resizeMultiple, this.$verticalContentPaddingPx, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((Triple) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Triple triple = (Triple) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) triple.component1()).intValue();
            int iIntValue2 = ((Number) triple.component2()).intValue();
            LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) triple.component3();
            this.$viewModel.setGridLayoutInfo(this.$verticalItemSpacingPx, lazyGridItemInfo != null ? Boxing.boxInt(((LazyGridMeasuredItem) lazyGridItemInfo).getRow()) : null, this.$maxHeightPx, this.$minHeightPx, (int) this.$currentSpan, this.$resizeMultiple, iIntValue, iIntValue2, this.$verticalContentPaddingPx);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1(Density density, Arrangement.Vertical vertical, PaddingValues paddingValues, LazyGridState lazyGridState, String str, ResizeableItemFrameViewModel resizeableItemFrameViewModel, int i, int i2, long j, int i3, Continuation continuation) {
        super(2, continuation);
        this.$density = density;
        this.$verticalArrangement = vertical;
        this.$gridContentPadding = paddingValues;
        this.$gridState = lazyGridState;
        this.$key = str;
        this.$viewModel = resizeableItemFrameViewModel;
        this.$maxHeightPx = i;
        this.$minHeightPx = i2;
        this.$currentSpan = j;
        this.$resizeMultiple = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1(this.$density, this.$verticalArrangement, this.$gridContentPadding, this.$gridState, this.$key, this.$viewModel, this.$maxHeightPx, this.$minHeightPx, this.$currentSpan, this.$resizeMultiple, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            float fMo239toPx0680j_4 = this.$density.mo239toPx0680j_4(this.$verticalArrangement.mo390getSpacingD9Ej5fM());
            Density density = this.$density;
            PaddingValues paddingValues = this.$gridContentPadding;
            float fMo239toPx0680j_42 = density.mo239toPx0680j_4(Dp.m4514constructorimpl(paddingValues.mo428calculateBottomPaddingD9Ej5fM() + paddingValues.mo431calculateTopPaddingD9Ej5fM()));
            LazyGridState lazyGridState = this.$gridState;
            ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0 resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0 = new ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0(0);
            resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0.f$0 = lazyGridState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0);
            LazyGridState lazyGridState2 = this.$gridState;
            ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0 resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda02 = new ResizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda0(1);
            resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda02.f$0 = lazyGridState2;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow2 = SnapshotStateKt.snapshotFlow(resizeableItemFrameKt$UpdateGridLayoutInfo$1$1$$ExternalSyntheticLambda02);
            LazyGridState lazyGridState3 = this.$gridState;
            String str = this.$key;
            ResizeableItemFrameKt$$ExternalSyntheticLambda3 resizeableItemFrameKt$$ExternalSyntheticLambda3 = new ResizeableItemFrameKt$$ExternalSyntheticLambda3(1);
            resizeableItemFrameKt$$ExternalSyntheticLambda3.f$0 = lazyGridState3;
            resizeableItemFrameKt$$ExternalSyntheticLambda3.f$1 = str;
            VarHandle.storeStoreFence();
            Flow flowCombine = FlowKt.combine(flowSnapshotFlow, flowSnapshotFlow2, SnapshotStateKt.snapshotFlow(resizeableItemFrameKt$$ExternalSyntheticLambda3), AnonymousClass6.INSTANCE);
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.$viewModel, fMo239toPx0680j_4, this.$maxHeightPx, this.$minHeightPx, this.$currentSpan, this.$resizeMultiple, fMo239toPx0680j_42, null);
            this.F$0 = fMo239toPx0680j_4;
            this.F$1 = fMo239toPx0680j_42;
            this.label = 1;
            if (FlowKt.collectLatest(flowCombine, anonymousClass7, this) == coroutine_suspended) {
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
