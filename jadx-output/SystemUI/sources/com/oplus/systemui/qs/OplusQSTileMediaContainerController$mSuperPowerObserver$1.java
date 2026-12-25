package com.oplus.systemui.qs;

import com.oplusos.systemui.common.observer.IObserverListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSTileMediaContainerController$mSuperPowerObserver$1 implements IObserverListener {
    public /* synthetic */ OplusQSTileMediaContainerController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        OplusQSTileMediaContainerController oplusQSTileMediaContainerController = this.this$0;
        OplusQSTileMediaContainer oplusQSTileMediaContainer = (OplusQSTileMediaContainer) oplusQSTileMediaContainerController.mView;
        if (oplusQSTileMediaContainer != null) {
            OplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1 oplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1 = new OplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1();
            oplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1.this$0 = oplusQSTileMediaContainerController;
            VarHandle.storeStoreFence();
            oplusQSTileMediaContainer.post(oplusQSTileMediaContainerController$mSuperPowerObserver$1$onChange$1);
        }
    }
}
