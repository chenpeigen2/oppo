package com.oplus.systemui.keyguard.anim.transition;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusKgdSpringMotionTarget$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return FileProvider$$ExternalSyntheticOutline0.m("end, IllegalStateException e = ", ((IllegalStateException) obj).getMessage());
            case 1:
                return FileProvider$$ExternalSyntheticOutline0.m("cancel, IllegalStateException e = ", ((IllegalStateException) obj).getMessage());
            case 2:
                return FileProvider$$ExternalSyntheticOutline0.m("start, IllegalStateException e = ", ((IllegalStateException) obj).getMessage());
            default:
                return OplusKgdSpringMotionTarget.setAnimationHandler$lambda$3((IllegalAccessError) obj);
        }
    }
}
