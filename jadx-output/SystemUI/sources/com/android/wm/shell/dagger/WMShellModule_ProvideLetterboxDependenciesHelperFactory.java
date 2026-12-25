package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideLetterboxDependenciesHelperFactory implements Factory {
    private final Provider desktopRepositoriesProvider;
    private final Provider desktopStateProvider;

    private WMShellModule_ProvideLetterboxDependenciesHelperFactory(Provider provider, Provider provider2) {
        this.desktopStateProvider = provider;
        this.desktopRepositoriesProvider = provider2;
    }

    public static WMShellModule_ProvideLetterboxDependenciesHelperFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideLetterboxDependenciesHelperFactory(provider, provider2);
    }

    public static LetterboxDependenciesHelper provideLetterboxDependenciesHelper(DesktopState desktopState, Optional<DesktopUserRepositories> optional) {
        LetterboxDependenciesHelper letterboxDependenciesHelperProvideLetterboxDependenciesHelper = WMShellModule.provideLetterboxDependenciesHelper(desktopState, optional);
        letterboxDependenciesHelperProvideLetterboxDependenciesHelper.getClass();
        return letterboxDependenciesHelperProvideLetterboxDependenciesHelper;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxDependenciesHelper get() {
        return provideLetterboxDependenciesHelper((DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopRepositoriesProvider.get());
    }
}
