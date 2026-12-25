package com.android.systemui.securelockdevice.dagger;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepository;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepositoryImpl;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SecureLockDeviceModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final LogBuffer provideSecureLockDeviceLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SecureLockDeviceLog", 100, false, null, 28);
        }

        public final SecureLockDeviceInteractor providesSecureLockDeviceInteractor(CoroutineScope coroutineScope, LogBuffer logBuffer, SecureLockDeviceRepository secureLockDeviceRepository, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, Lazy lazy, Lazy lazy2, FacePropertyInteractor facePropertyInteractor, LockPatternUtils lockPatternUtils, AuthenticationPolicyManager authenticationPolicyManager, SelectedUserInteractor selectedUserInteractor, Lazy lazy3) {
            return new SecureLockDeviceInteractor(coroutineScope, logBuffer, secureLockDeviceRepository, deviceEntryBiometricSettingsInteractor, lazy, lazy2, facePropertyInteractor, lockPatternUtils, authenticationPolicyManager, selectedUserInteractor, lazy3);
        }

        public final SecureLockDeviceRepository providesSecureLockDeviceRepository(Executor executor, AuthenticationPolicyManager authenticationPolicyManager, BiometricSettingsRepository biometricSettingsRepository) {
            return new SecureLockDeviceRepositoryImpl(executor, authenticationPolicyManager, biometricSettingsRepository);
        }
    }
}
