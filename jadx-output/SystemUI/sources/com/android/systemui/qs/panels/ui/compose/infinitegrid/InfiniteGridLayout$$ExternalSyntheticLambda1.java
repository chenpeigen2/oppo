package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InfiniteGridViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        InfiniteGridViewModel infiniteGridViewModel = this.f$0;
        switch (i) {
            case 0:
                return infiniteGridViewModel.getColumnsWithMediaViewModelFactory().createWithoutMediaTracking();
            case 1:
                return infiniteGridViewModel.getSnapshotViewModelFactory().create();
            default:
                return infiniteGridViewModel.getEditTopBarActionsViewModelFactory().create();
        }
    }
}
