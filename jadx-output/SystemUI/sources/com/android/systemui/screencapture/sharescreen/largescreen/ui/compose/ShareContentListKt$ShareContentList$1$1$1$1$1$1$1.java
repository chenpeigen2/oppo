package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.common.domain.model.TargetModel;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShareContentListKt$ShareContentList$1$1$1$1$1$1$1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $targetViewModel;
    public /* synthetic */ TargetsViewModel $viewModel;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.$viewModel.setSelectedTarget((TargetViewModel) this.$targetViewModel);
                return Unit.INSTANCE;
            default:
                return this.$viewModel.createViewModelFor((TargetModel) this.$targetViewModel);
        }
    }
}
