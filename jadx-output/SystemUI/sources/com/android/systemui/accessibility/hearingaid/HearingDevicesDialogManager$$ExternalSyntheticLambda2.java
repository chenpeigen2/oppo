package com.android.systemui.accessibility.hearingaid;

import androidx.concurrent.futures.CallbackToFutureAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogManager$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ HearingDevicesDialogManager f$0;
    public /* synthetic */ CallbackToFutureAdapter.Completer f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$1.set(Boolean.valueOf(this.f$0.mDevicesChecker.isAnyPairedHearingDevice()));
    }
}
