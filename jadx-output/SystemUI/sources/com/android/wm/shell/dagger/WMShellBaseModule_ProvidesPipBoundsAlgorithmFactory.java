package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.SizeSpecSource;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidesPipBoundsAlgorithmFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipBoundsStateProvider;
    private final Provider pipDesktopStateProvider;
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipKeepClearAlgorithmProvider;
    private final Provider pipSnapAlgorithmProvider;
    private final Provider sizeSpecSourceProvider;

    private WMShellBaseModule_ProvidesPipBoundsAlgorithmFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.contextProvider = provider;
        this.pipBoundsStateProvider = provider2;
        this.pipSnapAlgorithmProvider = provider3;
        this.pipKeepClearAlgorithmProvider = provider4;
        this.pipDisplayLayoutStateProvider = provider5;
        this.pipDesktopStateProvider = provider6;
        this.sizeSpecSourceProvider = provider7;
    }

    public static WMShellBaseModule_ProvidesPipBoundsAlgorithmFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellBaseModule_ProvidesPipBoundsAlgorithmFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static PipBoundsAlgorithm providesPipBoundsAlgorithm(Context context, PipBoundsState pipBoundsState, PipSnapAlgorithm pipSnapAlgorithm, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PipDesktopState pipDesktopState, SizeSpecSource sizeSpecSource) {
        PipBoundsAlgorithm pipBoundsAlgorithmProvidesPipBoundsAlgorithm = WMShellBaseModule.providesPipBoundsAlgorithm(context, pipBoundsState, pipSnapAlgorithm, phonePipKeepClearAlgorithm, pipDisplayLayoutState, pipDesktopState, sizeSpecSource);
        pipBoundsAlgorithmProvidesPipBoundsAlgorithm.getClass();
        return pipBoundsAlgorithmProvidesPipBoundsAlgorithm;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipBoundsAlgorithm get() {
        return providesPipBoundsAlgorithm((Context) this.contextProvider.get(), (PipBoundsState) this.pipBoundsStateProvider.get(), (PipSnapAlgorithm) this.pipSnapAlgorithmProvider.get(), (PhonePipKeepClearAlgorithm) this.pipKeepClearAlgorithmProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get(), (SizeSpecSource) this.sizeSpecSourceProvider.get());
    }
}
