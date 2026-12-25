package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusHomeStatusBarViewModelImpl$isShowOperatorNameFeature$1$callback$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CustomizeFeatureOption.sFeatureChangeCallBacks.remove(this.f$0);
        return Unit.INSTANCE;
    }
}
