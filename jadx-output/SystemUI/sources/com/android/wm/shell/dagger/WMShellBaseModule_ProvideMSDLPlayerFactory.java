package com.android.wm.shell.dagger;

import android.annotation.Nullable;
import android.os.Vibrator;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideMSDLPlayerFactory implements Factory {
    private final Provider vibratorProvider;

    private WMShellBaseModule_ProvideMSDLPlayerFactory(Provider provider) {
        this.vibratorProvider = provider;
    }

    public static WMShellBaseModule_ProvideMSDLPlayerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideMSDLPlayerFactory(provider);
    }

    public static MSDLPlayer provideMSDLPlayer(@Nullable Vibrator vibrator) {
        MSDLPlayer mSDLPlayerProvideMSDLPlayer = WMShellBaseModule.provideMSDLPlayer(vibrator);
        mSDLPlayerProvideMSDLPlayer.getClass();
        return mSDLPlayerProvideMSDLPlayer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public MSDLPlayer get() {
        return provideMSDLPlayer((Vibrator) this.vibratorProvider.get());
    }
}
