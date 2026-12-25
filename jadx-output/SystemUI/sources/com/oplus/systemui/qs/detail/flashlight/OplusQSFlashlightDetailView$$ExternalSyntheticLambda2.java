package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import com.oplus.systemui.qs.detail.flashlight.OplusQSFlashlightDetailView;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFlashlightDetailView$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        OplusQSFlashlightDetailView.Companion companion = OplusQSFlashlightDetailView.Companion;
        return Boolean.valueOf(ScrimUtil.isLowGaussianLevel(context, false));
    }
}
