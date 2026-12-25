package com.oplus.systemui.plugins.qs.quickentrance.dialog;

import android.content.Context;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.android.systemui.plugins.qs.QSFgs;
import com.android.systemui.plugins.qs.QSQuickEntrance;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSFgsDialogController_Factory implements Factory {
    public Provider contextProvider;
    public Provider qsFgsProvider;
    public DoubleCheck quickEntranceProvider;
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSFgsDialogController get() {
        return new OplusQSFgsDialogController((Context) this.contextProvider.get(), (QSFgs) this.qsFgsProvider.get(), (QSQuickEntrance) this.quickEntranceProvider.get(), (OplusSeparateQSPlugin.IStub) this.stubProvider.get());
    }
}
