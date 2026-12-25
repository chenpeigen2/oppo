package com.oplus.systemui.plugins.qs.dagger;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparateQSViewModule_Companion_ProvidesPanelContainerFactory implements Factory {
    public InstanceFactory viewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ConstraintLayout get() {
        ConstraintLayout constraintLayoutProvidesPanelContainer = SeparateQSViewModule.Companion.providesPanelContainer((OplusQSRootView) this.viewProvider.get());
        constraintLayoutProvidesPanelContainer.getClass();
        return constraintLayoutProvidesPanelContainer;
    }
}
