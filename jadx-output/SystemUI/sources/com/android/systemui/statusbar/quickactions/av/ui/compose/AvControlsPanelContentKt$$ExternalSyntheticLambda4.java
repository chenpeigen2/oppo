package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvControlsPanelContentViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AvControlsPanelContentViewModel avControlsPanelContentViewModel = this.f$0;
        switch (i) {
            case 0:
                return avControlsPanelContentViewModel.getCameraFramingViewModelFactory().create();
            case 1:
                return avControlsPanelContentViewModel.getStudioMicViewModelFactory().create();
            default:
                return avControlsPanelContentViewModel.getLiveCaptionsViewModelFactory().create();
        }
    }
}
