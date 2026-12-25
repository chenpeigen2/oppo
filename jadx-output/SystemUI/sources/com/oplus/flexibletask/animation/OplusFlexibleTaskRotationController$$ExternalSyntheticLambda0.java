package com.oplus.flexibletask.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;
import com.oplus.flexibletask.OplusFlexibleRotationSpringAnimation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OplusFlexibleTaskRotationController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ IBinder f$0;
    public /* synthetic */ WindowContainerTransaction[] f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        OplusFlexibleTaskRotationController.lambda$onTransitionBeforeFinishCallback$11(this.f$0, this.f$1, this.f$2, this.f$3, (OplusFlexibleRotationSpringAnimation) obj);
    }
}
