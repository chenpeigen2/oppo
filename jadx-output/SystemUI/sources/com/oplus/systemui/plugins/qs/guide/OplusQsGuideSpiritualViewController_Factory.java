package com.oplus.systemui.plugins.qs.guide;

import android.content.Context;
import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideSpiritualViewController_Factory implements Factory {
    public InstanceFactory contextProvider;
    public Provider guideStateProvider;
    public InstanceFactory handlerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQsGuideSpiritualViewController get() {
        return new OplusQsGuideSpiritualViewController((Context) this.contextProvider.get(), (OplusQsGuideStateProvider) this.guideStateProvider.get(), (Handler) this.handlerProvider.get());
    }
}
