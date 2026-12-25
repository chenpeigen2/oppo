package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ LayoutDirection f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ BaseCommunalViewModel f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        GridDragDropState gridDragDropState = this.f$0;
        int i = this.f$1;
        LayoutDirection layoutDirection = this.f$2;
        long j = this.f$3;
        BaseCommunalViewModel baseCommunalViewModel = this.f$4;
        if (gridDragDropState.m5647onDragStartPZAlG8E(((Offset) obj).packedValue, i, layoutDirection, j)) {
            String draggingItemKey = gridDragDropState.getDraggingItemKey();
            draggingItemKey.getClass();
            baseCommunalViewModel.onReorderWidgetStart(draggingItemKey);
        }
        return Unit.INSTANCE;
    }
}
