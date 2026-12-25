package com.oplus.flexibletask.animation;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MultiSpringAnimation$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MultiSpringAnimation$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OplusSpringHolder oplusSpringHolder = (OplusSpringHolder) obj;
        switch (this.$r8$classId) {
            case 0:
                oplusSpringHolder.onStartAnimation();
                break;
            default:
                MultiSpringAnimation.lambda$setPropertyValue$1(oplusSpringHolder);
                break;
        }
    }
}
