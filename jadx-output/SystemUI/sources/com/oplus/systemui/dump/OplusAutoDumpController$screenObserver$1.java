package com.oplus.systemui.dump;

import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.dump.OplusAutoDumpController;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusAutoDumpController$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusAutoDumpController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusAutoDumpController oplusAutoDumpController = this.this$0;
        OplusAutoDumpController.AnonymousClass1 anonymousClass1 = new OplusAutoDumpController.AnonymousClass1(1);
        anonymousClass1.this$0 = oplusAutoDumpController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        OplusAutoDumpController oplusAutoDumpController = this.this$0;
        OplusAutoDumpController.AnonymousClass1 anonymousClass1 = new OplusAutoDumpController.AnonymousClass1(2);
        anonymousClass1.this$0 = oplusAutoDumpController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(anonymousClass1);
    }
}
