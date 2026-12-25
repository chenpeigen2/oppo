package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopRepositoryInitializerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopPersistentRepositoryProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider mainScopeProvider;

    private WMShellModule_ProvideDesktopRepositoryInitializerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.contextProvider = provider;
        this.desktopPersistentRepositoryProvider = provider2;
        this.mainScopeProvider = provider3;
        this.desktopConfigProvider = provider4;
        this.desktopStateProvider = provider5;
        this.displayControllerProvider = provider6;
    }

    public static WMShellModule_ProvideDesktopRepositoryInitializerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new WMShellModule_ProvideDesktopRepositoryInitializerFactory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static DesktopRepositoryInitializer provideDesktopRepositoryInitializer(Context context, DesktopPersistentRepository desktopPersistentRepository, CoroutineScope coroutineScope, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController) {
        DesktopRepositoryInitializer desktopRepositoryInitializerProvideDesktopRepositoryInitializer = WMShellModule.provideDesktopRepositoryInitializer(context, desktopPersistentRepository, coroutineScope, desktopConfig, desktopState, displayController);
        desktopRepositoryInitializerProvideDesktopRepositoryInitializer.getClass();
        return desktopRepositoryInitializerProvideDesktopRepositoryInitializer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopRepositoryInitializer get() {
        return provideDesktopRepositoryInitializer((Context) this.contextProvider.get(), (DesktopPersistentRepository) this.desktopPersistentRepositoryProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
