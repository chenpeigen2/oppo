package com.oplus.systemui.keyguard.data.personalise.observer;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AssociatedSignalHub$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AssociatedSignalHub f$0;

    public /* synthetic */ AssociatedSignalHub$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AssociatedSignalHub associatedSignalHub = this.f$0;
        switch (i) {
            case 0:
                AssociatedSignalHub$dataAssociatedSwitchObserver$2$1 associatedSignalHub$dataAssociatedSwitchObserver$2$1 = new AssociatedSignalHub$dataAssociatedSwitchObserver$2$1(0);
                associatedSignalHub$dataAssociatedSwitchObserver$2$1.this$0 = associatedSignalHub;
                VarHandle.storeStoreFence();
                return associatedSignalHub$dataAssociatedSwitchObserver$2$1;
            default:
                AssociatedSignalHub$dataAssociatedSwitchObserver$2$1 associatedSignalHub$dataAssociatedSwitchObserver$2$12 = new AssociatedSignalHub$dataAssociatedSwitchObserver$2$1(1);
                associatedSignalHub$dataAssociatedSwitchObserver$2$12.this$0 = associatedSignalHub;
                VarHandle.storeStoreFence();
                return associatedSignalHub$dataAssociatedSwitchObserver$2$12;
        }
    }
}
