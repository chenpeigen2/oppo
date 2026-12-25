package com.oplus.systemui.statusbar.phone.dynamic.pipeline.data.stealthmode;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StealthModeRepository$_stealthModeState$1$observer$1 implements ThreeKeyStateObserver {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplus.systemui.opthreekey.observer.ThreeKeyStateObserver
    public final void stateChange(int i) {
        LogUtil.i$default(LogUtil.TAG, "StealthModeRepository", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "stealthModeChanged: "), null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(i == 5));
    }
}
