package com.oplus.systemui.plugins.qs.bottom;

import android.widget.FrameLayout;
import com.oplus.systemui.plugins.qs.CellAreaProvider;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvideQSBottomContainerFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSBottomComponent_Factory implements Factory {
    public Provider cellAreaProvider;
    public SeparateQSViewModule_Companion_ProvideQSBottomContainerFactory viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSBottomComponent get() {
        return new OplusQSBottomComponent((FrameLayout) this.viewProvider.get(), (CellAreaProvider) this.cellAreaProvider.get());
    }
}
