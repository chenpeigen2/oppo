package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.activityembedding.ActivityEmbeddingController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideActivityEmbeddingControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellBaseModule_ProvideActivityEmbeddingControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.transitionsProvider = provider3;
    }

    public static WMShellBaseModule_ProvideActivityEmbeddingControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellBaseModule_ProvideActivityEmbeddingControllerFactory(provider, provider2, provider3);
    }

    public static Optional<ActivityEmbeddingController> provideActivityEmbeddingController(Context context, ShellInit shellInit, Transitions transitions) {
        Optional<ActivityEmbeddingController> optionalProvideActivityEmbeddingController = WMShellBaseModule.provideActivityEmbeddingController(context, shellInit, transitions);
        optionalProvideActivityEmbeddingController.getClass();
        return optionalProvideActivityEmbeddingController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<ActivityEmbeddingController> get() {
        return provideActivityEmbeddingController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get());
    }
}
