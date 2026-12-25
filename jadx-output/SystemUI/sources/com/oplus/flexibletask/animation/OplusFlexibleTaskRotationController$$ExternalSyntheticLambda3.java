package com.oplus.flexibletask.animation;

import android.util.ArraySet;
import android.view.SurfaceControl;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                OplusFlexibleTaskRotationController.lambda$switchNewActiveTransition$8((OplusFlexibleRotationBaseMixedTransition) obj2, (OplusFlexibleRotationSpringAnimation) obj);
                break;
            case 1:
                ((OplusFlexibleRotationSpringAnimation) obj).hideSnapshotAndReleaseAnim((SurfaceControl.Transaction) obj2);
                break;
            default:
                OplusFlexibleTaskRotationController.lambda$collectSkipSetPositionTaskIds$17((ArraySet) obj2, (OplusFlexibleRotationSpringAnimation) obj);
                break;
        }
    }
}
