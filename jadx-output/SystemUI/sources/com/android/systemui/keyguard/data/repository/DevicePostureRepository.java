package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.shared.model.DevicePosture;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DevicePostureRepository {
    DevicePosture getCurrentDevicePosture();

    /* renamed from: getCurrentDevicePosture, reason: collision with other method in class */
    Flow mo5957getCurrentDevicePosture();
}
