package com.airbnb.lottie.compose;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimatableImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieAnimatableImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zOnFrame;
        switch (this.$r8$classId) {
            case 0:
                zOnFrame = this.f$0.onFrame(this.f$1, ((Long) obj).longValue());
                break;
            default:
                zOnFrame = this.f$0.onFrame(this.f$1, ((Long) obj).longValue());
                break;
        }
        return Boolean.valueOf(zOnFrame);
    }
}
