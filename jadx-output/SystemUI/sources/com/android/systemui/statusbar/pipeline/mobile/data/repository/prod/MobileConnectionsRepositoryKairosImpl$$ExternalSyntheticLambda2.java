package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$1;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$RkR0F2uYMcsKrpRht_3MWuGmkzc((BroadcastDispatcher) this.f$0, this.f$1, (BuildScope) obj);
            default:
                return MobileConnectionsRepositoryKairosImpl.$r8$lambda$Dmdm3_JoBMp2a1GHz8XyGZ_0pS0(this.f$1, (MobileMappings.Config) this.f$0);
        }
    }
}
