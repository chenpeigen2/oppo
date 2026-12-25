package com.oplus.systemui.qs.slider;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQsDetailVolumeRootViewController$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OplusQsDetailVolumeRootViewController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OplusQsDetailVolumeRootViewController oplusQsDetailVolumeRootViewController = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            oplusQsDetailVolumeRootViewController.checkEarphoneShowTitle();
        } else {
            ((OplusQsDetailRootView) oplusQsDetailVolumeRootViewController.mView).showTitle(iIntValue + "%");
        }
        return Unit.INSTANCE;
    }
}
