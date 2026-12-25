package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDesksOrganizerFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopStateProvider;

    private WMShellBaseModule_ProvideDesksOrganizerFactory(Provider provider, Provider provider2) {
        this.desktopStateProvider = provider;
        this.desksOrganizerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideDesksOrganizerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideDesksOrganizerFactory(provider, provider2);
    }

    public static Optional<DesksOrganizer> provideDesksOrganizer(DesktopState desktopState, Optional<Lazy> optional) {
        Optional<DesksOrganizer> optionalProvideDesksOrganizer = WMShellBaseModule.provideDesksOrganizer(desktopState, optional);
        optionalProvideDesksOrganizer.getClass();
        return optionalProvideDesksOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesksOrganizer> get() {
        return provideDesksOrganizer((DesktopState) this.desktopStateProvider.get(), (Optional) this.desksOrganizerProvider.get());
    }
}
