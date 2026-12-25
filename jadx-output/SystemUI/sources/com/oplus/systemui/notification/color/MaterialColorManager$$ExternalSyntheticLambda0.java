package com.oplus.systemui.notification.color;

import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MaterialColorManager$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MaterialColorManager f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(ScrimUtil.isLowGaussianLevel(this.f$0.context, false));
    }
}
