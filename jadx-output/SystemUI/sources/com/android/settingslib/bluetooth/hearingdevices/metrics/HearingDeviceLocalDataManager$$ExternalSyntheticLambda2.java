package com.android.settingslib.bluetooth.hearingdevices.metrics;

import com.android.settingslib.bluetooth.hearingdevices.metrics.HearingDeviceLocalDataManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingDeviceLocalDataManager$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDeviceLocalDataManager f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ HearingDeviceLocalDataManager.Data f$2;

    public /* synthetic */ HearingDeviceLocalDataManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager = this.f$0;
                hearingDeviceLocalDataManager.mListener.onDeviceLocalDataChange(this.f$1, this.f$2);
                break;
            default:
                HearingDeviceLocalDataManager hearingDeviceLocalDataManager2 = this.f$0;
                hearingDeviceLocalDataManager2.mListener.onDeviceLocalDataChange(this.f$1, this.f$2);
                break;
        }
    }
}
