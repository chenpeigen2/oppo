package com.android.systemui.accessibility.hearingaid;

import com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda11 implements HearingDevicesInputRoutingController.InputRoutingControlAvailableCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController.InputRoutingControlAvailableCallback
    public final void onResult(boolean z) {
        int i = this.$r8$classId;
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        switch (i) {
            case 0:
                Executor executor = hearingDevicesDialogDelegate.mMainExecutor;
                HearingDevicesDialogDelegate$$ExternalSyntheticLambda13 hearingDevicesDialogDelegate$$ExternalSyntheticLambda13 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda13(0);
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda13.f$0 = hearingDevicesDialogDelegate;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda13.f$1 = z;
                VarHandle.storeStoreFence();
                executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda13);
                break;
            default:
                Executor executor2 = hearingDevicesDialogDelegate.mMainExecutor;
                HearingDevicesDialogDelegate$$ExternalSyntheticLambda13 hearingDevicesDialogDelegate$$ExternalSyntheticLambda132 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda13(1);
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda132.f$0 = hearingDevicesDialogDelegate;
                hearingDevicesDialogDelegate$$ExternalSyntheticLambda132.f$1 = z;
                VarHandle.storeStoreFence();
                executor2.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda132);
                break;
        }
    }
}
