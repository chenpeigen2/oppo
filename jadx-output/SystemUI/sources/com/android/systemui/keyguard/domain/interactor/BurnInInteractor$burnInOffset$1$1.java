package com.android.systemui.keyguard.domain.interactor;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BurnInInteractor$burnInOffset$1$1 implements Function1 {
    public /* synthetic */ boolean $isXAxis;
    public /* synthetic */ int $maxBurnInOffsetPixels;
    public /* synthetic */ BurnInInteractor this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((Number) obj).longValue();
        return Integer.valueOf(this.this$0.calculateOffset(1.0f, this.$isXAxis, this.$maxBurnInOffsetPixels));
    }
}
