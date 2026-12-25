package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.panels.ui.compose.selection.QSDragAnchorsData;
import com.android.systemui.qs.panels.ui.model.TileGridCell;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditTileKt$TileGridCell$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $anchorsData$delegate;
    final /* synthetic */ TileGridCell $cell;
    final /* synthetic */ LazyGridState $gridState;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$TileGridCell$3$1$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ MutableState $anchorsData$delegate;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$anchorsData$delegate.setValue((QSDragAnchorsData) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$3$1(LazyGridState lazyGridState, TileGridCell tileGridCell, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$gridState = lazyGridState;
        this.$cell = tileGridCell;
        this.$anchorsData$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$TileGridCell$3$1(this.$gridState, this.$cell, this.$anchorsData$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$TileGridCell$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyGridState lazyGridState = this.$gridState;
            EditTileKt$$ExternalSyntheticLambda30 editTileKt$$ExternalSyntheticLambda30 = new EditTileKt$$ExternalSyntheticLambda30(3);
            editTileKt$$ExternalSyntheticLambda30.f$0 = lazyGridState;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(editTileKt$$ExternalSyntheticLambda30);
            TileGridCell tileGridCell = this.$cell;
            EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1 editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1 = new EditTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1();
            editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowSnapshotFlow;
            editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1.$cell$inlined = tileGridCell;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(editTileKt$TileGridCell$3$1$invokeSuspend$$inlined$map$1));
            MutableState mutableState = this.$anchorsData$delegate;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$anchorsData$delegate = mutableState;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowDistinctUntilChanged.collect(anonymousClass3, this) == coroutine_suspended) {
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
