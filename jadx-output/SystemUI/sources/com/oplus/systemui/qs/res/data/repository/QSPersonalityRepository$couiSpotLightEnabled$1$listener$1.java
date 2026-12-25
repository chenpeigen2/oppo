package com.oplus.systemui.qs.res.data.repository;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSPersonalityRepository$couiSpotLightEnabled$1$listener$1 implements OnMaterialStateChangeListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return "QSPersonalityRepository";
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i == 1 || i == 4) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onMaterialStateChange: newState=", "QSPersonalityRepository-->", "SystemUi--QuickSettings", z);
            }
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Unit.INSTANCE);
        }
    }
}
