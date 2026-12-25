package com.android.systemui.securelockdevice.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SecureLockDeviceRepository {
    Flow getRequiresPrimaryAuthForSecureLockDevice();

    Flow getRequiresStrongBiometricAuthForSecureLockDevice();

    MutableStateFlow getSuppressBouncerMessageUpdates();

    Flow isSecureLockDeviceEnabled();
}
