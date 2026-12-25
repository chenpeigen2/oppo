package com.android.settingslib.devicestate;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.util.Dumpable;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DeviceStateAutoRotateSettingManager extends Dumpable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface DeviceStateAutoRotateSetting extends Cloneable {
    }

    @NonNull
    DeviceStateAutoRotateSetting getDefaultRotationLockSetting();

    @Nullable
    DeviceStateAutoRotateSetting getRotationLockSetting();

    @NonNull
    List<SettableDeviceState> getSettableDeviceStates();
}
