package com.android.systemui.settings;

import com.android.systemui.shared.settings.data.repository.SecureSettingsRepository;
import com.android.systemui.shared.settings.data.repository.SystemSettingsRepository;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.util.settings.repository.UserAwareSystemSettingsRepository;
import dagger.Lazy;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserSettingsRepositoryModule {
    public static final UserSettingsRepositoryModule INSTANCE = new UserSettingsRepositoryModule();

    public static final SecureSettingsRepository provideSecureSettingsRepository(Lazy lazy, Lazy lazy2, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        return new UserAwareSecureSettingsRepository((SecureSettings) lazy.get(), (UserRepository) lazy2.get(), coroutineDispatcher, coroutineContext);
    }

    public static final SystemSettingsRepository provideSystemSettingsRepository(Lazy lazy, Lazy lazy2, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        return new UserAwareSystemSettingsRepository((SystemSettings) lazy.get(), (UserRepository) lazy2.get(), coroutineDispatcher, coroutineContext);
    }
}
