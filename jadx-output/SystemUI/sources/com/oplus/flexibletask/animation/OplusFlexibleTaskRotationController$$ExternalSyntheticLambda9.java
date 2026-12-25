package com.oplus.flexibletask.animation;

import android.os.IBinder;
import android.util.ArraySet;
import android.view.SurfaceControl;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OplusFlexibleTaskRotationController$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((OplusFlexibleRotationSpringAnimation) obj).buildTransitionFinish((SurfaceControl.Transaction) this.f$0, (ArraySet) this.f$1);
                break;
            default:
                ((OplusFlexibleTaskRotationController) this.f$0).lambda$resetActiveMixedTransitionIfNeed$10((IBinder) this.f$1, (OplusFlexibleRotationSpringAnimation) obj);
                break;
        }
    }
}
