package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.foundation.draganddrop.DragAndDropSourceScope;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.DragGestureDetectorKt$$ExternalSyntheticLambda2;
import androidx.compose.runtime.State;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DragAndDropStateKt$dragAndDropTileSource$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $dragState$delegate;
    final /* synthetic */ DragType $dragType;
    final /* synthetic */ Function0 $onDragStart;
    final /* synthetic */ SizedTile $sizedTile;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragAndDropStateKt$dragAndDropTileSource$1$1(SizedTile sizedTile, DragType dragType, Function0 function0, State state, Continuation continuation) {
        super(2, continuation);
        this.$sizedTile = sizedTile;
        this.$dragType = dragType;
        this.$onDragStart = function0;
        this.$dragState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DragAndDropStateKt$dragAndDropTileSource$1$1 dragAndDropStateKt$dragAndDropTileSource$1$1 = new DragAndDropStateKt$dragAndDropTileSource$1$1(this.$sizedTile, this.$dragType, this.$onDragStart, this.$dragState$delegate, continuation);
        dragAndDropStateKt$dragAndDropTileSource$1$1.L$0 = obj;
        return dragAndDropStateKt$dragAndDropTileSource$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DragAndDropStateKt$dragAndDropTileSource$1$1) create((DragAndDropSourceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DragAndDropSourceScope dragAndDropSourceScope = (DragAndDropSourceScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SizedTile sizedTile = this.$sizedTile;
            DragType dragType = this.$dragType;
            Function0 function0 = this.$onDragStart;
            State state = this.$dragState$delegate;
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0();
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$0 = sizedTile;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$1 = dragType;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$2 = function0;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$3 = dragAndDropSourceScope;
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0.f$4 = state;
            VarHandle.storeStoreFence();
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1();
            dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1.f$0 = state;
            VarHandle.storeStoreFence();
            DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2 dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2 = new DragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2();
            this.L$0 = SpillingKt.nullOutSpilledVariable(dragAndDropSourceScope);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGesturesAfterLongPress(dragAndDropSourceScope, dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda0, dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda1, new DragGestureDetectorKt$$ExternalSyntheticLambda2(3), dragAndDropStateKt$dragAndDropTileSource$1$1$$ExternalSyntheticLambda2, this) == coroutine_suspended) {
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
