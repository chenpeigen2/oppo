package com.android.wm.shell.dagger;

import com.android.wm.shell.bubbles.BubbleController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideBubblesFactory implements Factory {
    private final Provider bubbleControllerProvider;

    private WMShellBaseModule_ProvideBubblesFactory(Provider provider) {
        this.bubbleControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideBubblesFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideBubblesFactory(provider);
    }

    public static Optional<com.android.wm.shell.bubbles.Bubbles> provideBubbles(Optional<BubbleController> optional) {
        Optional<com.android.wm.shell.bubbles.Bubbles> optionalProvideBubbles = WMShellBaseModule.provideBubbles(optional);
        optionalProvideBubbles.getClass();
        return optionalProvideBubbles;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<com.android.wm.shell.bubbles.Bubbles> get() {
        return provideBubbles((Optional) this.bubbleControllerProvider.get());
    }
}
