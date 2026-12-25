package com.oplus.systemui.plugins.qs.privacy;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.privacy.ui.view.OplusQSPrivacyContainerView;
import com.oplus.systemui.plugins.qs.seamless.SeparateQSFakeStatusController;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSPrivacyComponent_Factory implements Factory {
    public DoubleCheck separateQSFakeStatusControllerProvider;
    public InstanceFactory stubProvider;
    public Provider viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSPrivacyComponent get() {
        return new OplusQSPrivacyComponent((OplusSeparateQSPlugin.IStub) this.stubProvider.get(), (OplusQSPrivacyContainerView) this.viewProvider.get(), (SeparateQSFakeStatusController) this.separateQSFakeStatusControllerProvider.get());
    }
}
