package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ LayoutDirection f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GridDragDropState gridDragDropState = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        ((PointerInputChange) obj).consume();
        gridDragDropState.m5646onDrag3MmeM6k(((Offset) obj2).packedValue, layoutDirection);
        return Unit.INSTANCE;
    }
}
