package com.android.wm.shell.compatui.letterbox;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.suppliers.WindowSessionSupplier;
import com.android.wm.shell.compatui.letterbox.events.ReachabilityGestureListenerFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LetterboxInputController_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider handlerProvider;
    private final Provider inputSurfaceBuilderProvider;
    private final Provider listenerFactoryProvider;
    private final Provider windowSessionSupplierProvider;

    private LetterboxInputController_Factory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.contextProvider = provider;
        this.handlerProvider = provider2;
        this.inputSurfaceBuilderProvider = provider3;
        this.listenerFactoryProvider = provider4;
        this.windowSessionSupplierProvider = provider5;
    }

    public static LetterboxInputController_Factory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new LetterboxInputController_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static LetterboxInputController newInstance(Context context, Handler handler, LetterboxInputSurfaceBuilder letterboxInputSurfaceBuilder, ReachabilityGestureListenerFactory reachabilityGestureListenerFactory, WindowSessionSupplier windowSessionSupplier) {
        return new LetterboxInputController(context, handler, letterboxInputSurfaceBuilder, reachabilityGestureListenerFactory, windowSessionSupplier);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public LetterboxInputController get() {
        return newInstance((Context) this.contextProvider.get(), (Handler) this.handlerProvider.get(), (LetterboxInputSurfaceBuilder) this.inputSurfaceBuilderProvider.get(), (ReachabilityGestureListenerFactory) this.listenerFactoryProvider.get(), (WindowSessionSupplier) this.windowSessionSupplierProvider.get());
    }
}
