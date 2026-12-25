package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GridDragDropStateKt$dragContainer$1 implements PointerInputEventHandler {
    public /* synthetic */ long $contentOffset;
    public /* synthetic */ GridDragDropState $dragDropState;
    public /* synthetic */ LayoutDirection $layoutDirection;
    public /* synthetic */ int $screenWidth;
    public /* synthetic */ BaseCommunalViewModel $viewModel;

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        GridDragDropState gridDragDropState = this.$dragDropState;
        int i = this.$screenWidth;
        LayoutDirection layoutDirection = this.$layoutDirection;
        long j = this.$contentOffset;
        BaseCommunalViewModel baseCommunalViewModel = this.$viewModel;
        GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0 gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0 = new GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0();
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0.f$0 = gridDragDropState;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0.f$1 = i;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0.f$2 = layoutDirection;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0.f$3 = j;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0.f$4 = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1 gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1 = new GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1(0);
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1.f$0 = gridDragDropState;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1.f$1 = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1 gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda12 = new GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1(1);
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda12.f$0 = gridDragDropState;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda12.f$1 = baseCommunalViewModel;
        VarHandle.storeStoreFence();
        GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3 gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3 = new GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3();
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3.f$0 = gridDragDropState;
        gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3.f$1 = layoutDirection;
        VarHandle.storeStoreFence();
        Object objDetectDragGesturesAfterLongPress = DragGestureDetectorKt.detectDragGesturesAfterLongPress(pointerInputScope, gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0, gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1, gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda12, gridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3, continuation);
        return objDetectDragGesturesAfterLongPress == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGesturesAfterLongPress : Unit.INSTANCE;
    }
}
