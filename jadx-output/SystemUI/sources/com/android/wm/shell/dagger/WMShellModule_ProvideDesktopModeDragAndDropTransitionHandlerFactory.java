package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimatorHelper;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeDragAndDropTransitionHandlerFactory implements Factory {
    private final Provider animatorHelperProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopModeDragAndDropTransitionHandlerFactory(Provider provider, Provider provider2) {
        this.transitionsProvider = provider;
        this.animatorHelperProvider = provider2;
    }

    public static WMShellModule_ProvideDesktopModeDragAndDropTransitionHandlerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideDesktopModeDragAndDropTransitionHandlerFactory(provider, provider2);
    }

    public static DesktopModeDragAndDropTransitionHandler provideDesktopModeDragAndDropTransitionHandler(Transitions transitions, DesktopModeDragAndDropAnimatorHelper desktopModeDragAndDropAnimatorHelper) {
        DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandlerProvideDesktopModeDragAndDropTransitionHandler = WMShellModule.provideDesktopModeDragAndDropTransitionHandler(transitions, desktopModeDragAndDropAnimatorHelper);
        desktopModeDragAndDropTransitionHandlerProvideDesktopModeDragAndDropTransitionHandler.getClass();
        return desktopModeDragAndDropTransitionHandlerProvideDesktopModeDragAndDropTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeDragAndDropTransitionHandler get() {
        return provideDesktopModeDragAndDropTransitionHandler((Transitions) this.transitionsProvider.get(), (DesktopModeDragAndDropAnimatorHelper) this.animatorHelperProvider.get());
    }
}
