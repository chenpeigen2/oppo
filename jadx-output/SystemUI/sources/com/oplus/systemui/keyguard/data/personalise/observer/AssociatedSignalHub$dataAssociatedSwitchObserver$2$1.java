package com.oplus.systemui.keyguard.data.personalise.observer;

import android.util.Log;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AssociatedSignalHub$dataAssociatedSwitchObserver$2$1 implements IObserverListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AssociatedSignalHub this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        switch (this.$r8$classId) {
            case 0:
                AssociatedSignalHub associatedSignalHub = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AssociatedSignalHub-->dataAssociatedSwitchObserver onChange");
                }
                associatedSignalHub.recordDataSwitchState();
                AssociatedSignalHub.access$updatePersonalityData(associatedSignalHub);
                break;
            default:
                AssociatedSignalHub associatedSignalHub2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "AssociatedSignalHub-->dataSecondaryDislayAssociatedSwitchObserver onChange");
                }
                associatedSignalHub2.recordDataSecondaryDislaySwitchState();
                AssociatedSignalHub.access$updatePersonalityDataSecondaryDislay(associatedSignalHub2);
                break;
        }
    }
}
