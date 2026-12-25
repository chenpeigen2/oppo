package com.android.systemui.common.ui.data.repository;

import android.content.Context;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ConfigurationRepositoryModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ConfigurationRepository provideGlobalConfigRepository(Context context, ConfigurationController configurationController, ConfigurationRepositoryImpl.Factory factory) {
            return factory.create(context, configurationController);
        }
    }
}
