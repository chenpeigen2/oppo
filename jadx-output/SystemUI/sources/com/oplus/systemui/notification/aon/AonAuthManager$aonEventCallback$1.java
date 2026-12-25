package com.oplus.systemui.notification.aon;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.aiunit.aon.AON.AONEventCallback;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AonAuthManager$aonEventCallback$1 implements AONEventCallback {
    public int eventOld;
    public volatile boolean lastAuthStateFromAonEvent;
    public /* synthetic */ AonAuthManager this$0;

    public final int getEventOld() {
        return this.eventOld;
    }

    public final boolean getLastAuthStateFromAonEvent() {
        return this.lastAuthStateFromAonEvent;
    }

    @Override // com.aiunit.aon.AON.AONEventCallback
    public final void onAONEvent(int i, int i2) {
        AonAuthManager aonAuthManager = this.this$0;
        if (this.eventOld != i2 && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(this.eventOld, "AonAuthManager-->", "SystemUi--Notification", FloatList$$ExternalSyntheticOutline0.m("[onAONEvent] eventType:", i, i2, ",event:", ",mEventOld:"));
        }
        if (i != 393219) {
            return;
        }
        AonAuthManager$aonHandler$1 aonAuthManager$aonHandler$1 = aonAuthManager.aonHandler;
        AonAuthManager$aonEventCallback$1$onAONEvent$2 aonAuthManager$aonEventCallback$1$onAONEvent$2 = new AonAuthManager$aonEventCallback$1$onAONEvent$2();
        aonAuthManager$aonEventCallback$1$onAONEvent$2.this$0 = aonAuthManager;
        aonAuthManager$aonEventCallback$1$onAONEvent$2.this$1 = this;
        aonAuthManager$aonEventCallback$1$onAONEvent$2.$event = i2;
        VarHandle.storeStoreFence();
        aonAuthManager$aonHandler$1.post(aonAuthManager$aonEventCallback$1$onAONEvent$2);
    }

    public final void setEventOld(int i) {
        this.eventOld = i;
    }

    public final void setLastAuthStateFromAonEvent(boolean z) {
        this.lastAuthStateFromAonEvent = z;
    }
}
