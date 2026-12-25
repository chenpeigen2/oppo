package com.oplus.systemui.keyguard.data.personalise.observer;

import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AssociatedSignalHub$childrenModeObserver$1 implements IObserverListener {
    public /* synthetic */ AssociatedSignalHub this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        AssociatedSignalHub associatedSignalHub = this.this$0;
        associatedSignalHub.childrenModeEnable = ChildrenModeObserver.getInstance().mIsChildrenMode;
        associatedSignalHub.updateClockViewState();
    }
}
