package com.android.systemui.shared.animation;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class UnfoldConstantTranslateAnimator$ViewIdToTranslate$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((View) obj).setTranslationX(((Float) obj2).floatValue());
        return Unit.INSTANCE;
    }
}
