package com.oplus.flexibletask.animation;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MultiSpringAnimation$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    public /* synthetic */ MultiSpringAnimation$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        OplusSpringHolder oplusSpringHolder = (OplusSpringHolder) obj;
        switch (i) {
            case 0:
                oplusSpringHolder.onLogicallyEnd(z);
                break;
            default:
                oplusSpringHolder.setStartCalLogic(z);
                break;
        }
    }
}
