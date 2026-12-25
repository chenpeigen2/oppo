package com.oplus.systemui.plugins.qs.dagger;

import android.os.Looper;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConcurrencyModule_ProvideMainLooperFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class InstanceHolder {
        public static final GlobalConcurrencyModule_ProvideMainLooperFactory INSTANCE = new GlobalConcurrencyModule_ProvideMainLooperFactory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Looper get() {
        Looper looperProvideMainLooper = GlobalConcurrencyModule.INSTANCE.provideMainLooper();
        looperProvideMainLooper.getClass();
        return looperProvideMainLooper;
    }
}
