package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsViewModelKt$createFooterActionsViewModel$observeDeviceMonitoringDialogRequests$2 implements FlowCollector {
    public /* synthetic */ FooterActionsInteractor $footerActionsInteractor;
    public /* synthetic */ Context $quickSettingsContext;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        this.$footerActionsInteractor.showDeviceMonitoringDialog(this.$quickSettingsContext, null);
        return Unit.INSTANCE;
    }
}
