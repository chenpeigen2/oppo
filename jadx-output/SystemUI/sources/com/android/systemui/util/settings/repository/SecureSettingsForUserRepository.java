package com.android.systemui.util.settings.repository;

import com.android.systemui.util.settings.SecureSettings;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SecureSettingsForUserRepository extends SettingsForUserRepository {
    public SecureSettingsForUserRepository(SecureSettings secureSettings, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        super(secureSettings, coroutineDispatcher, coroutineContext);
    }
}
