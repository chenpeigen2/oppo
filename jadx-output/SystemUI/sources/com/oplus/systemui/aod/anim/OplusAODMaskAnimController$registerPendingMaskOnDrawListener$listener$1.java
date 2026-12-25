package com.oplus.systemui.aod.anim;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ int $expectedGeneration;
    public /* synthetic */ View $target;
    public /* synthetic */ OplusAODMaskAnimController this$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        View view = this.$target;
        OplusAODMaskAnimController oplusAODMaskAnimController = this.this$0;
        int i = this.$expectedGeneration;
        OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1 oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1 = new OplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1();
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1.this$0 = oplusAODMaskAnimController;
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1.$expected = this;
        oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1.$expectedGeneration = i;
        VarHandle.storeStoreFence();
        view.post(oplusAODMaskAnimController$registerPendingMaskOnDrawListener$listener$1$onDraw$1);
    }
}
