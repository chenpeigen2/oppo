package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ NetworkNameModel f$0;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$1;
    public /* synthetic */ MobileInputLogger f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NetworkNameModel networkNameModel = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        return buildScope.holdState(BuildScopeKt.conflatedEvents(buildScope, new MobileConnectionRepositoryKairosImpl$networkName$1$1(this.f$1, this.f$2, this.f$3, networkNameModel, null)), networkNameModel, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.networkName"));
    }
}
