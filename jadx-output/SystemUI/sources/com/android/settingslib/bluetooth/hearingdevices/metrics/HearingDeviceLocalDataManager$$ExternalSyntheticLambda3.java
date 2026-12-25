package com.android.settingslib.bluetooth.hearingdevices.metrics;

import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ StringBuilder f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Settings.Global.putStringForUser(this.f$0.mContext.getContentResolver(), "hearing_device_local_ambient_volume", this.f$1.toString(), 0);
    }
}
