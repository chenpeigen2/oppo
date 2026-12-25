package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DozingToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DozingToPrimaryBouncerTransitionViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel = this.f$0;
        return Float.valueOf(MathUtils.lerp(dozingToPrimaryBouncerTransitionViewModel.blurConfig.getMinBlurRadiusPx(), dozingToPrimaryBouncerTransitionViewModel.blurConfig.getMaxBlurRadiusPx(), ((Float) obj).floatValue()));
    }
}
