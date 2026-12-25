package com.android.systemui.util.settings.repository;

import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SecureSettings;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserAwareSecureSettingsRepository extends UserAwareSettingsRepository implements SecureSettingsRepository {
    public UserAwareSecureSettingsRepository(SecureSettings secureSettings, UserRepository userRepository, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        super(secureSettings, userRepository, coroutineDispatcher, coroutineContext);
    }
}
