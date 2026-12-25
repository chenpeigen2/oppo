package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullMobileConnectionRepository$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FullMobileConnectionRepository f$0;
    public /* synthetic */ Flow f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FullMobileConnectionRepository fullMobileConnectionRepository = this.f$0;
        return fullMobileConnectionRepository.mobileRepoFactory.build(fullMobileConnectionRepository.getSubId(), fullMobileConnectionRepository.getTableLogBuffer(), this.f$1, fullMobileConnectionRepository.defaultNetworkName, fullMobileConnectionRepository.networkNameSeparator);
    }
}
