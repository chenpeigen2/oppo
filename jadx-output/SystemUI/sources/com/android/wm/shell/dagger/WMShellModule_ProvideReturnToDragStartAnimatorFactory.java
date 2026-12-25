package com.android.wm.shell.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideReturnToDragStartAnimatorFactory implements Factory {
    private final Provider interactionJankMonitorProvider;

    private WMShellModule_ProvideReturnToDragStartAnimatorFactory(Provider provider) {
        this.interactionJankMonitorProvider = provider;
    }

    public static WMShellModule_ProvideReturnToDragStartAnimatorFactory create(Provider provider) {
        return new WMShellModule_ProvideReturnToDragStartAnimatorFactory(provider);
    }

    public static ReturnToDragStartAnimator provideReturnToDragStartAnimator(InteractionJankMonitor interactionJankMonitor) {
        ReturnToDragStartAnimator returnToDragStartAnimatorProvideReturnToDragStartAnimator = WMShellModule.provideReturnToDragStartAnimator(interactionJankMonitor);
        returnToDragStartAnimatorProvideReturnToDragStartAnimator.getClass();
        return returnToDragStartAnimatorProvideReturnToDragStartAnimator;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ReturnToDragStartAnimator get() {
        return provideReturnToDragStartAnimator((InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
