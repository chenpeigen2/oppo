package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationPromoController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopWindowingEducationPromoControllerFactory implements Factory {
    private final Provider additionalSystemViewContainerFactoryProvider;
    private final Provider bgDispatcherProvider;
    private final Provider contextProvider;
    private final Provider displayControllerProvider;
    private final Provider shellControllerProvider;

    private WMShellModule_ProvideDesktopWindowingEducationPromoControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.additionalSystemViewContainerFactoryProvider = provider2;
        this.displayControllerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.bgDispatcherProvider = provider5;
    }

    public static WMShellModule_ProvideDesktopWindowingEducationPromoControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideDesktopWindowingEducationPromoControllerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static DesktopWindowingEducationPromoController provideDesktopWindowingEducationPromoController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController, ShellController shellController, MainCoroutineDispatcher mainCoroutineDispatcher) {
        DesktopWindowingEducationPromoController desktopWindowingEducationPromoControllerProvideDesktopWindowingEducationPromoController = WMShellModule.provideDesktopWindowingEducationPromoController(context, factory, displayController, shellController, mainCoroutineDispatcher);
        desktopWindowingEducationPromoControllerProvideDesktopWindowingEducationPromoController.getClass();
        return desktopWindowingEducationPromoControllerProvideDesktopWindowingEducationPromoController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopWindowingEducationPromoController get() {
        return provideDesktopWindowingEducationPromoController((Context) this.contextProvider.get(), (AdditionalSystemViewContainer.Factory) this.additionalSystemViewContainerFactoryProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellController) this.shellControllerProvider.get(), (MainCoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
