package com.android.systemui.keyguard.ui.viewmodel;

import android.util.MathUtils;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ BlurConfig f$0;
    public /* synthetic */ AlternateBouncerToPrimaryBouncerTransitionViewModel f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BlurConfig blurConfig = this.f$0;
        return ((Boolean) obj2).booleanValue() ? Float.valueOf(blurConfig.getMaxBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig.getMinBlurRadiusPx(), blurConfig.getMaxBlurRadiusPx(), ((Float) obj).floatValue()));
    }
}
