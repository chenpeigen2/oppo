package com.android.wm.shell.dagger.pip;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.common.SystemWindows;
import com.android.wm.shell.pip.tv.TvPipBoundsState;
import com.android.wm.shell.pip.tv.TvPipMenuController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvidesTvPipMenuControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainHandlerProvider;
    private final Provider systemWindowsProvider;
    private final Provider tvPipBoundsStateProvider;

    private TvPip1Module_ProvidesTvPipMenuControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.contextProvider = provider;
        this.tvPipBoundsStateProvider = provider2;
        this.systemWindowsProvider = provider3;
        this.mainHandlerProvider = provider4;
    }

    public static TvPip1Module_ProvidesTvPipMenuControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new TvPip1Module_ProvidesTvPipMenuControllerFactory(provider, provider2, provider3, provider4);
    }

    public static TvPipMenuController providesTvPipMenuController(Context context, TvPipBoundsState tvPipBoundsState, SystemWindows systemWindows, Handler handler) {
        TvPipMenuController tvPipMenuControllerProvidesTvPipMenuController = TvPip1Module.providesTvPipMenuController(context, tvPipBoundsState, systemWindows, handler);
        tvPipMenuControllerProvidesTvPipMenuController.getClass();
        return tvPipMenuControllerProvidesTvPipMenuController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipMenuController get() {
        return providesTvPipMenuController((Context) this.contextProvider.get(), (TvPipBoundsState) this.tvPipBoundsStateProvider.get(), (SystemWindows) this.systemWindowsProvider.get(), (Handler) this.mainHandlerProvider.get());
    }
}
