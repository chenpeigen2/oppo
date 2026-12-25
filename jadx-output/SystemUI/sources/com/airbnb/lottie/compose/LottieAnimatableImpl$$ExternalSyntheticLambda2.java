package com.airbnb.lottie.compose;

import com.airbnb.lottie.LottieComposition;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimatableImpl$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieAnimatableImpl f$0;

    public /* synthetic */ LottieAnimatableImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LottieAnimatableImpl lottieAnimatableImpl = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf((lottieAnimatableImpl.getReverseOnRepeat() && lottieAnimatableImpl.getIteration() % 2 == 0) ? -lottieAnimatableImpl.getSpeed() : lottieAnimatableImpl.getSpeed());
            case 1:
                LottieComposition composition = lottieAnimatableImpl.getComposition();
                float maxProgress$external__lottie__android_common__lottie_compose = 0.0f;
                if (composition != null) {
                    if (lottieAnimatableImpl.getSpeed() < 0.0f) {
                        LottieClipSpec clipSpec = lottieAnimatableImpl.getClipSpec();
                        if (clipSpec != null) {
                            maxProgress$external__lottie__android_common__lottie_compose = clipSpec.getMinProgress$external__lottie__android_common__lottie_compose(composition);
                        }
                    } else {
                        LottieClipSpec clipSpec2 = lottieAnimatableImpl.getClipSpec();
                        maxProgress$external__lottie__android_common__lottie_compose = clipSpec2 != null ? clipSpec2.getMaxProgress$external__lottie__android_common__lottie_compose(composition) : 1.0f;
                    }
                }
                return Float.valueOf(maxProgress$external__lottie__android_common__lottie_compose);
            default:
                return Boolean.valueOf(LottieAnimatableImpl.$r8$lambda$JglJo_R47z1MGHEHpYTFyIuZOqI(lottieAnimatableImpl));
        }
    }
}
