package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda0 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ HearingDevicesDialogManager f$0;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        HearingDevicesDialogManager hearingDevicesDialogManager = this.f$0;
        Executor executor = hearingDevicesDialogManager.mBackgroundExecutor;
        HearingDevicesDialogManager$$ExternalSyntheticLambda2 hearingDevicesDialogManager$$ExternalSyntheticLambda2 = new HearingDevicesDialogManager$$ExternalSyntheticLambda2();
        hearingDevicesDialogManager$$ExternalSyntheticLambda2.f$0 = hearingDevicesDialogManager;
        hearingDevicesDialogManager$$ExternalSyntheticLambda2.f$1 = completer;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogManager$$ExternalSyntheticLambda2);
        return "isAnyPairedHearingDevice check";
    }
}
