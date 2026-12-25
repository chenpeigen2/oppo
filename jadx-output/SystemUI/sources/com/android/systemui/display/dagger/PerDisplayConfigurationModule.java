package com.android.systemui.display.dagger;

import android.content.Context;
import android.window.WindowContext;
import com.android.systemui.common.ui.WindowContextConfigurationController;
import com.android.systemui.common.ui.WindowContextConfigurationControllerImpl;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerDelegate;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerDisplayConfigurationModule {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.display.dagger.PerDisplayConfigurationModule$provideDisplayWindowContextConfigurationControllerLifecycleObserver$1, reason: invalid class name */
    public final class AnonymousClass1 implements SystemUIDisplaySubcomponent.LifecycleListener {
        public /* synthetic */ Lazy $displayConfigurationController;
        public /* synthetic */ int $displayId;

        @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
        public final void start() {
            if (this.$displayId != 0) {
                ((WindowContextConfigurationControllerImpl) ((WindowContextConfigurationController) this.$displayConfigurationController.get())).start();
            }
        }

        @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
        public final void stop() {
            if (this.$displayId != 0) {
                ((WindowContextConfigurationControllerImpl) ((WindowContextConfigurationController) this.$displayConfigurationController.get())).stop();
            }
        }
    }

    public final ConfigurationInteractor provideConfigurationInteractor(Lazy lazy, int i, ConfigurationInteractor configurationInteractor) {
        return i == 0 ? configurationInteractor : new ConfigurationInteractorImpl((ConfigurationRepository) lazy.get());
    }

    public final ConfigurationRepository provideConfigurationRepository(Lazy lazy, Lazy lazy2, ConfigurationRepositoryImpl.Factory factory, int i, ConfigurationRepository configurationRepository) {
        return i == 0 ? configurationRepository : factory.create((Context) lazy2.get(), (ConfigurationController) lazy.get());
    }

    public final ConfigurationController provideDisplayConfigurationController(Lazy lazy, ConfigurationController configurationController, int i) {
        if (i == 0) {
            return configurationController;
        }
        Object obj = lazy.get();
        obj.getClass();
        return (ConfigurationController) obj;
    }

    public final SystemUIDisplaySubcomponent.LifecycleListener provideDisplayWindowContextConfigurationControllerLifecycleObserver(Lazy lazy, int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$displayId = i;
        anonymousClass1.$displayConfigurationController = lazy;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final WindowContext provideStatusBarWindowContext(int i, Context context) {
        if (i == 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("If you're receiving this error it either means something in\n PerDisplayConfigurationModule is wrong, or that you're injecting a\n @DisplayAware window context in a class used by the default display. This is\n not possible as the statusbar window context is used for this binding, but for\n the default display we're not creating a new window context.");
            return null;
        }
        WindowContext windowContext = context instanceof WindowContext ? (WindowContext) context : null;
        if (windowContext != null) {
            return windowContext;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Unable to cast status bar context to WindowContext. I\nf the statusbar is not using WindowContext, this will not work and you should\n remove PerDisplayConfigurationModule from your dagger graph and any dependency\n on its classes.");
        return null;
    }

    public final WindowContextConfigurationController provideWindowContextDisplayConfigurationController(WindowContext windowContext, WindowContextConfigurationControllerImpl.Factory factory) {
        return factory.create(windowContext, new ConfigurationControllerDelegate());
    }
}
