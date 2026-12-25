package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusStatusBarOperatorNameViewModel extends StatusBarOperatorNameViewModel {
    private final Flow operatorName;
    private final Flow operatorNameFlow;

    public OplusStatusBarOperatorNameViewModel(Flow flow, MobileIconsInteractor mobileIconsInteractor) {
        super(mobileIconsInteractor);
        this.operatorNameFlow = flow;
        this.operatorName = flow;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.StatusBarOperatorNameViewModel
    public Flow getOperatorName() {
        return this.operatorName;
    }
}
