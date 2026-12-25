package com.android.systemui.deviceconfig.domain.interactor;

import com.android.systemui.deviceconfig.data.repository.DeviceConfigRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceConfigInteractor {
    private final DeviceConfigRepository repository;

    public DeviceConfigInteractor(DeviceConfigRepository deviceConfigRepository) {
        this.repository = deviceConfigRepository;
    }

    public final Flow property(String str, String str2, boolean z) {
        return this.repository.property(str, str2, z);
    }
}
