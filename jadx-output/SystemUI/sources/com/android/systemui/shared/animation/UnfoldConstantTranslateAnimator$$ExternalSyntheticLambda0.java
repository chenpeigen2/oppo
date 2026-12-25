package com.android.systemui.shared.animation;

import com.android.systemui.shared.animation.UnfoldConstantTranslateAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) ((UnfoldConstantTranslateAnimator.ViewIdToTranslate) obj).getShouldBeAnimated().invoke();
        bool.booleanValue();
        return bool;
    }
}
