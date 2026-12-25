package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTriggers;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ DozeMachine.State f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        DozeMachine.State state = this.f$1;
        int i = this.f$2;
        Boolean bool = (Boolean) obj;
        boolean z = DozeTriggers.sWakeDisplaySensorState;
        if ((bool == null || !bool.booleanValue()) && state == DozeMachine.State.DOZE) {
            dozeTriggers.mMachine.requestState(DozeMachine.State.DOZE_AOD);
            Optional optionalOfNullable = Optional.ofNullable(DozeTriggers.DozingUpdateUiEvent.fromReason(i));
            DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = new DozeTriggers$$ExternalSyntheticLambda2(3);
            dozeTriggers$$ExternalSyntheticLambda2.f$0 = dozeTriggers;
            VarHandle.storeStoreFence();
            optionalOfNullable.ifPresent(dozeTriggers$$ExternalSyntheticLambda2);
        }
    }
}
