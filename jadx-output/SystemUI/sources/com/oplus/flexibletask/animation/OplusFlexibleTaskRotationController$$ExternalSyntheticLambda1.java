package com.oplus.flexibletask.animation;

import android.os.IBinder;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IBinder f$0;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        IBinder iBinder = this.f$0;
        OplusFlexibleRotationSpringAnimation oplusFlexibleRotationSpringAnimation = (OplusFlexibleRotationSpringAnimation) obj;
        switch (i) {
            case 0:
                oplusFlexibleRotationSpringAnimation.skipToEndFirstStageAnim(iBinder);
                break;
            default:
                oplusFlexibleRotationSpringAnimation.bindTransition(iBinder);
                break;
        }
    }
}
