package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.AppToWebEducationController;
import com.android.wm.shell.desktopmode.education.AppToWebEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebEducationControllerFactory implements Factory {
    private final Provider appToWebEducationDatastoreRepositoryProvider;
    private final Provider appToWebEducationFilterProvider;
    private final Provider applicationScopeProvider;
    private final Provider backgroundDispatcherProvider;
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopWindowingEducationPromoControllerProvider;
    private final Provider windowDecorCaptionRepositoryProvider;

    private WMShellModule_ProvideAppToWebEducationControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.contextProvider = provider;
        this.appToWebEducationFilterProvider = provider2;
        this.appToWebEducationDatastoreRepositoryProvider = provider3;
        this.windowDecorCaptionRepositoryProvider = provider4;
        this.desktopWindowingEducationPromoControllerProvider = provider5;
        this.applicationScopeProvider = provider6;
        this.backgroundDispatcherProvider = provider7;
        this.desktopStateProvider = provider8;
    }

    public static WMShellModule_ProvideAppToWebEducationControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new WMShellModule_ProvideAppToWebEducationControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static AppToWebEducationController provideAppToWebEducationController(Context context, AppToWebEducationFilter appToWebEducationFilter, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationPromoController desktopWindowingEducationPromoController, CoroutineScope coroutineScope, MainCoroutineDispatcher mainCoroutineDispatcher, DesktopState desktopState) {
        AppToWebEducationController appToWebEducationControllerProvideAppToWebEducationController = WMShellModule.provideAppToWebEducationController(context, appToWebEducationFilter, appToWebEducationDatastoreRepository, windowDecorCaptionRepository, desktopWindowingEducationPromoController, coroutineScope, mainCoroutineDispatcher, desktopState);
        appToWebEducationControllerProvideAppToWebEducationController.getClass();
        return appToWebEducationControllerProvideAppToWebEducationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebEducationController get() {
        return provideAppToWebEducationController((Context) this.contextProvider.get(), (AppToWebEducationFilter) this.appToWebEducationFilterProvider.get(), (AppToWebEducationDatastoreRepository) this.appToWebEducationDatastoreRepositoryProvider.get(), (WindowDecorCaptionRepository) this.windowDecorCaptionRepositoryProvider.get(), (DesktopWindowingEducationPromoController) this.desktopWindowingEducationPromoControllerProvider.get(), (CoroutineScope) this.applicationScopeProvider.get(), (MainCoroutineDispatcher) this.backgroundDispatcherProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
