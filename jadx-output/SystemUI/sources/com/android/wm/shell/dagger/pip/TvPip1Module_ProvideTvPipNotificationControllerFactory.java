package com.android.wm.shell.dagger.pip;

import android.content.Context;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.tv.TvPipNotificationController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip1Module_ProvideTvPipNotificationControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider pipMediaControllerProvider;
    private final Provider pipParamsChangedForwarderProvider;

    private TvPip1Module_ProvideTvPipNotificationControllerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.pipMediaControllerProvider = provider2;
        this.pipParamsChangedForwarderProvider = provider3;
    }

    public static TvPip1Module_ProvideTvPipNotificationControllerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new TvPip1Module_ProvideTvPipNotificationControllerFactory(provider, provider2, provider3);
    }

    public static TvPipNotificationController provideTvPipNotificationController(Context context, PipMediaController pipMediaController, PipParamsChangedForwarder pipParamsChangedForwarder) {
        TvPipNotificationController tvPipNotificationControllerProvideTvPipNotificationController = TvPip1Module.provideTvPipNotificationController(context, pipMediaController, pipParamsChangedForwarder);
        tvPipNotificationControllerProvideTvPipNotificationController.getClass();
        return tvPipNotificationControllerProvideTvPipNotificationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TvPipNotificationController get() {
        return provideTvPipNotificationController((Context) this.contextProvider.get(), (PipMediaController) this.pipMediaControllerProvider.get(), (PipParamsChangedForwarder) this.pipParamsChangedForwarderProvider.get());
    }
}
