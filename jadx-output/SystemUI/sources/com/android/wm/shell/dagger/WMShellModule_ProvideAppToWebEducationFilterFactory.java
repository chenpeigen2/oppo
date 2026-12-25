package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.desktopmode.education.AppToWebEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebEducationFilterFactory implements Factory {
    private final Provider appToWebEducationDatastoreRepositoryProvider;
    private final Provider appToWebRepositoryProvider;
    private final Provider contextProvider;
    private final Provider focusTransitionObserverProvider;

    private WMShellModule_ProvideAppToWebEducationFilterFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.appToWebEducationDatastoreRepositoryProvider = provider2;
        this.appToWebRepositoryProvider = provider3;
        this.focusTransitionObserverProvider = provider4;
    }

    public static WMShellModule_ProvideAppToWebEducationFilterFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideAppToWebEducationFilterFactory(provider, provider2, provider3, provider4);
    }

    public static AppToWebEducationFilter provideAppToWebEducationFilter(Context context, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, AppToWebRepository appToWebRepository, FocusTransitionObserver focusTransitionObserver) {
        AppToWebEducationFilter appToWebEducationFilterProvideAppToWebEducationFilter = WMShellModule.provideAppToWebEducationFilter(context, appToWebEducationDatastoreRepository, appToWebRepository, focusTransitionObserver);
        appToWebEducationFilterProvideAppToWebEducationFilter.getClass();
        return appToWebEducationFilterProvideAppToWebEducationFilter;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebEducationFilter get() {
        return provideAppToWebEducationFilter((Context) this.contextProvider.get(), (AppToWebEducationDatastoreRepository) this.appToWebEducationDatastoreRepositoryProvider.get(), (AppToWebRepository) this.appToWebRepositoryProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get());
    }
}
