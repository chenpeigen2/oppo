package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileConnectionRepositoryImpl$oplusFeatureChanged$1$featureChangeCallBack$1 {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    public final void onFeatureChange() {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileConnectionRepositoryImpl.TAG, "slot oplusFeatureChanged change", null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.TRUE);
    }
}
