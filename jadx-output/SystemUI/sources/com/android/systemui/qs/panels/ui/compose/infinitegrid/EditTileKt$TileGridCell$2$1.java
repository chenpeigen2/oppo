package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import com.android.systemui.qs.panels.ui.compose.selection.QSDragAnchorsData;
import com.android.systemui.qs.panels.ui.compose.selection.ResizingState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class EditTileKt$TileGridCell$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $anchorsData$delegate;
    final /* synthetic */ int $largeTilesSpan;
    final /* synthetic */ ResizingState $resizingState;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ int $tilePadding;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$TileGridCell$2$1(MutableState mutableState, ResizingState resizingState, int i, int i2, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$anchorsData$delegate = mutableState;
        this.$resizingState = resizingState;
        this.$largeTilesSpan = i;
        this.$tilePadding = i2;
        this.$scope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$TileGridCell$2$1(this.$anchorsData$delegate, this.$resizingState, this.$largeTilesSpan, this.$tilePadding, this.$scope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$TileGridCell$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        QSDragAnchorsData qSDragAnchorsData = (QSDragAnchorsData) this.$anchorsData$delegate.getValue();
        if (qSDragAnchorsData != null) {
            ResizingState resizingState = this.$resizingState;
            int i = this.$largeTilesSpan;
            int i2 = this.$tilePadding;
            CoroutineScope coroutineScope = this.$scope;
            if (!resizingState.isDragActive()) {
                resizingState.updateAnchors(qSDragAnchorsData, i, i2);
                BuildersKt.launch$default(coroutineScope, null, null, new EditTileKt$TileGridCell$2$1$1$1(resizingState, qSDragAnchorsData, null), 3);
            }
        }
        return Unit.INSTANCE;
    }
}
