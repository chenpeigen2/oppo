package com.android.systemui.statusbar.quickactions.av.ui.compose;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class AvControlsPanelContentKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvControlsPanelContentViewModel f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AvControlsPanelContentViewModel avControlsPanelContentViewModel = this.f$0;
                return avControlsPanelContentViewModel.getStudioLookButtonViewModelFactory().create(this.f$1);
            default:
                AvControlsPanelContentViewModel avControlsPanelContentViewModel2 = this.f$0;
                return avControlsPanelContentViewModel2.getBlurButtonViewModelFactory().create(this.f$1);
        }
    }
}
