package com.android.systemui.mediarouter.data.repository;

import com.android.systemui.statusbar.policy.CastControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaRouterRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MediaRouterRepositoryImpl$castDevices$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                MediaRouterRepositoryImpl mediaRouterRepositoryImpl = this.f$0;
                ((CastControllerImpl) mediaRouterRepositoryImpl.castController).removeCallback((MediaRouterRepositoryImpl$castDevices$1$callback$1) this.f$1);
                break;
            default:
                MediaRouterRepositoryImpl mediaRouterRepositoryImpl2 = this.f$0;
                ((CastControllerImpl) mediaRouterRepositoryImpl2.castController).mSystemTvCastObserver.removeListener((MediaRouterRepositoryImpl$isOplusSystemCastTv$1$listener$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
