package com.android.wm.shell.dagger;

import android.content.Context;
import android.view.WindowManager;
import com.android.wm.shell.bubbles.BubblePositioner;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleModule_ProvideBubblePositionerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider windowManagerProvider;

    private BubbleModule_ProvideBubblePositionerFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.windowManagerProvider = provider2;
    }

    public static BubbleModule_ProvideBubblePositionerFactory create(Provider provider, Provider provider2) {
        return new BubbleModule_ProvideBubblePositionerFactory(provider, provider2);
    }

    public static BubblePositioner provideBubblePositioner(Context context, WindowManager windowManager) {
        BubblePositioner bubblePositionerProvideBubblePositioner = BubbleModule.provideBubblePositioner(context, windowManager);
        bubblePositionerProvideBubblePositioner.getClass();
        return bubblePositionerProvideBubblePositioner;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public BubblePositioner get() {
        return provideBubblePositioner((Context) this.contextProvider.get(), (WindowManager) this.windowManagerProvider.get());
    }
}
