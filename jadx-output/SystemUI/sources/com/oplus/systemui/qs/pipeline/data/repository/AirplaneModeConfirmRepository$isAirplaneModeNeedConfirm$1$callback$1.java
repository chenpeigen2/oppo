package com.oplus.systemui.qs.pipeline.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AirplaneModeConfirmRepository$isAirplaneModeNeedConfirm$1$callback$1 implements CustomizeFeatureOption.CustomFeatureChangeCallBack {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.oplusos.systemui.common.feature.CustomizeFeatureOption.CustomFeatureChangeCallBack
    public final void onFeatureChange() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Unit.INSTANCE, "AirplaneModeConfirmRepository", "updated state");
    }
}
