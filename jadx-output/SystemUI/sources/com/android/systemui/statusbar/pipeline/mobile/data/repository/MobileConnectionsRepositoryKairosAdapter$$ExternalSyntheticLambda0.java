package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryKairosAdapterKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Boolean) ((TransactionScope) obj).sample(((MobileConnectionsRepositoryKairosAdapter) obj2).kairosRepo.isInEcmMode())).booleanValue());
            case 1:
                return ((BuildScope) obj).applyLatestSpecForKey(IncrementalKt.mapValues(((MobileConnectionsRepositoryKairosAdapter) obj2).kairosRepo.getMobileConnectionsBySubId(), new MobileConnectionsRepositoryKairosAdapter$$ExternalSyntheticLambda1(1)), (Integer) null, TaggingKt.nameTag("MobileConnectionsRepositoryKairosAdapter.reposBySubIdK"));
            default:
                return MobileConnectionRepositoryKairosAdapterKt.MobileConnectionRepositoryKairosAdapter((BuildScope) obj, (MobileConnectionRepositoryKairos) obj2);
        }
    }
}
