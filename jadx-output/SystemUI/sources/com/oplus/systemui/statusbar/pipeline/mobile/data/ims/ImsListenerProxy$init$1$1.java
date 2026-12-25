package com.oplus.systemui.statusbar.pipeline.mobile.data.ims;

import com.android.ims.FeatureConnector;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ImsListenerProxy$init$1$1 implements Runnable {
    public /* synthetic */ int $i;
    public /* synthetic */ ImsListenerProxy this$0;

    @Override // java.lang.Runnable
    public final void run() {
        FeatureConnector featureConnector = this.this$0.featureConnectorArray[this.$i];
        if (featureConnector != null) {
            featureConnector.connect();
        }
        int i = this.$i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "ImsManager connect slotId: ", "ImsListenerProxy-->", "SystemUi--Statusbar");
        }
    }
}
