package com.heytap.accessory.discovery;

import com.heytap.accessory.bean.DeviceInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface IScanCallback {
    void onCancel();

    void onCancel(int i);

    void onDeviceFound(DeviceInfo deviceInfo);
}
