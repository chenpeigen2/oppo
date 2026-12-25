package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidePhonePipKeepClearAlgorithmFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipDisplayLayoutStateProvider;

    private WMShellBaseModule_ProvidePhonePipKeepClearAlgorithmFactory(Provider provider, Provider provider2) {
        this.contextProvider = provider;
        this.pipDisplayLayoutStateProvider = provider2;
    }

    public static WMShellBaseModule_ProvidePhonePipKeepClearAlgorithmFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidePhonePipKeepClearAlgorithmFactory(provider, provider2);
    }

    public static PhonePipKeepClearAlgorithm providePhonePipKeepClearAlgorithm(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithmProvidePhonePipKeepClearAlgorithm = WMShellBaseModule.providePhonePipKeepClearAlgorithm(context, pipDisplayLayoutState);
        phonePipKeepClearAlgorithmProvidePhonePipKeepClearAlgorithm.getClass();
        return phonePipKeepClearAlgorithmProvidePhonePipKeepClearAlgorithm;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PhonePipKeepClearAlgorithm get() {
        return providePhonePipKeepClearAlgorithm((Context) this.contextProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
