package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditTileKt$AutoSelectTiles$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ EditTileListState $listState;
    final /* synthetic */ TileSpec $selection;
    final /* synthetic */ MutableSelectionState $selectionState;
    final /* synthetic */ List<TileSpec> $specs;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$AutoSelectTiles$1$1(EditTileListState editTileListState, TileSpec tileSpec, List list, MutableSelectionState mutableSelectionState, Continuation continuation) {
        super(2, continuation);
        this.$listState = editTileListState;
        this.$selection = tileSpec;
        this.$specs = list;
        this.$selectionState = mutableSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$AutoSelectTiles$1$1(this.$listState, this.$selection, this.$specs, this.$selectionState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$AutoSelectTiles$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$listState.getDragInProgress()) {
                return Unit.INSTANCE;
            }
            TileSpec tileSpec = this.$selection;
            int i2 = (tileSpec == null || !this.$specs.contains(tileSpec)) ? 1 : 0;
            if (i2 != 0) {
                this.I$0 = i2;
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        TileSpec tileSpec2 = (TileSpec) CollectionsKt___CollectionsKt.firstOrNull((List) this.$specs);
        if (tileSpec2 != null) {
            this.$selectionState.select(tileSpec2);
        }
        return Unit.INSTANCE;
    }
}
