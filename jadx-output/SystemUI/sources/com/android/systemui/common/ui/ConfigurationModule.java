package com.android.systemui.common.ui;

import android.content.Context;
import com.android.systemui.common.ui.ConfigurationStateImpl;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ConfigurationModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final ConfigurationInteractor provideGlobalConfigurationInteractor(ConfigurationRepository configurationRepository) {
            return new ConfigurationInteractorImpl(configurationRepository);
        }

        public final ConfigurationState provideGlobalConfigurationState(ConfigurationStateImpl.Factory factory, ConfigurationController configurationController, Context context) {
            return factory.create(context, configurationController);
        }
    }
}
