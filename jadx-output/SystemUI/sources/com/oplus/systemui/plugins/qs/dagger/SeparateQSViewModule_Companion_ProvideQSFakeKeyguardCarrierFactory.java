package com.oplus.systemui.plugins.qs.dagger;

import android.content.Context;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSFakeStatusElement;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvideQSFakeKeyguardCarrierFactory implements Factory {
    public Provider contextProvider;
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public QSFakeStatusElement get() {
        QSFakeStatusElement qSFakeStatusElementProvideQSFakeKeyguardCarrier = SeparateQSViewModule.Companion.provideQSFakeKeyguardCarrier((OplusSeparateQSPlugin.IStub) this.stubProvider.get(), (Context) this.contextProvider.get());
        qSFakeStatusElementProvideQSFakeKeyguardCarrier.getClass();
        return qSFakeStatusElementProvideQSFakeKeyguardCarrier;
    }
}
