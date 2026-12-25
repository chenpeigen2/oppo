package com.oplus.systemui.navigationbar.eximpl;

import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NavigationBarExImpl$mChildModeListener$1 implements IObserverListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBarExImpl this$0;

    public /* synthetic */ NavigationBarExImpl$mChildModeListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        switch (this.$r8$classId) {
            case 0:
                NavigationBarExImpl.access$onChildrenModeChanged(this.this$0);
                break;
            default:
                NavigationBarExImpl.access$onStudyCenterModeChanged(this.this$0);
                break;
        }
    }
}
