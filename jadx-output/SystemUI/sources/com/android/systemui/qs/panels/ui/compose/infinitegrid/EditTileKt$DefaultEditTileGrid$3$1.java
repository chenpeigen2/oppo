package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditTileKt$DefaultEditTileGrid$3$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ EditTileListState $listState;
    final /* synthetic */ Function1 $onEditAction;
    final /* synthetic */ MutableSelectionState $selectionState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$DefaultEditTileGrid$3$1(MutableSelectionState mutableSelectionState, EditTileListState editTileListState, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$selectionState = mutableSelectionState;
        this.$listState = editTileListState;
        this.$onEditAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$DefaultEditTileGrid$3$1(this.$selectionState, this.$listState, this.$onEditAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$DefaultEditTileGrid$3$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        PlacementEvent placementEvent = this.$selectionState.getPlacementEvent();
        if (placementEvent != null) {
            EditTileListState editTileListState = this.$listState;
            Function1 function1 = this.$onEditAction;
            Integer numBoxInt = Boxing.boxInt(editTileListState.targetIndexForPlacement(placementEvent));
            Integer num = numBoxInt.intValue() != -1 ? numBoxInt : null;
            if (num != null) {
                function1.invoke(new EditAction.InsertTile(placementEvent.getMovingSpec(), num.intValue()));
            }
        }
        return Unit.INSTANCE;
    }
}
