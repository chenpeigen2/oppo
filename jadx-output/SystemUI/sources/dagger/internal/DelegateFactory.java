package dagger.internal;

import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DelegateFactory implements Factory {
    public Provider delegate;

    public static void setDelegate(Provider provider, Provider provider2) {
        DelegateFactory delegateFactory = (DelegateFactory) provider;
        provider2.getClass();
        if (delegateFactory.delegate == null) {
            delegateFactory.delegate = provider2;
        } else {
            Timeline$$ExternalSyntheticBUOutline0.m();
        }
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Object get() {
        Provider provider = this.delegate;
        if (provider != null) {
            return provider.get();
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public Provider getDelegate() {
        Provider provider = this.delegate;
        provider.getClass();
        return provider;
    }

    @Deprecated
    public void setDelegatedProvider(javax.inject.Provider provider) {
        Provider provider2;
        provider.getClass();
        if (provider instanceof Provider) {
            provider2 = (Provider) provider;
        } else {
            Providers$1 providers$1 = new Providers$1();
            providers$1.val$provider = provider;
            VarHandle.storeStoreFence();
            provider2 = providers$1;
        }
        setDelegatedProvider(provider2);
    }

    @Deprecated
    public void setDelegatedProvider(Provider provider) {
        setDelegate(this, provider);
    }
}
