package com.android.systemui.statusbar.pipeline.shared.data.repository;

import com.android.systemui.tuner.TunerService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((TunerService) this.f$0).removeTunable((ConnectivityRepositoryImpl$forceHiddenSlots$1$callback$1) this.f$1);
                break;
            case 1:
                ConnectivityRepositoryImpl connectivityRepositoryImpl = (ConnectivityRepositoryImpl) this.f$0;
                connectivityRepositoryImpl.connectivityManager.unregisterNetworkCallback((ConnectivityRepositoryImpl$constrainedNetworkCapabilities$1$callback$1) this.f$1);
                break;
            default:
                ConnectivityRepositoryImpl connectivityRepositoryImpl2 = (ConnectivityRepositoryImpl) this.f$0;
                connectivityRepositoryImpl2.connectivityManager.unregisterNetworkCallback((ConnectivityRepositoryImpl$defaultNetworkCapabilities$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
