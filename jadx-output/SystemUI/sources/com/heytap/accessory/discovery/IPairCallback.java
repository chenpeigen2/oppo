package com.heytap.accessory.discovery;

import android.os.Bundle;
import com.heytap.accessory.bean.DeviceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IPairCallback {
    byte[] onPairData(DeviceInfo deviceInfo, Bundle bundle);

    void onPairFailure(DeviceInfo deviceInfo, Bundle bundle);

    void onPairSuccess(DeviceInfo deviceInfo, Bundle bundle);

    int onPairTypeReceived(DeviceInfo deviceInfo, Bundle bundle);
}
