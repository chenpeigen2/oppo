package com.oplus.systemui.plugins.qs.guide;

import android.content.Context;
import android.os.Handler;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideSpiritualManager_Factory implements Factory {
    public InstanceFactory contextProvider;
    public DoubleCheck guideSpiritualViewControllerProvider;
    public Provider guideStateProvider;
    public Provider handlerProvider;
    public InstanceFactory separateQsPluginStubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQsGuideSpiritualManager get() {
        return new OplusQsGuideSpiritualManager((Context) this.contextProvider.get(), (OplusQsGuideSpiritualViewController) this.guideSpiritualViewControllerProvider.get(), (OplusQsGuideStateProvider) this.guideStateProvider.get(), (OplusSeparateQSPlugin.IStub) this.separateQsPluginStubProvider.get(), (Handler) this.handlerProvider.get());
    }
}
