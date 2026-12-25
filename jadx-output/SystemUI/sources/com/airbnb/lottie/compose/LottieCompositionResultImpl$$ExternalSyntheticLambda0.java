package com.airbnb.lottie.compose;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieCompositionResultImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieCompositionResultImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LottieCompositionResultImpl lottieCompositionResultImpl = this.f$0;
        switch (i) {
            case 0:
                if (lottieCompositionResultImpl.getValue() == null && lottieCompositionResultImpl.getError() == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf((lottieCompositionResultImpl.getValue() == null && lottieCompositionResultImpl.getError() == null) ? false : true);
            case 2:
                return Boolean.valueOf(lottieCompositionResultImpl.getError() != null);
            default:
                return Boolean.valueOf(lottieCompositionResultImpl.getValue() != null);
        }
    }
}
