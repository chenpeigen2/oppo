package com.oplus.flexibletask.animation;

import android.view.SurfaceControl;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ String f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((OplusFlexibleRotationSpringAnimation) obj).cancelAndEndAnimationImmediate(this.f$0, this.f$1, this.f$2);
    }
}
