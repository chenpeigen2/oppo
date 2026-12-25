package com.android.systemui.communal.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameViewModel$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ResizeableItemFrameViewModel f$0;

    public /* synthetic */ ResizeableItemFrameViewModel$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iIntValue;
        int i = this.$r8$classId;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$0;
        switch (i) {
            case 0:
                iIntValue = ((Number) resizeableItemFrameViewModel.topDragState.getSettledValue()).intValue();
                break;
            default:
                iIntValue = ((Number) resizeableItemFrameViewModel.bottomDragState.getSettledValue()).intValue();
                break;
        }
        return Integer.valueOf(iIntValue);
    }
}
