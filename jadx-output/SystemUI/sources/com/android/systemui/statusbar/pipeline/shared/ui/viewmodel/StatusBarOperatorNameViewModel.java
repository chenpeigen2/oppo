package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StatusBarOperatorNameViewModel {
    private final Flow operatorName;

    public StatusBarOperatorNameViewModel(MobileIconsInteractor mobileIconsInteractor) {
        this.operatorName = FlowKt.transformLatest(mobileIconsInteractor.getDefaultDataSubId(), new StatusBarOperatorNameViewModel$special$$inlined$flatMapLatest$1(null, mobileIconsInteractor));
    }

    public Flow getOperatorName() {
        return this.operatorName;
    }
}
