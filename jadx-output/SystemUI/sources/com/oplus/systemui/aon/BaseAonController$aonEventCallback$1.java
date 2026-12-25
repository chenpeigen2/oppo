package com.oplus.systemui.aon;

import android.util.Log;
import com.aiunit.aon.AON.AONEventCallback;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aon.IAonController;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseAonController$aonEventCallback$1 implements AONEventCallback {
    public /* synthetic */ BaseAonController this$0;

    @Override // com.aiunit.aon.AON.AONEventCallback
    public final void onAONEvent(int i, int i2) {
        BaseAonController baseAonController = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("aonEventCallback eventType: ", i, i2, " event: ", "BaseAonController-->"));
        }
        if (baseAonController.isReady.get() && baseAonController.isAvailable.get() && i == baseAonController.getTargetEventType()) {
            Iterator it = CollectionsKt___CollectionsKt.toMutableSet(baseAonController.eventCallbacks).iterator();
            while (it.hasNext()) {
                ((IAonController.EventCallback) it.next()).onAONEvent(i2);
            }
        }
    }
}
