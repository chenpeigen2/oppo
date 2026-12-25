package com.oplus.systemui.plugins.qs.dagger;

import android.widget.FrameLayout;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvidesSeparaQsFakeViewFactory implements Factory {
    public InstanceFactory viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FrameLayout get() {
        FrameLayout frameLayoutProvidesSeparaQsFakeView = SeparateQSViewModule.Companion.providesSeparaQsFakeView((OplusQSRootView) this.viewProvider.get());
        frameLayoutProvidesSeparaQsFakeView.getClass();
        return frameLayoutProvidesSeparaQsFakeView;
    }
}
