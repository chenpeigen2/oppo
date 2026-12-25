package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.education.AppHandleEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppHandleEducationControllerFactory implements Factory {
    private final Provider appHandleEducationDatastoreRepositoryProvider;
    private final Provider appHandleEducationFilterProvider;
    private final Provider applicationScopeProvider;
    private final Provider backgroundDispatcherProvider;
    private final Provider contextProvider;
    private final Provider desktopModeUiEventLoggerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopWindowingEducationTooltipControllerProvider;
    private final Provider windowDecorCaptionRepositoryProvider;

    private WMShellModule_ProvideAppHandleEducationControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.contextProvider = provider;
        this.appHandleEducationFilterProvider = provider2;
        this.appHandleEducationDatastoreRepositoryProvider = provider3;
        this.windowDecorCaptionRepositoryProvider = provider4;
        this.desktopWindowingEducationTooltipControllerProvider = provider5;
        this.applicationScopeProvider = provider6;
        this.backgroundDispatcherProvider = provider7;
        this.desktopModeUiEventLoggerProvider = provider8;
        this.desktopStateProvider = provider9;
    }

    public static WMShellModule_ProvideAppHandleEducationControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvideAppHandleEducationControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static AppHandleEducationController provideAppHandleEducationController(Context context, AppHandleEducationFilter appHandleEducationFilter, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository, WindowDecorCaptionRepository windowDecorCaptionRepository, DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipController, CoroutineScope coroutineScope, MainCoroutineDispatcher mainCoroutineDispatcher, DesktopModeUiEventLogger desktopModeUiEventLogger, DesktopState desktopState) {
        AppHandleEducationController appHandleEducationControllerProvideAppHandleEducationController = WMShellModule.provideAppHandleEducationController(context, appHandleEducationFilter, appHandleEducationDatastoreRepository, windowDecorCaptionRepository, desktopWindowingEducationTooltipController, coroutineScope, mainCoroutineDispatcher, desktopModeUiEventLogger, desktopState);
        appHandleEducationControllerProvideAppHandleEducationController.getClass();
        return appHandleEducationControllerProvideAppHandleEducationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppHandleEducationController get() {
        return provideAppHandleEducationController((Context) this.contextProvider.get(), (AppHandleEducationFilter) this.appHandleEducationFilterProvider.get(), (AppHandleEducationDatastoreRepository) this.appHandleEducationDatastoreRepositoryProvider.get(), (WindowDecorCaptionRepository) this.windowDecorCaptionRepositoryProvider.get(), (DesktopWindowingEducationTooltipController) this.desktopWindowingEducationTooltipControllerProvider.get(), (CoroutineScope) this.applicationScopeProvider.get(), (MainCoroutineDispatcher) this.backgroundDispatcherProvider.get(), (DesktopModeUiEventLogger) this.desktopModeUiEventLoggerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
