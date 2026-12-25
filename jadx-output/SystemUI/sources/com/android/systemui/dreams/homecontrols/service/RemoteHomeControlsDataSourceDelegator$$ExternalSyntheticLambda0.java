package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dreams.homecontrols.dagger.HomeControlsRemoteServiceComponent;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HomeControlsRemoteServiceComponent.Factory f$0;
    public /* synthetic */ RemoteHomeControlsDataSourceDelegator f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.create(this.f$1.callback).getConnectionManager();
    }
}
