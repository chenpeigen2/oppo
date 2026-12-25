package com.android.wm.shell.back;

import android.content.Context;
import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CrossTaskBackAnimation_Factory implements Factory {
    private final Provider backgroundProvider;
    private final Provider contextProvider;
    private final Provider handlerProvider;

    private CrossTaskBackAnimation_Factory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.backgroundProvider = provider2;
        this.handlerProvider = provider3;
    }

    public static CrossTaskBackAnimation_Factory create(Provider provider, Provider provider2, Provider provider3) {
        return new CrossTaskBackAnimation_Factory(provider, provider2, provider3);
    }

    public static CrossTaskBackAnimation newInstance(Context context, BackAnimationBackground backAnimationBackground, Handler handler) {
        return new CrossTaskBackAnimation(context, backAnimationBackground, handler);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CrossTaskBackAnimation get() {
        return newInstance((Context) this.contextProvider.get(), (BackAnimationBackground) this.backgroundProvider.get(), (Handler) this.handlerProvider.get());
    }
}
