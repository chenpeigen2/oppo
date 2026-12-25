package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusMobileIconViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OplusMobileIconViewModel f$0;
    public /* synthetic */ OplusMobileIconInteractorImpl f$1;
    public /* synthetic */ OplusMobileIconsInteractor f$2;
    public /* synthetic */ CoroutineScope f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusMobileIconViewModel oplusMobileIconViewModel = this.f$0;
        return new OplusCarrierBasedSatelliteViewModelImpl(oplusMobileIconViewModel.getSubscriptionId(), this.f$1, this.f$2, this.f$3);
    }
}
