package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalSystemViewContainer;
import com.android.wm.shell.windowdecor.education.DesktopWindowingEducationTooltipController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopWindowingEducationTooltipControllerFactory implements Factory {
    private final Provider additionalSystemViewContainerFactoryProvider;
    private final Provider contextProvider;
    private final Provider displayControllerProvider;

    private WMShellModule_ProvideDesktopWindowingEducationTooltipControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.additionalSystemViewContainerFactoryProvider = provider2;
        this.displayControllerProvider = provider3;
    }

    public static WMShellModule_ProvideDesktopWindowingEducationTooltipControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellModule_ProvideDesktopWindowingEducationTooltipControllerFactory(provider, provider2, provider3);
    }

    public static DesktopWindowingEducationTooltipController provideDesktopWindowingEducationTooltipController(Context context, AdditionalSystemViewContainer.Factory factory, DisplayController displayController) {
        DesktopWindowingEducationTooltipController desktopWindowingEducationTooltipControllerProvideDesktopWindowingEducationTooltipController = WMShellModule.provideDesktopWindowingEducationTooltipController(context, factory, displayController);
        desktopWindowingEducationTooltipControllerProvideDesktopWindowingEducationTooltipController.getClass();
        return desktopWindowingEducationTooltipControllerProvideDesktopWindowingEducationTooltipController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopWindowingEducationTooltipController get() {
        return provideDesktopWindowingEducationTooltipController((Context) this.contextProvider.get(), (AdditionalSystemViewContainer.Factory) this.additionalSystemViewContainerFactoryProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
