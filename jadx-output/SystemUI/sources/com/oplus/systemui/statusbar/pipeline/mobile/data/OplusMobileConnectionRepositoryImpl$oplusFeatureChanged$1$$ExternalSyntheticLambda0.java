package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$featureChangeCallBack$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$featureChangeCallBack$1 oplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$featureChangeCallBack$1 = this.f$0;
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileConnectionRepositoryImpl.TAG, "slot oplusFeatureChanged removed", null, 8);
        CustomizeFeatureOption.sSlotFeatureChangeCallBacks.remove(oplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$featureChangeCallBack$1);
        return Unit.INSTANCE;
    }
}
