package com.oplus.systemui.notification.base;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationQsInteractor extends OplusNotificationQsExt {
    private final MutableStateFlow istDetailShowingDialog = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    public final MutableStateFlow getIstDetailShowingDialog() {
        return this.istDetailShowingDialog;
    }

    @Override // com.oplus.systemui.notification.base.OplusNotificationQsExt
    public void setDetailShowingDialog(boolean z) {
        if (((Boolean) this.istDetailShowingDialog.getValue()).booleanValue() != z) {
            this.istDetailShowingDialog.setValue(Boolean.valueOf(z));
        }
    }
}
