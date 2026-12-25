package com.android.wm.shell.dagger;

import android.content.Context;
import android.content.pm.LauncherApps;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.apptoweb.data.AppToWebDatastoreRepository;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideAppToWebRepositoryImplFactory implements Factory {
    private final Provider appToWebDatastoreRepositoryProvider;
    private final Provider appToWebGenericLinksParserProvider;
    private final Provider assistContentRequesterProvider;
    private final Provider bgScopeProvider;
    private final Provider contextProvider;
    private final Provider launcherAppsProvider;
    private final Provider mainScopeProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideAppToWebRepositoryImplFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        this.contextProvider = provider;
        this.assistContentRequesterProvider = provider2;
        this.appToWebGenericLinksParserProvider = provider3;
        this.appToWebDatastoreRepositoryProvider = provider4;
        this.mainScopeProvider = provider5;
        this.bgScopeProvider = provider6;
        this.shellTaskOrganizerProvider = provider7;
        this.launcherAppsProvider = provider8;
        this.shellInitProvider = provider9;
        this.shellControllerProvider = provider10;
        this.shellCommandHandlerProvider = provider11;
    }

    public static WMShellModule_ProvideAppToWebRepositoryImplFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        return new WMShellModule_ProvideAppToWebRepositoryImplFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static AppToWebRepositoryImpl provideAppToWebRepositoryImpl(Context context, AssistContentRequester assistContentRequester, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebDatastoreRepository appToWebDatastoreRepository, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, ShellTaskOrganizer shellTaskOrganizer, LauncherApps launcherApps, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler) {
        AppToWebRepositoryImpl appToWebRepositoryImplProvideAppToWebRepositoryImpl = WMShellModule.provideAppToWebRepositoryImpl(context, assistContentRequester, appToWebGenericLinksParser, appToWebDatastoreRepository, coroutineScope, coroutineScope2, shellTaskOrganizer, launcherApps, shellInit, shellController, shellCommandHandler);
        appToWebRepositoryImplProvideAppToWebRepositoryImpl.getClass();
        return appToWebRepositoryImplProvideAppToWebRepositoryImpl;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AppToWebRepositoryImpl get() {
        return provideAppToWebRepositoryImpl((Context) this.contextProvider.get(), (AssistContentRequester) this.assistContentRequesterProvider.get(), (AppToWebGenericLinksParser) this.appToWebGenericLinksParserProvider.get(), (AppToWebDatastoreRepository) this.appToWebDatastoreRepositoryProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineScope) this.bgScopeProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (LauncherApps) this.launcherAppsProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get());
    }
}
