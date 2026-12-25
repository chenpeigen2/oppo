package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                GridDragDropState gridDragDropState = this.f$0;
                BaseCommunalViewModel baseCommunalViewModel = this.f$1;
                gridDragDropState.onDragInterrupted();
                baseCommunalViewModel.onReorderWidgetEnd();
                break;
            default:
                GridDragDropState gridDragDropState2 = this.f$0;
                BaseCommunalViewModel baseCommunalViewModel2 = this.f$1;
                gridDragDropState2.onDragInterrupted();
                baseCommunalViewModel2.onReorderWidgetCancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
