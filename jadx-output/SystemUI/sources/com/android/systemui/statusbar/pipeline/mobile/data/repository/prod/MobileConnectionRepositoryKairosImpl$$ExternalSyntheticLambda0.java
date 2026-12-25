package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return BuildScopeKt.coalescingEvents((BuildScope) obj, new TelephonyCallbackState(), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda31(0), new MobileConnectionRepositoryKairosImpl$callbackEvents$1$2(this.f$0, (MobileInputLogger) this.f$1, null));
            default:
                return MobileConnectionRepositoryKairosImpl.$r8$lambda$1th8x9Z4wXJFcmI62hQvpXj0McI((BroadcastDispatcher) this.f$1, this.f$0, (BuildScope) obj);
        }
    }
}
