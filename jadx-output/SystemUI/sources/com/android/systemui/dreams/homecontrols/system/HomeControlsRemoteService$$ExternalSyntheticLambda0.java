package com.android.systemui.dreams.homecontrols.system;

import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HomeControlsRemoteService$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HomeControlsRemoteServiceBinder.Factory f$0;
    public /* synthetic */ HomeControlsRemoteService f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeControlsRemoteServiceBinder.Factory factory = this.f$0;
        HomeControlsRemoteService homeControlsRemoteService = this.f$1;
        int i = HomeControlsRemoteService.$r8$clinit;
        return factory.create(homeControlsRemoteService);
    }
}
