package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23 implements Function1 {
    public /* synthetic */ ConnectivityManager f$0;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$1;
    public /* synthetic */ MobileInputLogger f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildScope buildScope = (BuildScope) obj;
        return buildScope.holdState(BuildScopeKt.conflatedEvents(buildScope, new MobileConnectionRepositoryKairosImpl$hasPrioritizedNetworkCapabilities$1$1(this.f$0, this.f$1, this.f$2, null)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.hasPrioritizedNetworkCapabilities"));
    }
}
